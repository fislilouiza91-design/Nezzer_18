package com.alibaba.global.payment.paypal;

import android.app.Activity;
import androidx.p002lifecycle.v0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPayPalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayPalViewModel.kt\ncom/alibaba/global/payment/paypal/PayPalViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public final class g extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f11037a;

    public interface a {
        void onCancel();

        void onFail(@NotNull String str);

        void onSuccess(@Nullable Object obj);
    }

    public g(@NotNull Activity activity) {
        i.f(activity, "activity");
        this.f11037a = activity;
    }

    public final void N0(@NotNull String str, @NotNull JSONObject jSONObject, @NotNull a aVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752464614")) {
            iSurgeon.surgeon$dispatch("1752464614", new Object[]{this, str, jSONObject, aVar, Boolean.valueOf(z10)});
            return;
        }
        i.f(str, "sdkType");
        String string = jSONObject.getString("paymentsSdkParameters");
        PayPalSdkParameters payPalSdkParameters = string != null ? (PayPalSdkParameters) JSON.parseObject(string, PayPalSdkParameters.class) : null;
        if (payPalSdkParameters != null) {
            PayPalSdkHelper payPalSdkHelper = PayPalSdkHelper.f11018a;
            payPalSdkHelper.d(str, payPalSdkParameters, this.f11037a, z10);
            payPalSdkHelper.c(aVar);
        } else {
            aVar.onFail("paymentsSdkParameters " + str + " init error");
        }
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517026531")) {
            iSurgeon.surgeon$dispatch("1517026531", new Object[]{this});
        } else {
            super.onCleared();
            PayPalCompatActivity.INSTANCE.i();
        }
    }
}
