package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecBroad;
import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DO.RecUserToBroad;
import com.morgan.recommendationdemo01.POJO.DO.RecVerified;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.controller.CollegeAdminController;
import com.morgan.recommendationdemo01.controller.OpenController;
import com.morgan.recommendationdemo01.controller.StudentController;
import com.morgan.recommendationdemo01.controller.SuperAdminController;
import com.morgan.recommendationdemo01.repository.*;
import com.morgan.recommendationdemo01.service.CommonService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import com.morgan.recommendationdemo01.utils.converter.UserConverter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户管理服务
 * 负责管理用户和相关操作
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserManagerServiceImpl implements UserManagerService {
    private final RecUserRepository userRepository;
    private final RecUserToBroadRepository userToBroadRepository;
    private final RecMajorRepository majorRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserConverter userConverter;
    private final RecApplyRepository applyRepository;
    private final RecBroadRepository broadRepository;
    private final RecRelaRepository relaRepository;
    private final RecVerifiedRepository verifiedRepository;

    private final CommonService commonService;

    /**
     * 添加用户
     * 密码用BCrypt加密
     *
     * @param user 包括account,password,name,phone,stuMajorId/teaAdmCollegeId
     * @note 内部使用的方法
     */
    private RecUser insertUser(RecUser user) {
        if (selectByAccount(user.getAccount()) != null) {
            throw new BusinessException(Code.BUSINESS_SQL_REPEAT_INSERT);
        }
        String encryptedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encryptedPassword);
        return userRepository.save(user);
    }

    /**
     * 添加用户与大类的关联
     *
     * @param userToBroad 包括userId,broadId
     * @note 内部使用的方法
     */
    private RecUserToBroad insertUserToBroad(RecUserToBroad userToBroad) {
        return userToBroadRepository.save(userToBroad);
    }

    /**
     * 删除用户
     *
     * @param userId 要删除的用户的id
     */
    @Override
    public void deleteUser(Long userId) {
        if (userRepository.deleteUserById(userId) == 0) {
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
    }

    /**
     * 通过账号获取用户信息
     */
    @Override
    public RecUser selectByAccount(String account) {
        RecUser user = userRepository.selectByAccount(account);
        if (user != null && user.getRole().equals("student")) {
            Long collegeId = broadRepository.selectCollegeIdByMajorId(user.getStuMajorId());
            user.setTeaAdmCollegeId(collegeId);
        }
        return user;
    }

    @Override
    public UserBasicMessageDTO selectBasicMessageByAccount(String account) {
        RecUser user = selectByAccount(account);
        if(user==null) throw new BusinessException(Code.BUSINESS_SQL_NODATA);
        return UserBasicMessageDTO.builder()
                .account(user.getAccount())
                .name(user.getName())
                .role(user.getRole())
                .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();
    }

    /**
     * 按用户id获取关联大类
     * 根据用户id获取大类
     *
     * @return 返回值默认是数组,如果获取的是学生那list中只有一个值,取出第一个值就行了
     */
    @Override
    public List<Long> selectBroadIdsByUserId(Long userId) {
        RecUser user = selectUserById(userId);
        if (user.getRole().equals(RecUser.ROLE_COADMIN)) {
            List<Long> broadIds = new ArrayList<>();
            List<RecBroad> broads = broadRepository.selectByCollegeId(user.getTeaAdmCollegeId());
            for (RecBroad broad : broads) {
                broadIds.add(broad.getId());
            }
            return broadIds;
        }
        return userToBroadRepository.selectUserToBroadByUserId(userId);
    }

    /**
     * 修改用户密码
     * 所有用户均有此权限
     */
    @Override
    public void changeUserPassword(Long userId,String password) {
        password=passwordEncoder.encode(password);
//        RecUser user = userConverter.changePasswordToUser(changePasswordDTO);
        if (userRepository.changeUserPasswordById(userId,password) == 0) {
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
        }
    }

//    /**
//     * 通过账号获取管理员信息
//     * 超级管理员,管理员有此权限
//     *
//     * @note 超级管理员可以获取任意管理员, 管理员只能获取自己
//     */
//    @Override
//    public CollegeAdminForShowDTO selectCollegeAdminByAccount(String account) {
//        RecUser user = selectByAccount(account);
//        return CollegeAdminForShowDTO.builder()
//                .id(user.getId())
//                .account(user.getAccount())
//                .name(user.getName())
//                .phone(user.getPhone())
//                .role(user.getRole())
//                .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();
//    }
//
//    /**
//     * 通过账号获取导员信息
//     * 管理员,导员有此权限
//     *
//     * @note 管理员可以获取任意导员, 导员只能获取自己
//     */
//    @Override
//    public TeacherForShowDTO selectTeacherByAccount(String account) {
//        RecUser user = selectByAccount(account);
//        List<Long> broadIds = selectBroadIdsByUserId(user.getId());
//        return userConverter.userToTeacherForShow(user, broadIds);
//    }

//    /**
//     * 通过账号获取学生基本信息
//     * 管理员,导员,学生有此权限
//     *
//     * @note 学院管理员和导员有可以获取自己管辖的任意学生, 学生只能获取自己
//     */
//    @Override
//    public StudentForShowDTO selectStudentByAccount(String account) {
//        RecUser user = selectByAccount(account);
//        Long broadId = selectBroadIdsByUserId(user.getId()).getFirst();
//        return userConverter.userToStudentForShowDTO(user, broadId, new ArrayList<>());
//    }

    /**
     * 根据用户id获取用户信息
     */
    @Override
    public RecUser selectUserById(Long userId) {
        return userRepository.selectById(userId);
    }

    /**
     * 通过学生id获取学生所有信息(包括申请信息和材料)
     * 学院管理员和导员可以看自己管辖的所有学生,学生只能看自己的
     */
    @Override
    public StudentForShowDTO selectStudentById(Long studentId) {
        RecUser user = selectUserById(studentId);
        Long broadId = selectBroadIdsByUserId(user.getId()).getFirst();
        List<ApplyAndDocs> applyAndDocs = applyRepository.selectApplyAndDocsByUserId(user.getId());
        return userConverter.userToStudentForShowDTO(user, broadId, applyAndDocs);
    }

    /**
     * 按id重置密码
     * 重置后密码和账号一样
     * 超级管理员{@link SuperAdminController},学院管理员{@link CollegeAdminController}有此权限
     */
    @Override
    public void resetUserPassword(Long userId) {
        String accountPassword = selectUserById(userId).getAccount();
        changeUserPassword(userId,accountPassword);
    }

    /**
     * 添加学院管理员
     * 超级管理员{@link SuperAdminController}拥有这个权限
     * 对{@link #insertUser}的扩展
     */
    @Override
    public void insertCollegeAdmin(AdminReq collegeAdmin) {
        RecUser user = RecUser.builder()
                .account(collegeAdmin.getAccount())
                .password(collegeAdmin.getAccount())
                .name(collegeAdmin.getName())
                .phone(collegeAdmin.getPhone())
                .teaAdmCollegeId(collegeAdmin.getTeaAdmCollegeId())
                .role(RecUser.ROLE_COADMIN).build();
        insertUser(user);
    }

//    /**
//     * 更换学院管理员
//     * 超级管理员{@link SuperAdminController}拥有这个权限
//     * 对{@link #deleteUser,#insertCollegeAdmin}的扩展
//     */
//    @Transactional
//    @Override
//    public CollegeAdminForShowDTO changeCollegeAdmin(AdminReq newCollegeAdmin) {
//        RecUser user = userConverter.insertCollegeAdminToUser(newCollegeAdmin);
//        user.setRole(RecUser.ROLE_COADMIN);
//        //新老管理员是一个学院的所以学院id和角色都一样,直接用新管理员的学院id和角色了
//        RecUser oldUser = userRepository.selectByCollegeIdAndRole(user);
//        deleteUser(oldUser.getId());
//        return insertCollegeAdmin(newCollegeAdmin);
//    }

    /**
     * 添加导员并绑定大类
     * 学院管理员{@link CollegeAdminController}有这个权限
     * 对基础方法添加用户{@link #insertUser,#insertUserToBroad}的扩展
     */
    @Transactional
    @Override
    public void insertTeacher(AdminReq newTeacher,Long broadId) {
        Long userId;
        //从数据库中找该用户名的老师
        RecUser teacher = userRepository.selectByAccount(newTeacher.getAccount());
        //如果没找到说明是新老师
        if (teacher==null){
            //补充缺失数据
            RecUser user = RecUser.builder()
                    .account(newTeacher.getAccount())
                    .name(newTeacher.getName())
                    .phone(newTeacher.getPhone())
                    .teaAdmCollegeId(newTeacher.getTeaAdmCollegeId())
                    .role(RecUser.ROLE_TEACHER)
                    .password(newTeacher.getAccount()).build();
            //添加这名老师并返回id
            userId=insertUser(user).getId();
        }else {
            userId= teacher.getId();
        }
        RecUserToBroad userToBroad = RecUserToBroad.builder()
                .userId(userId).broadId(broadId).build();
        insertUserToBroad(userToBroad);
    }
    /**
     * 添加学生并绑定大类并绑定成绩认定
     * 学生{@link StudentController}有这个权限注册
     * 对基础方法{@link #insertUser,#insertUserToBroad}的扩展
     */
    @Transactional
    @Override
    public void insertStudent(InsertStudentDTO student) {
        RecUser user = RecUser.builder()
                .account(student.getAccount())
                .password(student.getPassword())
                .name(student.getName())
                .course(student.getCourse())
                .phone(student.getPhone())
                .stuMajorId(student.getStuMajorId()).build();
        user.setRole(RecUser.ROLE_STUDENT);
        user = insertUser(user);

        Long broadId = majorRepository.selectById(user.getStuMajorId()).getBroadId();
        insertUserToBroad(
                RecUserToBroad
                        .builder()
                        .userId(user.getId())
                        .broadId(broadId).build()
        );
        int i=verifiedRepository.insert(
                RecVerified
                        .builder()
                        .id(user.getId())
                        .score(BigDecimal.ZERO)
                        .ranking(0)
                        .comment(null)
                        .verified(0).build()
        );
        if(i==0){
            log.warn("初始化用户终审记录失败,用户账户{}",user.getAccount());
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_INSERT);
        }
    }

    /**
     * 根据用户id查询所在的学院id
     * 暂时只查学院管理员和导员的,学生的后面视情况添加
     *
     * @param userId 用户id
     * @return 学院id
     */
    @Override
    public Long selectCollegeIdByUserId(Long userId) {
        RecUser user = selectUserById(userId);
        if (user.getRole().equals(RecUser.ROLE_STUDENT)) {
            return broadRepository.selectByBroadId(selectBroadIdsByUserId(userId).getFirst()).getCollegeId();
        }
        return user.getTeaAdmCollegeId();
    }

    /**
     * 用户登录
     *
     * @param loginDTO 包括登录用户名和密码
     * @return 返回登录用户的所有信息然后在controller{@link OpenController}筛选
     * @note 这个筛选放在controller是因为不同的筛选机制返回的结果是不同的
     */
    @Override
    public RecUser login(UserLoginDTO loginDTO) {
        RecUser user = selectByAccount(loginDTO.getAccount());
        boolean matches = passwordEncoder.matches(loginDTO.getPassword(), user.getPassword());
        if (!matches) {
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }
        return user;
    }

