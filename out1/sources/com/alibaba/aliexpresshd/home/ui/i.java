package com.alibaba.aliexpresshd.home.ui;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.p001activity.result.ActivityResult;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.global.payment.ui.widgets.GenderTextInputLayout;
import com.aliexpress.adc.dev.devtools.pannel.ADCDevFragment;
import com.aliexpress.module.push.service.PushServiceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements androidx.core.view.g0, GenderTextInputLayout.c, yu1.g, d61.f.a, androidx.p001activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8517a;

    public /* synthetic */ i(Object obj) {
        this.f8517a = obj;
    }

    public void accept(Object obj) {
        ADCDevFragment.E2((ADCDevFragment.loadDevData.disposable.1) this.f8517a, obj);
    }

    @Override // androidx.p001activity.result.a
    public void c(Object obj) {
        kv1.l lVar = (kv1.l) this.f8517a;
        kotlin.jvm.internal.i.f(lVar, "$tmp0");
        lVar.invoke((ActivityResult) obj);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return MainActivity.s((MainActivity) this.f8517a, view, windowInsetsCompat);
    }

    public Object run(d61.f.b bVar) {
        return PushServiceImpl.c((JSONArray) this.f8517a, (d61.f.e) bVar);
    }
}
