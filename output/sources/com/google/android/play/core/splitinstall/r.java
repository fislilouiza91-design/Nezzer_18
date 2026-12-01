package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.etao.feimagesearch.result.l f46349a;

    public r(com.etao.feimagesearch.result.l lVar) {
        this.f46349a = lVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        Context context = ((i) this.f46349a.f42012a).f46227a;
        return new q(context, context.getPackageName());
    }
}
