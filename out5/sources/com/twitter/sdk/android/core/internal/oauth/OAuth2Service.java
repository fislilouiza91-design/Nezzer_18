package com.twitter.sdk.android.core.internal.oauth;

import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.n;
import okio.ByteString;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import ts1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class OAuth2Service extends f {
    public final OAuth2Api d;

    public interface OAuth2Api {
        @FormUrlEncoded
        @Headers({"Content-Type: application/x-www-form-urlencoded;charset=UTF-8"})
        @POST("/oauth2/token")
        retrofit2.b<OAuth2Token> getAppAuthToken(@Header("Authorization") String str, @Field("grant_type") String str2);

        @POST("/1.1/guest/activate.json")
        retrofit2.b<a> getGuestToken(@Header("Authorization") String str);
    }

    public OAuth2Service(n nVar, g gVar) {
        super(nVar, gVar);
        this.d = (OAuth2Api) this.c.b(OAuth2Api.class);
    }

    public final void a(com.twitter.sdk.android.core.e.a aVar) {
        d dVar = new d(this, aVar);
        TwitterAuthConfig twitterAuthConfig = this.a.d;
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(com.google.android.play.core.splitinstall.internal.g.b(twitterAuthConfig.getConsumerKey()) + ":" + com.google.android.play.core.splitinstall.internal.g.b(twitterAuthConfig.getConsumerSecret()));
        StringBuilder sb = new StringBuilder("Basic ");
        sb.append(byteStringEncodeUtf8.base64());
        this.d.getAppAuthToken(sb.toString(), "client_credentials").s(dVar);
    }
}
