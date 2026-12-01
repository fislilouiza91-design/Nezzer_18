package com.google.android.material.datepicker;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ d b;

    public c(d dVar, long j) {
        this.b = dVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.b;
        dVar.a.setError(String.format(dVar.d, f.a(this.a)));
        dVar.a();
    }
}
