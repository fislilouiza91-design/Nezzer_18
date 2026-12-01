package com.google.android.gms.common;

import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class q implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f43518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f43519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzk f43520c;

    public /* synthetic */ q(boolean z12, String str, zzk zzkVar) {
        this.f43518a = z12;
        this.f43519b = str;
        this.f43520c = zzkVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        zzk zzkVar = this.f43520c;
        boolean z12 = this.f43518a;
        String str = this.f43519b;
        String str2 = (z12 || !s.b(str, zzkVar, true, false).f43532a) ? "not allowed" : "debug cert rejected";
        int i12 = 0;
        while (true) {
            if (i12 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    break;
                }
                i12++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        com.google.android.gms.common.internal.g.i(messageDigest);
        byte[] bArrDigest = messageDigest.digest(zzkVar.zzf());
        int length = bArrDigest.length;
        char[] cArr = new char[length + length];
        int i13 = 0;
        for (byte b12 : bArrDigest) {
            int i14 = b12 & Draft_75.END_OF_FRAME;
            char[] cArr2 = ei1.e.f52242b;
            cArr[i13] = cArr2[i14 >>> 4];
            cArr[i13 + 1] = cArr2[b12 & 15];
            i13 += 2;
        }
        return str2 + ": pkg=" + str + ", sha256=" + new String(cArr) + ", atk=" + z12 + ", ver=12451000.false";
    }
}
