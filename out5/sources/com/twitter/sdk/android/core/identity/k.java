package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.n;
import com.twitter.sdk.android.core.p;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {
    public final n a;
    public final com.twitter.sdk.android.core.identity.b b;
    public final com.twitter.sdk.android.core.f c;
    public final TwitterAuthConfig d;

    public static class a {
        public static final com.twitter.sdk.android.core.identity.b a;

        static {
            com.twitter.sdk.android.core.identity.b bVar = new com.twitter.sdk.android.core.identity.b();
            bVar.a = new AtomicReference(null);
            a = bVar;
        }
    }

    public static class b extends com.twitter.sdk.android.core.c<p> {
        public final com.twitter.sdk.android.core.f a;
        public final com.twitter.sdk.android.core.c<p> b;

        public b(com.twitter.sdk.android.core.f fVar, com.twitter.sdk.android.core.c cVar) {
            this.a = fVar;
            this.b = cVar;
        }

        @Override // com.twitter.sdk.android.core.c
        public final void c(TwitterException twitterException) {
            com.twitter.sdk.android.core.i.b().getClass();
            this.b.c(twitterException);
        }

        @Override // com.twitter.sdk.android.core.c
        public final void d(com.twitter.sdk.android.core.g gVar) {
            com.twitter.sdk.android.core.i.b().getClass();
            p pVar = (p) gVar.a;
            com.twitter.sdk.android.core.f fVar = this.a;
            if (pVar == null) {
                fVar.getClass();
                throw new IllegalArgumentException("Session must not be null!");
            }
            fVar.d();
            fVar.c(pVar.b, pVar, true);
            this.b.d(gVar);
        }
    }

    public k() {
        n nVarB = n.b();
        TwitterAuthConfig twitterAuthConfig = n.b().d;
        com.twitter.sdk.android.core.f fVar = n.b().a;
        com.twitter.sdk.android.core.identity.b bVar = a.a;
        this.a = nVarB;
        this.b = bVar;
        this.d = twitterAuthConfig;
        this.c = fVar;
    }

    public final void a(Activity activity, com.twitter.sdk.android.core.c<p> cVar) {
        boolean zA;
        if (activity == null) {
            throw new IllegalArgumentException("Activity must not be null.");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback must not be null.");
        }
        if (activity.isFinishing()) {
            com.twitter.sdk.android.core.i.b().getClass();
            return;
        }
        b bVar = new b(this.c, cVar);
        PackageManager packageManager = activity.getPackageManager();
        boolean zB = i.b(packageManager, "com.twitter.android", "3082025d308201c6a00302010202044bd76cce300d06092a864886f70d01010505003073310b3009060355040613025553310b3009060355040813024341311630140603550407130d53616e204672616e636973636f31163014060355040a130d547769747465722c20496e632e310f300d060355040b13064d6f62696c65311630140603550403130d4c656c616e6420526563686973301e170d3130303432373233303133345a170d3438303832353233303133345a3073310b3009060355040613025553310b3009060355040813024341311630140603550407130d53616e204672616e636973636f31163014060355040a130d547769747465722c20496e632e310f300d060355040b13064d6f62696c65311630140603550403130d4c656c616e642052656368697330819f300d06092a864886f70d010101050003818d003081890281810086233c2e51c62232d49cc932e470713d63a6a1106b38f9e442e01bc79ca4f95c72b2cb3f1369ef7dea6036bff7c4b2828cb3787e7657ad83986751ced5b131fcc6f413efb7334e32ed9787f9e9a249ae108fa66009ac7a7932c25d37e1e07d4f9f66aa494c270dbac87d261c9668d321c2fba4ef2800e46671a597ff2eac5d7f0203010001300d06092a864886f70d0101050500038181003e1f01cb6ea8be8d2cecef5cd2a64c97ba8728aa5f08f8275d00508d64d139b6a72c5716b40a040df0eeeda04de9361107e123ee8d3dc05e70c8a355f46dbadf1235443b0b214c57211afd4edd147451c443d49498d2a7ff27e45a99c39b9e47429a1dae843ba233bf8ca81296dbe1dc5c5434514d995b0279246809392a219b");
        com.twitter.sdk.android.core.identity.b bVar2 = this.b;
        TwitterAuthConfig twitterAuthConfig = this.d;
        if (zB || i.b(packageManager, "com.twitter.android.beta", "308203523082023aa00302010202044fd0006b300d06092a864886f70d0101050500306b310b3009060355040613025553310b3009060355040813024341311630140603550407130d53616e204672616e636973636f3110300e060355040a130754776974746572310f300d060355040b13064d6f62696c65311430120603550403130b4a6f6e617468616e204c65301e170d3132303630373031313431395a170d3339313032343031313431395a306b310b3009060355040613025553310b3009060355040813024341311630140603550407130d53616e204672616e636973636f3110300e060355040a130754776974746572310f300d060355040b13064d6f62696c65311430120603550403130b4a6f6e617468616e204c6530820122300d06092a864886f70d01010105000382010f003082010a028201010089e6cbdfed4288a9c0a215d33d4fa978a5bdd20be426ef4b497d358a9fd1c6efec9684f059f6955e60e5fda1b5910bb2d097e7421a78f9c81e95cd8ef3bf50add7f8d9f073c0478736a6c7fd38c5871559783a76420d37f3f874f2114ec02532e85587791d24037485b1b95ec8cbc75b52042867988b51c7c3589d5b5972fd20a2e8a7c9ced986873f5008a418b2921daa7cfb78afc174eecdb8a79dc0961bea9740d09c4656ac9b8c86263a788e35af1d4a3f86ce053a1aefb5369def91614a390219f896f378712376baa05934a341798950e229f4f735b86004952b259f23cc9fc3b8c1bc8171984884dc92940e91f2e9a78a84a78f0c2946b7e37bbf3b9b0203010001300d06092a864886f70d010105050003820101001cf15250365e66cc87bb5054de1661266cf87907841016b20dfa1f9f59842020cbc33f9b4d41717db0428d11696a0bade6a4950a48cc4fa8ae56c850647379a5c2d977436b644162c453dd36b7745ccb9ff0b5fc070125024de73dab6dcda5c69372e978a49865f569927199ed0f61d7cbee1839079a7da2e83f8c90f7421a8c81b3f17f1cc05d52aedac9acd6e092ffd9ad572960e779a5b91a78e1aeb2b3c7b24464bd223c745e40abd74fc586310809520d183443fcca3c6ade3be458afedbd3325df9c0e552636e35bb55b240eb8c0ba3973c4fb81213f22363be2d70e85014650c2f4fc679747a7ec31ea7b08da7dd9b9ba279a7fbbc1bd440fbe831bf4")) {
            com.twitter.sdk.android.core.i.b().getClass();
            zA = bVar2.a(activity, new i(twitterAuthConfig, bVar, twitterAuthConfig.getRequestCode()));
        } else {
            zA = false;
        }
        if (zA) {
            return;
        }
        com.twitter.sdk.android.core.i.b().getClass();
        if (bVar2.a(activity, new f(twitterAuthConfig, bVar, twitterAuthConfig.getRequestCode()))) {
            return;
        }
        bVar.c(new TwitterAuthException("Authorize failed."));
    }

    public final void b(int i, int i2, Intent intent) {
        com.twitter.sdk.android.core.i.b().getClass();
        com.twitter.sdk.android.core.identity.b bVar = this.b;
        if (((AtomicReference) bVar.a).get() == null) {
            com.twitter.sdk.android.core.i.b().getClass();
            return;
        }
        AtomicReference atomicReference = (AtomicReference) bVar.a;
        com.twitter.sdk.android.core.identity.a aVar = (com.twitter.sdk.android.core.identity.a) atomicReference.get();
        if (aVar == null || aVar.a != i) {
            return;
        }
        b bVar2 = aVar.c;
        if (i2 == -1) {
            String stringExtra = intent.getStringExtra("tk");
            String stringExtra2 = intent.getStringExtra("ts");
            bVar2.d(new com.twitter.sdk.android.core.g(new p(new TwitterAuthToken(stringExtra, stringExtra2), intent.getStringExtra("screen_name"), intent.getLongExtra(UTDataCollectorNodeColumn.USER_ID, 0L))));
        } else if (intent == null || !intent.hasExtra("auth_error")) {
            bVar2.c(new TwitterAuthException("Authorize failed."));
        } else {
            bVar2.c((TwitterAuthException) intent.getSerializableExtra("auth_error"));
        }
        atomicReference.set(null);
    }
}
