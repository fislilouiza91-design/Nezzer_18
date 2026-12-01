package com.alibaba.aliexpress.android.search.core.header.suggest;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SuggestQueryComp implements Serializable {
    public String leftText;
    public ProductTrace trace;

    public static class ProductTrace implements Serializable {
        public String click;
        public String detailPage;
        public String exposure;
    }
}
