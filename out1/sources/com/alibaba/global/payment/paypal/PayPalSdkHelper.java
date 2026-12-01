package com.alibaba.global.payment.paypal;

import android.app.Activity;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PayPalSdkHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static g.a f11019b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final PayPalSdkHelper f11018a = new PayPalSdkHelper();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final kotlin.e f11020c = kotlin.f.b(new kv1.a<PayPalSdkHelper$ignoreCallback$2.a>() { // from class: com.alibaba.global.payment.paypal.PayPalSdkHelper$ignoreCallback$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements g.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.alibaba.global.payment.paypal.g.a
            public final void onCancel() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1177347907")) {
                    iSurgeon.surgeon$dispatch("1177347907", new Object[]{this});
                }
            }

            @Override // com.alibaba.global.payment.paypal.g.a
            public final void onFail(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-379072983")) {
                    iSurgeon.surgeon$dispatch("-379072983", new Object[]{this, str});
                } else {
                    i.f(str, "msg");
                }
            }

            @Override // com.alibaba.global.payment.paypal.g.a
            public final void onSuccess(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-433322394")) {
                    iSurgeon.surgeon$dispatch("-433322394", new Object[]{this, obj});
                }
            }
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m210invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "367746411") ? (a) iSurgeon.surgeon$dispatch("367746411", new Object[]{this}) : new a();
        }
    });

    @NotNull
    public final g.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860698529")) {
            return (g.a) iSurgeon.surgeon$dispatch("860698529", new Object[]{this});
        }
        g.a aVar = f11019b;
        if (aVar != null) {
            return aVar;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "1972651253") ? (PayPalSdkHelper$ignoreCallback$2.a) iSurgeon2.surgeon$dispatch("1972651253", new Object[]{this}) : (PayPalSdkHelper$ignoreCallback$2.a) f11020c.getValue();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577080222")) {
            iSurgeon.surgeon$dispatch("-577080222", new Object[]{this});
        } else {
            f11019b = null;
        }
    }

    public final void c(@NotNull g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682824022")) {
            iSurgeon.surgeon$dispatch("-1682824022", new Object[]{this, aVar});
        } else {
            f11019b = aVar;
        }
    }

    public final void d(@NotNull String str, @NotNull PayPalSdkParameters payPalSdkParameters, @NotNull Activity activity, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922444755")) {
            iSurgeon.surgeon$dispatch("1922444755", new Object[]{this, str, payPalSdkParameters, activity, Boolean.valueOf(z10)});
            return;
        }
        i.f(str, "sdkType");
        i.f(activity, "activity");
        PayPalCompatActivity.Companion aVar = PayPalCompatActivity.INSTANCE;
        if (aVar.g()) {
            return;
        }
        aVar.i();
        Intent intent = new Intent(activity, (Class<?>) PayPalCompatActivity.class);
        intent.putExtra("sdkType", str);
        intent.putExtra("sdkParameters", payPalSdkParameters);
        intent.putExtra(PayPalCompatActivity.KEY_FAST_PAYMENT, z10);
        activity.startActivity(intent);
    }
}
