package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f43746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f43747b;

    static {
        Charset.forName("US-ASCII");
        f43746a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f43747b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
