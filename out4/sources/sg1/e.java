package sg1;

import android.content.Context;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {

    @NotNull
    public static final e a = new e();

    @JvmStatic
    public static final void b(@NotNull Context context) {
        AtomicBoolean atomicBoolean;
        InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapperA;
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            if (k.a("com.android.billingclient.api.Purchase") == null) {
                return;
            }
            synchronized (InAppPurchaseBillingClientWrapper.s) {
                try {
                    AtomicBoolean atomicBoolean2 = null;
                    if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                        atomicBoolean = null;
                    } else {
                        try {
                            atomicBoolean = InAppPurchaseBillingClientWrapper.t;
                        } catch (Throwable th) {
                            dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
                            atomicBoolean = null;
                        }
                    }
                    if (atomicBoolean.get()) {
                        inAppPurchaseBillingClientWrapperA = InAppPurchaseBillingClientWrapper.a();
                    } else {
                        InAppPurchaseBillingClientWrapper.a.a(context);
                        if (!dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                            try {
                                atomicBoolean2 = InAppPurchaseBillingClientWrapper.t;
                            } catch (Throwable th2) {
                                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th2);
                            }
                        }
                        atomicBoolean2.set(true);
                        inAppPurchaseBillingClientWrapperA = InAppPurchaseBillingClientWrapper.a();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (inAppPurchaseBillingClientWrapperA != null && InAppPurchaseBillingClientWrapper.a.c().get()) {
                if (h.d()) {
                    inAppPurchaseBillingClientWrapperA.c(new com.aliexpress.module.launcher.biz.task.i(1));
                } else {
                    inAppPurchaseBillingClientWrapperA.b(new com.aliexpress.module.launcher.biz.task.j(1));
                }
            }
        } catch (Throwable th4) {
            dh1.a.a(e.class, th4);
        }
    }

    public final void a() {
        ConcurrentHashMap concurrentHashMap;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            h hVar = h.a;
            InAppPurchaseBillingClientWrapper.a aVar = InAppPurchaseBillingClientWrapper.s;
            ConcurrentHashMap concurrentHashMapB = InAppPurchaseBillingClientWrapper.a.b();
            if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                concurrentHashMap = null;
            } else {
                try {
                    concurrentHashMap = InAppPurchaseBillingClientWrapper.x;
                } catch (Throwable th) {
                    dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
                    concurrentHashMap = null;
                }
            }
            h.e(concurrentHashMapB, concurrentHashMap);
            InAppPurchaseBillingClientWrapper.a.b().clear();
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }
}
