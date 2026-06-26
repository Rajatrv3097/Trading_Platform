package com.project.trading.repository;

import com.project.trading.modal.TwoFactorOTP;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TwoFactorOTPRepository extends JpaRepository<TwoFactorOTP,String> {

    TwoFactorOTP findByUserId(long userId);
}
