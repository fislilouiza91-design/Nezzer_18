package com.google.android.gms.internal.auth;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.util.Comparator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzef zzefVar = (zzef) obj;
        zzef zzefVar2 = (zzef) obj2;
        int iZzd = zzefVar.zzd();
        int iZzd2 = zzefVar2.zzd();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!(i < iZzd)) {
                break;
            }
            if (!(i2 < iZzd2)) {
                break;
            }
            if (i >= iZzd) {
                throw new NoSuchElementException();
            }
            int i3 = i + 1;
            Integer numValueOf = Integer.valueOf(zzefVar.zzb(i) & Draft_75.END_OF_FRAME);
            if (i2 >= iZzd2) {
                throw new NoSuchElementException();
            }
            int i4 = i2 + 1;
            int iCompareTo = numValueOf.compareTo(Integer.valueOf(zzefVar2.zzb(i2) & Draft_75.END_OF_FRAME));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i = i3;
            i2 = i4;
        }
        return Integer.valueOf(zzefVar.zzd()).compareTo(Integer.valueOf(zzefVar2.zzd()));
    }
}
