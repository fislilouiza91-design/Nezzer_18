package com.google.android.gms.measurement.internal;

import com.google.android.play.core.splitinstall.zzo;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h6 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h6(long j, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, xj1.a aVar) {
        this.c = aVar;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Object obj = this.e;
                ((z6) this.f).w((String) this.c, this.b, obj, (String) this.d);
                break;
            default:
                xj1.a aVar = (xj1.a) this.c;
                if (!aVar.n.get()) {
                    zzo zzoVar = aVar.i;
                    com.google.android.play.core.splitinstall.y yVarZza = zzoVar.zza();
                    ArrayList arrayList = (ArrayList) this.e;
                    ArrayList arrayList2 = (ArrayList) this.f;
                    long j = this.b;
                    if (yVarZza == null) {
                        aVar.l.addAll(arrayList);
                        aVar.m.addAll(arrayList2);
                        Long lValueOf = Long.valueOf(j);
                        aVar.l(5, 0, null, lValueOf, lValueOf, null, null);
                    } else {
                        ArrayList arrayList3 = (ArrayList) this.d;
                        zzoVar.zza().a(arrayList3, new xj1.m(aVar, arrayList, arrayList2, j, false, arrayList3));
                    }
                } else {
                    aVar.l(6, -6, null, null, null, null, null);
                }
                break;
        }
    }

    public h6(z6 z6Var, String str, String str2, Object obj, long j) {
        this.f = z6Var;
        this.c = str;
        this.d = str2;
        this.e = obj;
        this.b = j;
    }
}
