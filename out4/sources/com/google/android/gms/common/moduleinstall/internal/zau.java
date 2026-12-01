package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import java.util.concurrent.atomic.AtomicReference;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zau extends zaa {
    final /* synthetic */ AtomicReference zaa;
    final /* synthetic */ h zab;
    final /* synthetic */ ci1.a zac;
    final /* synthetic */ c zad;

    public zau(c cVar, AtomicReference atomicReference, h hVar, ci1.a aVar) {
        this.zaa = atomicReference;
        this.zab = hVar;
        this.zac = aVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zad(Status status, @Nullable ModuleInstallResponse moduleInstallResponse) {
        if (moduleInstallResponse != null) {
            this.zaa.set(moduleInstallResponse);
        }
        p.b(status, null, this.zab);
        if (!status.isSuccess() || (moduleInstallResponse != null && moduleInstallResponse.zaa())) {
            ci1.a aVar = this.zac;
            String simpleName = ci1.a.class.getSimpleName();
            g.j(aVar, "Listener must not be null");
            g.f(simpleName, "Listener type must not be empty");
            throw null;
        }
    }
}
