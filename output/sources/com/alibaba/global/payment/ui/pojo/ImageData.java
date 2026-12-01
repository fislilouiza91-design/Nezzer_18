package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ImageData implements Serializable {

    @JSONField(name = "imageAlignment")
    public String imageAlignment;

    @JSONField(name = "imageHeight")
    public double imageHeight;

    @JSONField(name = "imageUrl")
    public String imageUrl;
}
