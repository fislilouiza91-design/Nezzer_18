package com.google.android.gms.internal.fido;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
enum zzcm implements Comparator {
    INSTANCE;

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i12 = 0; i12 < iMin; i12++) {
            int i13 = (bArr[i12] & Draft_75.END_OF_FRAME) - (bArr2[i12] & Draft_75.END_OF_FRAME);
            if (i13 != 0) {
                return i13;
            }
        }
        return bArr.length - bArr2.length;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }
}
