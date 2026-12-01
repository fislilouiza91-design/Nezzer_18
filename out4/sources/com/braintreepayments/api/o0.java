package com.braintreepayments.api;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 {

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;
    public final boolean d;

    @NotNull
    public final String e;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final String f;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public final String g;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public final String h;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final List<String> i;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final String j;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final String k;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final String l;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean m;

    @NotNull
    public final LinkedHashSet n;

    @NotNull
    public final String o;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public o0(@Nullable String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Configuration cannot be null");
        }
        this.o = str;
        JSONObject jSONObject = new JSONObject(str);
        kotlin.jvm.internal.i.e(i1.a("assetsUrl", "", jSONObject), "optString(json, ASSETS_URL_KEY, \"\")");
        String string = jSONObject.getString("clientApiUrl");
        kotlin.jvm.internal.i.e(string, "json.getString(CLIENT_API_URL_KEY)");
        this.a = string;
        this.n = new LinkedHashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("challenges");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                LinkedHashSet linkedHashSet = this.n;
                String strOptString = jSONArrayOptJSONArray.optString(i, "");
                kotlin.jvm.internal.i.e(strOptString, "challengesArray.optString(i, \"\")");
                linkedHashSet.add(strOptString);
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("braintreeApi");
        String strA = i1.a(CommonConstant.KEY_ACCESS_TOKEN, "", jSONObjectOptJSONObject);
        kotlin.jvm.internal.i.e(strA, "optString(json, ACCESS_TOKEN_KEY, \"\")");
        kotlin.jvm.internal.i.e(i1.a("url", "", jSONObjectOptJSONObject), "optString(json, URL_KEY, \"\")");
        TextUtils.isEmpty(strA);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("creditCards");
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("supportedCardTypes") : null;
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2, "");
                kotlin.jvm.internal.i.e(strOptString2, "array.optString(i, \"\")");
                arrayList.add(strOptString2);
            }
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.optBoolean("collectDeviceData", false);
        }
        i1.a("cardinalAuthenticationJWT", null, jSONObject);
        String string2 = jSONObject.getString("environment");
        kotlin.jvm.internal.i.e(string2, "json.getString(ENVIRONMENT_KEY)");
        this.b = string2;
        new z0(jSONObject.optJSONObject("androidPay"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("graphQL");
        String strA2 = i1.a("url", "", jSONObjectOptJSONObject3);
        kotlin.jvm.internal.i.e(strA2, "optString(json, GraphQLConstants.Keys.URL, \"\")");
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONArray(ProtocolConst.KEY_FEATURES) : null;
        HashSet hashSet = new HashSet();
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String strOptString3 = jSONArrayOptJSONArray3.optString(i3, "");
                kotlin.jvm.internal.i.e(strOptString3, "array.optString(i, \"\")");
                hashSet.add(strOptString3);
            }
        }
        TextUtils.isEmpty(strA2);
        this.c = jSONObject.optBoolean("paypalEnabled", false);
        jSONObject.optBoolean("threeDSecureEnabled", false);
        i1.a("merchantAccountId", null, jSONObject);
        String string3 = jSONObject.getString("merchantId");
        kotlin.jvm.internal.i.e(string3, "json.getString(MERCHANT_ID_KEY)");
        this.e = string3;
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("paypal");
        TextUtils.isEmpty(i1.a("directBaseUrl", null, jSONObjectOptJSONObject4));
        String strA3 = i1.a(CommonConstant.KEY_DISPLAY_NAME, null, jSONObjectOptJSONObject4);
        i1.a("clientId", null, jSONObjectOptJSONObject4);
        i1.a("privacyUrl", null, jSONObjectOptJSONObject4);
        i1.a("userAgreementUrl", null, jSONObjectOptJSONObject4);
        i1.a("environment", null, jSONObjectOptJSONObject4);
        if (jSONObjectOptJSONObject4 != null) {
            jSONObjectOptJSONObject4.optBoolean("touchDisabled", true);
        }
        String strA4 = i1.a("currencyIsoCode", null, jSONObjectOptJSONObject4);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("samsungPay");
        kotlin.jvm.internal.i.e(i1.a("environment", "", jSONObjectOptJSONObject5), "optString(json, ENVIRONMENT, \"\")");
        kotlin.jvm.internal.i.e(i1.a(Constants.KEY_SERVICE_ID, "", jSONObjectOptJSONObject5), "optString(json, SERVICE_ID_KEY, \"\")");
        kotlin.jvm.internal.i.e(i1.a(CommonConstant.KEY_DISPLAY_NAME, "", jSONObjectOptJSONObject5), "optString(json, DISPLAY_NAME_KEY, \"\")");
        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optJSONArray("supportedCardBrands") : null;
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray4 != null) {
            int length4 = jSONArrayOptJSONArray4.length();
            int i4 = 0;
            while (i4 < length4) {
                int i5 = length4;
                String string4 = jSONArrayOptJSONArray4.getString(i4);
                kotlin.jvm.internal.i.e(string4, "array.getString(i)");
                arrayList2.add(string4);
                i4++;
                length4 = i5;
                jSONArrayOptJSONArray4 = jSONArrayOptJSONArray4;
            }
        }
        String strA5 = i1.a("samsungAuthorization", "", jSONObjectOptJSONObject5);
        kotlin.jvm.internal.i.e(strA5, "optString(json, SAMSUNG_AUTHORIZATION_KEY, \"\")");
        TextUtils.isEmpty(strA5);
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("unionPay");
        if (jSONObjectOptJSONObject6 != null) {
            jSONObjectOptJSONObject6.optBoolean("enabled", false);
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("payWithVenmo");
        String strA6 = i1.a(CommonConstant.KEY_ACCESS_TOKEN, "", jSONObjectOptJSONObject7);
        kotlin.jvm.internal.i.e(strA6, "optString(json, ACCESS_TOKEN_KEY, \"\")");
        String strA7 = i1.a("environment", "", jSONObjectOptJSONObject7);
        kotlin.jvm.internal.i.e(strA7, "optString(json, ENVIRONMENT_KEY, \"\")");
        String strA8 = i1.a("merchantId", "", jSONObjectOptJSONObject7);
        kotlin.jvm.internal.i.e(strA8, "optString(json, MERCHANT_ID_KEY, \"\")");
        Boolean boolValueOf = Boolean.FALSE;
        if (jSONObjectOptJSONObject7 != null && !jSONObjectOptJSONObject7.isNull("enrichedCustomerDataEnabled")) {
            boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject7.optBoolean("enrichedCustomerDataEnabled", false));
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        boolean z = !TextUtils.isEmpty(strA6);
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("visaCheckout");
        String strA9 = i1.a("apikey", "", jSONObjectOptJSONObject8);
        kotlin.jvm.internal.i.e(strA9, "optString(json, API_KEY, \"\")");
        kotlin.jvm.internal.i.e(i1.a("externalClientId", "", jSONObjectOptJSONObject8), "optString(json, EXTERNAL_CLIENT_ID, \"\")");
        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject8 != null ? jSONObjectOptJSONObject8.optJSONArray("supportedCardTypes") : null;
        ArrayList arrayList3 = new ArrayList();
        if (jSONArrayOptJSONArray5 != null) {
            int length5 = jSONArrayOptJSONArray5.length();
            int i6 = 0;
            while (i6 < length5) {
                int i7 = length5;
                String strOptString4 = jSONArrayOptJSONArray5.optString(i6, "");
                kotlin.jvm.internal.i.e(strOptString4, "array.optString(i, \"\")");
                arrayList3.add(strOptString4);
                i6++;
                length5 = i7;
            }
        }
        if (jSONObjectOptJSONObject8 != null) {
            jSONObjectOptJSONObject8.optBoolean("collectDeviceData", false);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            switch (lowerCase.hashCode()) {
                case -2038717326:
                    if (lowerCase.equals("mastercard")) {
                        arrayList4.add("MASTERCARD");
                    }
                    break;
                case -1120637072:
                    if (lowerCase.equals("american express")) {
                        arrayList4.add("AMEX");
                    }
                    break;
                case 3619905:
                    if (lowerCase.equals("visa")) {
                        arrayList4.add("VISA");
                    }
                    break;
                case 273184745:
                    if (lowerCase.equals("discover")) {
                        arrayList4.add("DISCOVER");
                    }
                    break;
            }
        }
        strA9.equals("");
        this.n.contains("cvv");
        this.n.contains("postal_code");
        this.d = z;
        this.f = strA2;
        this.g = strA4;
        this.h = strA3;
        this.i = kotlin.collections.y.i0(arrayList2);
        this.j = strA6;
        this.k = strA7;
        this.l = strA8;
        this.m = zBooleanValue;
    }
}
