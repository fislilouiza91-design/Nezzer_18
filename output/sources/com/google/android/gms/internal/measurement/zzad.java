package com.google.android.gms.internal.measurement;

import androidx.appcompat.view.menu.c;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzad implements Iterator {
    final /* synthetic */ zzae zza;
    private int zzb = 0;

    public zzad(zzae zzaeVar) {
        this.zza = zzaeVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zzc();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.zzb >= this.zza.zzc()) {
            throw new NoSuchElementException(c.a(this.zzb, "Out of bounds index: "));
        }
        zzae zzaeVar = this.zza;
        int i12 = this.zzb;
        this.zzb = i12 + 1;
        return zzaeVar.zze(i12);
    }
}
