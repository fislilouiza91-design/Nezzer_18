package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzk extends zzj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f43535b;

    public zzk(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f43535b = bArr;
    }

    @Override // com.google.android.gms.common.zzj
    public final byte[] zzf() {
        return this.f43535b;
    }
}
