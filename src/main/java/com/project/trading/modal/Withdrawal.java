package com.project.trading.modal;

import lombok.Data;
import lombok.Generated;

import javax.persistence.*;

import com.project.trading.domain.WithdrarwalStatus;

import java.time.LocalDateTime;


@Data
@Entity

public class Withdrawal {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private WithdrarwalStatus status;

    private long amount;


    @ManyToOne
    private User user;

    private LocalDateTime date=LocalDateTime.now();


}
