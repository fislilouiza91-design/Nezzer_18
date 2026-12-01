package com.google.android.gms.auth.api.signin.internal;

import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements j2.a.InterfaceC0655a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SignInHubActivity f43146a;

    public /* synthetic */ m(SignInHubActivity signInHubActivity) {
        this.f43146a = signInHubActivity;
    }

    @Override // j2.a.InterfaceC0655a
    public final /* bridge */ /* synthetic */ void b(k2.c cVar, Object obj) {
        SignInHubActivity signInHubActivity = this.f43146a;
        signInHubActivity.setResult(signInHubActivity.f43132d, signInHubActivity.f43133e);
        signInHubActivity.finish();
    }

    @Override // j2.a.InterfaceC0655a
    public final k2.c c(int i12) {
        SignInHubActivity signInHubActivity = this.f43146a;
        Set set = com.google.android.gms.common.api.e.f43239a;
        synchronized (set) {
        }
        return new d(signInHubActivity, set);
    }

    @Override // j2.a.InterfaceC0655a
    public final void a(k2.c cVar) {
    }
}
