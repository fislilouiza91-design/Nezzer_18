package com.google.android.gms.common;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class q implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzk c;

    public /* synthetic */ q(boolean z, String str, zzk zzkVar) {
        this.a = z;
        this.b = str;
        this.c = zzkVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        zzk zzkVar = this.c;
        boolean z = this.a;
        String str = this.b;
        String str2 = (z || !s.b(str, zzkVar, true, false).a) ? "not allowed" : "debug cert rejected";
        int i = 0;
        while (true) {
            if (i >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        com.google.android.gms.common.internal.g.i(messageDigest);
        byte[] bArrDigest = messageDigest.digest(zzkVar.zzf());
        int length = bArrDigest.length;
        char[] cArr = new char[length + length];
        int i2 = 0;
        for (byte b : bArrDigest) {
            int i3 = b & Draft_75.END_OF_FRAME;
            char[] cArr2 = ei1.e.b;
            cArr[i2] = cArr2[i3 >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
            i2 += 2;
        }
        return str2 + ": pkg=" + str + ", sha256=" + new String(cArr) + ", atk=" + z + ", ver=12451000.false";
    }
}
