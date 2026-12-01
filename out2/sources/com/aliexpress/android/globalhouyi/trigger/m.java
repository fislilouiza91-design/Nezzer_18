package com.aliexpress.android.globalhouyi.trigger;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.cart.us_choicetab.UniCartChoiceBarView;
import com.aliexpress.service.utils.NetWorkUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                PopLayerBaseView popLayerBaseView = (PopLayerBaseView) this.b;
                if (popLayerBaseView != null) {
                    try {
                        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.out.VIEW_ADDED");
                        intent.putExtra("event", popLayerBaseView.getNativeNotifyInfo());
                        intent.putExtra("isVisible", popLayerBaseView.getVisibility() == 0);
                        if (popLayerBaseView.getPopRequest() == null || !(popLayerBaseView.getPopRequest() instanceof k)) {
                            intent.putExtra(ManifestProperty.FetchType.CONFIG, InitSecurityBridge.BLANK_STRING);
                        } else {
                            intent.putExtra(ManifestProperty.FetchType.CONFIG, ((k) popLayerBaseView.getPopRequest()).w().json);
                        }
                        l2.a.b(PopLayer.m().c()).d(intent);
                        t30.f.f("NativeEventDispatcher.NativeNotify.onViewAdded.", new Object[0]);
                    } catch (Throwable th) {
                        t30.f.h("NativeEventDispatcher.internalNotifyViewAddedIfPopLayerView.fail.", th);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                NetWorkUtil.j((Application) this.b);
                break;
            case 2:
                UniCartChoiceBarView.e((UniCartChoiceBarView) this.b);
                break;
            default:
                su.d.a((Context) this.b);
                break;
        }
    }
}
