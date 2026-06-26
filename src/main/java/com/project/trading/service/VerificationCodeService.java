package com.project.trading.service;


import com.project.trading.domain.VerificationType;
import com.project.trading.modal.User;
import com.project.trading.modal.VerificationCode;

public interface VerificationCodeService {


    VerificationCode sendVerificationCode(User user, VerificationType verificationType);

    VerificationCode getVerificationCodeById(Long id) throws Exception;

    VerificationCode getVerificationCodeByUser(Long userId);



    void deleteVerificationCodeById(VerificationCode verificationCode);



    
}
