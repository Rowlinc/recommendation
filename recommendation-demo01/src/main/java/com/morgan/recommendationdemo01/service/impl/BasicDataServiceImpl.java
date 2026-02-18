package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecBroad;
import com.morgan.recommendationdemo01.POJO.DO.RecCollege;
import com.morgan.recommendationdemo01.POJO.DO.RecMajor;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.controller.CollegeAdminController;
import com.morgan.recommendationdemo01.controller.SuperAdminController;
import com.morgan.recommendationdemo01.repository.RecBroadRepository;
import com.morgan.recommendationdemo01.repository.RecMajorRepository;
import com.morgan.recommendationdemo01.service.BasicDataService;
import com.morgan.recommendationdemo01.repository.RecCollegeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 基础数据操纵服务
 * 包括学院,大类,专业基础信息的增删改查
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BasicDataServiceImpl implements BasicDataService {
    private final RecCollegeRepository collegeRepository;
    private final RecMajorRepository majorRepository;
    private final RecBroadRepository broadRepository;

    /**
     * 添加学院
     * 超级管理员{@link SuperAdminController}拥有此功能权限
     * @return 返回刚添加的学院对象
     * @throws DataIntegrityViolationException 名字为空的时候抛出
     * @throws DataAccessException             数据库连接失败的时候可能出现这种被spring包装的异常
     */
    @Override
    public void insertCollege(String name){
        collegeRepository.save(RecCollege.builder().name(name).build());
    }
    /**
     * 查询当前存在的所有学院信息(包括学院管理员)
     * 超级管理员{@link SuperAdminController}拥有此功能权限
     * @throws DataAccessException 数据库为空直接返回空对象了,所以如果出现异常大概率就是连接错误
     * @return 返回一个List,检查的时候要用isEmpty
     */
    @Override
    public List<CollegeAndAdmin> selectAllCollegeAndAdmin() {
        return collegeRepository.selectAllCollegeAndAdmin();
    }
    /**
     * 删除指定id的学院
     * 超级管理员{@link SuperAdminController}拥有此功能权限
     * @throws InvalidDataAccessResourceUsageException 查询id可能不存在出现业务异常
     * @throws DataAccessException                     数据库可能连接失败
     */
    @Override
    public void deleteCollegeById(Long collegeId){
        if (collegeRepository.deleteCollegeById(collegeId) == 0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
    }
    /**
     * 修改指定id的学院名字
     * @return 返回更新完之后的对象
     * @throws InvalidDataAccessResourceUsageException 查询id可能不存在出现业务异常
     * @throws DataAccessException                     数据库可能连接失败
     */
    @Override
    public void changeCollegeById(Long collegeId,String name){
        if(collegeRepository.changeCollegeById(collegeId,name)==0) {
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
        }
    }

    /**
     * 修改大类的名字
     */
    @Override
    public void changeBroadById(Long broadId,String name) {
        int i = broadRepository.changeBroadById(broadId,name);
        if(i==0)throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
    }

    /**
     * 修改专业的名字
     */
    @Override
    public void changeMajorById(Long majorId,String name) {
        int i = majorRepository.changeMajorById(majorId,name);
        if(i==0)throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
    }

    /**
     * 获取所有的学院和对应的专业
     * @return 返回应该CollegeAndMajors对象,CollegeAndMajors存放的是学院与专业的一对多对象
     */
    @Override
    public List<CollegeAndMajors> selectAllCollegeAndMajors(){
        return majorRepository.selectAllCollegeAndMajors();
    }

    /**
     * 给学院添加大类
     * 学院管理员{@link CollegeAdminController}拥有此功能权限
     * @return 返回刚添加的大类对象
     * @throws DataIntegrityViolationException 名字/关联学院为空的时候抛出
     * @throws DataAccessException             数据库连接失败的时候可能出现这种被spring包装的异常
     */
    @Override
    public void insertBroad(Long collegeId,String name) {
        RecBroad recBroad=RecBroad.builder().name(name).collegeId(collegeId).build();
        broadRepository.save(recBroad);
    }

    /**
     * 给大类添加专业
     * @return 刚刚添加的专业对象
     */
    @Override
    public void insertMajor(Long broadId,String name) {
        RecMajor recMajor =RecMajor.builder().broadId(broadId).name(name).build();
        majorRepository.save(recMajor);
    }

    /**
     * 查询大类
     */
    @Override
    public BroadForShowDTO selectBroadByBroadId(Long broadId) {
        RecBroad recBroad = broadRepository.selectByBroadId(broadId);
        return BroadForShowDTO.builder().id(recBroad.getId()).name(recBroad.getName()).collegeId(recBroad.getCollegeId()).build();
    }

    /**
     * 删除大类
     * 删除大类的方法,先查询大类下的专业,如果有专业就抛出异常不允许删除,如果没专业就删除大类
     */
    @Transactional
    @Override
    public void deleteBroad(Long broadId) {
        List<Long> majorIds = majorRepository.selectMajorIdsByBroadId(broadId);
        if (!majorIds.isEmpty()){
            throw new BusinessException(Code.BUSINESS_SQL_NO_CONDITIONS_TO_DELETE);
        }
        if(broadRepository.deleteBroadById(broadId)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
    }

    /**
     * 用专业id获取学院id
     */
    @Override
    public Long selectCollegeIdByMajorId(Long majorId){
        return broadRepository.selectCollegeIdByMajorId(majorId);
    }

    /**
     * 删除专业
     */
    @Override
    public void deleteMajor(Long majorId){
        if (majorRepository.deleteMajorById(majorId)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
    }

//    @Override
//    public List<MajorForShowDTO> selectMajorsByBroadId(Long broadId) {
//        return majorRepository.selectMajorsByBroadId(broadId);
//    }

    @Override
    public List<BroadAndMajors> selectBroadsAndMajorsByUserId(Long userId) {
        return broadRepository.selectBroadsAndMajorsByUserId(userId);
    }

    @Override
    public Long selectBroadIdByMajorId(Long majorId) {
        return majorRepository.selectById(majorId).getBroadId();
    }
}
