package com.taobao.android.tcrash.utils;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ThreadHelperUtils.lambda$getThreads2String$0((Map.Entry) obj, (Map.Entry) obj2);
    }
}
