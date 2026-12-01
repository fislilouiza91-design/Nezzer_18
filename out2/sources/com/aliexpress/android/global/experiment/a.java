package com.aliexpress.android.global.experiment;

import com.aliexpress.service.task.task.BusinessResult;
import kotlin.jvm.internal.Lambda;
import kv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements b61.b {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Lambda c;

    public /* synthetic */ a(String str, String str2, p pVar) {
        this.a = str;
        this.b = str2;
        this.c = (Lambda) pVar;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        AEGlobalExperimentSDK.b(this.a, this.b, this.c, businessResult);
    }
}
