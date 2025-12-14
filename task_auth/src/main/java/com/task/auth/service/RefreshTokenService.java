package com.task.auth.service;

import com.task.auth.entity.RefreshToken;
import com.task.auth.entity.User;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(User user);

    RefreshToken verifyRefreshToken(String token);

    void deleteByUser(User user);
}
