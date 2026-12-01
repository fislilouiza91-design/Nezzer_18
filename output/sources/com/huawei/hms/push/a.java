package com.huawei.hms.push;

import com.taobao.tao.image.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f47505a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};

    public static String a(byte[] bArr) {
        return bArr == null ? "" : new String(bArr, k.f47515a);
    }
}
