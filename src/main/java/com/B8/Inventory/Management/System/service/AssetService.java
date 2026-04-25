package com.B8.Inventory.Management.System.service;

import com.B8.Inventory.Management.System.model.Asset;
import com.B8.Inventory.Management.System.model.Employee;
import com.B8.Inventory.Management.System.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {
    private final AssetRepository assetRepo;
    private final AuditLogService auditLogService;

    public AssetService(AssetRepository assetRepo, AuditLogService auditLogService) {
        this.assetRepo = assetRepo;
        this.auditLogService = auditLogService;
    }

    public List<Asset> getAllAssets() {
        return assetRepo.findAll();
    }

    public void saveAsset(Asset asset) {
        // Auto-generate assetCode if missing
        if (asset.getAssetCode() == null || asset.getAssetCode().isEmpty()) {
            asset.setAssetCode("AC-" + System.currentTimeMillis());
        }
        assetRepo.save(asset);

        // Log creation
        auditLogService.logAction("CREATE_ASSET", asset, null,
                "New asset created: " + asset.getName());
    }

    public void deleteAsset(Long id) {
        Asset asset = assetRepo.findById(id).orElse(null);
        assetRepo.deleteById(id);

        // Log deletion
        if (asset != null) {
            auditLogService.logAction("DELETE_ASSET", asset, null,
                    "Asset deleted: " + asset.getName());
        }
    }

    public Asset getAssetById(Long id) {
        return assetRepo.findById(id).orElseThrow();
    }
}
