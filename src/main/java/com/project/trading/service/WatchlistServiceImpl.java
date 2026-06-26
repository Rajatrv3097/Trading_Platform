package com.project.trading.service;

import com.project.trading.modal.Coin;
import com.project.trading.modal.User;
import com.project.trading.modal.Watchlist;
import com.project.trading.repository.WatchlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WatchlistServiceImpl implements WatchlistService {

    @Autowired
    private WatchlistRepository watchlistRepository;

    @Override
    public Watchlist findUserWatchlist(Long userId) throws Exception {
        Watchlist watchlist = watchlistRepository.findByUserId(userId);
        if(watchlist == null){
            throw new Exception("Watchlist not found!");
        }
        return watchlist;
    }

    @Override
    public Watchlist createWatchlist(User user) {
        // Check if user already has a watchlist
        Watchlist existingWatchlist = watchlistRepository.findByUserId(user.getId());

        if (existingWatchlist != null) {
            // Return existing watchlist instead of creating a new one
            return existingWatchlist;
        }

        // Create new watchlist only if one doesn't exist
        Watchlist watchlist = new Watchlist();
        watchlist.setUser(user);
        return watchlistRepository.save(watchlist);
    }

    @Override
    public Watchlist findById(Long id) throws Exception {
        Optional<Watchlist> watchlistOptional = watchlistRepository.findById(id);
        if(watchlistOptional.isEmpty()){
            throw new Exception("watchlist not found");
        }
        return watchlistOptional.get();
    }

    @Override
    public Coin addItemToWatclist(Coin coin, User user) throws Exception {
        Watchlist watchlist = findUserWatchlist(user.getId());

        if(watchlist.getCoins().contains(coin)){
            watchlist.getCoins().remove(coin);
        } else {
            watchlist.getCoins().add(coin);
        }
        watchlistRepository.save(watchlist);

        return coin;
    }
}