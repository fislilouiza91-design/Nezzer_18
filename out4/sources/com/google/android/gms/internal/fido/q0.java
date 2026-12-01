package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 extends s0 {
    public final int a;
    public final zzbg b;

    public q0(zzbg zzbgVar) throws zzdh {
        zzbgVar.getClass();
        this.b = zzbgVar;
        u it = zzbgVar.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iA = ((s0) entry.getKey()).a();
            i = i < iA ? iA : i;
            int iA2 = ((s0) entry.getValue()).a();
            if (i < iA2) {
                i = iA2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 4) {
            throw new zzdh("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int iCompareTo;
        s0 s0Var = (s0) obj;
        int iZza = s0Var.zza();
        int iD = s0.d((byte) -96);
        if (iD != iZza) {
            return iD - s0Var.zza();
        }
        zzbg zzbgVar = this.b;
        int size = zzbgVar.size();
        zzbg zzbgVar2 = ((q0) s0Var).b;
        if (size != zzbgVar2.size()) {
            return zzbgVar.size() - zzbgVar2.size();
        }
        u it = zzbgVar.entrySet().iterator();
        u it2 = zzbgVar2.entrySet().iterator();
        do {
            if (!it.hasNext() && !it2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            int iCompareTo2 = ((s0) entry.getKey()).compareTo((s0) entry2.getKey());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            iCompareTo = ((s0) entry.getValue()).compareTo((s0) entry2.getValue());
        } while (iCompareTo == 0);
        return iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q0.class == obj.getClass()) {
            return this.b.equals(((q0) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(s0.d((byte) -96)), this.b});
    }

    public final String toString() {
        zzbg zzbgVar = this.b;
        if (zzbgVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        u it = zzbgVar.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((s0) entry.getKey()).toString().replace("\n", "\n  "), ((s0) entry.getValue()).toString().replace("\n", "\n  "));
        }
        d dVar = new d();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            c.a(sb, linkedHashMap.entrySet().iterator(), dVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d((byte) -96);
    }
}
