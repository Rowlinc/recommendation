package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.*;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.repository.*;
import com.morgan.recommendationdemo01.service.ApplyReviewService;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import com.morgan.recommendationdemo01.utils.converter.ApplyConvert;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.BindException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

/**
 * 申请与审核服务
 * 负责管理学生申请和教师审核的service
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApplyReviewServiceImpl implements ApplyReviewService {
    private final RecApplyRepository applyRepository;
    private final RecHistoryRepository historyRepository;
    private final RecRelaRepository relaRepository;
    private final RecDocRepository docRepository;
    private final RecVerifiedRepository verifiedRepository;
    private final RecVerifiedHistoryRepository verifiedHistoryRepository;

    private final ApplyConvert applyConvert;


    @Value("${file.root-directory}")
    private String rootDirectory;

    /**
     * 根据申请id查询申请所在的大类id
     * @param applyId 申请id
     * @return 大类id
     */
    @Override
    public Long selectBroadIdByApplyId(Long applyId) {
        return applyRepository.selectBroadIdByApplyId(applyId);
    }

    /**
     * 给申请打分
     * 修改申请的分数和状态,同时把打分记录添加到历史表
     */
    @Transactional
    @Override
    public void changeApplyCourse(ApplyScoreDTO applyScoreDTO,Long teacherId) {
        RecApply recApply = applyConvert.applyScoreToApply(applyScoreDTO);
        if(applyRepository.changeApplyCourseById(recApply)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
        }
        RecHistory history=RecHistory.builder()
                .applyId(applyScoreDTO.getApplyId())
                .userId(teacherId)
                .course(applyScoreDTO.getCourse())
                .suggestion(applyScoreDTO.getSuggestion()).build();
        historyRepository.save(history);
    }

    /**
     * 学生添加一条申请
     */
    @Override
    public ApplyForShowDTO insertApply(Long userId, Long nodeId) {
        List<String> names = relaRepository.selectAncestorNameByNodeIdDESC(nodeId);
//        StringBuilder name1= new StringBuilder();
//        for (String tempName:names){
//            if (tempName!=null){
//                name1.append(tempName);
//            }
//        }
//        String name=name1.toString();
        String name=String.join("-",names);
        Long rootNodeId = relaRepository.selectRootNodeIdByNodeId(nodeId);
        if(rootNodeId==null)rootNodeId=nodeId;
        RecApply apply= RecApply.builder()
                .userId(userId)
                .nodeId(nodeId)
                .rootNodeId(rootNodeId)
                .name(name)
                .status(RecApply.STATUS_REVIEWING).build();
        apply=applyRepository.save(apply);
        return applyConvert.applyToApplyForShow(apply);
    }

    /**
     * 给申请添加材料文件
     * name:提交项全名称-学生文件名称
     * path:学院名/大类名/专业名/学生账户-学生姓名
     */
    @Transactional
    @Override
    public void insertDoc(InsertDocDTO insertDocDTO) {
        InsertDocMessageDTO insertDocMessageDTO = applyRepository.selectApplyMessageByApplyId(insertDocDTO.getApplyId());
        insertDocDTO.setDocName(insertDocMessageDTO.getApplyNodeName() +"-"+ insertDocDTO.getDocName());
        String path= insertDocMessageDTO.getCollegeName() + "/" +
                insertDocMessageDTO.getBroadName() + "/" +
                insertDocMessageDTO.getMajorName() + "/" +
                insertDocMessageDTO.getStudentAccount() + "-" +
                insertDocMessageDTO.getStudentName();
        RecDoc doc=RecDoc.builder()
                .applyId(insertDocDTO.getApplyId())
                .name(insertDocDTO.getDocName())
                .path(path).build();
        docRepository.save(doc);
        saveFile();
    }

    @Override
    public Long selectUserIdByApplyId(Long applyId) {
        return applyRepository.selectUserIdByApplyId(applyId);

    }

    /**
     * 获取申请项目打分记录
     */
    @Override
    public List<HistoryForShowDTO> selectHistoryByApplyId(Long applyId) {
        return historyRepository.selectScoreHistoryByApplyId(applyId);
    }

    /**
     * 获取申请项的文件
     */
    @Override
    public List<DocForShowDTO> selectDocsByApplyId(Long applyId) {
        return docRepository.selectDocsByApplyId(applyId);
    }

    /**
     * 删除某条申请
     */
    @Transactional
    @Override
    public void deleteApply(Long applyId) {
        docRepository.deleteDocByApplyId(applyId);
        applyRepository.deleteApplyById(applyId);
    }

    /**
     * 添加文件(本地和数据库)
     * @param applyId 申请id
     * @param file 文件对象
     * @note 对文件大小,类型的限制,当前申请项是否审核完成,是否允许修改
     */
    @Transactional
    @Override
    public void addDoc(Long applyId, MultipartFile file) throws IOException {
        if(isReviewed(applyId)){
            throw new BusinessException(Code.BUSINESS_IS_REVIEWED);
        }
        //构建相对路径
        String  relativeDirectory= applyRepository.findDocDirectoryByApplyId(applyId);
        Path completeDirectory= Paths.get(rootDirectory,relativeDirectory);
        Files.createDirectories(completeDirectory);
        String originalFilename = file.getOriginalFilename();
        //若名字为空或包含..抛出异常
        if(!StringUtils.hasText(originalFilename)){
            throw new BusinessException(Code.BUSINESS_ERROR_FILENAME);
        }
        if(originalFilename.contains("..")){
            log.warn("恶意文件名,用户id:{}", UserIdHolder.getUserId());
            throw new BusinessException(Code.BUSINESS_ERROR_FILENAME);
        }
        //将非法字符转为-
        String finalFileName=originalFilename.replaceAll("[\\\\/:*?\"<>|\\s]", "_");
        //若数据库存在同路径的同名文件,查看是否存在物理文件,若存在则删除旧文件和旧记录
        RecDoc existingDoc = docRepository.findDocByNameAndApplyId(finalFileName,applyId);
        if(existingDoc!=null){
            deleteDocById(existingDoc.getId());
        }
        //保存文件到本地
        Path completePath = completeDirectory.resolve(finalFileName);
        file.transferTo(completePath);
        //保存文件记录到数据库
        RecDoc doc=RecDoc.builder()
                .applyId(applyId)
                .name(finalFileName)
                .path(relativeDirectory).build();
        docRepository.save(doc);
        //若apply当前状态为被驳回则修改为审核中
        applyRepository.updateToReviewingIfRejected(applyId);
    }


    /**
     * 根据文件id删除文件(数据库删除和物理文件删除
     * @param docId 文件id
     * @note 删除文件时需要考虑是否已经审核完
     */
    @Transactional
    @Override
    public void deleteDocById(Long docId) throws IOException {
        //若当前状态为已审核则不允许修改
        RecDoc recDoc=docRepository.findDocById(docId);
        if(isReviewed(recDoc.getApplyId())){
            throw new BusinessException(Code.BUSINESS_IS_REVIEWED);
        }
        RecDoc doc = docRepository.findDocById(docId);
        if(doc==null){
            throw new BusinessException(Code.BUSINESS_SQL_NODATA);
        }
        Path path=Paths.get(rootDirectory,doc.getPath(),doc.getName());
        Files.deleteIfExists(path);
        int i = docRepository.deleteDocById(docId);
        if(i==0)throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        //若apply当前状态为被驳回则修改为审核中
        applyRepository.updateToReviewingIfRejected(recDoc.getApplyId());
    }


    /**
     * 保存文件到指定位置
     */
    private void saveFile(){}

    /**
     * 检查申请项是否审核完毕
     */
    @Override
    public boolean isReviewed(Long applyId){
        RecApply apply = applyRepository.findApplyById(applyId);
        return apply.getStatus().equals(RecApply.STATUS_REVIEWED);
    }

    /**
     * 校验doc是否存在,若存在返回doc信息
     */
    @Override
    public RecDoc existDoc(Long docId) {
        RecDoc doc = docRepository.findDocById(docId);
        if(doc==null)throw new BusinessException(Code.BUSINESS_SQL_NODATA);
        File file=Paths.get(rootDirectory,doc.getPath(),doc.getName()).toFile();
        if(!(file.exists()&&file.isFile())){
            throw new BusinessException(Code.BUSINESS_FILE_MOVED);
        }
        return doc;
    }

    /**
     * 在浏览器中打开文件（而不是下载）
     * @param doc 数据库文件信息
     * @param response 响应对象
     */
    @Override
    public void openDoc(RecDoc doc, HttpServletResponse response) throws IOException {
        // ========== 1. 准备文件信息 ==========
        // 从数据库实体获取文件路径（完整本地路径）
        Path path=Paths.get(rootDirectory,doc.getPath(),doc.getName());
        // 原始文件名（用于生成展示文件名）
        String name = doc.getName();
        // 创建File对象用于文件操作
        File file = path.toFile();

        // ========== 2. 生成智能展示文件名 ==========
        // 获取上两级目录名（例如：uploads/2024/01/file.txt → "2024"）
        String parentDirName = "";
        // 获取父目录的父目录
        File parentDir = file.getParentFile().getParentFile();
        if (parentDir != null && parentDir.exists()) {
            parentDirName = parentDir.getName();
        }

        // 生成展示文件名：目录名-文件名
        // 例如："2024-个人简历.pdf" 或 "直接文件名.pdf"
        String filename = parentDirName.isEmpty()
                ? name                   // 没有父目录，直接用原文件名
                : parentDirName + "-" + name; // 添加目录前缀

        // ========== 3. 配置HTTP响应头（控制浏览器行为） ==========

        // 3.1 设置内容类型（MIME类型）- 告诉浏览器如何处理文件
        String contentType = Files.probeContentType(path);
        // 兜底：如果自动识别失败，使用二进制流类型下载
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        // 如果是文本文件，添加字符编码
        if (contentType.startsWith("text/")) {
            contentType += "; charset=UTF-8";  // 添加这一行
        }
        response.setContentType(contentType);

        // 3.2 设置内容处置方式 - inline表示在浏览器内打开
        // URL编码处理中文文件名
        String encodedFilename = URLEncoder.encode(filename, StandardCharsets.UTF_8);
        // 使用RFC 5987标准格式支持中文
        response.setHeader("Content-Disposition",
                String.format("inline; filename*=UTF-8''%s", encodedFilename));

        // 3.3 设置文件大小 - 优化浏览器显示
        response.setContentLengthLong(file.length());

        // ========== 4. 流式传输文件内容 ==========
        // 使用try-with-resources确保流正确关闭
        try (// 输入流：从磁盘读取文件
             InputStream inputStream = new FileInputStream(file);
             // 输出流：写入HTTP响应
             OutputStream outputStream = response.getOutputStream()) {

            // 4KB缓冲区 - 平衡内存使用和传输性能
            byte[] buffer = new byte[4096];
            int len; // 每次实际读取的字节数

            // 循环读取文件并写入响应
            while ((len = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, len);
            }

            // 强制刷新缓冲区，确保所有数据发送完成
            outputStream.flush();

            // 此时文件已成功传输到浏览器
            // 浏览器会根据Content-Type和Content-Disposition决定如何显示
        }
        // try-with-resources会自动关闭inputStream和outputStream
    }

    /**
     * 查询某指标点下的申请和文件
     */
    @Override
    public ApplyAndDocs selectApplyAndDocsByNodeIdAndUserId(Long nodeId,Long userId) {
        if(nodeId==null)throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);
        return applyRepository.selectApplyAndDocsByNodeIdAndUserId(nodeId,userId);
    }

    /**
     * 将审核状态改为未审核,并把原有的分数清空
     * @param applyId
     */
    @Transactional
    @Override
    public void toReviewing(Long applyId) {
        if(applyId==null)throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);
        RecVerified recVerified = verifiedRepository.selectById(selectUserIdByApplyId(applyId));
        if(Objects.equals(recVerified.getVerified(), RecVerified.VERIFIED)){
            throw new BusinessException(Code.BUSINESS_IS_REVIEWED);
        }
        int reviewing = applyRepository.toReviewing(applyId);
        if(reviewing==0)throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
        RecHistory history=RecHistory.builder()
                .applyId(applyId)
                .userId(UserIdHolder.getUserId())
                .course(null)
                .suggestion("将审核状态修改为未审核").build();
        historyRepository.save(history);

    }

    /**
     * 将裁定完的用户状态修改为未裁定
     * @param studentId
     */
    @Transactional
    @Override
    public void toUnverified(Long studentId) {
        RecVerified recVerified=verifiedRepository.selectById(studentId);
        verifiedRepository.toUnverified(studentId);
        verifiedHistoryRepository.save(RecVerifiedHistory.builder()
                .studentId(recVerified.getId())
                .userId(UserIdHolder.getUserId())
                .comment(recVerified.getComment()).build());
    }

}
