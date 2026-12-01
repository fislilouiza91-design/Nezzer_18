package com.taobao.phenix.cache.disk;

import android.taobao.windvane.extra.uc.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OnlyCacheFailedException extends Exception {
    public OnlyCacheFailedException(String str) {
        super(i.b("No disk cache , ", str, " cannot conduct final result at OnlyCache()"));
    }
}
