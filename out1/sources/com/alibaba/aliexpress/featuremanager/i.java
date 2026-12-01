package com.alibaba.aliexpress.featuremanager;

import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7656a;

    public i(String str) {
        this.f7656a = str;
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public final void a(@NotNull s sVar, @Nullable com.google.android.play.core.splitinstall.d dVar, @Nullable Object obj) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.l(dVar == null ? null : a0.b(dVar), "onTaskSuccess: ");
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public final void b(@NotNull s sVar, @NotNull xi1.g<?> gVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.f(gVar, "task");
        kotlin.jvm.internal.i.l(Boolean.valueOf(gVar.o()), "onTaskComplete: ");
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public final void c(@NotNull s sVar, @NotNull com.google.android.play.core.splitinstall.d dVar) {
        kotlin.jvm.internal.i.l(a0.b(dVar), "onInstallStateUpdate: ");
        if (dVar.h() == 5) {
            Intent intent = new Intent("FeatureManager_ACTION_ON_FEATURE_INSTALLED");
            intent.putExtra("featureName", this.f7656a);
            l2.a.b(com.aidc.immortal.a.f6247a).d(intent);
        }
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public final void d(@NotNull s sVar, @NotNull Exception exc) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.l(exc.getMessage(), "onTaskFailure: ");
    }
}
