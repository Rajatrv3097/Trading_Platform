package com.project.trading.service;

import com.project.trading.modal.Coin;
import com.project.trading.modal.User;
import com.project.trading.modal.Watchlist;

public interface WatchlistService {

    Watchlist findUserWatchlist(Long userId) throws Exception;
    Watchlist createWatchlist(User user);
    Watchlist findById(Long id) throws Exception;

    Coin addItemToWatclist(Coin coin, User user) throws Exception;



}
