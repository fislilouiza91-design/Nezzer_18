package com.braintreepayments.api;

import com.taobao.accs.flowcontrol.FlowControl;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 implements g1 {

    @NotNull
    public final q a = new q();

    @Override // com.braintreepayments.api.g1
    @NotNull
    public final String a(int i, @NotNull HttpURLConnection httpURLConnection) throws Exception {
        JSONArray jSONArray;
        JSONObject jSONObject;
        String strA = this.a.a(i, httpURLConnection);
        JSONArray jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("errors");
        if (jSONArrayOptJSONArray == null) {
            kotlin.jvm.internal.i.e(strA, "response");
            return strA;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("extensions");
            String strA2 = i1.a("message", "An Unexpected Exception Occurred", jSONObject2);
            if (jSONObjectOptJSONObject == null) {
                throw new UnexpectedException(strA2);
            }
            String strA3 = i1.a("legacyCode", "", jSONObjectOptJSONObject);
            String strA4 = i1.a("errorType", "", jSONObjectOptJSONObject);
            if (kotlin.jvm.internal.i.a(strA3, "50000")) {
                throw new AuthorizationException(jSONObject2.getString("message"));
            }
            if (!kotlin.jvm.internal.i.a(strA4, "user_error")) {
                throw new UnexpectedException(strA2);
            }
        }
        ErrorWithResponse.INSTANCE.getClass();
        String string = null;
        ErrorWithResponse errorWithResponse = new ErrorWithResponse((DefaultConstructorMarker) null);
        errorWithResponse._originalResponse = strA;
        errorWithResponse.setStatusCode$BraintreeCore_release(FlowControl.STATUS_FLOW_CTRL_BRUSH);
        if (strA != null) {
            try {
                jSONArray = new JSONObject(strA).getJSONArray("errors");
            } catch (JSONException unused) {
                errorWithResponse._message = "Parsing error response failed";
                errorWithResponse.setFieldErrors$BraintreeCore_release(new ArrayList());
                throw errorWithResponse;
            }
        } else {
            jSONArray = null;
        }
        BraintreeError.INSTANCE.getClass();
        errorWithResponse.setFieldErrors$BraintreeCore_release(BraintreeError.Companion.b(jSONArray));
        List<BraintreeError> fieldErrors = errorWithResponse.getFieldErrors();
        if (!(fieldErrors != null ? fieldErrors.isEmpty() : true)) {
            errorWithResponse._message = "Input is invalid.";
            throw errorWithResponse;
        }
        if (jSONArray != null && (jSONObject = jSONArray.getJSONObject(0)) != null) {
            string = jSONObject.getString("message");
        }
        errorWithResponse._message = string;
        throw errorWithResponse;
    }
}
