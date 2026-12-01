package com.alibaba.global.payment.paypal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.util.k;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.braintreepayments.api.BraintreeException;
import com.braintreepayments.api.PayPalAccountNonce;
import com.braintreepayments.api.PayPalBrowserSwitchException;
import com.braintreepayments.api.PayPalCheckoutRequest;
import com.braintreepayments.api.PayPalCreditFinancing;
import com.braintreepayments.api.PayPalCreditFinancingAmount;
import com.braintreepayments.api.PayPalVaultRequest;
import com.braintreepayments.api.PostalAddress;
import com.braintreepayments.api.UserCanceledException;
import com.braintreepayments.api.b2;
import com.braintreepayments.api.i1;
import com.braintreepayments.api.k0;
import com.braintreepayments.api.l1;
import com.braintreepayments.api.m1;
import com.braintreepayments.api.q1;
import com.braintreepayments.api.r1;
import com.braintreepayments.api.u0;
import com.braintreepayments.api.u1;
import com.braintreepayments.api.v0;
import com.braintreepayments.api.z;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003¨\u0006\u0013"}, d2 = {"Lcom/alibaba/global/payment/paypal/PayPalCompatActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPostResume", "onDestroy", "onBackPressed", "Companion", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPayPalCompatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayPalCompatActivity.kt\ncom/alibaba/global/payment/paypal/PayPalCompatActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n1#2:457\n*E\n"})
public final class PayPalCompatActivity extends FragmentActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String KEY_FAST_PAYMENT = "fastPayment";

    @NotNull
    public static final String KEY_FAST_PAYMENT_ACCOUNT_NONCE = "payPalAccountNonce";

    @NotNull
    public static final String KEY_SDK_PARAMETERS = "sdkParameters";

    @NotNull
    public static final String KEY_SDK_TYPE = "sdkType";

    @NotNull
    public static final String PAGE_NAME = "PayPalCompatActivity";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static String f11011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static PayPalSdkParameters f11012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f11013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f11014g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public z f11015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public r1 f11016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public u0 f11017c;

    /* JADX INFO: renamed from: com.alibaba.global.payment.paypal.PayPalCompatActivity$a, reason: from kotlin metadata */
    @SourceDebugExtension({"SMAP\nPayPalCompatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayPalCompatActivity.kt\ncom/alibaba/global/payment/paypal/PayPalCompatActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n1#2:457\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull PayPalCheckoutRequest payPalCheckoutRequest, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1704691983")) {
                iSurgeon.surgeon$dispatch("1704691983", new Object[]{this, payPalCheckoutRequest, Boolean.valueOf(z10)});
            } else {
                if (z10) {
                    return;
                }
                payPalCheckoutRequest.setUserAction("commit");
            }
        }

        public final void b(@NotNull PayPalCheckoutRequest payPalCheckoutRequest, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-705128730")) {
                iSurgeon.surgeon$dispatch("-705128730", new Object[]{this, payPalCheckoutRequest, Boolean.valueOf(z10)});
            } else {
                payPalCheckoutRequest.setShippingAddressRequired(z10);
                payPalCheckoutRequest.setShippingAddressEditable(z10);
            }
        }

        public final Map<String, Object> c(PayPalCreditFinancingAmount payPalCreditFinancingAmount) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1069815359")) {
                return (Map) iSurgeon.surgeon$dispatch("1069815359", new Object[]{this, payPalCreditFinancingAmount});
            }
            if (payPalCreditFinancingAmount == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            h("currency", payPalCreditFinancingAmount.getCurrency(), linkedHashMap);
            h("value", payPalCreditFinancingAmount.getValue(), linkedHashMap);
            if (linkedHashMap.isEmpty()) {
                return null;
            }
            return linkedHashMap;
        }

        @NotNull
        public final String d(@Nullable String str, boolean z10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable PostalAddress postalAddress, @Nullable PostalAddress postalAddress2, @Nullable String str6, @Nullable String str7, @Nullable PayPalCreditFinancing payPalCreditFinancing) {
            Map linkedHashMap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1357643903")) {
                return (String) iSurgeon.surgeon$dispatch("-1357643903", new Object[]{this, str, Boolean.valueOf(z10), str2, str3, str4, str5, postalAddress, postalAddress2, str6, str7, payPalCreditFinancing});
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            h("nonce", str, linkedHashMap2);
            linkedHashMap2.put("isDefault", Boolean.valueOf(z10));
            h("email", str2, linkedHashMap2);
            h("firstName", str3, linkedHashMap2);
            h("lastName", str4, linkedHashMap2);
            h("phone", str5, linkedHashMap2);
            Map<String, Object> mapF = f(postalAddress);
            if (mapF != null) {
                linkedHashMap2.put("billingAddress", mapF);
            }
            Map<String, Object> mapF2 = f(postalAddress2);
            if (mapF2 != null) {
                linkedHashMap2.put("shippingAddress", mapF2);
            }
            h("clientMetadataID", str6, linkedHashMap2);
            h("payerID", str7, linkedHashMap2);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "667164607")) {
                linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("667164607", new Object[]{this, payPalCreditFinancing});
            } else if (payPalCreditFinancing == null) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("cardAmountImmutable", Boolean.valueOf(payPalCreditFinancing.isCardAmountImmutable()));
                linkedHashMap.put("payerAcceptance", Boolean.valueOf(payPalCreditFinancing.hasPayerAcceptance()));
                linkedHashMap.put("term", Integer.valueOf(payPalCreditFinancing.getTerm()));
                Map<String, Object> mapC = c(payPalCreditFinancing.getMonthlyPayment());
                if (mapC != null) {
                    linkedHashMap.put("monthlyPayment", mapC);
                }
                Map<String, Object> mapC2 = c(payPalCreditFinancing.getTotalCost());
                if (mapC2 != null) {
                    linkedHashMap.put("totalCost", mapC2);
                }
                Map<String, Object> mapC3 = c(payPalCreditFinancing.getTotalInterest());
                if (mapC3 != null) {
                    linkedHashMap.put("totalInterest", mapC3);
                }
            }
            if (linkedHashMap != null) {
                linkedHashMap2.put("creditFinancing", linkedHashMap);
            }
            String jSONString = JSON.toJSONString(linkedHashMap2);
            i.e(jSONString, "toJSONString(snapshot)");
            return jSONString;
        }

        @NotNull
        public final Map<String, Object> e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "86550276")) {
                return (Map) iSurgeon.surgeon$dispatch("86550276", new Object[]{this, str, str2, str3, str4, str5, str6, Boolean.valueOf(z10)});
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("paymentAuthToken", str), new Pair("accountDisplayName", str2), new Pair("paymentNonceToken", str3), new Pair("paypalUserId", str4), new Pair("countryIssue", str5)});
            if (z10 && str6 != null) {
                linkedHashMapK.put(PayPalCompatActivity.KEY_FAST_PAYMENT_ACCOUNT_NONCE, str6);
            }
            return linkedHashMapK;
        }

        public final Map<String, Object> f(PostalAddress postalAddress) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1649730580")) {
                return (Map) iSurgeon.surgeon$dispatch("-1649730580", new Object[]{this, postalAddress});
            }
            if (postalAddress == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            h("recipientName", postalAddress.getRecipientName(), linkedHashMap);
            h("streetAddress", postalAddress.getStreetAddress(), linkedHashMap);
            h("extendedAddress", postalAddress.getExtendedAddress(), linkedHashMap);
            h("locality", postalAddress.getLocality(), linkedHashMap);
            h("region", postalAddress.getRegion(), linkedHashMap);
            h("postalCode", postalAddress.getPostalCode(), linkedHashMap);
            h("countryCodeAlpha2", postalAddress.getCountryCodeAlpha2(), linkedHashMap);
            if (linkedHashMap.isEmpty()) {
                return null;
            }
            return linkedHashMap;
        }

        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1084705695") ? ((Boolean) iSurgeon.surgeon$dispatch("1084705695", new Object[]{this})).booleanValue() : PayPalCompatActivity.f11014g;
        }

        public final void h(String str, String str2, LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "341371331")) {
                iSurgeon.surgeon$dispatch("341371331", new Object[]{this, linkedHashMap, str, str2});
            } else {
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                linkedHashMap.put(str, str2);
            }
        }

        public final void i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1320105754")) {
                iSurgeon.surgeon$dispatch("-1320105754", new Object[]{this});
                return;
            }
            PayPalCompatActivity.f11014g = false;
            PayPalCompatActivity.f11011d = null;
            PayPalCompatActivity.f11012e = null;
            PayPalCompatActivity.f11013f = false;
        }
    }

    public static final void access$postCancel(PayPalCompatActivity payPalCompatActivity) {
        payPalCompatActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668490945")) {
            iSurgeon.surgeon$dispatch("-668490945", new Object[]{payPalCompatActivity});
            return;
        }
        p.b(PAGE_NAME, "PayPalSDKAuthCancel", h0.b(new Pair("sdkType", f11011d)));
        PayPalSdkHelper.f11018a.a().onCancel();
        payPalCompatActivity.s();
    }

    public static void k(Exception exc, PayPalCompatActivity$onResume$errorRun$1 payPalCompatActivity$onResume$errorRun$1, PayPalCompatActivity$onResume$successRun$1 payPalCompatActivity$onResume$successRun$1, PayPalAccountNonce payPalAccountNonce, String str, Exception exc2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788859099")) {
            iSurgeon.surgeon$dispatch("-788859099", new Object[]{exc, payPalCompatActivity$onResume$errorRun$1, payPalCompatActivity$onResume$successRun$1, payPalAccountNonce, str, exc2});
            return;
        }
        if (exc != null) {
            payPalCompatActivity$onResume$errorRun$1.invoke(exc);
        } else if (exc2 != null) {
            payPalCompatActivity$onResume$errorRun$1.invoke(exc2);
        } else {
            payPalCompatActivity$onResume$successRun$1.invoke(payPalAccountNonce, str);
        }
    }

    public static void l(PayPalCompatActivity payPalCompatActivity, String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827981202")) {
            iSurgeon.surgeon$dispatch("-827981202", new Object[]{payPalCompatActivity, str, exc});
        } else if (exc != null) {
            StringBuilder sbA = androidx.appcompat.view.a.a("tokenizePayPalAccount ", str, " error: ");
            sbA.append(exc.getMessage());
            payPalCompatActivity.q(sbA.toString());
        }
    }

    public static void m(PayPalCompatActivity payPalCompatActivity, final PayPalCompatActivity$onResume$errorRun$1 payPalCompatActivity$onResume$errorRun$1, final PayPalCompatActivity$onResume$successRun$1 payPalCompatActivity$onResume$successRun$1, final PayPalAccountNonce payPalAccountNonce, final Exception exc) {
        u0 u0Var;
        u0 u0Var2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61214446")) {
            iSurgeon.surgeon$dispatch("61214446", new Object[]{payPalCompatActivity, payPalCompatActivity$onResume$errorRun$1, payPalCompatActivity$onResume$successRun$1, payPalAccountNonce, exc});
            return;
        }
        if (i.a(f11011d, "DIRECTDEBIT_PAYPAL") && (u0Var2 = payPalCompatActivity.f11017c) != null) {
            u0Var2.a(payPalCompatActivity, new v0() { // from class: com.alibaba.global.payment.paypal.e
                public final void b(String str, Exception exc2) {
                    PayPalCompatActivity$onResume$successRun$1 payPalCompatActivity$onResume$successRun$2 = payPalCompatActivity$onResume$successRun$1;
                    PayPalCompatActivity.k(exc, payPalCompatActivity$onResume$errorRun$1, payPalCompatActivity$onResume$successRun$2, payPalAccountNonce, str, exc2);
                }
            });
        }
        if ((i.a(f11011d, "WALLET_PAYPAL_CHECKOUT") || i.a(f11011d, "WALLET_PAYPAL_PAYLATER")) && (u0Var = payPalCompatActivity.f11017c) != null) {
            u0Var.a(payPalCompatActivity, new f(exc, payPalCompatActivity$onResume$errorRun$1, payPalCompatActivity$onResume$successRun$1, payPalAccountNonce));
        }
    }

    public static void n(Exception exc, PayPalCompatActivity$onResume$errorRun$1 payPalCompatActivity$onResume$errorRun$1, PayPalCompatActivity$onResume$successRun$1 payPalCompatActivity$onResume$successRun$1, PayPalAccountNonce payPalAccountNonce, String str, Exception exc2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204185916")) {
            iSurgeon.surgeon$dispatch("-1204185916", new Object[]{exc, payPalCompatActivity$onResume$errorRun$1, payPalCompatActivity$onResume$successRun$1, payPalAccountNonce, str, exc2});
            return;
        }
        if (exc != null) {
            payPalCompatActivity$onResume$errorRun$1.invoke(exc);
        } else if (exc2 != null) {
            payPalCompatActivity$onResume$errorRun$1.invoke(exc2);
        } else {
            payPalCompatActivity$onResume$successRun$1.invoke(payPalAccountNonce, str);
        }
    }

    public static void o(PayPalCompatActivity payPalCompatActivity, String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203059696")) {
            iSurgeon.surgeon$dispatch("203059696", new Object[]{payPalCompatActivity, str, exc});
        } else if (exc != null) {
            StringBuilder sbA = androidx.appcompat.view.a.a("tokenizePayPalAccount ", str, " error: ");
            sbA.append(exc.getMessage());
            payPalCompatActivity.q(sbA.toString());
        }
    }

    public static void p(PayPalCompatActivity payPalCompatActivity, String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312460753")) {
            iSurgeon.surgeon$dispatch("-312460753", new Object[]{payPalCompatActivity, str, exc});
            return;
        }
        p.b(PAGE_NAME, "GetPayPalSDKDeviceInfo", i0.i(new Pair[]{new Pair("sdkType", f11011d), new Pair("success", String.valueOf(TextUtils.isEmpty(str)))}));
        if (exc == null) {
            payPalCompatActivity.r(h0.b(new Pair("paymentAuthToken", str)));
            return;
        }
        payPalCompatActivity.q("deviceData error: " + exc.getMessage());
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835044267")) {
            iSurgeon.surgeon$dispatch("-835044267", new Object[]{this});
        } else {
            super.onBackPressed();
            f11014g = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055295498")) {
            iSurgeon.surgeon$dispatch("-1055295498", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        if (!f11013f) {
            f11013f = getIntent().getBooleanExtra(KEY_FAST_PAYMENT, false);
        }
        try {
            String stringExtra = f11011d;
            if (stringExtra == null) {
                stringExtra = getIntent().getStringExtra("sdkType");
            }
            PayPalSdkParameters payPalSdkParameters = f11012e;
            if (payPalSdkParameters == null) {
                Serializable serializableExtra = getIntent().getSerializableExtra("sdkParameters");
                payPalSdkParameters = serializableExtra != null ? (PayPalSdkParameters) serializableExtra : null;
            }
            if (stringExtra != null && payPalSdkParameters != null) {
                String str = payPalSdkParameters.authorizationToken;
                if (str == null) {
                    str = CodeInputView.EMPTY_TEXT;
                }
                z zVar = new z(12, this, str);
                this.f11015a = zVar;
                this.f11016b = new r1(zVar);
                this.f11017c = new u0(zVar);
                f11011d = stringExtra;
                f11012e = payPalSdkParameters;
                Result.constructor-impl(l.a);
                k.a(PAGE_NAME, "onCreate " + this + ", startPayPalQuery " + f11014g);
                return;
            }
            q("PayPalCompatActivity " + stringExtra + " init error");
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156406602")) {
            iSurgeon.surgeon$dispatch("-1156406602", new Object[]{this});
            return;
        }
        super.onDestroy();
        k.a(PAGE_NAME, "onDestroy " + this + ", startPayPalQuery " + f11014g);
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306432529")) {
            iSurgeon.surgeon$dispatch("1306432529", new Object[]{this, intent});
            return;
        }
        super.onNewIntent(intent);
        setIntent(intent);
        k.a(PAGE_NAME, "onNewIntent " + this + ", startPayPalQuery " + f11014g);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        PayPalSdkParameters payPalSdkParameters;
        PayPalCheckoutRequest payPalCheckoutRequest;
        PayPalSdkParameters.TransactionInfo transactionInfo;
        String str;
        PayPalSdkParameters.TransactionInfo transactionInfo2;
        String str2;
        r1 r1Var;
        u0 u0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187001869")) {
            iSurgeon.surgeon$dispatch("187001869", new Object[]{this});
            return;
        }
        super.onPostResume();
        k.a(PAGE_NAME, "onPostResume " + this + ", startPayPalQuery " + f11014g);
        if (f11014g || (payPalSdkParameters = f11012e) == null) {
            return;
        }
        final String str3 = f11011d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2019365843")) {
            iSurgeon2.surgeon$dispatch("-2019365843", new Object[]{this, str3, payPalSdkParameters});
            return;
        }
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -2142226838:
                    if (str3.equals("WALLET_PAYPAL_PAYLATER")) {
                        transactionInfo = payPalSdkParameters.transactionInfo;
                        if (transactionInfo != null || (str = transactionInfo.totalPrice) == null) {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                        payPalCheckoutRequest = new PayPalCheckoutRequest(str);
                        transactionInfo2 = payPalSdkParameters.transactionInfo;
                        if (transactionInfo2 != null) {
                            str2 = transactionInfo2.currencyCode;
                        } else {
                            str2 = null;
                        }
                        payPalCheckoutRequest.setCurrencyCode(str2);
                        payPalCheckoutRequest.setShouldOfferPayLater(str3.equals("WALLET_PAYPAL_PAYLATER"));
                        Companion companion = INSTANCE;
                        companion.a(payPalCheckoutRequest, f11013f);
                        companion.b(payPalCheckoutRequest, f11013f);
                        f11014g = true;
                        r1Var = this.f11016b;
                        if (r1Var != null) {
                            r1Var.d(this, payPalCheckoutRequest, new d(this, str3));
                        }
                    }
                    break;
                case -1986967348:
                    if (str3.equals("WALLET_PAYPAL_CHECKOUT")) {
                        transactionInfo = payPalSdkParameters.transactionInfo;
                        if (transactionInfo != null) {
                            str = CodeInputView.EMPTY_TEXT;
                        } else {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                        payPalCheckoutRequest = new PayPalCheckoutRequest(str);
                        transactionInfo2 = payPalSdkParameters.transactionInfo;
                        if (transactionInfo2 != null) {
                            str2 = transactionInfo2.currencyCode;
                        } else {
                            str2 = null;
                        }
                        payPalCheckoutRequest.setCurrencyCode(str2);
                        payPalCheckoutRequest.setShouldOfferPayLater(str3.equals("WALLET_PAYPAL_PAYLATER"));
                        Companion companion2 = INSTANCE;
                        companion2.a(payPalCheckoutRequest, f11013f);
                        companion2.b(payPalCheckoutRequest, f11013f);
                        f11014g = true;
                        r1Var = this.f11016b;
                        if (r1Var != null) {
                            r1Var.d(this, payPalCheckoutRequest, new d(this, str3));
                        }
                    }
                    break;
                case -1910713001:
                    if (str3.equals("BILLING_PAYPAL") && (u0Var = this.f11017c) != null) {
                        u0Var.a(this, new c(this));
                    }
                    break;
                case -1024331729:
                    if (str3.equals("DIRECTDEBIT_PAYPAL")) {
                        PayPalVaultRequest payPalVaultRequest = new PayPalVaultRequest();
                        String str4 = payPalSdkParameters.description;
                        if (str4 != null && str4.length() > 0) {
                            payPalVaultRequest.setBillingAgreementDescription(payPalSdkParameters.description);
                        }
                        f11014g = true;
                        r1 r1Var2 = this.f11016b;
                        if (r1Var2 != null) {
                            r1Var2.d(this, payPalVaultRequest, new u1() { // from class: com.alibaba.global.payment.paypal.b
                                public final void a(Exception exc) {
                                    PayPalCompatActivity.l(this.f11024a, str3, exc);
                                }
                            });
                        }
                    }
                    break;
            }
        }
        p.b(PAGE_NAME, "ShowPayPalSDK", h0.b(new Pair("sdkType", str3)));
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.alibaba.global.payment.paypal.PayPalCompatActivity$onResume$successRun$1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.alibaba.global.payment.paypal.PayPalCompatActivity$onResume$errorRun$1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.alibaba.global.payment.paypal.a, com.braintreepayments.api.m1] */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        String queryParameter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114341709")) {
            iSurgeon.surgeon$dispatch("2114341709", new Object[]{this});
            return;
        }
        super.onResume();
        k.a(PAGE_NAME, "onResume " + this + ", startPayPalQuery " + f11014g);
        if (f11014g) {
            z zVar = this.f11015a;
            k0 k0VarA = zVar != null ? zVar.a(this) : null;
            final ?? r6 = new kv1.p<PayPalAccountNonce, String, l>() { // from class: com.alibaba.global.payment.paypal.PayPalCompatActivity$onResume$successRun$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((PayPalAccountNonce) obj, (String) obj2);
                    return l.a;
                }

                public final void invoke(@Nullable PayPalAccountNonce payPalAccountNonce, @Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1873049941")) {
                        iSurgeon2.surgeon$dispatch("-1873049941", new Object[]{this, payPalAccountNonce, str});
                        return;
                    }
                    if (payPalAccountNonce == null) {
                        this.this$0.q("payPalAccountNonce nonce empty");
                        return;
                    }
                    String strD = PayPalCompatActivity.f11013f ? PayPalCompatActivity.INSTANCE.d(payPalAccountNonce.getString(), payPalAccountNonce.isDefault(), payPalAccountNonce.getEmail(), payPalAccountNonce.getFirstName(), payPalAccountNonce.getLastName(), payPalAccountNonce.getPhone(), payPalAccountNonce.getBillingAddress(), payPalAccountNonce.getShippingAddress(), payPalAccountNonce.getClientMetadataId(), payPalAccountNonce.getPayerId(), payPalAccountNonce.getCreditFinancing()) : null;
                    PayPalCompatActivity payPalCompatActivity = this.this$0;
                    PayPalCompatActivity.Companion companion = PayPalCompatActivity.INSTANCE;
                    String email = payPalAccountNonce.getEmail();
                    String string = payPalAccountNonce.getString();
                    String payerId = payPalAccountNonce.getPayerId();
                    PostalAddress billingAddress = payPalAccountNonce.getBillingAddress();
                    payPalCompatActivity.r(companion.e(str, email, string, payerId, billingAddress != null ? billingAddress.getCountryCodeAlpha2() : null, strD, PayPalCompatActivity.f11013f));
                }
            };
            final ?? r10 = new kv1.l<Exception, l>() { // from class: com.alibaba.global.payment.paypal.PayPalCompatActivity$onResume$errorRun$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Exception) obj);
                    return l.a;
                }

                public final void invoke(@Nullable Exception exc) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1014795177")) {
                        iSurgeon2.surgeon$dispatch("1014795177", new Object[]{this, exc});
                        return;
                    }
                    if (exc instanceof UserCanceledException) {
                        PayPalCompatActivity.access$postCancel(this.this$0);
                        return;
                    }
                    PayPalCompatActivity payPalCompatActivity = this.this$0;
                    StringBuilder sb2 = new StringBuilder("PayPal nonce error: ");
                    sb2.append(exc != null ? exc.getMessage() : null);
                    payPalCompatActivity.q(sb2.toString());
                }
            };
            if (k0VarA == null) {
                q("PayPal deliverBrowserSwitchResult null");
                return;
            }
            r1 r1Var = this.f11016b;
            if (r1Var != null) {
                ?? r11 = new m1() { // from class: com.alibaba.global.payment.paypal.a
                    public final void a(PayPalAccountNonce payPalAccountNonce, Exception exc) {
                        PayPalCompatActivity.m(this.f11021a, r10, r6, payPalAccountNonce, exc);
                    }
                };
                JSONObject jSONObject = k0VarA.c.c;
                String strA = i1.a("client-metadata-id", (String) null, jSONObject);
                String strA2 = i1.a("merchant-account-id", (String) null, jSONObject);
                String strA3 = i1.a("intent", (String) null, jSONObject);
                String strA4 = i1.a("approval-url", (String) null, jSONObject);
                String strA5 = i1.a("success-url", (String) null, jSONObject);
                String strA6 = i1.a("payment-type", AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN, jSONObject);
                boolean zEqualsIgnoreCase = strA6.equalsIgnoreCase("billing-agreement");
                String str = zEqualsIgnoreCase ? "ba_token" : "token";
                String str2 = zEqualsIgnoreCase ? "paypal.billing-agreement" : "paypal.single-payment";
                if (strA4 != null && (queryParameter = Uri.parse(strA4).getQueryParameter(str)) != null && !queryParameter.isEmpty()) {
                    r1Var.c = queryParameter;
                }
                z zVar2 = r1Var.a;
                int i10 = k0VarA.a;
                if (i10 != 1) {
                    if (i10 != 2) {
                        return;
                    }
                    r11.a(null, new UserCanceledException("User canceled PayPal."));
                    zVar2.c(str2.concat(".browser-switch.canceled"), r1Var.c, (String) null, r1Var.d.booleanValue());
                    return;
                }
                try {
                    Uri uri = k0VarA.b;
                    if (uri == null) {
                        r11.a(null, new BraintreeException("Unknown error"));
                        return;
                    }
                    JSONObject jSONObjectC = r1.c(uri, strA5, strA4, str);
                    l1 l1Var = new l1();
                    new JSONObject();
                    l1Var.c = strA;
                    l1Var.e = strA3;
                    ((b2) l1Var).b = "paypal-browser";
                    l1Var.d = jSONObjectC;
                    l1Var.g = strA6;
                    if (strA2 != null) {
                        l1Var.f = strA2;
                    }
                    if (strA3 != null) {
                        l1Var.e = strA3;
                    }
                    r1Var.b.a(l1Var, new q1(r1Var, (m1) r11));
                    zVar2.c(str2.concat(".browser-switch.succeeded"), r1Var.c, (String) null, r1Var.d.booleanValue());
                } catch (JSONException e10) {
                    e = e10;
                    r11.a(null, e);
                    zVar2.c(str2.concat(".browser-switch.failed"), r1Var.c, (String) null, r1Var.d.booleanValue());
                } catch (PayPalBrowserSwitchException e11) {
                    e = e11;
                    r11.a(null, e);
                    zVar2.c(str2.concat(".browser-switch.failed"), r1Var.c, (String) null, r1Var.d.booleanValue());
                } catch (UserCanceledException e12) {
                    r11.a(null, e12);
                    zVar2.c(str2.concat(".browser-switch.canceled"), r1Var.c, (String) null, r1Var.d.booleanValue());
                }
            }
        }
    }

    public final void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010626011")) {
            iSurgeon.surgeon$dispatch("-1010626011", new Object[]{this, str});
            return;
        }
        p.b(PAGE_NAME, "PayPalSDKAuthFail", i0.i(new Pair[]{new Pair("sdkType", f11011d), new Pair("errorCode", str)}));
        PayPalSdkHelper.f11018a.a().onFail(str);
        s();
    }

    public final void r(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222144234")) {
            iSurgeon.surgeon$dispatch("1222144234", new Object[]{this, obj});
            return;
        }
        p.b(PAGE_NAME, "PayPalSDKAuthSuccess", h0.b(new Pair("sdkType", f11011d)));
        PayPalSdkHelper.f11018a.a().onSuccess(obj);
        s();
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119062233")) {
            iSurgeon.surgeon$dispatch("1119062233", new Object[]{this});
            return;
        }
        f11011d = null;
        f11014g = false;
        PayPalSdkHelper.f11018a.b();
        finish();
    }
}
