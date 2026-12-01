package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f43469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43470b;

    public p(Intent intent, com.google.android.gms.common.api.internal.i iVar) {
        this.f43469a = intent;
        this.f43470b = iVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.common.api.internal.i, java.lang.Object] */
    @Override // com.google.android.gms.common.internal.q
    public final void a() {
        Intent intent = this.f43469a;
        if (intent != null) {
            this.f43470b.startActivityForResult(intent, 2);
        }
    }
}
