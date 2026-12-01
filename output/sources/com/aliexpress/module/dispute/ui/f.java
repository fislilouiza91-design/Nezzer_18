package com.aliexpress.module.dispute.ui;

import android.app.Application;
import androidx.p004lifecycle.r0;
import androidx.p004lifecycle.v0;
import androidx.p004lifecycle.z0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f extends z0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f29896b;

    public f(@NotNull Application application) {
        i.f(application, "application");
        this.f29896b = application;
    }

    @Override // androidx.lifecycle.z0.c, androidx.lifecycle.z0.b
    public final <T extends v0> T b(@NotNull Class<T> modelClass) {
        i.f(modelClass, "modelClass");
        if (modelClass.equals(c.class)) {
            return new c();
        }
        boolean zEquals = modelClass.equals(OpenConfirmViewModel.class);
        Application application = this.f29896b;
        if (zEquals) {
            return new OpenConfirmViewModel(application);
        }
        if (modelClass.equals(OpenPickProposalViewModel.class)) {
            return new OpenPickProposalViewModel();
        }
        if (modelClass.equals(ReturnMethodViewModel.class)) {
            return new ReturnMethodViewModel(application);
        }
        throw new IllegalArgumentException(r0.a(modelClass, "Unsupported mode class: "));
    }
}
