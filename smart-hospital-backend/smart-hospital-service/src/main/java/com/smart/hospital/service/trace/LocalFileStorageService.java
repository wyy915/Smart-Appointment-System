package com.smart.hospital.service.trace;

import com.smart.hospital.common.utils.CheckUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 本地文件存储服务。
 */
@Service
public class LocalFileStorageService {

    @Value("${app.storage.local-root:uploads/surgical-robot}")
    private String localRoot;

    public StoredFileInfo store(MultipartFile file, String businessType) {
        CheckUtil.Biz.INSTANCE
                .noNull(file, "上传文件不能为空")
                .isTrue(!file.isEmpty(), "上传文件不能为空");

        String originalFileName = StringUtils.defaultIfBlank(file.getOriginalFilename(), "unknown.bin");
        String normalizedBusinessType = StringUtils.isBlank(businessType) ? "common" : businessType.trim().toLowerCase();
        String dateSegment = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String extension = extractExtension(originalFileName);
        String storedFileName = UUID.randomUUID().toString().replace("-", "") + extension;
        Path targetDir = Paths.get(localRoot, normalizedBusinessType, dateSegment);
        Path targetPath = targetDir.resolve(storedFileName);

        try {
            Files.createDirectories(targetDir);
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, targetPath, StandardCopyOption.REPLACE_EXISTING);
            }
            StoredFileInfo storedFileInfo = new StoredFileInfo();
            storedFileInfo.setOriginalFileName(originalFileName);
            storedFileInfo.setStoredFileName(storedFileName);
            storedFileInfo.setStorageUri(targetPath.toString());
            storedFileInfo.setStorageBucket(targetDir.toString());
            storedFileInfo.setFileSize(Files.size(targetPath));
            storedFileInfo.setSha256(calculateSha256(targetPath));
            storedFileInfo.setMimeType(StringUtils.defaultIfBlank(file.getContentType(), Files.probeContentType(targetPath)));
            return storedFileInfo;
        } catch (IOException e) {
            throw new IllegalStateException("文件保存失败: " + e.getMessage(), e);
        }
    }

    private String extractExtension(String fileName) {
        int index = fileName.lastIndexOf('.');
        if (index < 0 || index == fileName.length() - 1) {
            return "";
        }
        return fileName.substring(index);
    }

    private String calculateSha256(Path targetPath) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = Files.readAllBytes(targetPath);
            byte[] digest = messageDigest.digest(bytes);
            StringBuilder builder = new StringBuilder();
            for (byte b : digest) {
                builder.append(String.format("%02x", b));
            }
            return builder.toString();
        } catch (NoSuchAlgorithmException | IOException e) {
            throw new IllegalStateException("文件哈希计算失败: " + e.getMessage(), e);
        }
    }
}
