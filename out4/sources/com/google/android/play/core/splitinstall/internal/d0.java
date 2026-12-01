package com.google.android.play.core.splitinstall.internal;

import com.aliexpress.app.AEApp;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 implements m {
    public static volatile Boolean a;

    public static int c(int i, int i2, byte[] bArr) {
        if (i >= 0 && i2 >= 0 && bArr.length >= i + i2) {
            byte[] bArr2 = new byte[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                bArr2[i3] = bArr[i];
                i++;
            }
            if (i2 <= 4) {
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    i4 |= (bArr2[i5] & Draft_75.END_OF_FRAME) << (((i2 - i5) - 1) * 8);
                }
                return i4;
            }
        }
        return 0;
    }

    public static byte[] d(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static boolean e() {
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            AEApp aEApp = com.aidc.immortal.a.a;
            if (aEApp != null) {
                boolean z = (aEApp.getApplicationInfo().flags & 2) != 0;
                a = Boolean.valueOf(z);
                return z;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return t.d(classLoader, file, file2, z, new u(), "path", new com.alibaba.aliexpress.featuremanager.t());
    }

    @Override // com.google.android.play.core.splitinstall.internal.m
    public void b(ClassLoader classLoader, HashSet hashSet) {
        x.d(classLoader, hashSet, new b0());
    }
}
