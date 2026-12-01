package com.aliexpress.anc.core.container;

import android.R;
import android.content.Intent;
import android.widget.FrameLayout;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.kr.tab.KRTopBarManagerV2;
import com.aliexpress.module.myorder.LeaveFeedbackFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        switch (this.a) {
            case 0:
                ANCContainerView.j((ANCContainerView) this.b);
                break;
            case 1:
                PopLayerBaseView popLayerBaseView = (PopLayerBaseView) this.b;
                if (popLayerBaseView != null) {
                    try {
                        Intent intent = new Intent("com.alibaba.poplayer.PopLayer.action.out.DISPLAY");
                        intent.putExtra("event", popLayerBaseView.getNativeNotifyInfo());
                        if (popLayerBaseView.getPopRequest() == null || !(popLayerBaseView.getPopRequest() instanceof com.aliexpress.android.globalhouyi.trigger.k)) {
                            intent.putExtra(ManifestProperty.FetchType.CONFIG, InitSecurityBridge.BLANK_STRING);
                        } else {
                            intent.putExtra(ManifestProperty.FetchType.CONFIG, ((com.aliexpress.android.globalhouyi.trigger.k) popLayerBaseView.getPopRequest()).w().json);
                        }
                        l2.a.b(PopLayer.m().c()).d(intent);
                        t30.f.f("NativeEventDispatcher.NativeNotify.display.", new Object[0]);
                    } catch (Throwable th) {
                        t30.f.h("NativeEventDispatcher.internalNotifyDisplayedIfPopLayerView.fail.", th);
                        return;
                    }
                    break;
                }
                break;
            case 2:
                KRTopBarManagerV2.b((KRTopBarManagerV2) this.b);
                break;
            default:
                LeaveFeedbackFragment leaveFeedbackFragment = (LeaveFeedbackFragment) this.b;
                leaveFeedbackFragment.getClass();
                try {
                    com.google.android.material.bottomsheet.h hVar = leaveFeedbackFragment.c0;
                    if (hVar != null && (frameLayout = (FrameLayout) hVar.findViewById(2131363070)) != null) {
                        frameLayout.setBackgroundResource(R.color.transparent);
                    }
                } catch (Exception e) {
                    com.aliexpress.service.utils.l.d("LeaveFeedbackFragment", e, new Object[0]);
                }
                break;
        }
    }
}
