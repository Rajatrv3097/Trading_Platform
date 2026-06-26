package com.project.trading.controller;


import com.project.trading.modal.PaymentDetails;
import com.project.trading.modal.User;
import com.project.trading.service.PaymentDetailsService;
import com.project.trading.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PaymentDetailsController {

    @Autowired
    private UserService userService;

    @Autowired
    private PaymentDetailsService paymentDetailsService;



    @PostMapping("/payment-details")
    public ResponseEntity<PaymentDetails> addPaymentDetails(@RequestBody PaymentDetails paymentDetails, @RequestHeader
            ("Authorization") String jwt) throws Exception{
        User user = userService.findUserProfileByJwt(jwt);


        PaymentDetails paymentDetails1 = paymentDetailsService.addPaymentDetails(
                paymentDetails.getAccountNumber(),
                paymentDetails.getAccountHolderName(),
                paymentDetails.getIfsc(),
                paymentDetails.getBankName(),
                user
        );

        return  new ResponseEntity<>(paymentDetails, HttpStatus.CREATED);
    }


    @GetMapping("/payment-deatils")
    public ResponseEntity<PaymentDetails> getUsersPaymentDetails(
            @RequestHeader("Authorization") String jwt
    ) throws Exception{
        User user = userService.findUserProfileByJwt(jwt);

        PaymentDetails paymentDetails= paymentDetailsService.getUsersPaymentDetails(user);

        return new ResponseEntity<>(paymentDetails, HttpStatus.CREATED);
    }



}
