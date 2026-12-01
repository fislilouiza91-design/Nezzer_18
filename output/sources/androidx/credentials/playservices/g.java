package androidx.credentials.playservices;

import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements xi1.e, xi1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2681a;

    public /* synthetic */ g(Object obj) {
        this.f2681a = obj;
    }

    @Override // xi1.c
    public void a(xi1.g gVar) {
        l71.a.a((l71.a) this.f2681a, gVar);
    }

    @Override // xi1.e
    public void onSuccess(Object obj) {
        HiddenActivity.handleCreatePassword$lambda$14$lambda$12((l) this.f2681a, obj);
    }
}
