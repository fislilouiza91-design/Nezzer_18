package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class zaar extends zac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f43375a;

    public zaar(w wVar) {
        this.f43375a = new WeakReference(wVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(zak zakVar) {
        if (((w) this.f43375a.get()) != null) {
            throw null;
        }
    }
}
