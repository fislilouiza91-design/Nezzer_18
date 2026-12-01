package androidx.credentials;

import android.os.Bundle;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.huawei.hms.support.feature.result.CommonConstant;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f2610e;

    public h(String requestJson) {
        kotlin.jvm.internal.i.f(requestJson, "requestJson");
        try {
            JSONObject jSONObject = new JSONObject(requestJson).getJSONObject(DictionaryKeys.V2_USER);
            String userName = jSONObject.getString("name");
            String string = jSONObject.isNull(CommonConstant.KEY_DISPLAY_NAME) ? null : jSONObject.getString(CommonConstant.KEY_DISPLAY_NAME);
            kotlin.jvm.internal.i.e(userName, "userName");
            b.a aVar = new b.a(userName, string);
            Bundle bundleA = e.a("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST", "androidx.credentials.BUNDLE_KEY_REQUEST_JSON", requestJson);
            bundleA.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST");
            bundle.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", requestJson);
            bundle.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
            super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundleA, bundle, aVar);
            this.f2610e = requestJson;
            if (requestJson.length() != 0) {
                try {
                    new JSONObject(requestJson);
                    return;
                } catch (Exception unused) {
                }
            }
            throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
        } catch (Exception unused2) {
            throw new IllegalArgumentException("user.name must be defined in requestJson");
        }
    }
}
