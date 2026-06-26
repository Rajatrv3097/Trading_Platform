package com.project.trading.repository;

import com.project.trading.modal.ForgotPasswordToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ForgotPasswordRepository extends JpaRepository<ForgotPasswordToken,String > {

        ForgotPasswordToken findByUserId(Long userId);
}
