package com.google.android.gms.internal.fido;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class q implements Comparator {
    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public q zza() {
        return new zzbw(this);
    }
}
