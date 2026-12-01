package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends q {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Object b;

    public p(Intent intent, com.google.android.gms.common.api.internal.i iVar) {
        this.a = intent;
        this.b = iVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.common.api.internal.i, java.lang.Object] */
    @Override // com.google.android.gms.common.internal.q
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.b.startActivityForResult(intent, 2);
        }
    }
}
