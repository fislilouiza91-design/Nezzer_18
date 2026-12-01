package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzgd;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k9 {
    public zzgd a;
    public ArrayList b;
    public ArrayList c;
    public long d;
    public final /* synthetic */ m9 e;

    public /* synthetic */ k9(m9 m9Var) {
        this.e = m9Var;
    }

    public final boolean a(zzft zzftVar, long j) {
        com.google.android.gms.common.internal.g.i(zzftVar);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c.isEmpty() || ((((zzft) this.c.get(0)).zzd() / 1000) / 60) / 60 == ((zzftVar.zzd() / 1000) / 60) / 60) {
            long jZzbz = this.d + ((long) zzftVar.zzbz());
            m9 m9Var = this.e;
            m9Var.K();
            if (jZzbz < Math.max(0, ((Integer) g3.j.a(null)).intValue())) {
                this.d = jZzbz;
                this.c.add(zzftVar);
                this.b.add(Long.valueOf(j));
                int size = this.c.size();
                m9Var.K();
                if (size < Math.max(1, ((Integer) g3.k.a(null)).intValue())) {
                    return true;
                }
            }
        }
        return false;
    }
}