//    /**
//     * 获取学院所有大类的所有学生
//     *
//     * @param collegeId 学院管理员对应的学院
//     * @note 注意在这个方法中由于数据量和层级太大, 学生的申请和内容不会传过去, 会传过去空数组, 在用到某个学生的时候再发请求
//     * 学院管理员有此权限
//     */
//    @Override
//    public List<BroadAndStudents> selectAllBroadAndStudentsByCollegeId(Long collegeId) {
//        return broadRepository.selectBroadAndStudentsByCollegeId(collegeId);
//    }

    /**
     * 获取学院所有大类和大类的所有专业
     * @param collegeId 管理员对应学院
     */
    @Override
    public List<BroadAndMajors> selectAllBroadsAndMajorsByCollegeId(Long collegeId) {
        return broadRepository.selectBroadsAndMajorsByCollegeId(collegeId);
    }

//    /**
//     * 获取导员管理的大类和所有学生
//     */
//    @Override
//    public List<BroadAndStudents> selectAllBroadAndStudentsByTeacherId(Long teacherId) {
//        return broadRepository.selectBroadAndStudentsByUserId(teacherId);
//    }

    /**
     * 获取学院的所有大类和对应导员
     */
    @Override
    public List<BroadAndTeachers> selectAllBroadsAndTeachersByCollegeId(Long collegeId) {
        List<RecBroad> broads = broadRepository.selectByCollegeId(collegeId);
        List<BroadAndTeachers> broadsAndTeachers=new ArrayList<>();
        for (RecBroad broad :broads){
            BroadForShowDTO broadForShowDTO = BroadForShowDTO.builder()
                    .id(broad.getId())
                    .name(broad.getName())
                    .collegeId(broad.getCollegeId()).build();
            List<TeacherDTO> teacherDTOS = userRepository.selectTeachersByBroadId(broadForShowDTO.getId());
            BroadAndTeachers broadAndTeachers=BroadAndTeachers.builder()
                    .broad(broadForShowDTO)
                    .teachers(teacherDTOS).build();
            broadsAndTeachers.add(broadAndTeachers);
        }
        return broadsAndTeachers;
    }

