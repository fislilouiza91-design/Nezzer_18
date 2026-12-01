package com.aliexpress.module.global.payment;

import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.google.firebase.concurrent.l;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30647c;

    public /* synthetic */ c(Object obj, Object obj2, int i12) {
        this.f30645a = i12;
        this.f30646b = obj;
        this.f30647c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f30645a) {
            case 0:
                AEPaymentBaseFragment2$onBindViewModels$4.invoke$lambda$0((AEPaymentBaseFragment2) this.f30646b, (hk.a) this.f30647c);
                return;
            case 1:
                try {
                    ((Runnable) this.f30646b).run();
                    return;
                } catch (Exception e12) {
                    l.this.setException(e12);
                    throw e12;
                }
            default:
                g0.A((PasskeyChallengeResult) this.f30646b, (m61.f) this.f30647c);
                return;
        }
    }
}
