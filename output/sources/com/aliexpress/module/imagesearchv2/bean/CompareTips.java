package com.aliexpress.module.imagesearchv2.bean;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CompareTips implements Serializable {
    public Content content;

    public static class Atmosphere implements Serializable {
        public String backgroundEndColor;
        public String backgroundStartColor;
        public String tipsTextColor;
    }

    public static class Content implements Serializable {
        public Atmosphere atmosphere;
        public String comparePriceType;
        public String tipsContent;
        public JSONObject trace;
    }
}
