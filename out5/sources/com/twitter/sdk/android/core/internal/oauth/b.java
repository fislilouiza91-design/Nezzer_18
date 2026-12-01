package com.twitter.sdk.android.core.internal.oauth;

import com.google.android.play.core.splitinstall.internal.g;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import java.security.SecureRandom;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final SecureRandom c = new SecureRandom();
    public final TwitterAuthConfig a;
    public final TwitterAuthToken b;

    public b(TwitterAuthConfig twitterAuthConfig, TwitterAuthToken twitterAuthToken, String str, String str2, String str3, HashMap map) {
        this.a = twitterAuthConfig;
        this.b = twitterAuthToken;
    }

    public static void a(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            sb.append(' ');
            sb.append(g.b(str));
            sb.append("=\"");
            sb.append(g.b(str2));
            sb.append("\",");
        }
    }

    public final String b() {
        TwitterAuthToken twitterAuthToken = this.b;
        return g.d(this.a.getConsumerSecret()) + '&' + g.d(twitterAuthToken != null ? twitterAuthToken.secret : null);
    }
}
