package com.aliexpress.app.init.tasks;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25156c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f25154a = i12;
        this.f25155b = obj;
        this.f25156c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25154a) {
            case 0:
                InitDaiTask.b.a((InitDaiTask) this.f25155b, (Application) this.f25156c);
                break;
            default:
                r20.d.b((String) this.f25155b, (String) this.f25156c);
                break;
        }
    }
}
