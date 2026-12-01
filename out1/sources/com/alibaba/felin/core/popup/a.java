package com.alibaba.felin.core.popup;

import android.util.DisplayMetrics;
import android.view.View;
import com.alibaba.droid.ripper.d;
import com.aliexpress.module.launcher.biz.task.InitRipper;
import com.facebook.internal.FeatureManager;
import com.google.firebase.components.l;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements d.a, com.google.firebase.components.d, FeatureManager.a {
    public static DisplayMetrics c(View view) {
        return view.getContext().getResources().getDisplayMetrics();
    }

    @Override // com.alibaba.droid.ripper.d.a
    public void a(String str) {
        InitRipper.a(str);
    }

    public void b(boolean z10) {
        if (z10) {
            rg1.a aVar = rg1.a.a;
            if (dh1.a.b(rg1.a.class)) {
                return;
            }
            try {
                rg1.a.b = true;
                rg1.a.a.a();
            } catch (Throwable th2) {
                dh1.a.a(rg1.a.class, th2);
            }
        }
    }

    public Object create(com.google.firebase.components.b bVar) {
        l lVar = ExecutorsRegistrar.a;
        return UiExecutor.INSTANCE;
    }
}
