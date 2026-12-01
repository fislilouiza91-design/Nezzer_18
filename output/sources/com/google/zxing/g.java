package com.google.zxing;

import java.util.EnumMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumMap f46638b;

    public g(String str) {
        System.currentTimeMillis();
        this.f46637a = str;
        this.f46638b = null;
    }

    public final void a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f46638b == null) {
            this.f46638b = new EnumMap(ResultMetadataType.class);
        }
        this.f46638b.put(resultMetadataType, obj);
    }

    public final String toString() {
        return this.f46637a;
    }
}
