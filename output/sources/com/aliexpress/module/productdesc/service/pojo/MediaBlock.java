package com.aliexpress.module.productdesc.service.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MediaBlock implements Serializable {
    public long mediaId;
    public String mediaUrl;
    public String previewImage;
    public Style style;

    public static class Style implements Serializable {
        public int height;
        public int width;
    }
}
