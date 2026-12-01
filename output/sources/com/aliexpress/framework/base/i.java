package com.aliexpress.framework.base;

import aj1.j;
import com.aliexpress.module.cart.kr.choice_bar.KrCartChoiceBarView;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class i implements d61.f.a, xi1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27528a;

    public /* synthetic */ i(int i12) {
        this.f27528a = i12;
    }

    @Override // xi1.d
    public void onFailure(Exception exc) {
        String str = SkyShellActivity.OBJECT_TAG;
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("bizCode", "AutoGetPhoneNumber", "sceneCode", "IntentOnFailed");
        mapA.put("message", exc.getMessage());
        j.d("AutoGetPhoneNumber", "AEUGBizParamsErrorEvent", mapA);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        d61.f.e eVar = (d61.f.e) bVar;
        switch (this.f27528a) {
            case 0:
                return BaseTrafficActivity.lambda$trackAsyncInternal$1(eVar);
            default:
                return KrCartChoiceBarView.d(eVar);
        }
    }
}
