package com.google.android.gms.internal.p000authapi;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f43596a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f43596a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
