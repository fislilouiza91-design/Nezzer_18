package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements o0 {
    public final com.etao.feimagesearch.result.l a;

    public r(com.etao.feimagesearch.result.l lVar) {
        this.a = lVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        Context context = ((i) this.a.a).a;
        return new q(context, context.getPackageName());
    }
}
