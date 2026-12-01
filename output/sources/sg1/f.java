package sg1;

import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InAppPurchaseBillingClientWrapper f68131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.aliexpress.module.launcher.biz.task.i f68132b;

    public /* synthetic */ f(InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper, com.aliexpress.module.launcher.biz.task.i iVar) {
        this.f68131a = inAppPurchaseBillingClientWrapper;
        this.f68132b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InAppPurchaseBillingClientWrapper this$0 = this.f68131a;
        com.aliexpress.module.launcher.biz.task.i iVar = this.f68132b;
        if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.d(new ArrayList(this$0.f42357r), iVar);
        } catch (Throwable th2) {
            dh1.a.a(InAppPurchaseBillingClientWrapper.class, th2);
        }
    }
}
