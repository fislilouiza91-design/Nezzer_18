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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f41339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f41340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f41341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList f41342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f41343f;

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
            for (int i12 = 0; i12 < length; i12++) {
                try {
                    String string = jSONArrayOptJSONArray.getString(i12);
                    kotlin.jvm.internal.i.e(string, "array.getString(i)");
                    arrayList.add(string);
                } catch (JSONException unused) {
                }
            }
        }
        String strA4 = i1.a("paypalClientId", "", jSONObject);
        kotlin.jvm.internal.i.e(strA4, "optString(json, PAYPAL_CLIENT_ID_KEY, \"\")");
        this.f41338a = zOptBoolean;
        this.f41339b = strA;
        this.f41340c = strA2;
        this.f41341d = strA3;
        this.f41342e = arrayList;
        this.f41343f = strA4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f41338a == z0Var.f41338a && kotlin.jvm.internal.i.a(this.f41339b, z0Var.f41339b) && kotlin.jvm.internal.i.a(this.f41340c, z0Var.f41340c) && kotlin.jvm.internal.i.a(this.f41341d, z0Var.f41341d) && kotlin.jvm.internal.i.a(this.f41342e, z0Var.f41342e) && kotlin.jvm.internal.i.a(this.f41343f, z0Var.f41343f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    public final int hashCode() {
        boolean z12 = this.f41338a;
        ?? r1 = z12;
        if (z12) {
            r1 = 1;
        }
        int i12 = r1 * 31;
        String str = this.f41339b;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f41340c;
        return this.f41343f.hashCode() + ((this.f41342e.hashCode() + androidx.credentials.d1.a((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f41341d)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GooglePayConfiguration(isEnabled=");
        sb2.append(this.f41338a);
        sb2.append(", googleAuthorizationFingerprint=");
        sb2.append(this.f41339b);
        sb2.append(", environment=");
        sb2.append(this.f41340c);
        sb2.append(", displayName=");
        sb2.append(this.f41341d);
        sb2.append(", supportedNetworks=");
        sb2.append(this.f41342e);
        sb2.append(", paypalClientId=");
        return aa0.z0.b(sb2, this.f41343f, ')');
    }
}
