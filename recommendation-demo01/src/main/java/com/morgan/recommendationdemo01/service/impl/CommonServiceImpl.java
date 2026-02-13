package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecBroad;
import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.RootNodeDTO;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.repository.RecBroadRepository;
import com.morgan.recommendationdemo01.repository.RecRelaRepository;
import com.morgan.recommendationdemo01.repository.RecUserToBroadRepository;
import com.morgan.recommendationdemo01.service.CommonService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 通用方法
 * 负责管理界限模糊归属不明确的方法
 */
@Service
@RequiredArgsConstructor
public class CommonServiceImpl implements CommonService {
    private final RecBroadRepository broadRepository;
    private final RecUserToBroadRepository userToBroadRepository;
    private final RecRelaRepository relaRepository;

    /**
     * 删除用户和大类的关系
     */
    @Override
    public void deleteUserToBroadByUserId(Long userId) {
        userToBroadRepository.deleteUserToBroadByUserId(userId);
    }
}
