package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import com.twitter.sdk.android.core.TwitterAuthConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TwitterAuthConfig f49072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k.b f49073c;

    public a(TwitterAuthConfig twitterAuthConfig, k.b bVar, int i12) {
        this.f49072b = twitterAuthConfig;
        this.f49073c = bVar;
        this.f49071a = i12;
    }

    public abstract boolean a(Activity activity);
}
