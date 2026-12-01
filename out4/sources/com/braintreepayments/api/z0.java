package com.braintreepayments.api;

import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z0 {
    public final boolean a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final ArrayList e;

    @NotNull
    public final String f;

    public z0() {
        throw null;
    }

    public z0(@Nullable JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("enabled", false) : false;
        String strA = i1.a("googleAuthorizationFingerprint", null, jSONObject);
        String strA2 = i1.a("environment", null, jSONObject);
        String strA3 = i1.a(CommonConstant.KEY_DISPLAY_NAME, "", jSONObject);
        kotlin.jvm.internal.i.e(strA3, "optString(json, DISPLAY_NAME_KEY, \"\")");
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("supportedNetworks") : null;
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArrayOptJSONArray.getString(i);
                    kotlin.jvm.internal.i.e(string, "array.getString(i)");
                    arrayList.add(string);
                } catch (JSONException unused) {
                }
            }
        }
        String strA4 = i1.a("paypalClientId", "", jSONObject);
        kotlin.jvm.internal.i.e(strA4, "optString(json, PAYPAL_CLIENT_ID_KEY, \"\")");
        this.a = zOptBoolean;
        this.b = strA;
        this.c = strA2;
        this.d = strA3;
        this.e = arrayList;
        this.f = strA4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.a == z0Var.a && kotlin.jvm.internal.i.a(this.b, z0Var.b) && kotlin.jvm.internal.i.a(this.c, z0Var.c) && kotlin.jvm.internal.i.a(this.d, z0Var.d) && kotlin.jvm.internal.i.a(this.e, z0Var.e) && kotlin.jvm.internal.i.a(this.f, z0Var.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return this.f.hashCode() + ((this.e.hashCode() + androidx.credentials.d1.a((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.d)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("GooglePayConfiguration(isEnabled=");
        sb.append(this.a);
        sb.append(", googleAuthorizationFingerprint=");
        sb.append(this.b);
        sb.append(", environment=");
        sb.append(this.c);
        sb.append(", displayName=");
        sb.append(this.d);
        sb.append(", supportedNetworks=");
        sb.append(this.e);
        sb.append(", paypalClientId=");
        return aa0.z0.b(sb, this.f, ')');
    }
}
