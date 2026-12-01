package com.aliexpress.adc.cache.upr.config;

import android.app.Application;
import com.aliexpress.app.init.tasks.InitDaiTask;
import com.aliexpress.module.addon.anc.biz.ui.widget.AddOnUSProgressView;
import com.taobao.message.common.inter.service.event.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15466c;

    public /* synthetic */ e(Object obj, Object obj2, int i12) {
        this.f15464a = i12;
        this.f15465b = obj;
        this.f15466c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15464a) {
            case 0:
                f.a((f) this.f15465b, (String) this.f15466c);
                break;
            case 1:
                InitDaiTask.onExcute$lambda$0((InitDaiTask) this.f15465b, (Application) this.f15466c);
                break;
            case 2:
                lm1.e.f((lm1.e) this.f15465b, (Event) this.f15466c);
                break;
            default:
                AddOnUSProgressView.c((AddOnUSProgressView) this.f15465b, (String) this.f15466c);
                break;
        }
    }
}