//    @Override
//    public List<TeacherDTO> selectAllTeachersByCollegeId(Long collegeId) {
//        return userRepository.selectAllTeachersByCollegeId(collegeId);
//    }
//
//    /**
//     * 获取导员和大类及学生的对应map
//     *
//     * @return 导员与大类和学生的对应
//     */
//    @Override
//    public List<BroadAndStudentsAndTeacherDTO> selectAllTeacherByCollegeId(Long collegeId, List<BroadAndStudents> broadAndStudents) {
//
//        List<BroadAndStudentsAndTeacherDTO> list = new ArrayList<>();
//        List<TeacherForShowDTO> teachers = userRepository.selectAllTeacherByCollegeId(collegeId);
//        int count;
//        for (BroadAndStudents broadAndStudents1 : broadAndStudents) {
//            BroadAndStudentsAndTeacherDTO broadAndStudentsAndTeacherDTO = new BroadAndStudentsAndTeacherDTO();
//            count = 0;
//            for (TeacherForShowDTO teacher : teachers) {
//                for (Long broadId : teacher.getBroadIds()) {
//
//                    if (broadAndStudents1.getBroad().getId().equals(broadId)) {
//                        count++;
//
//                        broadAndStudentsAndTeacherDTO.setBroadAndStudents(broadAndStudents1);
//                        broadAndStudentsAndTeacherDTO.setTeacher(teacher);
//                        list.add(broadAndStudentsAndTeacherDTO);
//                        break;
//                    }
//                }
//            }
//            if (count == 0) {
//                broadAndStudentsAndTeacherDTO.setBroadAndStudents(broadAndStudents1);
//                broadAndStudentsAndTeacherDTO.setTeacher(new TeacherForShowDTO());
//                list.add(broadAndStudentsAndTeacherDTO);
//            }
//        }
//        return list;
//    }

    /**
     * 删除导员
     */
    @Transactional
    @Override
    public void deleteTeacher(Long teacherId) {
        deleteUser(teacherId);
        commonService.deleteUserToBroadByUserId(teacherId);
    }

    /**
     * 修改导员信息
     */
    @Override
    public void changeTeacher(ChangeTeacherDTO changeTeacherDTO) {
        int i = userRepository.changeTeacher(changeTeacherDTO);
        if(i==0)throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
    }

    /**
     * 删除某个导员管辖某个大类的权限
     */
    @Transactional
    @Override
    public void deleteTeacherPermission(Long teacherId,Long broadId) {
        int i = userToBroadRepository.deleteUserToBroadByUserIdAndBroadId(teacherId,broadId);
        if(i==0) throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        List<Long> broads = userToBroadRepository.selectUserToBroadByUserId(teacherId);
        if(broads==null||broads.isEmpty()){
            deleteUser(teacherId);
        }
    }

    /**
     * 获取所有的一级指标点和指标点下所有申请
     */
    @Override
    public List<RootNodeDTO> selectRootNodeAndApplyByStudentId(Long studentId) {
        Long broadId = selectBroadIdsByUserId(studentId).getFirst();
        return relaRepository.selectRootNodeAndApplyByBroadId(broadId,studentId);
    }

//    @Override
//    public List<StudentResp> findStudentsByBroadId(Long broadId) {
//        if(broadId==null)throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);
//        return userRepository.selectStudentsByBroadId(broadId);
//    }

    @Override
    public List<StudentResp> findStudentsByMajorId(Long majorId) {
        if(majorId==null)throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);
        return userRepository.selectStudentsByMajorId(majorId);
    }

    /**
     * 获取学生信息及终审信息
     */
    @Override
    public StudentResp findStudentAllMessageById(Long studentId) {
        return userRepository.selectStudentByStudentId(studentId);
    }
}
