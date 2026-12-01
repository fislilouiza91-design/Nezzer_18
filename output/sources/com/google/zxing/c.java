package com.google.zxing;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46627b;

    public c(int i12, int i13) {
        this.f46626a = i12;
        this.f46627b = i13;
    }

    public abstract byte[] a();

    public abstract byte[] b(int i12, byte[] bArr);

    public final String toString() {
        char c12;
        int i12 = this.f46626a;
        byte[] bArrB = new byte[i12];
        int i13 = this.f46627b;
        StringBuilder sb2 = new StringBuilder((i12 + 1) * i13);
        for (int i14 = 0; i14 < i13; i14++) {
            bArrB = b(i14, bArrB);
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = bArrB[i15] & Draft_75.END_OF_FRAME;
                if (i16 < 64) {
                    c12 = '#';
                } else if (i16 < 128) {
                    c12 = '+';
                } else {
                    c12 = i16 < 192 ? '.' : ' ';
                }
                sb2.append(c12);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
