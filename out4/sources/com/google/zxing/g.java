package com.google.zxing;

import java.util.EnumMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    public final String a;
    public EnumMap b;

    public g(String str) {
        System.currentTimeMillis();
        this.a = str;
        this.b = null;
    }

    public final void a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.b == null) {
            this.b = new EnumMap(ResultMetadataType.class);
        }
        this.b.put(resultMetadataType, obj);
    }

    public final String toString() {
        return this.a;
    }
}
