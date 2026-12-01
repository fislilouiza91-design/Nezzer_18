package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l1 extends b2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f41163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f41164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f41165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f41166g;

    @Override // com.braintreepayments.api.b2
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("correlationId", this.f41162c);
        jSONObject.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.f41164e);
        if ("single-payment".equalsIgnoreCase(this.f41166g)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("validate", false);
            jSONObject.put("options", jSONObject2);
        }
        Iterator<String> itKeys = this.f41163d.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, this.f41163d.get(next));
        }
        Object obj = this.f41165f;
        if (obj != null) {
            jSONObjectA.put("merchant_account_id", obj);
        }
        jSONObjectA.put("paypalAccount", jSONObject);
        return jSONObjectA;
    }

    @Override // com.braintreepayments.api.b2
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final String b() {
        return "paypal_accounts";
    }
}
