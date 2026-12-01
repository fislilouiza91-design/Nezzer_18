package com.aliexpress.module.productdesc.service.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImageBlock implements Serializable {
    public Style style;
    public String targetUrl;
    public String url;

    public static class Style implements Serializable {
        public int height;
        public int paddingBottom;
        public int paddingLeft;
        public int paddingRight;
        public int paddingTop;
        public int width;
    }
}
