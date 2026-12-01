package com.alibaba.global.verifysdk.sms;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.WebDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class m implements yu1.g, WebDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12650a;

    public /* synthetic */ m(Object obj) {
        this.f12650a = obj;
    }

    public void a(Bundle bundle, FacebookException facebookException) {
        com.facebook.internal.j jVar = (com.facebook.internal.j) this.f12650a;
        kotlin.jvm.internal.i.f(jVar, "this$0");
        jVar.E2(bundle, facebookException);
    }

    public void accept(Object obj) {
        SMSVerifyViewModel.T0((SMSVerifyViewModel$submit$2) this.f12650a, obj);
    }
}
