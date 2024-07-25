package com.netease.game_quiz.common.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.netease.cloud.ClientConfiguration;
import com.netease.cloud.ClientException;
import com.netease.cloud.ServiceException;
import com.netease.cloud.auth.BasicCredentials;
import com.netease.cloud.auth.Credentials;
import com.netease.cloud.services.nos.NosClient;
import com.netease.cloud.services.nos.model.*;
import com.netease.cloud.services.nos.transfer.TransferManager;
import com.netease.cloud.services.nos.transfer.Upload;
import com.netease.cloud.services.nos.transfer.model.UploadResult;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.FileCopyUtils;

import java.io.*;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Nos bean managed by Spring
 * <p/>
 * First blood
 *
 * @author bill
 * @version 0.1.0
 * @since 0.1.0 10/26/15 16:06
 */
public class Nos {
    private static final Logger logger = LoggerFactory.getLogger(Nos.class);
    private NosClient nosClient;
    private String accessKey;
    private String appSecret;
    private String bucket;
    private String endpoint;
    private String privateBucket;

    private static final int NOS_FILE_LIMIT = 100 * 1024 * 1024;


    public Nos(String accessKey, String appSecret, String bucket, String privateBucket, String endpoint) {
        this.accessKey = accessKey;
        this.appSecret = appSecret;
        this.bucket = bucket;
        this.privateBucket = privateBucket;
        this.endpoint = endpoint;
        Credentials credentials = new BasicCredentials(accessKey, appSecret);
        if (!StringUtils.isBlank(endpoint)) {
            ClientConfiguration configuration = new ClientConfiguration();
            configuration.setIsSubdomain(true);
            this.nosClient = new NosClient(credentials, configuration);
            nosClient.setEndpoint(endpoint);
        } else {
            this.nosClient = new NosClient(credentials);
        }
        if (!isBucketExist()) {
            logger.info("Bucket does not exist, create it.");
            try {
                Bucket b = nosClient.createBucket(bucket);
                if (b != null) {
                    logger.info("Create bucket:{} on {}", b.getName(), b.getCreationDate().toString());
                }
            } catch (Exception e) {
                logger.warn("Failed to create bucket manually, ", e);
            }
//            throw new RuntimeException("Nos is not ready");
        }
        logger.info("Nos init suscceed: bucket:{}, privateBucket:{}", bucket, privateBucket);
    }

    public Nos(String accessKey, String appSecret, String bucket, String privateBucket) {
        this(accessKey, appSecret, bucket, privateBucket, StringUtils.EMPTY);
    }

    public void putPrivateObject(String key, File file) {
        nosClient.putObject(privateBucket, key, file);
    }

    public void putObject(String key, File file) {
        nosClient.putObject(bucket, key, file);
    }

