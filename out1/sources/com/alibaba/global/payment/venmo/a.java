package com.alibaba.global.payment.venmo;

import android.app.Activity;
import android.content.Intent;
import androidx.p002lifecycle.v0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.paypal.PayPalSdkParameters;
import com.alibaba.global.payment.ui.viewmodel.o0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nVenmoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VenmoViewModel.kt\ncom/alibaba/global/payment/venmo/VenmoViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class a extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f12514a;

    /* JADX INFO: renamed from: com.alibaba.global.payment.venmo.a$a, reason: collision with other inner class name */
    public interface InterfaceC0100a {
        void a(@Nullable LinkedHashMap linkedHashMap);

        void onCancel();

        void onFail(@NotNull String str);
    }

    public a(@NotNull Activity activity) {
        i.f(activity, "activity");
        this.f12514a = activity;
    }

    public final void N0(@NotNull String str, boolean z10, @NotNull JSONObject jSONObject, @NotNull o0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301790176")) {
            iSurgeon.surgeon$dispatch("1301790176", new Object[]{this, str, Boolean.valueOf(z10), jSONObject, bVar});
            return;
        }
        i.f(str, "sdkType");
        String string = jSONObject.getString("paymentsSdkParameters");
        PayPalSdkParameters payPalSdkParameters = string != null ? (PayPalSdkParameters) JSON.parseObject(string, PayPalSdkParameters.class) : null;
        Boolean boolValueOf = Boolean.valueOf(z10);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1440889204");
        Activity activity = this.f12514a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1440889204", new Object[]{this, str, payPalSdkParameters, boolValueOf, bVar, activity});
            return;
        }
        i.f(activity, "activity");
        VenmoHelperActivity.Companion aVar = VenmoHelperActivity.INSTANCE;
        if (aVar.a()) {
            return;
        }
        aVar.b();
        aVar.c(bVar);
        Intent intent = new Intent(activity, (Class<?>) VenmoHelperActivity.class);
        intent.putExtra("sdkType", str);
        intent.putExtra("bindPayment", boolValueOf);
        intent.putExtra("sdkParameters", payPalSdkParameters);
        activity.startActivity(intent);
    }
}
