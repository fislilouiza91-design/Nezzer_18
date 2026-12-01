package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class zzl extends zzj {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakReference f43536c = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f43537b;

    public zzl(byte[] bArr) {
        super(bArr);
        this.f43537b = f43536c;
    }

    public abstract byte[] zzb();

    @Override // com.google.android.gms.common.zzj
    public final byte[] zzf() {
        byte[] bArrZzb;
        synchronized (this) {
            try {
                bArrZzb = (byte[]) this.f43537b.get();
                if (bArrZzb == null) {
                    bArrZzb = zzb();
                    this.f43537b = new WeakReference(bArrZzb);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrZzb;
    }
}
