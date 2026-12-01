package com.twitter.sdk.android.core;

import retrofit2.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c<T> implements retrofit2.d<T> {
    @Override // retrofit2.d
    public final void a(retrofit2.b<T> bVar, Throwable th) {
        c(new TwitterException("Request Failure", th));
    }

    @Override // retrofit2.d
    public final void b(retrofit2.b<T> bVar, z<T> zVar) {
        if (zVar.a.h()) {
            d(new g(zVar.b));
        } else {
            c(new TwitterApiException(zVar));
        }
    }

    public abstract void c(TwitterException twitterException);

    public abstract void d(g gVar);
}
