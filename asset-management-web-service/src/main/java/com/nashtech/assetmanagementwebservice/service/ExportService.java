package com.nashtech.assetmanagementwebservice.service;

import java.io.ByteArrayOutputStream;

public interface ExportService {

    ByteArrayOutputStream exportAssetReport();

    ByteArrayOutputStream exportUserReport();
}