    public void putObjectByStream(String key, InputStream inputStream) {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        try {
            objectMetadata.setContentLength((long) inputStream.available());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        nosClient.putObject(bucket, key, inputStream, objectMetadata);
    }

    public PutObjectResult putPrivateObject(String key, File file, Map<String, String> userMeta) throws IOException {
        ObjectMetadata om = new ObjectMetadata();
        if (userMeta != null && !userMeta.isEmpty()) {
            om.setUserMetadata(userMeta);
        }
        om.setContentLength(FileUtils.sizeOf(file));
//        om.setContentMD5(DigestUtils.md5Hex(FileUtils.openInputStream(file)));
        return nosClient.putObject(privateBucket, key, FileUtils.openInputStream(file), om);
    }

    public boolean isBucketExist() {
        try {
            return nosClient.doesBucketExist(bucket);
        } catch (Exception e) {
            logger.error("Check bucket error", e);
            return false;
        }
    }

    public boolean isObjectExist(String key) {
        try {
            return nosClient.doesObjectExist(bucket, key, null);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            logger.error("Check bucket error", e);
            return false;
        }
    }

    public boolean isPrivateObjectExist(String key) {
        try {
            return nosClient.doesObjectExist(privateBucket, key, null);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            logger.error("Check bucket error", e);
            return false;
        }
    }

    public void rename(String key, String newKey) {
        try {

            nosClient.moveObject(bucket, key, bucket, newKey);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            logger.error("Check bucket error", e);
        }
    }

    public ImageMetadata getImageInfo (String key){
        return nosClient.getImageInfo(bucket,key);
    }

    public void renamePrivate(String key, String newKey) {
        try {
            nosClient.moveObject(privateBucket, key, privateBucket, newKey);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            logger.error("Check bucket error", e);
        }
    }

    public void deleteObject(String key) {
        try {
            nosClient.deleteObject(bucket, key);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            logger.error("Check bucket error", e);
        }
    }

    public void deletePrivateObject(String key) {
        try {
            nosClient.deleteObject(privateBucket, key);
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            logger.error("Check bucket error", e);
        }
    }

    public String download(String key, String destPath) {
        File file = new File(destPath);
        GetObjectRequest getObjectRequest = new GetObjectRequest(bucket, key);
        ObjectMetadata objectMetadata = nosClient.getObject(getObjectRequest, file);
        return objectMetadata.getObjectName();
    }

    public String downloadPrivate(String key, String dest) {
        File file = new File(dest);
        GetObjectRequest getObjectRequest = new GetObjectRequest(privateBucket, key);
        ObjectMetadata objectMetadata = nosClient.getObject(getObjectRequest, file);
        return objectMetadata.getObjectName();
    }

    public String download(String key, File dest) {
        GetObjectRequest getObjectRequest = new GetObjectRequest(bucket, key);
        ObjectMetadata objectMetadata = nosClient.getObject(getObjectRequest, dest);
        return objectMetadata.getObjectName();
    }

    public String downloadPrivate(String key, File dest) {
        GetObjectRequest getObjectRequest = new GetObjectRequest(privateBucket, key);
        ObjectMetadata objectMetadata = nosClient.getObject(getObjectRequest, dest);
        return objectMetadata.getObjectName();
    }


    public void save(String key, byte[] bytes) {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
//        objectMetadata.setContentType("application/json");
        objectMetadata.setContentLength(bytes.length);
        objectMetadata.setContentMD5(DigestUtils.md5Hex(bytes));
//        System.out.println("objectMetadata:"+JSONObject.toJSON(objectMetadata));
        PutObjectResult result = nosClient.putObject(bucket, key, bis, objectMetadata);
    }

    public void uploadDownloadFileToNos(String filePath, String fileName) {
        File tempFile = new File(filePath);
        long fileLen = FileUtils.sizeOf(tempFile);
        if (fileLen > NOS_FILE_LIMIT) {
            UploadResult result = uploadBigFile2Nos(tempFile, fileName);
            logger.info("uploadToNos big filePath:{},fileName:{}, result：{}", filePath, fileName, JSON.toJSONString(result));
        }else {
            putObject(fileName, tempFile);
            logger.info("uploadToNos small filePath:{},fileName:{}", filePath, fileName);
        }
    }

    public UploadResult uploadBigFile2Nos(File zipPathFile, String nosFileName) {

        try {
            TransferManager tx = new TransferManager(nosClient);
            // 上传文件
            Upload upload = tx.upload(privateBucket, nosFileName, zipPathFile);
            UploadResult result = upload.waitForUploadResult();

            return result;
        } catch (ClientException | InterruptedException e) {
            logger.error("Check bucket error", e);
        }catch (Exception e){
            logger.error("uploadBigFile2Nos error, e:{}", e.getMessage(), e);
        }

        return null;
    }

    public void saveCsv(String key,String fileName, byte[] bytes) {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
//        objectMetadata.setContentType("application/json");
        objectMetadata.setContentLength(bytes.length);
        objectMetadata.setContentMD5(DigestUtils.md5Hex(bytes));
        objectMetadata.setContentType("application/octet-stream;charset=utf-8");
        objectMetadata.setHeader("Content-disposition", "attachment; filename=" + fileName);
//        System.out.println("objectMetadata:"+JSONObject.toJSON(objectMetadata));
        PutObjectResult result = nosClient.putObject(bucket, key, bis, objectMetadata);
    }

    public void save(String key,String contentType, byte[] bytes) {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
                objectMetadata.setContentType(contentType);
//        objectMetadata.setContentType("application/json");
        objectMetadata.setContentLength(bytes.length);
        objectMetadata.setContentMD5(DigestUtils.md5Hex(bytes));
//        System.out.println("objectMetadata:"+JSONObject.toJSON(objectMetadata));
        PutObjectResult result = nosClient.putObject(bucket, key, bis, objectMetadata);
    }

    public void savePrivate(String key, byte[] bytes) {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(bytes.length);
        objectMetadata.setContentMD5(DigestUtils.md5Hex(bytes));
        PutObjectResult result = nosClient.putObject(privateBucket, key, bis, objectMetadata);
    }

    public void save(String key, byte[] bytes, Map<String, String> userMeta) {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(bytes.length);
        if (userMeta != null && userMeta.size() > 0) {
            for (Map.Entry<String, String> entry : userMeta.entrySet()) {
                objectMetadata.addUserMetadata(entry.getKey(), entry.getValue());
            }
        }
        objectMetadata.setContentMD5(DigestUtils.md5Hex(bytes));
        PutObjectResult result = nosClient.putObject(bucket, key, bis, objectMetadata);
    }

    public void savePrivate(String key, byte[] bytes, Map<String, String> userMeta) {
        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(bytes.length);
        if (userMeta != null && userMeta.size() > 0) {
            for (Map.Entry<String, String> entry : userMeta.entrySet()) {
                objectMetadata.addUserMetadata(entry.getKey(), entry.getValue());
            }
        }
        objectMetadata.setContentMD5(DigestUtils.md5Hex(bytes));
        PutObjectResult result = nosClient.putObject(privateBucket, key, bis, objectMetadata);
    }

    public String getFileName(String key) {
        GetObjectMetadataRequest getObjectMetadataRequest = new GetObjectMetadataRequest(bucket, key);
        ObjectMetadata meta = nosClient.getObjectMetadata(getObjectMetadataRequest);
        Map<String, String> userMeta = meta.getUserMetadata();
        if (userMeta.containsKey("filename")) {
            try {
                return new String(Base64.decodeBase64(userMeta.get("filename")), "UTF8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public InputStream inputFileStream(String key) {
        NOSObject nosObject = nosClient.getObject(bucket, key);
        try {
            return nosObject.getObjectContent();
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Fetch file bytes error", e);
        }
        return null;
    }


    public byte[] fetchFile(String key) {
        NOSObject nosObject = nosClient.getObject(bucket, key);

        ObjectMetadata objectMetadata = nosObject.getObjectMetadata();
        Map<String, String> userMeta = objectMetadata.getUserMetadata();
        try {
            byte[] bytes = FileCopyUtils.copyToByteArray(nosObject.getObjectContent());
            return bytes;
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Fetch file bytes error", e);
        } finally {
            try {
                nosObject.getObjectContent().close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public byte[] fetchPrivateFile(String key) {
        NOSObject nosObject = nosClient.getObject(privateBucket, key);
        ObjectMetadata objectMetadata = nosObject.getObjectMetadata();
        Map<String, String> userMeta = objectMetadata.getUserMetadata();
        try {
            byte[] bytes = FileCopyUtils.copyToByteArray(nosObject.getObjectContent());
            return bytes;
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Fetch file bytes error", e);
        } finally {
            try {
                nosObject.getObjectContent().close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public InputStream getObjectStream(String key) {
        NOSObject nosObject = nosClient.getObject(bucket, key);
        return nosObject.getObjectContent();
    }

    public InputStream getPrivateObjectStream(String key) {
        NOSObject nosObject = nosClient.getObject(privateBucket, key);
        return nosObject.getObjectContent();
    }

    public long getContentLength(String key) {
        NOSObject nosObject = nosClient.getObject(bucket, key);
        return nosObject.getObjectMetadata().getContentLength();
    }

    public String getFileUrl(String key, Long millisExpire) {
        GeneratePresignedUrlRequest generatePresignedUrlRequest = new GeneratePresignedUrlRequest(bucket, key);
        if (millisExpire > 0L) {
            generatePresignedUrlRequest.setExpiration(new Date(System.currentTimeMillis() + millisExpire));
        }

        GetObjectMetadataRequest getObjectMetadataRequest = new GetObjectMetadataRequest(bucket, key);
        try {
            ObjectMetadata meta = nosClient.getObjectMetadata(getObjectMetadataRequest);
            Map<String, String> userMeta = meta.getUserMetadata();

            if (userMeta.containsKey("filename")) {
                String fileName = "";
                try {
                    String metaName = userMeta.get("filename");
                    fileName = new String(Base64.decodeBase64(metaName), "UTF8");
                } catch (UnsupportedEncodingException e) {
                    //almost impossible
                    e.printStackTrace();
                }
                generatePresignedUrlRequest.setDownload(fileName);
            }

            URL url = nosClient.generatePresignedUrl(generatePresignedUrlRequest);

            return url.toString();
        } catch (ServiceException se) {
            throw se;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Get file url error", e);
        }
        return null;
    }

    public long getPrivateContentLength(String key) {
        NOSObject nosObject = nosClient.getObject(privateBucket, key);
        return nosObject.getObjectMetadata().getContentLength();
    }

    public String getBucket() {
        return bucket;
    }

    public Map<String, String> getMeta(String key) {
        ObjectMetadata objectMetadata = nosClient.getObjectMetadata(bucket, key);
        if (objectMetadata != null) {
            return objectMetadata.getUserMetadata();
        } else {
            return null;
        }
    }

    public Map<String, String> getPrivateMeta(String key) {
        ObjectMetadata objectMetadata = nosClient.getObjectMetadata(privateBucket, key);
        if (objectMetadata != null) {
            return objectMetadata.getUserMetadata();
        } else {
            return null;
        }
    }

    public static String calcKey(String privateUrl) {
        // http://nos.netease.com/qiyu/voxnhrkeelnzqhuhqyodrmndsusazjzk.pdf?name=深入实践SpringBoot_陈韶健.pdf
        if (StringUtils.isBlank(privateUrl)) {
            return StringUtils.EMPTY;
        }
        String[] parts = privateUrl.split("/");
        int index = parts.length == 1 ? 0 : parts.length - 1;

        String suff = parts[index];

        return suff.split("\\?")[0];
    }

    public static String getFileName(String url, String defaultName) {
        // http://nos.netease.com/qiyu/voxnhrkeelnzqhuhqyodrmndsusazjzk.pdf?name=深入实践SpringBoot_陈韶健.pdf
        String result = defaultName + ".pdf";
        if (StringUtils.isBlank(url) || !url.contains("name=")) {
            return result;
        }
        String[] parts = url.split("name=");
        if (parts.length < 2) {
            return result;
        }
        if (parts[1].contains("&")) {
            return parts[1].split("&")[0];
        } else {
            return parts[1];
        }
    }
}