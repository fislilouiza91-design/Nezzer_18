package com.aliexpress.adc.cache.upr.config;

import android.app.Application;
import com.aliexpress.app.init.tasks.InitDaiTask;
import com.aliexpress.module.addon.anc.biz.ui.widget.AddOnUSProgressView;
import com.taobao.message.common.inter.service.event.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f.a((f) this.b, (String) this.c);
                break;
            case 1:
                InitDaiTask.onExcute$lambda$0((InitDaiTask) this.b, (Application) this.c);
                break;
            case 2:
                lm1.e.f((lm1.e) this.b, (Event) this.c);
                break;
            default:
                AddOnUSProgressView.c((AddOnUSProgressView) this.b, (String) this.c);
                break;
        }
    }
}
