package com.localmate.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.localmate.entity.UserInfo;
import com.localmate.mapper.UserInfoMapper;
import com.localmate.service.IUserInfoService;

/**
 * <p>
 * 用户详情服务实现类：仅继承 MyBatis-Plus 通用 CRUD，无自定义逻辑
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-24
 */
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements IUserInfoService {

}
