package com.yys.bigevent.service;


import com.yys.bigevent.pojo.User;
import org.springframework.stereotype.Service;

public interface UserService {
    User findByUserName(String username);

    void register(String username, String password);

    void updateUserInfo(User user);

    void updateAvatar(String avatarUrl);

    void updatePwd(String newPwd);
}
