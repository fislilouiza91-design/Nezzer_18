package com.alibaba.aliexpress.android.search.activate.nav.view;

import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.global.payment.ui.viewmodel.PaymentAddCardViewModel;
import com.aliexpress.component.photopicker.m;
import com.google.firebase.components.o;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.interceptor.ISpanLogCallback;
import com.taobao.tao.log.interceptor.TLogInterceptorManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6737c;

    public /* synthetic */ a(Object obj, Object obj2, int i10) {
        this.f6735a = i10;
        this.f6736b = obj;
        this.f6737c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar;
        switch (this.f6735a) {
            case 0:
                ActivateAHEAdapterDelegate.ActivateAHEExtFloorHolder.p0((ActivateAHEAdapterDelegate.ActivateAHEExtFloorHolder) this.f6736b, (ActivateAHEAdapterDelegate) this.f6737c);
                return;
            case 1:
                PaymentAddCardViewModel.b1((PaymentAddCardViewModel) this.f6736b, (BasePageViewModel$Companion$excuteCollect$1) this.f6737c);
                return;
            case 2:
                o oVar = (o) this.f6736b;
                wk1.a aVar = (wk1.a) this.f6737c;
                if (oVar.b != o.d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (oVar) {
                    mVar = oVar.a;
                    oVar.a = null;
                    oVar.b = aVar;
                    break;
                }
                mVar.getClass();
                return;
            default:
                TLogInterceptorManager.a((ISpanLogCallback) this.f6736b, (Span) this.f6737c);
                return;
        }
    }
}
