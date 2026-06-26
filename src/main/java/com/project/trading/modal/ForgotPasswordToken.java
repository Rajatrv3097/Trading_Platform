package com.project.trading.modal;

import com.project.trading.domain.VerificationType;
import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class ForgotPasswordToken {

    @Id
    // REMOVED @GeneratedValue — String IDs must be set manually
    private String id;

    @OneToOne
    private User user;

    private String otp;

    private VerificationType verificationType;

    private String sendTo;

}