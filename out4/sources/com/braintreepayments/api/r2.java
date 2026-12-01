package com.braintreepayments.api;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.venmo.VenmoHelperActivity;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r2 implements q0 {
    public final /* synthetic */ q2 a;
    public final /* synthetic */ VenmoRequest b;
    public final /* synthetic */ VenmoHelperActivity c;
    public final /* synthetic */ y2 d;

    public class a {
        public final /* synthetic */ o0 a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.braintreepayments.api.r2$a$a, reason: collision with other inner class name */
        public class C0013a implements o {
            public final /* synthetic */ String a;

            public C0013a(String str) {
                this.a = str;
            }

            @Override // com.braintreepayments.api.o
            public final void a(@Nullable n nVar, @Nullable BraintreeException braintreeException) {
                a aVar = a.this;
                if (nVar == null) {
                    q2 q2Var = r2.this.a;
                    if (braintreeException != null) {
                        q2Var.a.c(braintreeException);
                        return;
                    }
                    return;
                }
                r2 r2Var = r2.this;
                y2 y2Var = r2Var.d;
                VenmoHelperActivity venmoHelperActivity = r2Var.c;
                VenmoRequest venmoRequest = r2Var.b;
                y2Var.getClass();
                boolean z = venmoRequest.getShouldVault() && (nVar instanceof n0);
                y2Var.h = Boolean.valueOf(z);
                y2Var.c.getClass();
                e0.a(venmoHelperActivity).a.edit().putBoolean("com.braintreepayments.api.Venmo.VAULT_VENMO_KEY", z).apply();
                VenmoLifecycleObserver venmoLifecycleObserver = y2Var.i;
                o0 o0Var = aVar.a;
                String str = aVar.b;
                String str2 = this.a;
                z zVar = y2Var.a;
                if (venmoLifecycleObserver != null) {
                    z2 z2Var = new z2(o0Var, str, str2, zVar.c, zVar.b);
                    if (venmoRequest.getFallbackToWeb()) {
                        try {
                            y2Var.d(venmoHelperActivity, z2Var);
                        } catch (BrowserSwitchException | JSONException e) {
                            com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-links.failure", y2Var.f, y2Var.g, y2Var.h.booleanValue());
                            y2Var.c(e);
                        }
                    } else {
                        y2Var.i.c.b(z2Var);
                    }
                } else {
                    Intent intentPutExtra = new Intent().setComponent(new ComponentName("com.venmo", "com.venmo.controller.SetupMerchantActivity")).putExtra("com.braintreepayments.api.MERCHANT_ID", str).putExtra("com.braintreepayments.api.ACCESS_TOKEN", o0Var.j).putExtra("com.braintreepayments.api.ENVIRONMENT", o0Var.k);
                    if (str2 != null) {
                        intentPutExtra.putExtra("com.braintreepayments.api.EXTRA_RESOURCE_ID", str2);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        k1 k1Var = new k1();
                        k1Var.b(zVar.c);
                        k1Var.a(zVar.b);
                        k1Var.c();
                        jSONObject.put("_meta", k1Var.a);
                        intentPutExtra.putExtra("com.braintreepayments.api.EXTRA_BRAINTREE_DATA", jSONObject.toString());
                    } catch (JSONException unused) {
                    }
                    venmoHelperActivity.startActivityForResult(intentPutExtra, BraintreeRequestCodes.VENMO);
                }
                String str3 = y2Var.f;
                String str4 = y2Var.g;
                boolean zBooleanValue = y2Var.h.booleanValue();
                zVar.getClass();
                com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-switch.started", str3, str4, zBooleanValue);
            }
        }

        public a(o0 o0Var, String str) {
            this.a = o0Var;
            this.b = str;
        }

        public final void a(@Nullable String str, @Nullable Exception exc) {
            r2 r2Var = r2.this;
            if (exc == null) {
                if (str != null && !str.isEmpty()) {
                    r2Var.d.f = str;
                }
                r2Var.d.a.b(new C0013a(str));
                return;
            }
            r2Var.a.a.c(exc);
            y2 y2Var = r2Var.d;
            z zVar = y2Var.a;
            String str2 = y2Var.f;
            String str3 = y2Var.g;
            boolean zBooleanValue = y2Var.h.booleanValue();
            zVar.getClass();
            com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-switch.failed", str2, str3, zBooleanValue);
        }
    }

    public r2(y2 y2Var, q2 q2Var, VenmoRequest venmoRequest, VenmoHelperActivity venmoHelperActivity) {
        this.d = y2Var;
        this.a = q2Var;
        this.b = venmoRequest;
        this.c = venmoHelperActivity;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    @Override // com.braintreepayments.api.q0
    public final void a(@Nullable o0 o0Var, @Nullable Exception exc) {
        String str;
        y2 y2Var = this.a.a;
        y2 y2Var2 = this.d;
        if (o0Var == null) {
            if (exc != null) {
                y2Var.c(exc);
            }
            z zVar = y2Var2.a;
            String str2 = y2Var2.f;
            String str3 = y2Var2.g;
            boolean zBooleanValue = y2Var2.h.booleanValue();
            zVar.getClass();
            com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-switch.failed", str2, str3, zBooleanValue);
            return;
        }
        VenmoRequest venmoRequest = this.b;
        if (venmoRequest.getFallbackToWeb()) {
            str = null;
        } else {
            x0 x0Var = y2Var2.d;
            x0Var.getClass();
            Intent component = new Intent().setComponent(new ComponentName("com.venmo", "com.venmo.controller.SetupMerchantActivity"));
            kotlin.jvm.internal.i.e(component, "Intent().setComponent(\n …          )\n            )");
            x0Var.a.getClass();
            VenmoHelperActivity venmoHelperActivity = this.c;
            boolean z = false;
            List<ResolveInfo> listQueryIntentActivities = venmoHelperActivity.getPackageManager().queryIntentActivities(component, 0);
            boolean z2 = listQueryIntentActivities != null && listQueryIntentActivities.size() == 1;
            x0Var.b.getClass();
            try {
                Signature[] signatureArr = venmoHelperActivity.getPackageManager().getPackageInfo("com.venmo", 64).signatures;
                if (signatureArr.length != 0) {
                    int length = signatureArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = true;
                            break;
                        }
                        if (!"x34mMawEUcCG8l95riWCOK+kAJYejVmdt44l6tzcyUc=\n".equals(Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signatureArr[i].toByteArray()))).getEncoded()), 0))) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException | CertificateException unused) {
            }
            if (z2 && z) {
                str = null;
            } else {
                str = "Venmo is not installed";
            }
        }
        if (!o0Var.d) {
            str = "Venmo is not enabled";
        }
        if (str != null) {
            y2Var.c(new AppSwitchNotAvailableException(str));
            z zVar2 = y2Var2.a;
            String str4 = y2Var2.f;
            String str5 = y2Var2.g;
            boolean zBooleanValue2 = y2Var2.h.booleanValue();
            zVar2.getClass();
            com.aliexpress.framework.base.a.b(zVar2, "pay-with-venmo.app-switch.failed", str4, str5, zBooleanValue2);
            return;
        }
        if ((venmoRequest.getCollectCustomerShippingAddress() || venmoRequest.getCollectCustomerBillingAddress()) && !o0Var.m) {
            y2Var.c(new BraintreeException("Cannot collect customer data when ECD is disabled. Enable this feature in the Control Panel to collect this data."));
            z zVar3 = y2Var2.a;
            String str6 = y2Var2.f;
            String str7 = y2Var2.g;
            boolean zBooleanValue3 = y2Var2.h.booleanValue();
            zVar3.getClass();
            com.aliexpress.framework.base.a.b(zVar3, "pay-with-venmo.app-switch.failed", str6, str7, zBooleanValue3);
            return;
        }
        String profileId = venmoRequest.getProfileId();
        if (TextUtils.isEmpty(profileId)) {
            profileId = o0Var.l;
        }
        o2 o2Var = y2Var2.b;
        a aVar = new a(o0Var, profileId);
        z zVar4 = o2Var.a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SearchIntents.EXTRA_QUERY, "mutation CreateVenmoPaymentContext($input: CreateVenmoPaymentContextInput!) { createVenmoPaymentContext(input: $input) { venmoPaymentContext { id } } }");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("paymentMethodUsage", venmoRequest.getPaymentMethodUsageAsString());
            jSONObject2.put("merchantProfileId", profileId);
            jSONObject2.put("customerClient", "MOBILE_APP");
            jSONObject2.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "CONTINUE");
            jSONObject2.put("isFinalAmount", venmoRequest.getIsFinalAmountAsString());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("collectCustomerShippingAddress", venmoRequest.getCollectCustomerShippingAddressAsString());
            jSONObject3.put("collectCustomerBillingAddress", venmoRequest.getCollectCustomerBillingAddressAsString());
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("subTotalAmount", venmoRequest.getSubTotalAmount());
            jSONObject4.put("discountAmount", venmoRequest.getDiscountAmount());
            jSONObject4.put("taxAmount", venmoRequest.getTaxAmount());
            jSONObject4.put("shippingAmount", venmoRequest.getShippingAmount());
            jSONObject4.put("totalAmount", venmoRequest.getTotalAmount());
            if (!venmoRequest.getLineItems().isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (VenmoLineItem venmoLineItem : venmoRequest.getLineItems()) {
                    if (venmoLineItem.getUnitTaxAmount() == null || venmoLineItem.getUnitTaxAmount().equals("")) {
                        venmoLineItem.setUnitTaxAmount(ConnectionServiceManager.TYPE_NONE);
                    }
                    jSONArray.put(venmoLineItem.toJson());
                }
                jSONObject4.put("lineItems", jSONArray);
            }
            if (jSONObject4.length() > 0) {
                jSONObject3.put("transactionDetails", jSONObject4);
            }
            jSONObject2.put("paysheetDetails", jSONObject3);
            jSONObject2.putOpt(CommonConstant.KEY_DISPLAY_NAME, venmoRequest.getDisplayName());
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(ProtocolConst.KEY_INPUT, jSONObject2);
            jSONObject.put("variables", jSONObject5);
            k1 k1Var = new k1();
            k1Var.b(zVar4.c);
            k1Var.a(zVar4.b);
            k1Var.c();
            jSONObject.put("clientSdkMetadata", k1Var.a);
        } catch (JSONException unused2) {
            aVar.a(null, new BraintreeException("unexpected error"));
        }
        zVar4.b(new s(zVar4, new n2(aVar), jSONObject.toString()));
    }
}
