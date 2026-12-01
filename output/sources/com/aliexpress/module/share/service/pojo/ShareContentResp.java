package com.aliexpress.module.share.service.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShareContentResp implements Serializable {
    public String errorCode;
    public String errorMsg;
    public ShareInfo result;
    public boolean success;

    public class ShareInfo {
        public List<String> imageList;
        public int preview;
        public String qrcode;
        public String url = "";
        public String title = "";
        public String content = "";
        public String shareHashtag = "";

        public ShareInfo() {
        }
    }
}
