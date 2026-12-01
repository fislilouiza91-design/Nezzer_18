package com.twitter.sdk.android.core.internal.oauth;

import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.g;
import com.twitter.sdk.android.core.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends com.twitter.sdk.android.core.c<OAuth2Token> {
    public final /* synthetic */ com.twitter.sdk.android.core.e.a a;
    public final /* synthetic */ OAuth2Service b;

    public class a extends com.twitter.sdk.android.core.c<com.twitter.sdk.android.core.internal.oauth.a> {
        public final /* synthetic */ OAuth2Token a;

        public a(OAuth2Token oAuth2Token) {
            this.a = oAuth2Token;
        }

        @Override // com.twitter.sdk.android.core.c
        public final void c(TwitterException twitterException) {
            i.b().getClass();
            d.this.a.c(twitterException);
        }

        @Override // com.twitter.sdk.android.core.c
        public final void d(g gVar) {
            OAuth2Token oAuth2Token = this.a;
            String tokenType = oAuth2Token.getTokenType();
            String accessToken = oAuth2Token.getAccessToken();
            ((com.twitter.sdk.android.core.internal.oauth.a) gVar.a).getClass();
            GuestAuthToken guestAuthToken = new GuestAuthToken(tokenType, accessToken, null);
            com.twitter.sdk.android.core.e.a aVar = d.this.a;
            com.twitter.sdk.android.core.f fVar = com.twitter.sdk.android.core.e.this.b;
            com.twitter.sdk.android.core.d dVar = new com.twitter.sdk.android.core.d(guestAuthToken);
            fVar.d();
            fVar.c(0L, dVar, true);
            aVar.a.countDown();
        }
    }

    public d(OAuth2Service oAuth2Service, com.twitter.sdk.android.core.e.a aVar) {
        this.b = oAuth2Service;
        this.a = aVar;
    }

    @Override // com.twitter.sdk.android.core.c
    public final void c(TwitterException twitterException) {
        i.b().getClass();
        this.a.c(twitterException);
    }

    @Override // com.twitter.sdk.android.core.c
    public final void d(g gVar) {
        OAuth2Token oAuth2Token = (OAuth2Token) gVar.a;
        a aVar = new a(oAuth2Token);
        OAuth2Service oAuth2Service = this.b;
        oAuth2Service.getClass();
        oAuth2Service.d.getGuestToken("Bearer " + oAuth2Token.getAccessToken()).s(aVar);
    }
}
