package com.project.trading.service;

import com.project.trading.domain.VerificationType;
import com.project.trading.modal.ForgotPasswordToken;
import com.project.trading.modal.User;

public interface ForgotPasswordService {

    ForgotPasswordToken createToken(
            User user,
            String otp,
            VerificationType verificationType,
            String sendTo
    );

    ForgotPasswordToken findById(String id);

    ForgotPasswordToken findByUser(Long userId);

    void deleteToken(ForgotPasswordToken token);

}