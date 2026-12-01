package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@WorkerThread
public final class s3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r3 f44466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f44467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IOException f44468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f44469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f44470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f44471f;

    public /* synthetic */ s3(String str, r3 r3Var, int i12, IOException iOException, byte[] bArr, Map map) {
        com.google.android.gms.common.internal.g.i(r3Var);
        this.f44466a = r3Var;
        this.f44467b = i12;
        this.f44468c = iOException;
        this.f44469d = bArr;
        this.f44470e = str;
        this.f44471f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f44466a.a(this.f44470e, this.f44467b, this.f44468c, this.f44469d, this.f44471f);
    }
}
