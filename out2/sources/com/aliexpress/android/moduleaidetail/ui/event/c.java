package com.aliexpress.android.moduleaidetail.ui.event;

import android.app.Activity;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.y0;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements UniversalSafetyFilterCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    public final void onError(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207744993")) {
            iSurgeon.surgeon$dispatch("-1207744993", new Object[]{this, str, str2});
            return;
        }
        d dVar = this.a;
        dVar.d();
        View view = (View) dVar.c.invoke();
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void onFinish(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847423056")) {
            iSurgeon.surgeon$dispatch("-1847423056", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        d dVar = this.a;
        dVar.d();
        Activity activity = (Activity) dVar.b.invoke();
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        y0 y0Var = dVar.a;
        if (!z) {
            y0Var.a();
            return;
        }
        View view = (View) dVar.c.invoke();
        if (view != null) {
            view.setVisibility(8);
        }
        y0Var.b();
    }
}
