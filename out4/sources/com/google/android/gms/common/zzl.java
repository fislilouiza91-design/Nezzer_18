package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class zzl extends zzj {
    public static final WeakReference c = new WeakReference(null);
    public WeakReference b;

    public zzl(byte[] bArr) {
        super(bArr);
        this.b = c;
    }

    public abstract byte[] zzb();

    @Override // com.google.android.gms.common.zzj
    public final byte[] zzf() {
        byte[] bArrZzb;
        synchronized (this) {
            try {
                bArrZzb = (byte[]) this.b.get();
                if (bArrZzb == null) {
                    bArrZzb = zzb();
                    this.b = new WeakReference(bArrZzb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrZzb;
    }
}
