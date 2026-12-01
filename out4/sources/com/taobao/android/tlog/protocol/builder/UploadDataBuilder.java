package com.taobao.android.tlog.protocol.builder;

import com.taobao.android.tlog.protocol.utils.Base64;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UploadDataBuilder {
    private static String TAG = "TLOG.Protocol.UploadDataBuilder";

    public static String buildLogUploadContent(String str) throws Exception {
        return Base64.encodeBase64String(str.getBytes());
    }
}
