package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f46323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f46326d;

    public k0(l0 l0Var, f fVar, int i12, int i13) {
        this.f46326d = l0Var;
        this.f46323a = fVar;
        this.f46324b = i12;
        this.f46325c = i13;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f46323a;
        this.f46326d.e(new f(fVar.f46204a, this.f46324b, this.f46325c, fVar.f46207d, fVar.f46208e, fVar.f46209f, fVar.f46210g, fVar.f46211h, fVar.f46212i));
    }
}
