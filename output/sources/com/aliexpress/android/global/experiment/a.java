package com.aliexpress.android.global.experiment;

import com.aliexpress.service.task.task.BusinessResult;
import kotlin.jvm.internal.Lambda;
import kv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f20339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Lambda f20341c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a(String str, String str2, p pVar) {
        this.f20339a = str;
        this.f20340b = str2;
        this.f20341c = (Lambda) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.internal.Lambda, kv1.p] */
    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        AEGlobalExperimentSDK.b(this.f20339a, this.f20340b, this.f20341c, businessResult);
    }
}
