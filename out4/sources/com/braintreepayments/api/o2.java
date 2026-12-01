package com.braintreepayments.api;

import com.huawei.hms.actions.SearchIntents;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o2 {
    public final z a;
    public final l b;

    public class a implements f1 {
        public final /* synthetic */ a3 a;

        public a(a3 a3Var) {
            this.a = a3Var;
        }

        @Override // com.braintreepayments.api.f1
        public final void b(String str, Exception exc) {
            a3 a3Var = this.a;
            if (str == null) {
                a3Var.a(null, exc);
                return;
            }
            try {
                a3Var.a(VenmoAccountNonce.fromJSON(new JSONObject(str).getJSONObject("data").getJSONObject("node")), null);
            } catch (JSONException e) {
                a3Var.a(null, e);
            }
        }
    }

    public o2(z zVar, l lVar) {
        this.a = zVar;
        this.b = lVar;
    }

    public final void a(String str, a3 a3Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SearchIntents.EXTRA_QUERY, "query PaymentContext($id: ID!) { node(id: $id) { ... on VenmoPaymentContext { paymentMethodId userName payerInfo { firstName lastName phoneNumber email externalId userName shippingAddress { fullName addressLine1 addressLine2 adminArea1 adminArea2 postalCode countryCode } billingAddress { fullName addressLine1 addressLine2 adminArea1 adminArea2 postalCode countryCode } } } } }");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ProtocolConst.KEY_ID, str);
            jSONObject.put("variables", jSONObject2);
            z zVar = this.a;
            zVar.b(new s(zVar, new a(a3Var), jSONObject.toString()));
        } catch (JSONException e) {
            a3Var.a(null, e);
        }
    }
}
