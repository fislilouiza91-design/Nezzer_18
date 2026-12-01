package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@WorkerThread
public final class s3 implements Runnable {
    public final r3 a;
    public final int b;
    public final IOException c;
    public final byte[] d;
    public final String e;
    public final Map f;

    public /* synthetic */ s3(String str, r3 r3Var, int i, IOException iOException, byte[] bArr, Map map) {
        com.google.android.gms.common.internal.g.i(r3Var);
        this.a = r3Var;
        this.b = i;
        this.c = iOException;
        this.d = bArr;
        this.e = str;
        this.f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.e, this.b, this.c, this.d, this.f);
    }
}
