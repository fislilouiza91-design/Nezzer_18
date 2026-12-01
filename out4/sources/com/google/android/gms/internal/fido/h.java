package com.google.android.gms.internal.fido;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    public static String a(TwitterAuthConfig twitterAuthConfig, TwitterAuthToken twitterAuthToken, String str, String str2, String str3, HashMap map) {
        String strBase64;
        String str4;
        com.twitter.sdk.android.core.internal.oauth.b bVar = new com.twitter.sdk.android.core.internal.oauth.b(twitterAuthConfig, twitterAuthToken, str, str2, str3, map);
        String str5 = String.valueOf(System.nanoTime()) + String.valueOf(Math.abs(com.twitter.sdk.android.core.internal.oauth.b.c.nextLong()));
        String string = Long.toString(System.currentTimeMillis() / 1000);
        URI uriCreate = URI.create(str3);
        TreeMap treeMapA = com.google.android.play.core.splitinstall.internal.g.a(uriCreate.getRawQuery(), true);
        if (map != null) {
            treeMapA.putAll(map);
        }
        if (str != null) {
            treeMapA.put("oauth_callback", str);
        }
        treeMapA.put("oauth_consumer_key", twitterAuthConfig.getConsumerKey());
        treeMapA.put("oauth_nonce", str5);
        treeMapA.put("oauth_signature_method", "HMAC-SHA1");
        treeMapA.put("oauth_timestamp", string);
        if (twitterAuthToken != null && (str4 = twitterAuthToken.token) != null) {
            treeMapA.put("oauth_token", str4);
        }
        treeMapA.put("oauth_version", "1.0");
        String str6 = uriCreate.getScheme() + "://" + uriCreate.getHost() + uriCreate.getPath();
        StringBuilder sb = new StringBuilder();
        sb.append(str2.toUpperCase(Locale.ENGLISH));
        sb.append('&');
        sb.append(com.google.android.play.core.splitinstall.internal.g.b(str6));
        sb.append('&');
        StringBuilder sb2 = new StringBuilder();
        int size = treeMapA.size();
        int i = 0;
        for (Map.Entry entry : treeMapA.entrySet()) {
            sb2.append(com.google.android.play.core.splitinstall.internal.g.b(com.google.android.play.core.splitinstall.internal.g.b((String) entry.getKey())));
            sb2.append("%3D");
            sb2.append(com.google.android.play.core.splitinstall.internal.g.b(com.google.android.play.core.splitinstall.internal.g.b((String) entry.getValue())));
            int i2 = i + 1;
            int i3 = size;
            if (i2 < size) {
                sb2.append("%26");
            }
            size = i3;
            i = i2;
        }
        sb.append(sb2.toString());
        String string2 = sb.toString();
        try {
            String strB = bVar.b();
            byte[] bytes = string2.getBytes("UTF8");
            SecretKeySpec secretKeySpec = new SecretKeySpec(strB.getBytes("UTF8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            byte[] bArrDoFinal = mac.doFinal(bytes);
            strBase64 = ByteString.of(bArrDoFinal, 0, bArrDoFinal.length).base64();
        } catch (UnsupportedEncodingException unused) {
            com.twitter.sdk.android.core.i.b().getClass();
            strBase64 = "";
        } catch (InvalidKeyException unused2) {
            com.twitter.sdk.android.core.i.b().getClass();
            strBase64 = "";
        } catch (NoSuchAlgorithmException unused3) {
            com.twitter.sdk.android.core.i.b().getClass();
            strBase64 = "";
        }
        StringBuilder sb3 = new StringBuilder("OAuth");
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_callback", str);
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_consumer_key", twitterAuthConfig.getConsumerKey());
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_nonce", str5);
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_signature", strBase64);
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_signature_method", "HMAC-SHA1");
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_timestamp", string);
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_token", twitterAuthToken != null ? twitterAuthToken.token : null);
        com.twitter.sdk.android.core.internal.oauth.b.a(sb3, "oauth_version", "1.0");
        return sb3.substring(0, sb3.length() - 1);
    }

    public static g b(AbstractSafeParcelable abstractSafeParcelable) {
        return new g(abstractSafeParcelable.getClass().getSimpleName());
    }

    public static /* synthetic */ boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
