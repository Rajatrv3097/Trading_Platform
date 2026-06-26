package com.project.trading.repository;

import com.project.trading.modal.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByUserId(Long userId);

    Asset findByUserIdAndId(Long userId, Long assetId);

    // fix: needed for findAssetByUserIdAndCoinId
    Asset findByUserIdAndCoinCoinId(Long userId, String coinId);
}