package com.taobao.message.sync.network.uploadlog;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UploadLogData implements Serializable {
    public static final String TYPE_ACCS = "1";
    public static final String TYPE_SYNC = "2";
    public String dataId;
    public String error;
    public String ext;
    public String syncId;
    public String type;
}
