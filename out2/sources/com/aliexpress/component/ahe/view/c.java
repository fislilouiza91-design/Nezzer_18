package com.aliexpress.component.ahe.view;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.adc.module.impl.AdcServiceImpl;
import com.aliexpress.module.cart.impl.ChoiceBarBean;
import com.aliexpress.module.cart.us_choicetab.UsCartChoiceBarView;
import com.aliexpress.sky.user.manager.r;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AHEAEDetailImageTextBannerWidgetNode.lambda$buildBlockList$2((ArrayList) this.b, (String) this.c);
                break;
            case 1:
                r.i((m61.j) this.b, (JSONObject) this.c);
                break;
            case 2:
                UsCartChoiceBarView.f((UsCartChoiceBarView) this.b, (ChoiceBarBean) this.c);
                break;
            case 3:
                pg1.h hVar = (pg1.h) this.b;
                TimerTask timerTask = (pg1.h.c) this.c;
                if (!dh1.a.b(pg1.h.class)) {
                    try {
                        kotlin.jvm.internal.i.f(hVar, "this$0");
                        try {
                            Timer timer = hVar.c;
                            if (timer != null) {
                                timer.cancel();
                            }
                            hVar.d = null;
                            Timer timer2 = new Timer();
                            timer2.scheduleAtFixedRate(timerTask, 0L, 1000L);
                            hVar.c = timer2;
                        } catch (Exception unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        dh1.a.a(pg1.h.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                AdcServiceImpl.startPrefetchPages$lambda$3((List) this.b, (String) this.c);
                break;
        }
    }
}
