package com.bumptech.glide.manager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f41831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q.e f41832b;

    public u(q.e eVar, boolean z12) {
        this.f41832b = eVar;
        this.f41831a = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f41832b.f41820b.a(this.f41831a);
    }
}
