package com.taobao.tao.log.upload;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface LogUploader {
    void cancel();

    UploaderInfo getUploadInfo();

    void setMetaInfo(Map<String, Object> map);

    void startUpload(UploaderParam uploaderParam, String str, FileUploadListener fileUploadListener);
}
