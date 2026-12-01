package com.facebook.appevents.internal;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.d0;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.n;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import ng1.r;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class h {

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final r b = new r(p.a());

    public static final class a {

        @NotNull
        public BigDecimal a;

        @NotNull
        public Currency b;

        @NotNull
        public Bundle c;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    @JvmStatic
    public static final void a(@NotNull String str, @NotNull String str2, boolean z) {
        a aVar;
        String str3;
        kotlin.jvm.internal.i.f(str2, "skuDetails");
        o oVarB = FetchedAppSettingsManager.b(p.b());
        if (oVarB != null && d0.c() && oVarB.i) {
            a.getClass();
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject(str2);
                Bundle bundle = new Bundle(1);
                bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
                bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
                bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
                bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
                bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
                bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
                String strOptString = jSONObject2.optString("type");
                bundle.putCharSequence("fb_iap_product_type", strOptString);
                if (kotlin.jvm.internal.i.a(strOptString, "subs")) {
                    bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                    bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                    bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                    String strOptString2 = jSONObject2.optString("introductoryPriceCycles");
                    kotlin.jvm.internal.i.e(strOptString2, "introductoryPriceCycles");
                    if (strOptString2.length() != 0) {
                        bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                        bundle.putCharSequence("fb_intro_price_cycles", strOptString2);
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    bundle.putCharSequence((String) entry.getKey(), (String) entry.getValue());
                }
                BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
                Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
                kotlin.jvm.internal.i.e(currency, "getInstance(skuDetailsJSON.getString(\"price_currency_code\"))");
                aVar = new a();
                aVar.a = bigDecimal;
                aVar.b = currency;
                aVar.c = bundle;
            } catch (JSONException unused) {
                aVar = null;
            }
            if (aVar == null) {
                return;
            }
            Bundle bundle2 = aVar.c;
            Currency currency2 = aVar.b;
            BigDecimal bigDecimal2 = aVar.a;
            r rVar = b;
            if (z) {
                n nVar = n.a;
                if (n.b("app_events_if_auto_log_subs", p.b(), false)) {
                    sg1.g gVar = sg1.g.a;
                    gVar.getClass();
                    if (dh1.a.b(gVar)) {
                        str3 = "Subscribe";
                    } else {
                        try {
                            String strOptString3 = new JSONObject(str2).optString("freeTrialPeriod");
                            if (strOptString3 == null || strOptString3.length() <= 0) {
                                str3 = "Subscribe";
                            } else {
                                str3 = "StartTrial";
                            }
                        } catch (JSONException unused2) {
                        } catch (Throwable th) {
                            dh1.a.a(gVar, th);
                        }
                    }
                    String str4 = str3;
                    rVar.getClass();
                    p pVar = p.a;
                    if (d0.c()) {
                        ng1.l lVar = rVar.a;
                        lVar.getClass();
                        if (dh1.a.b(lVar)) {
                            return;
                        }
                        try {
                            if (bigDecimal2 == null || currency2 == null) {
                                p0 p0Var = p0.a;
                                return;
                            }
                            if (bundle2 == null) {
                                bundle2 = new Bundle();
                            }
                            Bundle bundle3 = bundle2;
                            bundle3.putString("fb_currency", currency2.getCurrencyCode());
                            lVar.e(str4, Double.valueOf(bigDecimal2.doubleValue()), bundle3, true, e.b());
                            return;
                        } catch (Throwable th2) {
                            dh1.a.a(lVar, th2);
                            return;
                        }
                    }
                    return;
                }
            }
            rVar.getClass();
            p pVar2 = p.a;
            if (d0.c()) {
                ng1.l lVar2 = rVar.a;
                lVar2.getClass();
                if (dh1.a.b(lVar2)) {
                    return;
                }
                try {
                    lVar2.g(bigDecimal2, currency2, bundle2);
                } catch (Throwable th3) {
                    dh1.a.a(lVar2, th3);
                }
            }
        }
    }
}
