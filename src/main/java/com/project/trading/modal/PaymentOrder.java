package com.project.trading.modal;


import com.project.trading.domain.PaymentMethod;
import com.project.trading.domain.PaymentOrderStatus;
import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long amount;


    @Column(name = "order_id")
    private Long order;


    private PaymentOrderStatus status;

    private PaymentMethod paymentMethod;

    @ManyToOne
    private User user;




}
