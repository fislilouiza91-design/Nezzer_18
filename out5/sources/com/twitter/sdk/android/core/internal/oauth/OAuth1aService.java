package com.twitter.sdk.android.core.internal.oauth;

import android.net.Uri;
import com.google.android.gms.internal.fido.h;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.n;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;
import java.util.TreeMap;
import okhttp3.e0;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ts1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class OAuth1aService extends f {
    public final OAuthApi d;

    public interface OAuthApi {
        @POST("/oauth/access_token")
        retrofit2.b<e0> getAccessToken(@Header("Authorization") String str, @Query("oauth_verifier") String str2);

        @POST("/oauth/request_token")
        retrofit2.b<e0> getTempToken(@Header("Authorization") String str);
    }

    public OAuth1aService(n nVar, g gVar) {
        super(nVar, gVar);
        this.d = (OAuthApi) this.c.b(OAuthApi.class);
    }

    public static OAuthResponse b(String str) {
        TreeMap treeMapA = com.google.android.play.core.splitinstall.internal.g.a(str, false);
        String str2 = (String) treeMapA.get("oauth_token");
        String str3 = (String) treeMapA.get("oauth_token_secret");
        String str4 = (String) treeMapA.get("screen_name");
        long j = treeMapA.containsKey(UTDataCollectorNodeColumn.USER_ID) ? Long.parseLong((String) treeMapA.get(UTDataCollectorNodeColumn.USER_ID)) : 0L;
        if (str2 == null || str3 == null) {
            return null;
        }
        return new OAuthResponse(new TwitterAuthToken(str2, str3), str4, j);
    }

    public final String a(TwitterAuthConfig twitterAuthConfig) {
        Uri.Builder builderBuildUpon = Uri.parse("twittersdk://callback").buildUpon();
        this.a.getClass();
        return builderBuildUpon.appendQueryParameter("version", "0.0.4-beixiang-SNAPSHOT.dev").appendQueryParameter("app", twitterAuthConfig.getConsumerKey()).build().toString();
    }

    public final void c(com.twitter.sdk.android.core.identity.d dVar, TwitterAuthToken twitterAuthToken, String str) {
        this.d.getAccessToken(h.a(this.a.d, twitterAuthToken, (String) null, "POST", "https://api.twitter.com/oauth/access_token", (HashMap) null), str).s(new c(dVar));
    }

    public final void d(com.twitter.sdk.android.core.identity.c cVar) {
        TwitterAuthConfig twitterAuthConfig = this.a.d;
        this.d.getTempToken(h.a(twitterAuthConfig, (TwitterAuthToken) null, a(twitterAuthConfig), "POST", "https://api.twitter.com/oauth/request_token", (HashMap) null)).s(new c(cVar));
    }
}
