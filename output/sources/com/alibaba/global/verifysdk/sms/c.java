package com.alibaba.global.verifysdk.sms;

import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14755b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f14754a = i12;
        this.f14755b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f14754a) {
            case 0:
                SMSOTPVerifyFragment.Y2((SMSOTPVerifyFragment) this.f14755b, (Integer) obj);
                break;
            default:
                AISkuPanelViewModel.p1((d0) this.f14755b, (JSONObject) obj);
                break;
        }
    }
}
