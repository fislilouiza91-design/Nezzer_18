package com.braintreepayments.api;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import com.alibaba.global.payment.venmo.VenmoHelperActivity;
import com.huawei.hms.framework.common.ContainerUtils;
import com.taobao.analysis.v3.FalcoSpanStatus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y2 {
    public final z a;
    public final o2 b;
    public final c3 c;
    public final x0 d;
    public pk.b e;
    public String f;
    public String g;
    public Boolean h;

    @VisibleForTesting
    public final VenmoLifecycleObserver i;

    @VisibleForTesting
    public k0 j;

    public class a implements a3 {
        public a() {
        }

        @Override // com.braintreepayments.api.a3
        public final void a(@Nullable VenmoAccountNonce venmoAccountNonce, @Nullable Exception exc) {
            pk.b bVar = y2.this.e;
            if (bVar != null) {
                if (venmoAccountNonce != null) {
                    bVar.b(venmoAccountNonce);
                } else if (exc != null) {
                    bVar.a(exc);
                }
            }
        }
    }

    public y2(@NonNull VenmoHelperActivity venmoHelperActivity, @NonNull z zVar) {
        Lifecycle lifecycle = venmoHelperActivity.getLifecycle();
        o2 o2Var = new o2(zVar, new l(zVar));
        c3 c3Var = new c3();
        x0 x0Var = new x0();
        this.f = null;
        this.g = null;
        this.h = Boolean.FALSE;
        this.a = zVar;
        this.c = c3Var;
        this.d = x0Var;
        this.b = o2Var;
        if (lifecycle != null) {
            androidx.activity.result.g activityResultRegistry = venmoHelperActivity.getActivityResultRegistry();
            VenmoLifecycleObserver venmoLifecycleObserver = new VenmoLifecycleObserver();
            new m2();
            venmoLifecycleObserver.b = activityResultRegistry;
            venmoLifecycleObserver.a = this;
            this.i = venmoLifecycleObserver;
            lifecycle.a(venmoLifecycleObserver);
        }
    }

    public static void a(y2 y2Var, String str, a3 a3Var) {
        y2Var.getClass();
        v2 v2Var = new v2(y2Var, a3Var);
        o2 o2Var = y2Var.b;
        o2Var.getClass();
        l2 l2Var = new l2();
        l2Var.c = str;
        o2Var.b.a(l2Var, new p2(v2Var));
    }

    public final void b(k0 k0Var) {
        a aVar = new a();
        int i = k0Var.a;
        String str = "pay-with-venmo.app-links.canceled";
        z zVar = this.a;
        if (i == 1) {
            String str2 = "pay-with-venmo.app-links.failure";
            Uri uri = k0Var.b;
            if (uri == null) {
                String str3 = this.f;
                String str4 = this.g;
                boolean zBooleanValue = this.h.booleanValue();
                zVar.getClass();
                zVar.b(new r(zVar, str2, str3, str4, zBooleanValue));
                aVar.a(null, new Exception("Unknown error"));
            } else if (uri.getPath().contains("success")) {
                String strValueOf = String.valueOf(uri);
                String queryParameter = Uri.parse(strValueOf).getQueryParameter("resource_id");
                String str5 = (queryParameter == null && (queryParameter = Uri.parse(String.valueOf(strValueOf.replaceFirst(ContainerUtils.FIELD_DELIMITER, "?"))).getQueryParameter("resource_id")) == null) ? null : queryParameter;
                String strValueOf2 = String.valueOf(uri);
                String queryParameter2 = Uri.parse(strValueOf2).getQueryParameter("payment_method_nonce");
                if (queryParameter2 == null && (queryParameter2 = Uri.parse(String.valueOf(strValueOf2.replaceFirst(ContainerUtils.FIELD_DELIMITER, "?"))).getQueryParameter("payment_method_nonce")) == null) {
                    queryParameter2 = null;
                }
                String strValueOf3 = String.valueOf(uri);
                String queryParameter3 = Uri.parse(strValueOf3).getQueryParameter("username");
                zVar.b(new x2(this, str5, zVar.a, aVar, queryParameter2, (queryParameter3 == null && (queryParameter3 = Uri.parse(String.valueOf(strValueOf3.replaceFirst(ContainerUtils.FIELD_DELIMITER, "?"))).getQueryParameter("username")) == null) ? null : queryParameter3));
            } else if (uri.getPath().contains(FalcoSpanStatus.CANCEL)) {
                String str6 = this.f;
                String str7 = this.g;
                boolean zBooleanValue2 = this.h.booleanValue();
                zVar.getClass();
                zVar.b(new r(zVar, str, str6, str7, zBooleanValue2));
                aVar.a(null, new UserCanceledException("User canceled Venmo."));
            } else if (uri.getPath().contains("error")) {
                String str8 = this.f;
                String str9 = this.g;
                boolean zBooleanValue3 = this.h.booleanValue();
                zVar.getClass();
                zVar.b(new r(zVar, str2, str8, str9, zBooleanValue3));
                aVar.a(null, new Exception("Error returned from Venmo."));
            }
        } else if (i == 2) {
            String str10 = this.f;
            String str11 = this.g;
            boolean zBooleanValue4 = this.h.booleanValue();
            zVar.getClass();
            zVar.b(new r(zVar, str, str10, str11, zBooleanValue4));
            aVar.a(null, new UserCanceledException("User canceled Venmo."));
        }
        this.j = null;
    }

    public final void c(Exception exc) {
        pk.b bVar = this.e;
        if (bVar != null) {
            bVar.a(exc);
        }
    }

    @VisibleForTesting
    public final void d(VenmoHelperActivity venmoHelperActivity, z2 z2Var) throws BrowserSwitchException, JSONException {
        k1 k1Var = new k1();
        k1Var.b(z2Var.d);
        k1Var.a(z2Var.e);
        k1Var.c();
        JSONObject jSONObjectPut = new JSONObject().put("_meta", k1Var.a);
        z zVar = this.a;
        Context context = zVar.a;
        String string = (context == null || context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString() == null) ? "ApplicationNameUnknown" : context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
        Uri.Builder builderBuildUpon = Uri.parse("https://venmo.com/go/checkout").buildUpon();
        StringBuilder sb = new StringBuilder();
        String str = zVar.j;
        sb.append(str);
        sb.append("://x-callback-url/vzero/auth/venmo/success");
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("x-success", sb.toString()).appendQueryParameter("x-error", str + "://x-callback-url/vzero/auth/venmo/error").appendQueryParameter("x-cancel", str + "://x-callback-url/vzero/auth/venmo/cancel").appendQueryParameter("x-source", string).appendQueryParameter("braintree_merchant_id", z2Var.b);
        o0 o0Var = z2Var.a;
        Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("braintree_access_token", o0Var.j).appendQueryParameter("braintree_environment", o0Var.k).appendQueryParameter("resource_id", z2Var.c).appendQueryParameter("braintree_sdk_data", Base64.encodeToString(jSONObjectPut.toString().getBytes(), 0)).appendQueryParameter("customerClient", "MOBILE_APP").build();
        h0 h0Var = new h0();
        h0Var.b = BraintreeRequestCodes.VENMO;
        h0Var.c = uriBuild;
        h0Var.d = str;
        zVar.f(venmoHelperActivity, h0Var);
        com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-links.started", this.f, this.g, this.h.booleanValue());
    }
}
