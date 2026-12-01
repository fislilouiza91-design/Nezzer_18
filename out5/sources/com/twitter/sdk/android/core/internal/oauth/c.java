package com.twitter.sdk.android.core.internal.oauth;

import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.g;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import okhttp3.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends com.twitter.sdk.android.core.c<e0> {
    public final /* synthetic */ com.twitter.sdk.android.core.c a;

    public c(com.twitter.sdk.android.core.c cVar) {
        this.a = cVar;
    }

    @Override // com.twitter.sdk.android.core.c
    public final void c(TwitterException twitterException) {
        this.a.c(twitterException);
    }

    @Override // com.twitter.sdk.android.core.c
    public final void d(g gVar) throws Throwable {
        com.twitter.sdk.android.core.c cVar = this.a;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(((e0) gVar.a).n().i0()));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                String string = sb.toString();
                OAuthResponse oAuthResponseB = OAuth1aService.b(string);
                if (oAuthResponseB != null) {
                    cVar.d(new g(oAuthResponseB));
                    return;
                }
                cVar.c(new TwitterAuthException("Failed to parse auth response: " + string));
            } catch (IOException e) {
                cVar.c(new TwitterAuthException(e.getMessage(), e));
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
