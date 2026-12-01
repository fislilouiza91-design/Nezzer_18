package com.aliexpress.component.ahe.view.widgets;

import com.alibaba.sky.auth.user.pojo.SendEmailVerificationCodeResult;
import com.aliexpress.sky.user.manager.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25732c;

    public /* synthetic */ e(Object obj, Object obj2, int i12) {
        this.f25730a = i12;
        this.f25731b = obj;
        this.f25732c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25730a) {
            case 0:
                LottieView.AnonymousClass1.m73invokeSuspend$lambda2$lambda1((LottieView) this.f25731b, (com.airbnb.lottie.d) this.f25732c);
                break;
            default:
                r.m((m61.i) this.f25731b, (SendEmailVerificationCodeResult) this.f25732c);
                break;
        }
    }
}
