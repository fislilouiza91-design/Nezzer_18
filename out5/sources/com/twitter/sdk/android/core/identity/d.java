package com.twitter.sdk.android.core.identity;

import android.content.Intent;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.internal.oauth.OAuthResponse;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends com.twitter.sdk.android.core.c<OAuthResponse> {
    public final /* synthetic */ e a;

    public d(e eVar) {
        this.a = eVar;
    }

    @Override // com.twitter.sdk.android.core.c
    public final void c(TwitterException twitterException) {
        com.twitter.sdk.android.core.i.b().getClass();
        this.a.a(1, new TwitterAuthException("Failed to get access token"));
    }

    @Override // com.twitter.sdk.android.core.c
    public final void d(com.twitter.sdk.android.core.g gVar) {
        Intent intent = new Intent();
        OAuthResponse oAuthResponse = (OAuthResponse) gVar.a;
        intent.putExtra("screen_name", oAuthResponse.userName);
        intent.putExtra(UTDataCollectorNodeColumn.USER_ID, oAuthResponse.userId);
        intent.putExtra("tk", oAuthResponse.authToken.token);
        intent.putExtra("ts", oAuthResponse.authToken.secret);
        this.a.a.onComplete(-1, intent);
    }
}
