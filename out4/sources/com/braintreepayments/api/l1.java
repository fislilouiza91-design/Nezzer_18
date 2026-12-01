package com.braintreepayments.api;

import androidx.annotation.RestrictTo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l1 extends b2 {
    public String c;
    public JSONObject d;
    public String e;
    public String f;
    public String g;

    @Override // com.braintreepayments.api.b2
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("correlationId", this.c);
        jSONObject.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.e);
        if ("single-payment".equalsIgnoreCase(this.g)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("validate", false);
            jSONObject.put("options", jSONObject2);
        }
        Iterator<String> itKeys = this.d.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, this.d.get(next));
        }
        Object obj = this.f;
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
