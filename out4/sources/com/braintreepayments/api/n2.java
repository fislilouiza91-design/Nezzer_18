package com.braintreepayments.api;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n2 implements f1, com.google.android.datatransport.runtime.dagger.internal.b {
    public final Object a;

    @Override // com.braintreepayments.api.f1
    public void b(String str, Exception exc) {
        String string;
        r2.a aVar = (r2.a) this.a;
        if (str == null) {
            aVar.a(null, exc);
            return;
        }
        try {
            string = new JSONObject(str).getJSONObject("data").getJSONObject("createVenmoPaymentContext").getJSONObject("venmoPaymentContext").getString(ProtocolConst.KEY_ID);
        } catch (JSONException unused) {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            aVar.a(null, new BraintreeException("Failed to fetch a Venmo paymentContextId while constructing the requestURL."));
        } else {
            aVar.a(string, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object get() {
        return new th1.u((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.a).a, "com.google.android.datatransport.events", Integer.valueOf(th1.u.d).intValue());
    }
}
