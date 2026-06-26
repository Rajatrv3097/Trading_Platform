package com.project.trading.service;

import com.project.trading.modal.TwoFactorOTP;
import com.project.trading.modal.User;

public interface TwoFactorOtpService {

    TwoFactorOTP createTwofactorOtp(User user, String otp, String jwt);

    TwoFactorOTP findByUser(Long userId);

    TwoFactorOTP findById(Long id);  // Changed from String to Long

    boolean verifyTwoFactorOtp(TwoFactorOTP twoFactorOTP, String otp);

    void deleteTwoFactorOtp(TwoFactorOTP twoFactorOTP);
}