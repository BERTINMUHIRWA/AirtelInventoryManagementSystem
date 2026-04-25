package com.B8.Inventory.Management.System.repository;

import com.B8.Inventory.Management.System.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {}
