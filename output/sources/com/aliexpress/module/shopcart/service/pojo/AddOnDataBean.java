package com.aliexpress.module.shopcart.service.pojo;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddOnDataBean {
    public AddOnCacheData cacheData;
    public AddOnConfig config;

    public static class AddOnCacheData {
        public String cacheDateStr;
        public int cartCount;
        public Long cartTimestamp;
        public String dateStr;
        public List<String> pdpBlackList;
        public int pdpChoiceCount;
        public int pdpCount;

        public AddOnCacheData(String str, String str2, List<String> list, int i12, int i13, int i14, Long l12) {
            this.dateStr = str;
            this.cacheDateStr = str2;
            this.pdpBlackList = list;
            this.pdpCount = i12;
            this.pdpChoiceCount = i13;
            this.cartCount = i14;
            this.cartTimestamp = l12;
        }
    }

    public static class AddOnConfig {
        public int maxCount;
        public boolean readServiceCount;

        public AddOnConfig(boolean z12, int i12) {
            this.readServiceCount = z12;
            this.maxCount = i12;
        }
    }

    public AddOnDataBean(AddOnCacheData addOnCacheData, AddOnConfig addOnConfig) {
        this.cacheData = addOnCacheData;
        this.config = addOnConfig;
    }
}
