package com.twitter.sdk.android.core;

import com.twitter.sdk.android.core.internal.oauth.GuestAuthToken;
import com.twitter.sdk.android.core.internal.oauth.OAuth2Service;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public final OAuth2Service a;
    public final f b;

    public class a extends c<GuestAuthToken> {
        public final /* synthetic */ CountDownLatch a;

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // com.twitter.sdk.android.core.c
        public final void c(TwitterException twitterException) {
            e.this.b.a();
            this.a.countDown();
        }

        @Override // com.twitter.sdk.android.core.c
        public final void d(g gVar) {
            f fVar = e.this.b;
            d dVar = new d((GuestAuthToken) gVar.a);
            fVar.d();
            fVar.c(0L, dVar, true);
            this.a.countDown();
        }
    }

    public e(OAuth2Service oAuth2Service, f fVar) {
        this.a = oAuth2Service;
        this.b = fVar;
    }

    public final void a() {
        i.b().getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a.a(new a(countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            this.b.a();
        }
    }
}
