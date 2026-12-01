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
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (!(i12 < iZzd)) {
                break;
            }
            if (!(i13 < iZzd2)) {
                break;
            }
            if (i12 >= iZzd) {
                throw new NoSuchElementException();
            }
            int i14 = i12 + 1;
            Integer numValueOf = Integer.valueOf(zzefVar.zzb(i12) & Draft_75.END_OF_FRAME);
            if (i13 >= iZzd2) {
                throw new NoSuchElementException();
            }
            int i15 = i13 + 1;
            int iCompareTo = numValueOf.compareTo(Integer.valueOf(zzefVar2.zzb(i13) & Draft_75.END_OF_FRAME));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i12 = i14;
            i13 = i15;
        }
        return Integer.valueOf(zzefVar.zzd()).compareTo(Integer.valueOf(zzefVar2.zzd()));
    }
}
