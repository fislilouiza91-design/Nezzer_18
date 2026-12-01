package com.google.android.gms.internal.measurement;

import androidx.appcompat.view.menu.c;
import com.aliexpress.module.message.service.IMessageService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzae implements Iterable, zzap, zzal {
    final SortedMap zza;
    final Map zzb;

    public zzae() {
        this.zza = new TreeMap();
        this.zzb = new TreeMap();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzae)) {
            return false;
        }
        zzae zzaeVar = (zzae) obj;
        if (zzc() != zzaeVar.zzc()) {
            return false;
        }
        if (this.zza.isEmpty()) {
            return zzaeVar.zza.isEmpty();
        }
        for (int iIntValue = ((Integer) this.zza.firstKey()).intValue(); iIntValue <= ((Integer) this.zza.lastKey()).intValue(); iIntValue++) {
            if (!zze(iIntValue).equals(zzaeVar.zze(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzad(this);
    }

    public final String toString() {
        return zzj(",");
    }

    public final int zzb() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbU(String str, zzg zzgVar, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || IMessageService.FROM_push.equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? zzbb.zza(str, this, zzgVar, list) : zzaj.zza(this, new zzat(str), zzgVar, list);
    }

    public final int zzc() {
        if (this.zza.isEmpty()) {
            return 0;
        }
        return ((Integer) this.zza.lastKey()).intValue() + 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        zzae zzaeVar = new zzae();
        for (Map.Entry entry : this.zza.entrySet()) {
            if (entry.getValue() instanceof zzal) {
                zzaeVar.zza.put((Integer) entry.getKey(), (zzap) entry.getValue());
            } else {
                zzaeVar.zza.put((Integer) entry.getKey(), ((zzap) entry.getValue()).zzd());
            }
        }
        return zzaeVar;
    }

    public final zzap zze(int i12) {
        zzap zzapVar;
        if (i12 < zzc()) {
            return (!zzs(i12) || (zzapVar = (zzap) this.zza.get(Integer.valueOf(i12))) == null) ? zzap.zzf : zzapVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzap zzf(String str) {
        zzap zzapVar;
        if ("length".equals(str)) {
            return new zzah(Double.valueOf(zzc()));
        }
        return (!zzt(str) || (zzapVar = (zzap) this.zzb.get(str)) == null) ? zzap.zzf : zzapVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        if (this.zza.size() == 1) {
            return zze(0).zzh();
        }
        return this.zza.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        return zzj(",");
    }

    public final String zzj(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.zza.isEmpty()) {
            int i12 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i12 >= zzc()) {
                    break;
                }
                zzap zzapVarZze = zze(i12);
                sb2.append(str2);
                if (!(zzapVarZze instanceof zzau) && !(zzapVarZze instanceof zzan)) {
                    sb2.append(zzapVarZze.zzi());
                }
                i12++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    public final Iterator zzk() {
        return this.zza.keySet().iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return new zzac(this, this.zza.keySet().iterator(), this.zzb.keySet().iterator());
    }

    public final List zzm() {
        ArrayList arrayList = new ArrayList(zzc());
        for (int i12 = 0; i12 < zzc(); i12++) {
            arrayList.add(zze(i12));
        }
        return arrayList;
    }

    public final void zzn() {
        this.zza.clear();
    }

    public final void zzo(int i12, zzap zzapVar) {
        if (i12 < 0) {
            throw new IllegalArgumentException(c.a(i12, "Invalid value index: "));
        }
        if (i12 >= zzc()) {
            zzq(i12, zzapVar);
            return;
        }
        for (int iIntValue = ((Integer) this.zza.lastKey()).intValue(); iIntValue >= i12; iIntValue--) {
            SortedMap sortedMap = this.zza;
            Integer numValueOf = Integer.valueOf(iIntValue);
            zzap zzapVar2 = (zzap) sortedMap.get(numValueOf);
            if (zzapVar2 != null) {
                zzq(iIntValue + 1, zzapVar2);
                this.zza.remove(numValueOf);
            }
        }
        zzq(i12, zzapVar);
    }

    public final void zzp(int i12) {
        int iIntValue = ((Integer) this.zza.lastKey()).intValue();
        if (i12 > iIntValue || i12 < 0) {
            return;
        }
        this.zza.remove(Integer.valueOf(i12));
        if (i12 == iIntValue) {
            SortedMap sortedMap = this.zza;
            int i13 = i12 - 1;
            Integer numValueOf = Integer.valueOf(i13);
            if (sortedMap.containsKey(numValueOf) || i13 < 0) {
                return;
            }
            this.zza.put(numValueOf, zzap.zzf);
            return;
        }
        while (true) {
            i12++;
            if (i12 > ((Integer) this.zza.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.zza;
            Integer numValueOf2 = Integer.valueOf(i12);
            zzap zzapVar = (zzap) sortedMap2.get(numValueOf2);
            if (zzapVar != null) {
                this.zza.put(Integer.valueOf(i12 - 1), zzapVar);
                this.zza.remove(numValueOf2);
            }
        }
    }

    @RequiresNonNull({"elements"})
    public final void zzq(int i12, zzap zzapVar) {
        if (i12 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(c.a(i12, "Out of bounds index: "));
        }
        if (zzapVar == null) {
            this.zza.remove(Integer.valueOf(i12));
        } else {
            this.zza.put(Integer.valueOf(i12), zzapVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final void zzr(String str, zzap zzapVar) {
        if (zzapVar == null) {
            this.zzb.remove(str);
        } else {
            this.zzb.put(str, zzapVar);
        }
    }

    public final boolean zzs(int i12) {
        if (i12 < 0 || i12 > ((Integer) this.zza.lastKey()).intValue()) {
            throw new IndexOutOfBoundsException(c.a(i12, "Out of bounds index: "));
        }
        return this.zza.containsKey(Integer.valueOf(i12));
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final boolean zzt(String str) {
        return "length".equals(str) || this.zzb.containsKey(str);
    }

    public zzae(List list) {
        this();
        if (list != null) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                zzq(i12, (zzap) list.get(i12));
            }
        }
    }
}
