package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfp;
import com.google.android.gms.internal.measurement.zzfq;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzgi;
import com.google.android.gms.internal.measurement.zzgj;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzoy;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z9 {
    public final String a;
    public final boolean b;
    public final zzgi c;
    public final BitSet d;
    public final BitSet e;
    public final androidx.collection.a f;
    public final androidx.collection.a g;
    public final /* synthetic */ b h;

    public /* synthetic */ z9(b bVar, String str) {
        this.h = bVar;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new androidx.collection.a();
        this.g = new androidx.collection.a();
    }

    @NonNull
    public final zzfp a(int i) {
        ArrayList arrayList;
        List list;
        zzfo zzfoVarZzb = zzfp.zzb();
        zzfoVarZzb.zza(i);
        zzfoVarZzb.zzc(this.b);
        zzgi zzgiVar = this.c;
        if (zzgiVar != null) {
            zzfoVarZzb.zzd(zzgiVar);
        }
        zzgh zzghVarZze = zzgi.zze();
        zzghVarZze.zzb(o9.E(this.d));
        zzghVarZze.zzd(o9.E(this.e));
        androidx.collection.a aVar = this.f;
        if (aVar == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(aVar.size());
            for (Integer num : aVar.keySet()) {
                int iIntValue = num.intValue();
                Long l = (Long) aVar.get(num);
                if (l != null) {
                    zzfq zzfqVarZzc = zzfr.zzc();
                    zzfqVarZzc.zzb(iIntValue);
                    zzfqVarZzc.zza(l.longValue());
                    arrayList2.add((zzfr) zzfqVarZzc.zzaD());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            zzghVarZze.zza(arrayList);
        }
        androidx.collection.a aVar2 = this.g;
        if (aVar2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(aVar2.size());
            for (Integer num2 : aVar2.keySet()) {
                zzgj zzgjVarZzd = zzgk.zzd();
                zzgjVarZzd.zzb(num2.intValue());
                List list2 = (List) aVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    zzgjVarZzd.zza(list2);
                }
                arrayList3.add((zzgk) zzgjVarZzd.zzaD());
            }
            list = arrayList3;
        }
        zzghVarZze.zzc(list);
        zzfoVarZzb.zzb(zzghVarZze);
        return (zzfp) zzfoVarZzb.zzaD();
    }

    public final void b(@NonNull ca caVar) {
        int iA = caVar.a();
        if (caVar.c != null) {
            this.e.set(iA, true);
        }
        Boolean bool = caVar.d;
        if (bool != null) {
            this.d.set(iA, bool.booleanValue());
        }
        if (caVar.e != null) {
            Integer numValueOf = Integer.valueOf(iA);
            androidx.collection.a aVar = this.f;
            Long l = (Long) aVar.get(numValueOf);
            long jLongValue = caVar.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                aVar.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (caVar.f != null) {
            androidx.collection.a aVar2 = this.g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) aVar2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVar2.put(numValueOf2, arrayList);
            }
            if (caVar.c()) {
                arrayList.clear();
            }
            zzoy.zzc();
            b bVar = this.h;
            f fVar = bVar.a.g;
            f3 f3Var = g3.Y;
            String str = this.a;
            if (fVar.o(str, f3Var) && caVar.b()) {
                arrayList.clear();
            }
            zzoy.zzc();
            if (!bVar.a.g.o(str, f3Var)) {
                arrayList.add(Long.valueOf(caVar.f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(caVar.f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public /* synthetic */ z9(b bVar, String str, zzgi zzgiVar, BitSet bitSet, BitSet bitSet2, androidx.collection.a aVar, androidx.collection.a aVar2) {
        this.h = bVar;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = aVar;
        this.g = new androidx.collection.a();
        for (Integer num : aVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) aVar2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = zzgiVar;
    }
}
