package com.facebook;

import android.os.Bundle;
import com.facebook.internal.p0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Date;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements p0.a {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ String b;

    public a(Bundle bundle, String str) {
        this.a = bundle;
        this.b = str;
    }

    @Override // com.facebook.internal.p0.a
    public final void a(@Nullable JSONObject jSONObject) {
        String string;
        if (jSONObject == null) {
            string = null;
        } else {
            try {
                string = jSONObject.getString(ProtocolConst.KEY_ID);
            } catch (Exception unused) {
                new FacebookException("Unable to generate access token due to missing user id");
                throw null;
            }
        }
        if (string == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Bundle bundle = this.a;
        bundle.putString(AccessToken.USER_ID_KEY, string);
        AccessToken.Companion companion = AccessToken.INSTANCE;
        AccessTokenSource accessTokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
        Date date = new Date();
        String str = this.b;
        companion.getClass();
        AccessToken.Companion.a(bundle, accessTokenSource, date, str);
        throw null;
    }

    @Override // com.facebook.internal.p0.a
    public final void b(@Nullable FacebookException facebookException) {
        throw null;
    }
}
