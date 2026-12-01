package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.internal.a;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zzu extends IStatusCallback.Stub {
    final /* synthetic */ h zza;

    public zzu(e eVar, h hVar) {
        this.zza = hVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        if (status.getStatusCode() == 6) {
            this.zza.c(a.a(status));
        } else {
            p.a(status, null, this.zza);
        }
    }
}
