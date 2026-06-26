package com.project.trading.service;

import com.project.trading.modal.User;
import com.project.trading.modal.Wallet;
import com.project.trading.modal.Order;



public interface WalletService {

    Wallet getUserWallet (User user);

    Wallet addBalance(Wallet wallet, Long money);

    Wallet findWalletById(Long id) throws Exception;

    Wallet walletToWalletTransfer(User sender,Wallet receiverWallet,Long amount) throws Exception;

    /*Wallet payOrderPayment(Order order, User user) throws Exception;*/

    Wallet payOrderPayment(Order order, User user)throws Exception;


}
