package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class HistoryBean {
    public static String TYPE_FOLD_COLLAPSE = "TYPE_FOLD_COLLAPSE";
    public static String TYPE_FOLD_EXPAND = "TYPE_FOLD_EXPAND";
    public static String TYPE_KEY_WORD = "TYPE_KEY_WORD";
    public LocalSearchHistoryItem historyItem;
    public String query;
    public String type = TYPE_KEY_WORD;
}
