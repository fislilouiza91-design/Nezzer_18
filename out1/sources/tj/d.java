package tj;

import android.app.Activity;
import android.app.Application;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.alibaba.global.payment.googlepay.GooglePayHelper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends z0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Activity f16187b;

    public d(@NotNull Activity activity) {
        kotlin.jvm.internal.i.f(activity, "activity");
        this.f16187b = activity;
    }

    @Override // androidx.lifecycle.z0.c, androidx.lifecycle.z0.b
    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) throws IllegalAccessException, InstantiationException {
        com.google.android.gms.common.api.a.d aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012846903")) {
            return (T) iSurgeon.surgeon$dispatch("-1012846903", new Object[]{this, cls});
        }
        kotlin.jvm.internal.i.f(cls, "modelClass");
        boolean zEquals = cls.equals(j.class);
        Activity activity = this.f16187b;
        if (!zEquals) {
            if (cls.equals(com.alibaba.global.payment.paypal.g.class)) {
                return new com.alibaba.global.payment.paypal.g(activity);
            }
            if (cls.equals(uj.b.class)) {
                return new uj.b(activity);
            }
            if (cls.equals(com.alibaba.global.payment.venmo.a.class)) {
                return new com.alibaba.global.payment.venmo.a(activity);
            }
            T tNewInstance = cls.newInstance();
            kotlin.jvm.internal.i.e(tNewInstance, "modelClass.newInstance()");
            return tNewInstance;
        }
        Application application = activity.getApplication();
        kotlin.jvm.internal.i.e(application, "activity.application");
        GooglePayHelper googlePayHelper = new GooglePayHelper();
        googlePayHelper.f11006d = -1;
        Activity activity2 = this.f16187b;
        googlePayHelper.f11003a = activity2;
        dp0.d dVar = yj.a.f17349c;
        if (dVar == null || dVar.a() == null || !yj.a.f17349c.a().equals("TEST")) {
            com.google.android.gms.wallet.e.a.a aVar2 = new com.google.android.gms.wallet.e.a.a();
            aVar2.a(1);
            aVar = new com.google.android.gms.wallet.e.a(aVar2);
        } else {
            com.google.android.gms.wallet.e.a.a aVar3 = new com.google.android.gms.wallet.e.a.a();
            aVar3.a(3);
            aVar = new com.google.android.gms.wallet.e.a(aVar3);
        }
        com.google.android.gms.common.api.a aVar4 = com.google.android.gms.wallet.e.a;
        googlePayHelper.f11004b = new com.google.android.gms.wallet.d(activity2, activity2, com.google.android.gms.wallet.e.a, aVar, com.google.android.gms.common.api.d.a.c);
        return new j(application, googlePayHelper);
    }
}
