package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import com.twitter.sdk.android.core.TwitterAuthConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public final int a;
    public final TwitterAuthConfig b;
    public final k.b c;

    public a(TwitterAuthConfig twitterAuthConfig, k.b bVar, int i) {
        this.b = twitterAuthConfig;
        this.c = bVar;
        this.a = i;
    }

    public abstract boolean a(Activity activity);
}
