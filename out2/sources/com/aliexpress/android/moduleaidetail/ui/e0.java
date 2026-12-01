package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.ui.overlay.InstallmentListFragment;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.module.global.payment.one_click.OneClickResultFragment2;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.J2((AIProductDetailFragment) this.b, (y50.j.a) obj);
                break;
            case 1:
                InstallmentListFragment.F2((InstallmentListFragment) this.b, (b60.c) obj);
                break;
            case 2:
                AISkuPanelFragment.M2((AISkuPanelFragment) this.b, (com.alibaba.arch.h) obj);
                break;
            case 3:
                OneClickResultFragment2.F3((OneClickResultFragment2) this.b, (JSONObject) obj);
                break;
            default:
                OpenVerifyEmailFragment.o3((OpenVerifyEmailFragment.initData.4) this.b, obj);
                break;
        }
    }
}
