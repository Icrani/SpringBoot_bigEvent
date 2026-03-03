package com.yys.bigevent.service.impl;

import com.yys.bigevent.mapper.UserMapper;
import com.yys.bigevent.pojo.User;
import com.yys.bigevent.service.UserService;
import com.yys.bigevent.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import com.yys.bigevent.utils.Md5Util;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    //查询用户
    @Override
    public User findByUserName(String username) {
        System.out.println("查询用户：" + username);
        User uerInfo = userMapper.findByUserName(username);

        return uerInfo;
    }

    // 注册
    @Override
    public void register(String username, String password) {

        //密码加密
        String md5Password = Md5Util.getMD5String(password);

        userMapper.add(username, md5Password);
    }

    @Override
    public void updateUserInfo(User user) {
        user.setUpdateTime(LocalDateTime.now());
        userMapper.updateUserInfo(user);
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        userMapper.updateAvatar(avatarUrl, id);
    }

    @Override
    public void updatePwd( String newPwd) {
        //加密
        String newMd5Password = Md5Util.getMD5String(newPwd);
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
        userMapper.updatePwd(userId, newMd5Password);
    }
}
