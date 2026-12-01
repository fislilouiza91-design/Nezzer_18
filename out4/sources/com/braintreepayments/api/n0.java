package com.braintreepayments.api;

import android.util.Base64;
import androidx.annotation.RestrictTo;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class n0 extends n {

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    public static final class a {
        public static final void a(String str) {
            for (String str2 : kotlin.text.w.M(str, new String[]{ContainerUtils.FIELD_DELIMITER}, 0, 6)) {
                if (kotlin.text.w.u(str2, "customer_id=", false)) {
                    List listM = kotlin.text.w.M(str2, new String[]{"="}, 0, 6);
                    if (listM.size() > 1) {
                        return;
                    }
                }
            }
        }
    }

    public n0(@NotNull String str) throws InvalidArgumentException {
        super(str);
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            kotlin.jvm.internal.i.e(bArrDecode, "decode(clientTokenString, Base64.DEFAULT)");
            JSONObject jSONObject = new JSONObject(new String(bArrDecode, kotlin.text.d.b));
            String string = jSONObject.getString("configUrl");
            kotlin.jvm.internal.i.e(string, "jsonObject.getString(CONFIG_URL_KEY)");
            this.b = string;
            String string2 = jSONObject.getString("authorizationFingerprint");
            kotlin.jvm.internal.i.e(string2, "jsonObject.getString(AUT…RIZATION_FINGERPRINT_KEY)");
            this.d = string2;
            this.c = string2;
            a.a(string2);
        } catch (NullPointerException unused) {
            throw new InvalidArgumentException("Client token was invalid");
        } catch (JSONException unused2) {
            throw new InvalidArgumentException("Client token was invalid");
        }
    }

    @Override // com.braintreepayments.api.n
    @NotNull
    public final String a() {
        return this.c;
    }

    @Override // com.braintreepayments.api.n
    @NotNull
    public final String b() {
        return this.b;
    }
}
