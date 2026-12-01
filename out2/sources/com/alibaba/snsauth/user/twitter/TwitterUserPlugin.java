package com.alibaba.snsauth.user.twitter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.twitter.bean.TwitterUserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.g;
import com.twitter.sdk.android.core.h;
import com.twitter.sdk.android.core.i;
import com.twitter.sdk.android.core.identity.TwitterLoginButton;
import com.twitter.sdk.android.core.identity.k;
import com.twitter.sdk.android.core.j;
import com.twitter.sdk.android.core.models.User;
import com.twitter.sdk.android.core.n;
import com.twitter.sdk.android.core.p;
import com.twitter.sdk.android.core.services.AccountService;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TwitterUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "TwitterUserPlugin";
    volatile k authClient;
    private d getUserInfoCallback = new c();
    private Activity mActivity;
    private im.a mSnsAuthCallback;

    public class a extends com.twitter.sdk.android.core.c<p> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.alibaba.snsauth.user.twitter.TwitterUserPlugin$a$a, reason: collision with other inner class name */
        public class C0014a extends com.twitter.sdk.android.core.c<User> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ TwitterAuthToken a;

            public C0014a(TwitterAuthToken twitterAuthToken) {
                this.a = twitterAuthToken;
            }

            public final void c(TwitterException twitterException) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-234258946")) {
                    iSurgeon.surgeon$dispatch("-234258946", new Object[]{this, twitterException});
                    return;
                }
                twitterException.printStackTrace();
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_TOKEN_FAILED;
                snsAuthErrorInfo.err_msg = InitSecurityBridge.BLANK_STRING;
                TwitterUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
            }

            public final void d(g gVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1978564266")) {
                    iSurgeon.surgeon$dispatch("-1978564266", new Object[]{this, gVar});
                } else {
                    TwitterUserPlugin twitterUserPlugin = TwitterUserPlugin.this;
                    twitterUserPlugin.getUserInfo(this.a, (User) gVar.a, twitterUserPlugin.getUserInfoCallback);
                }
            }
        }

        public a() {
        }

        public final void c(TwitterException twitterException) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1027829909")) {
                iSurgeon.surgeon$dispatch("-1027829909", new Object[]{this, twitterException});
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_TOKEN_FAILED;
            snsAuthErrorInfo.err_msg = InitSecurityBridge.BLANK_STRING;
            TwitterUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        public final void d(g gVar) {
            j jVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1700398851")) {
                iSurgeon.surgeon$dispatch("1700398851", new Object[]{this, gVar});
                return;
            }
            TwitterAuthToken twitterAuthToken = ((h) n.b().a.b()).a;
            n nVarB = n.b();
            p pVarB = nVarB.a.b();
            if (pVarB == null) {
                if (nVarB.f == null) {
                    synchronized (nVarB) {
                        if (nVarB.f == null) {
                            nVarB.f = new j();
                        }
                    }
                }
                jVar = nVarB.f;
            } else {
                ConcurrentHashMap concurrentHashMap = nVarB.e;
                if (!concurrentHashMap.containsKey(pVarB)) {
                    TwitterAuthConfig twitterAuthConfig = n.b().d;
                    x.a aVar = new x.a();
                    aVar.a(new us1.d(pVarB, twitterAuthConfig));
                    concurrentHashMap.putIfAbsent(pVarB, new j(new x(aVar), new ts1.g()));
                }
                jVar = (j) concurrentHashMap.get(pVarB);
            }
            ConcurrentHashMap concurrentHashMap2 = jVar.a;
            if (!concurrentHashMap2.contains(AccountService.class)) {
                concurrentHashMap2.putIfAbsent(AccountService.class, jVar.b.b(AccountService.class));
            }
            AccountService accountService = (AccountService) concurrentHashMap2.get(AccountService.class);
            Boolean bool = Boolean.FALSE;
            accountService.verifyCredentials(bool, bool, Boolean.TRUE).s(new C0014a(twitterAuthToken));
        }
    }

    public class b extends com.twitter.sdk.android.core.c<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        public final void c(TwitterException twitterException) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-926917942")) {
                iSurgeon.surgeon$dispatch("-926917942", new Object[]{this, twitterException});
            } else {
                Toast.makeText(this.a, twitterException.getMessage(), 0).show();
            }
        }

        public final void d(g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1459858722")) {
                iSurgeon.surgeon$dispatch("1459858722", new Object[]{this, gVar});
            } else {
                Toast.makeText(this.a, (CharSequence) gVar.a, 0).show();
            }
        }
    }

    public class c implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-754035227")) {
                iSurgeon.surgeon$dispatch("-754035227", new Object[]{this, Integer.valueOf(i), str});
                return;
            }
            tm.a.b(TwitterUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed err_code: " + i + " err_msg: " + str);
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_USER_INFO_FAILED;
            snsAuthErrorInfo.err_msg = "get user info failed";
            TwitterUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        public final void b(TwitterUserInfo twitterUserInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1702591166")) {
                iSurgeon.surgeon$dispatch("-1702591166", new Object[]{this, twitterUserInfo});
                return;
            }
            tm.a.b(TwitterUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoSuccess userInfo: " + twitterUserInfo);
            TwitterUserPlugin.this.onSnsAuthSuccessCallback(twitterUserInfo);
        }
    }

    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserInfo(TwitterAuthToken twitterAuthToken, User user, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459681608")) {
            iSurgeon.surgeon$dispatch("1459681608", new Object[]{this, twitterAuthToken, user, dVar});
            return;
        }
        String str = TAG;
        tm.a.b(str, "getUserInfo begin");
        tm.a.b(str, "getUserInfo accessToken: " + twitterAuthToken + " callback: " + dVar);
        if (twitterAuthToken == null || InitSecurityBridge.BLANK_STRING.equals(twitterAuthToken.token) || user == null) {
            if (dVar != null) {
                ((c) dVar).a(1001, "accessToken is null");
                return;
            }
            return;
        }
        try {
            TwitterUserInfo twitterUserInfo = new TwitterUserInfo();
            twitterUserInfo.from = "twitter";
            twitterUserInfo.accessToken = twitterAuthToken.token;
            twitterUserInfo.snsTokenSecret = twitterAuthToken.secret;
            twitterUserInfo.email = user.email;
            twitterUserInfo.userId = user.idStr;
            twitterUserInfo.picture = user.profileImageUrl;
            twitterUserInfo.locale = user.location;
            twitterUserInfo.link = user.url;
            tm.a.b(str, "getUserInfo get user info success transform UserInfo: " + twitterUserInfo);
            if (dVar != null) {
                ((c) dVar).b(twitterUserInfo);
            }
        } catch (Exception e) {
            tm.b.c("TwitterUserPlugin_getUserInfo", e);
            tm.a.b(TAG, "getUserInfo get user info failed exception: " + e);
            if (dVar != null) {
                ((c) dVar).a(SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH, "exception");
            }
        }
        tm.a.b(TAG, "getUserInfo end");
    }

    private void onSnsAuthCancelCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511318490")) {
            iSurgeon.surgeon$dispatch("-1511318490", new Object[]{this});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).a("twitter");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662290913")) {
            iSurgeon.surgeon$dispatch("1662290913", new Object[]{this, snsAuthErrorInfo});
            return;
        }
        snsAuthErrorInfo.from = "twitter";
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).b(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(TwitterUserInfo twitterUserInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497315655")) {
            iSurgeon.surgeon$dispatch("497315655", new Object[]{this, twitterUserInfo});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).c(twitterUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    private static void requestEmailAddress(Context context, p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470368420")) {
            iSurgeon.surgeon$dispatch("1470368420", new Object[]{context, pVar});
            return;
        }
        k kVar = new k();
        b bVar = new b(context);
        ConcurrentHashMap concurrentHashMap = kVar.a.e;
        if (!concurrentHashMap.containsKey(pVar)) {
            TwitterAuthConfig twitterAuthConfig = n.b().d;
            if (pVar == null) {
                throw new IllegalArgumentException("Session must not be null.");
            }
            x.a aVar = new x.a();
            aVar.a(new us1.d(pVar, twitterAuthConfig));
            concurrentHashMap.putIfAbsent(pVar, new j(new x(aVar), new ts1.g()));
        }
        j jVar = (j) concurrentHashMap.get(pVar);
        ConcurrentHashMap concurrentHashMap2 = jVar.a;
        if (!concurrentHashMap2.contains(AccountService.class)) {
            concurrentHashMap2.putIfAbsent(AccountService.class, jVar.b.b(AccountService.class));
        }
        AccountService accountService = (AccountService) concurrentHashMap2.get(AccountService.class);
        Boolean bool = Boolean.FALSE;
        accountService.verifyCredentials(bool, bool, Boolean.TRUE).s(new com.twitter.sdk.android.core.identity.j(bVar));
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1279473326") ? (String) iSurgeon.surgeon$dispatch("1279473326", new Object[]{this}) : "twitter";
    }

    public k getTwitterAuthClient() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052532223")) {
            return (k) iSurgeon.surgeon$dispatch("2052532223", new Object[]{this});
        }
        if (this.authClient == null) {
            synchronized (TwitterLoginButton.class) {
                try {
                    if (this.authClient == null) {
                        this.authClient = new k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.authClient;
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760948140")) {
            iSurgeon.surgeon$dispatch("-1760948140", new Object[]{this, context});
            return;
        }
        super.initialize(context);
        TwitterAuthConfig twitterAuthConfig = new TwitterAuthConfig(gm.c.a("twitterAuthKey"), gm.c.a("twitterAuthSecret"));
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        i.c(new com.twitter.sdk.android.core.k(context.getApplicationContext(), twitterAuthConfig));
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363433670")) {
            iSurgeon.surgeon$dispatch("-363433670", new Object[]{this});
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400895862")) {
            iSurgeon.surgeon$dispatch("400895862", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == getTwitterAuthClient().d.getRequestCode()) {
            if (i2 == 0) {
                onSnsAuthCancelCallback();
            }
            getTwitterAuthClient().b(i, i2, intent);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, im.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369402989")) {
            iSurgeon.surgeon$dispatch("-1369402989", new Object[]{this, activity, aVar});
            return;
        }
        try {
            tm.a.b(TAG, "snsAuthLogin activity: " + activity + ", callback: " + aVar);
            if (activity != null) {
                this.mActivity = activity;
                this.mSnsAuthCallback = aVar;
                getTwitterAuthClient().a(activity, new a());
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL;
                snsAuthErrorInfo.err_msg = "snsAuthLogin activity is null";
                onSnsAuthFailedCallback(snsAuthErrorInfo);
            }
        } catch (Exception e) {
            tm.b.c("TwitterUserPlugin_snsAuthLogin", e);
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.TWITTER_AUTH_FAILED_INITIALIZE_FAILED;
            snsAuthErrorInfo2.err_msg = "Twitter login or register failed";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
        }
    }
}
