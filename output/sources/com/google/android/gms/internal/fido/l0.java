package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzaz f43798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43799b;

    public l0(zzaz zzazVar) throws zzdh {
        zzazVar.getClass();
        this.f43798a = zzazVar;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            zzaz zzazVar2 = this.f43798a;
            if (i12 >= zzazVar2.size()) {
                break;
            }
            int iA = ((s0) zzazVar2.get(i12)).a();
            if (i13 < iA) {
                i13 = iA;
            }
            i12++;
        }
        int i14 = i13 + 1;
        this.f43799b = i14;
        if (i14 > 4) {
            throw new zzdh("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int a() {
        return this.f43799b;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        s0 s0Var = (s0) obj;
        int iZza = s0Var.zza();
        int iD = s0.d((byte) -128);
        if (iD != iZza) {
            return iD - s0Var.zza();
        }
        zzaz zzazVar = this.f43798a;
        int size = zzazVar.size();
        zzaz zzazVar2 = ((l0) s0Var).f43798a;
        if (size != zzazVar2.size()) {
            return zzazVar.size() - zzazVar2.size();
        }
        for (int i12 = 0; i12 < zzazVar.size(); i12++) {
            int iCompareTo = ((s0) zzazVar.get(i12)).compareTo((s0) zzazVar2.get(i12));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l0.class == obj.getClass()) {
            return this.f43798a.equals(((l0) obj).f43798a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(s0.d((byte) -128)), this.f43798a});
    }

    public final String toString() {
        zzaz zzazVar = this.f43798a;
        if (zzazVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int size = zzazVar.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(((s0) zzazVar.get(i12)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb2 = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb2.append(d.a(it.next()));
                while (it.hasNext()) {
                    sb2.append((CharSequence) ",\n  ");
                    sb2.append(d.a(it.next()));
                }
            }
            sb2.append("\n]");
            return sb2.toString();
        } catch (IOException e12) {
            throw new AssertionError(e12);
        }
    }

    @Override // com.google.android.gms.internal.fido.s0
    public final int zza() {
        return s0.d((byte) -128);
    }
}
