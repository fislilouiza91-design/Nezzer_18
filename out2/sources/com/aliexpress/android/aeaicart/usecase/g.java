package com.aliexpress.android.aeaicart.usecase;

import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.adc.adapter.inject.ReactPreInjectServiceImpl;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CartChoiceBarManager.f((CartChoiceBarManager) this.b, (JSONObject) this.c);
                break;
            case 1:
                PlaceOrderActivity.u((PlaceOrderActivity) this.b, (PageConfig.BubblePopupReminder) this.c);
                break;
            case 2:
                sp.d.a.a((ReactPreInjectServiceImpl.a) this.b, (sp.d) this.c);
                break;
            default:
                CodeInputView.a((CodeInputView) this.b, (TextView) this.c);
                break;
        }
    }
}
