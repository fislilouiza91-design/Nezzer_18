package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.aliexpresshd.TaobaoIntentService;
import com.alibaba.aliexpresshd.notification.PushMessageExt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6906c;

    public /* synthetic */ l(Object obj, Object obj2, int i10) {
        this.f6904a = i10;
        this.f6905b = obj;
        this.f6906c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f6906c;
        Object obj2 = this.f6905b;
        switch (this.f6904a) {
            case 0:
                p.g((ViewGroup) obj2, (View) obj);
                break;
            case 1:
                com.aliexpress.module.cart.anc.engine.e.N0((com.aliexpress.module.cart.anc.engine.e) obj2, (b61.b) obj);
                break;
            default:
                String str = TaobaoIntentService.FROM;
                zf.i.e(yf.a.f17318a.a((Intent) obj2, (PushMessageExt) obj));
                break;
        }
    }
}
