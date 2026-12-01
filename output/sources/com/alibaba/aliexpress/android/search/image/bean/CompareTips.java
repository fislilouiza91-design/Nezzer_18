package com.alibaba.aliexpress.android.search.image.bean;

import com.alibaba.aliexpress.android.search.core.ahe.BaseSearchListBean;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CompareTips extends BaseSearchListBean implements Serializable {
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
