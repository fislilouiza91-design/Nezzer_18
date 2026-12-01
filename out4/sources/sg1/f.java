package sg1;

import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ InAppPurchaseBillingClientWrapper a;
    public final /* synthetic */ com.aliexpress.module.launcher.biz.task.i b;

    public /* synthetic */ f(InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper, com.aliexpress.module.launcher.biz.task.i iVar) {
        this.a = inAppPurchaseBillingClientWrapper;
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper = this.a;
        com.aliexpress.module.launcher.biz.task.i iVar = this.b;
        if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.i.f(inAppPurchaseBillingClientWrapper, "this$0");
            inAppPurchaseBillingClientWrapper.d(new ArrayList(inAppPurchaseBillingClientWrapper.r), iVar);
        } catch (Throwable th) {
            dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
        }
    }
}
