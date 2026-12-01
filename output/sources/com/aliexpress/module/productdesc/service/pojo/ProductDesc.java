package com.aliexpress.module.productdesc.service.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductDesc implements Serializable {
    public Desc desc;
    public String descCDNUrl;
    public boolean descDataFromCDN;
    public VideoInfo descriptionVideoDTO;
    public boolean isSuccess;
    public List<ProductProperty> props;
    public SizeChart sizeChart;

    public static class Desc implements Serializable {
        public List<ProductDescFloor> mobileDetail;
        public String version;
        public int versionNum;
    }

    public static class ImageInfo implements Serializable {
        public int height;
        public String imgUrl;
        public int paddingBottom;
        public int paddingLeft;
        public int paddingRight;
        public int paddingTop;
        public String tags;
        public String targetUrl;
        public int width;
    }

    public static class ProductDescFloor implements Serializable {
        public static final String FLOOR_TYPE_IMAGE = "image";
        public static final String FLOOR_TYPE_TEXT = "text";
        public long col;
        public String content;
        public ImageInfo displayImageInfo;
        public String imageUrl;
        public List<ImageInfo> images;
        public long itemId;
        public String itemUrl;
        public SizeChart sizeChart;
        public String subject;
        public String type;
    }

    public static class SizeAttr implements Serializable {
        public List<List<String>> list;
        public String name;
        public List<String> title;
    }

    public static class SizeChart implements Serializable {
        public SizeAttr sizeAttr;
    }

    public static class VideoInfo implements Serializable {
        public static final String MEDIA_STATUS_APPROVED = "approved";
        public long aliMemberId;
        public boolean available;
        public long mediaId;
        public String mediaStatus;
        public String mediaType;
        public String mediaUrl;
    }
}
