package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.p;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zav extends IStatusCallback.Stub {
    final /* synthetic */ h zaa;

    public zav(c cVar, h hVar) {
        this.zaa = hVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        p.b(status, Boolean.TRUE, this.zaa);
    }
}
