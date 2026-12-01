package com.google.webp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class libwebpJNI {
    public static final native int WebPDecodeARGBFast(byte[] bArr, long j12, int[] iArr, int[] iArr2, byte[] bArr2);

    public static final native int WebPDecodeRGB565Fast(byte[] bArr, long j12, int[] iArr, int[] iArr2, byte[] bArr2);

    public static final native int WebPGetFeatures(byte[] bArr, long j12, int[] iArr, int[] iArr2, int[] iArr3);

    public static final native boolean testLibraryLoaded();
}
