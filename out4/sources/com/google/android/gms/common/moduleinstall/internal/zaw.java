package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zaw extends zaa {
    final /* synthetic */ h zaa;

    public zaw(c cVar, h hVar) {
        this.zaa = hVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zac(Status status, @Nullable ModuleInstallIntentResponse moduleInstallIntentResponse) {
        p.b(status, moduleInstallIntentResponse, this.zaa);
    }
}
