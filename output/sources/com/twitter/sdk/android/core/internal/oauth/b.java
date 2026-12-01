package com.twitter.sdk.android.core.internal.oauth;

import com.google.android.play.core.splitinstall.internal.g;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import java.security.SecureRandom;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SecureRandom f49096c = new SecureRandom();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TwitterAuthConfig f49097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TwitterAuthToken f49098b;

    public b(TwitterAuthConfig twitterAuthConfig, TwitterAuthToken twitterAuthToken, String str, String str2, String str3, HashMap map) {
        this.f49097a = twitterAuthConfig;
        this.f49098b = twitterAuthToken;
    }

    public static void a(StringBuilder sb2, String str, String str2) {
        if (str2 != null) {
            sb2.append(' ');
            sb2.append(g.b(str));
            sb2.append("=\"");
            sb2.append(g.b(str2));
            sb2.append("\",");
        }
    }

    public final String b() {
        TwitterAuthToken twitterAuthToken = this.f49098b;
        return g.d(this.f49097a.getConsumerSecret()) + '&' + g.d(twitterAuthToken != null ? twitterAuthToken.secret : null);
    }
}
