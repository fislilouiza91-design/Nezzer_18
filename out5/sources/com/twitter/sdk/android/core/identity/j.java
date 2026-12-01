package com.twitter.sdk.android.core.identity;

import com.alibaba.snsauth.user.twitter.TwitterUserPlugin;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.models.User;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j extends com.twitter.sdk.android.core.c<User> {
    public final /* synthetic */ TwitterUserPlugin.b a;

    public j(TwitterUserPlugin.b bVar) {
        this.a = bVar;
    }

    @Override // com.twitter.sdk.android.core.c
    public final void c(TwitterException twitterException) {
        this.a.c(twitterException);
    }

    @Override // com.twitter.sdk.android.core.c
    public final void d(com.twitter.sdk.android.core.g gVar) {
        this.a.d(new com.twitter.sdk.android.core.g(((User) gVar.a).email));
    }
}
