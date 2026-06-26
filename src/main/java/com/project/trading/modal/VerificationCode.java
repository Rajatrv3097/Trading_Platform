package com.project.trading.modal;


import com.project.trading.domain.VerificationType;
import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class VerificationCode {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String otp;

    @OneToOne
    private User user;

    private String email;

    private String mobile;

    private VerificationType verificationType;
}
