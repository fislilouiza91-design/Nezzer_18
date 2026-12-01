package com.alibaba.global.payment.venmo;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.global.payment.paypal.PayPalSdkParameters;
import com.alibaba.global.payment.sdk.util.k;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.payment.ui.viewmodel.o0;
import com.alibaba.global.payment.venmo.VenmoHelperActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.braintreepayments.api.VenmoRequest;
import com.braintreepayments.api.k0;
import com.braintreepayments.api.q2;
import com.braintreepayments.api.r;
import com.braintreepayments.api.r2;
import com.braintreepayments.api.u;
import com.braintreepayments.api.u0;
import com.braintreepayments.api.v0;
import com.braintreepayments.api.y2;
import com.braintreepayments.api.z;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pk.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/alibaba/global/payment/venmo/VenmoHelperActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onDestroy", "onBackPressed", "Companion", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVenmoHelperActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VenmoHelperActivity.kt\ncom/alibaba/global/payment/venmo/VenmoHelperActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
public final class VenmoHelperActivity extends FragmentActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String KEY_SDK_PARAMETERS = "sdkParameters";

    @NotNull
    public static final String KEY_SDK_TYPE = "sdkType";

    @NotNull
    public static final String PAGE_NAME = "VenmoSDK";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static String f12508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static a.InterfaceC0100a f12509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f12510f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f12511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y2 f12512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u0 f12513c;

    /* JADX INFO: renamed from: com.alibaba.global.payment.venmo.VenmoHelperActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1013601971") ? ((Boolean) iSurgeon.surgeon$dispatch("-1013601971", new Object[]{this})).booleanValue() : VenmoHelperActivity.f12510f;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2113160300")) {
                iSurgeon.surgeon$dispatch("-2113160300", new Object[]{this});
                return;
            }
            VenmoHelperActivity.f12510f = false;
            VenmoHelperActivity.f12508d = null;
            VenmoHelperActivity.access$setPaypalSdkParameters$cp(null);
        }

        public final void c(@Nullable o0.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1599394556")) {
                iSurgeon.surgeon$dispatch("-1599394556", new Object[]{this, bVar});
            } else {
                VenmoHelperActivity.f12509e = bVar;
            }
        }
    }

    public static final void access$postCancel(VenmoHelperActivity venmoHelperActivity) {
        venmoHelperActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1373578221")) {
            iSurgeon.surgeon$dispatch("1373578221", new Object[]{venmoHelperActivity});
            return;
        }
        p.b(PAGE_NAME, "SDKAuthCancel", h0.b(new Pair("sdkType", f12508d)));
        a.InterfaceC0100a interfaceC0100a = f12509e;
        if (interfaceC0100a != null) {
            interfaceC0100a.onCancel();
        }
        venmoHelperActivity.o();
    }

    public static final /* synthetic */ void access$setPaypalSdkParameters$cp(PayPalSdkParameters payPalSdkParameters) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void collectDeviceData$default(VenmoHelperActivity venmoHelperActivity, z zVar, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = null;
        }
        venmoHelperActivity.l(zVar, map);
    }

    public static void k(VenmoHelperActivity venmoHelperActivity, Map map, String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709755233")) {
            iSurgeon.surgeon$dispatch("1709755233", new Object[]{venmoHelperActivity, map, str, exc});
            return;
        }
        i.f(venmoHelperActivity, "this$0");
        if (exc != null) {
            venmoHelperActivity.m("deviceData error: " + exc.getMessage());
            return;
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("paymentAuthToken", str)});
        if (map != null) {
            linkedHashMapK.putAll(map);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-923753092")) {
            iSurgeon2.surgeon$dispatch("-923753092", new Object[]{venmoHelperActivity, linkedHashMapK});
            return;
        }
        p.b(PAGE_NAME, "SDKAuthSuccess", h0.b(new Pair("sdkType", f12508d)));
        a.InterfaceC0100a interfaceC0100a = f12509e;
        if (interfaceC0100a != null) {
            interfaceC0100a.a(linkedHashMapK);
        }
        venmoHelperActivity.o();
    }

    public final void l(z zVar, final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502731595")) {
            iSurgeon.surgeon$dispatch("1502731595", new Object[]{this, zVar, map});
            return;
        }
        u0 u0Var = this.f12513c;
        if (u0Var != null) {
            u0Var.a(this, new v0() { // from class: pk.a
                public final void b(String str, Exception exc) {
                    VenmoHelperActivity.k(this.f15348a, map, str, exc);
                }
            });
        } else {
            i.o("dataCollector");
            throw null;
        }
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309706541")) {
            iSurgeon.surgeon$dispatch("-1309706541", new Object[]{this, str});
            return;
        }
        p.b(PAGE_NAME, "SDKAuthFail", i0.i(new Pair[]{new Pair("sdkType", f12508d), new Pair("errorCode", str)}));
        a.InterfaceC0100a interfaceC0100a = f12509e;
        if (interfaceC0100a != null) {
            interfaceC0100a.onFail("deviceData error: " + str);
        }
        o();
    }

    public final void n(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546291845")) {
            iSurgeon.surgeon$dispatch("-546291845", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (f12510f) {
            return;
        }
        f12510f = true;
        if (!str.equals("VENMO_SINGLE_PAY")) {
            if (str.equals("VENMO_BIND_PAY")) {
                z zVar = this.f12511a;
                if (zVar != null) {
                    collectDeviceData$default(this, zVar, null, 2, null);
                    return;
                } else {
                    i.o("braintreeClient");
                    throw null;
                }
            }
            return;
        }
        z zVar2 = this.f12511a;
        if (zVar2 == null) {
            i.o("braintreeClient");
            throw null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "253800594")) {
            iSurgeon2.surgeon$dispatch("253800594", new Object[]{this, zVar2, Boolean.valueOf(z10)});
            return;
        }
        y2 y2Var = this.f12512b;
        if (y2Var == null) {
            i.o("venmoClient");
            throw null;
        }
        y2Var.e = new b(z10, this, zVar2);
        k0 k0Var = y2Var.j;
        if (k0Var != null) {
            y2Var.b(k0Var);
        }
        VenmoRequest venmoRequest = new VenmoRequest(z10 ? 2 : 1);
        y2 y2Var2 = this.f12512b;
        if (y2Var2 == null) {
            i.o("venmoClient");
            throw null;
        }
        q2 q2Var = new q2(y2Var2);
        String str2 = venmoRequest.getFallbackToWeb() ? "universal" : "deeplink";
        y2Var2.g = str2;
        String str3 = y2Var2.f;
        boolean zBooleanValue = y2Var2.h.booleanValue();
        z zVar3 = y2Var2.a;
        zVar3.getClass();
        zVar3.b(new r(zVar3, "pay-with-venmo.selected", str3, str2, zBooleanValue));
        zVar3.b(new u(zVar3, new r2(y2Var2, q2Var, venmoRequest, this)));
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1033205483")) {
            iSurgeon.surgeon$dispatch("1033205483", new Object[]{this});
            return;
        }
        f12508d = null;
        f12510f = false;
        f12509e = null;
        finish();
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530699495")) {
            iSurgeon.surgeon$dispatch("530699495", new Object[]{this});
        } else {
            super.onBackPressed();
            f12510f = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736857336")) {
            iSurgeon.surgeon$dispatch("-1736857336", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        try {
            f12508d = getIntent().getStringExtra("sdkType");
            boolean booleanExtra = getIntent().getBooleanExtra("bindPayment", false);
            Serializable serializableExtra = getIntent().getSerializableExtra("sdkParameters");
            PayPalSdkParameters payPalSdkParameters = serializableExtra != null ? (PayPalSdkParameters) serializableExtra : null;
            if (f12508d != null && payPalSdkParameters != null) {
                String str = payPalSdkParameters.authorizationToken;
                if (str == null) {
                    str = CodeInputView.EMPTY_TEXT;
                }
                z zVar = new z(8, this, str);
                this.f12511a = zVar;
                this.f12512b = new y2(this, zVar);
                z zVar2 = this.f12511a;
                if (zVar2 == null) {
                    i.o("braintreeClient");
                    throw null;
                }
                this.f12513c = new u0(zVar2);
                String str2 = f12508d;
                i.c(str2);
                n(str2, booleanExtra);
                Result.constructor-impl(l.a);
                k.a(PAGE_NAME, "onCreate " + this + ", startQuery " + f12510f);
                return;
            }
            m("CompatActivity " + f12508d + " init error");
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060364728")) {
            iSurgeon.surgeon$dispatch("-2060364728", new Object[]{this});
            return;
        }
        super.onDestroy();
        k.a(PAGE_NAME, "onDestroy " + this + ", startQuery " + f12510f);
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263375139")) {
            iSurgeon.surgeon$dispatch("1263375139", new Object[]{this, intent});
            return;
        }
        super.onNewIntent(intent);
        setIntent(intent);
        k.a(PAGE_NAME, "onNewIntent " + this + ", startQuery " + f12510f);
    }
}
