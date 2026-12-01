package com.alibaba.snsauth.user.facebook;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.credentials.e;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.facebook.bean.FacebookUserInfo;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.interf.ISnsConfig;
import com.alibaba.snsauth.user.interf.configs.FacebookConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.facebook.AccessToken;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.g;
import com.facebook.i;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.j;
import com.facebook.login.k;
import com.facebook.login.m;
import com.facebook.login.n;
import com.facebook.p;
import com.facebook.x;
import java.util.Arrays;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FacebookUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String SCOPE_EMAIL = "email";
    private static final String SCOPE_PUBLIC_PROFILE = "public_profile";
    private static final String SCOPE_USER_MESSENGER_CONTACT = "user_messenger_contact";
    private static final String TAG = "FacebookUserPlugin";
    private i callbackManager;
    private g mAccessTokenTracker;
    private Activity mActivity;
    private x mProfileTracker;
    private im.a mSnsAuthCallback;

    public class a extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(AccessToken accessToken, AccessToken accessToken2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1206477798")) {
                iSurgeon.surgeon$dispatch("-1206477798", new Object[]{this, accessToken, accessToken2});
                return;
            }
            tm.a.b(FacebookUserPlugin.TAG, "onCurrentAccessTokenChanged oldAccessToken: " + accessToken + " currentAccessToken: " + accessToken2);
            String string = InitSecurityBridge.BLANK_STRING;
            if (accessToken != null) {
                Date expires = accessToken.getExpires();
                Date lastRefresh = accessToken.getLastRefresh();
                String string2 = expires != null ? expires.toString() : InitSecurityBridge.BLANK_STRING;
                String string3 = lastRefresh != null ? lastRefresh.toString() : InitSecurityBridge.BLANK_STRING;
                String applicationId = accessToken.getApplicationId();
                tm.a.b(FacebookUserPlugin.TAG, "onCurrentAccessTokenChanged oldAccessToken applicationId: " + applicationId);
                tm.a.b(FacebookUserPlugin.TAG, "onCurrentAccessTokenChanged oldAccessToken access_token: " + accessToken.getToken() + " expireDate: " + string2 + " lastRefreshDate: " + string3 + " user_id: " + accessToken.getUserId());
            }
            if (accessToken2 != null) {
                Date expires2 = accessToken2.getExpires();
                Date lastRefresh2 = accessToken2.getLastRefresh();
                String string4 = expires2 != null ? expires2.toString() : InitSecurityBridge.BLANK_STRING;
                if (lastRefresh2 != null) {
                    string = lastRefresh2.toString();
                }
                String applicationId2 = accessToken2.getApplicationId();
                tm.a.b(FacebookUserPlugin.TAG, "onCurrentAccessTokenChanged currentAccessToken applicationId: " + applicationId2);
                tm.a.b(FacebookUserPlugin.TAG, "onCurrentAccessTokenChanged currentAccessToken access_token: " + accessToken2.getToken() + " expireDate: " + string4 + " lastRefreshDate: " + string + " user_id: " + accessToken2.getUserId());
            }
            if (accessToken2 == null) {
                tm.a.b(FacebookUserPlugin.TAG, "onVKAccessTokenChanged Facebook AccessToken is invalid, logout facebook account");
                m.i.a().f();
            }
        }
    }

    public class b implements j<n> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(FacebookException facebookException) {
            AccessToken currentAccessToken;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1118084514")) {
                iSurgeon.surgeon$dispatch("1118084514", new Object[]{this, facebookException});
                return;
            }
            tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin onError exception: " + facebookException);
            try {
                currentAccessToken = AccessToken.getCurrentAccessToken();
            } catch (Exception e) {
                tm.b.c("FacebookUserPlugin_onError", e);
                currentAccessToken = null;
            }
            if (currentAccessToken != null) {
                Date expires = currentAccessToken.getExpires();
                Date lastRefresh = currentAccessToken.getLastRefresh();
                String string = InitSecurityBridge.BLANK_STRING;
                String string2 = expires != null ? expires.toString() : InitSecurityBridge.BLANK_STRING;
                if (lastRefresh != null) {
                    string = lastRefresh.toString();
                }
                tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin onError currentAccessToken access_token: " + currentAccessToken.getToken() + " expireDate: " + string2 + " lastRefreshDate: " + string + " user_id: " + currentAccessToken.getUserId());
            }
            if ((facebookException instanceof FacebookAuthorizationException) && currentAccessToken != null) {
                tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin onError FacebookAuthorizationException logout facebook account");
                m.i.a().f();
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_FAILED;
            snsAuthErrorInfo.err_msg = "auth failed exception: " + facebookException;
            FacebookUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        public final void onCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1635128921")) {
                iSurgeon.surgeon$dispatch("-1635128921", new Object[]{this});
            } else {
                tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin onCancel");
                FacebookUserPlugin.this.onSnsAuthCancelCallback();
            }
        }

        public final void onSuccess(Object obj) {
            n nVar = (n) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1917377104")) {
                iSurgeon.surgeon$dispatch("1917377104", new Object[]{this, nVar});
                return;
            }
            FacebookUserPlugin facebookUserPlugin = FacebookUserPlugin.this;
            tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin onSuccess loginResult: " + nVar);
            AccessToken accessToken = nVar.a;
            Date expires = accessToken.getExpires();
            Date lastRefresh = accessToken.getLastRefresh();
            String string = InitSecurityBridge.BLANK_STRING;
            String string2 = expires != null ? expires.toString() : InitSecurityBridge.BLANK_STRING;
            if (lastRefresh != null) {
                string = lastRefresh.toString();
            }
            String applicationId = accessToken.getApplicationId();
            tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin onSuccess applicationId: " + applicationId);
            tm.a.b(FacebookUserPlugin.TAG, "snsAuthLogin getAccessToken success access_token: " + accessToken.getToken() + " expireDate: " + string2 + " lastRefreshDate: " + string + " user_id: " + accessToken.getUserId());
            facebookUserPlugin.getUserInfo(accessToken);
        }
    }

    public class c implements GraphRequest.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        public final void a(GraphResponse graphResponse) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1650760262")) {
                iSurgeon.surgeon$dispatch("-1650760262", new Object[]{this, graphResponse});
                return;
            }
            FacebookUserPlugin facebookUserPlugin = FacebookUserPlugin.this;
            FacebookRequestError facebookRequestError = graphResponse.c;
            if (facebookRequestError != null) {
                tm.a.b(FacebookUserPlugin.TAG, "getUserInfo onCompleted error: " + facebookRequestError);
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED;
                snsAuthErrorInfo.err_msg = "getUserInfo failed error: " + facebookRequestError;
                facebookUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
            JSONObject jSONObject = graphResponse.b;
            if (jSONObject == null) {
                tm.a.b(FacebookUserPlugin.TAG, "getUserInfo onCompleted  userInfo is null");
                SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
                snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_USERINFO_IS_NULL;
                snsAuthErrorInfo2.err_msg = "getUserInfo onCompleted  userInfo is nul";
                facebookUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo2);
                return;
            }
            String strOptString = jSONObject.optString("id");
            String strOptString2 = jSONObject.optString(FacebookUserPlugin.SCOPE_EMAIL);
            String strOptString3 = jSONObject.optString("first_name");
            String strOptString4 = jSONObject.optString("gender");
            String strOptString5 = jSONObject.optString("last_name");
            String strOptString6 = jSONObject.optString("locale");
            String strOptString7 = jSONObject.optString("link");
            String strOptString8 = jSONObject.optString("name");
            boolean zOptBoolean = jSONObject.optBoolean("verified");
            FacebookUserInfo facebookUserInfo = new FacebookUserInfo();
            facebookUserInfo.from = "facebook";
            facebookUserInfo.accessToken = this.a;
            facebookUserInfo.email = strOptString2;
            facebookUserInfo.userId = strOptString;
            facebookUserInfo.firstName = strOptString3;
            facebookUserInfo.lastName = strOptString5;
            if ("male".equals(strOptString4)) {
                str = "M";
            } else {
                str = "female".equals(strOptString4) ? "F" : InitSecurityBridge.BLANK_STRING;
            }
            facebookUserInfo.gender = str;
            facebookUserInfo.name = strOptString8;
            facebookUserInfo.locale = strOptString6;
            facebookUserInfo.link = strOptString7;
            facebookUserInfo.verified = zOptBoolean;
            tm.a.b(FacebookUserPlugin.TAG, "getUserInfo success origin Facebook UserInfo: " + jSONObject);
            tm.a.b(FacebookUserPlugin.TAG, "getUserInfo success transform UserInfo: " + facebookUserInfo);
            facebookUserPlugin.onSnsAuthSuccessCallback(facebookUserInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserInfo(AccessToken accessToken) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160372258")) {
            iSurgeon.surgeon$dispatch("160372258", new Object[]{this, accessToken});
            return;
        }
        String str = TAG;
        tm.a.b(str, "getUserInfo begin");
        tm.a.b(str, "getUserInfo currentAccessToken: " + accessToken);
        if (accessToken != null) {
            String token = accessToken.getToken();
            tm.a.b(str, "getUserInfo access_token: " + token + " expires_in: " + accessToken.getExpires() + " userId: " + accessToken.getUserId());
            if (TextUtils.isEmpty(token)) {
                tm.a.b(str, "getUserInfo access_token is null");
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL;
                snsAuthErrorInfo.err_msg = "access_token is null";
                onSnsAuthFailedCallback(snsAuthErrorInfo);
            } else {
                new GraphRequest(accessToken, "/me", e.a(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, "id,name,first_name,last_name,link,email,locale,gender,verified", InsAccessToken.ACCESS_TOKEN, token), HttpMethod.GET, new c(token), 32).d();
            }
        } else {
            tm.a.b(str, "getUserInfo currentAccessToken is null");
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL;
            snsAuthErrorInfo2.err_msg = "currentAccessToken is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
        }
        tm.a.b(str, "getUserInfo end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthCancelCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837313628")) {
            iSurgeon.surgeon$dispatch("837313628", new Object[]{this});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).a("facebook");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050696299")) {
            iSurgeon.surgeon$dispatch("2050696299", new Object[]{this, snsAuthErrorInfo});
            return;
        }
        snsAuthErrorInfo.from = "facebook";
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).b(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(FacebookUserInfo facebookUserInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764240207")) {
            iSurgeon.surgeon$dispatch("-1764240207", new Object[]{this, facebookUserInfo});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).c(facebookUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-138123848") ? (String) iSurgeon.surgeon$dispatch("-138123848", new Object[]{this}) : "facebook";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "956217226")) {
            iSurgeon.surgeon$dispatch("956217226", new Object[]{this, context});
            return;
        }
        String str = TAG;
        tm.a.b(str, "initialize begin");
        tm.a.b(str, "initialize context: " + context);
        if (context == null) {
            throw new IllegalArgumentException("context can not be null");
        }
        try {
            if (p.r.get()) {
                tm.a.b(str, "facebook sdk alreaydy initialized, no need to initialize");
            } else {
                tm.a.b(str, "facebook sdk initialize begin");
                p.k(context);
                tm.a.b(str, "facebook sdk initialize end");
            }
            p.v = true;
        } catch (Throwable th) {
            tm.b.c("FacebookUserPlugin_initialize", th);
            tm.a.b(TAG, "initialize failed exception:" + th.toString());
        }
        try {
            this.mAccessTokenTracker = new a();
        } catch (Throwable th2) {
            tm.b.c("FacebookUserPlugin_initialize", th2);
            th2.printStackTrace();
        }
        tm.a.b(TAG, "initialize end");
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653891516")) {
            iSurgeon.surgeon$dispatch("-1653891516", new Object[]{this});
            return;
        }
        try {
            m.i.a().f();
        } catch (Exception e) {
            tm.b.c("facebook_logout", e);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382328960")) {
            iSurgeon.surgeon$dispatch("-382328960", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        String str = TAG;
        StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onActivityResult requestCode: ", i2, " resultCode: ", " data: ");
        sbB.append(intent);
        tm.a.b(str, sbB.toString());
        i iVar = this.callbackManager;
        if (iVar != null) {
            iVar.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onDestroy(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416834605")) {
            iSurgeon.surgeon$dispatch("-1416834605", new Object[]{this, activity});
            return;
        }
        super.onDestroy(activity);
        g gVar = this.mAccessTokenTracker;
        if (gVar == null || !gVar.c) {
            return;
        }
        gVar.b.e(gVar.a);
        gVar.c = false;
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onPause(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275912489")) {
            iSurgeon.surgeon$dispatch("-275912489", new Object[]{this, activity});
            return;
        }
        tm.a.b(TAG, "onPause activity: " + activity);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onResume(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36953804")) {
            iSurgeon.surgeon$dispatch("-36953804", new Object[]{this, activity});
            return;
        }
        tm.a.b(TAG, "onResume activity: " + activity);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.facebook.FacebookException */
    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, im.a aVar) throws FacebookException {
        AccessToken currentAccessToken;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40136861")) {
            iSurgeon.surgeon$dispatch("40136861", new Object[]{this, activity, aVar});
            return;
        }
        tm.a.b(TAG, "snsAuthLogin activity: " + activity + " callback: " + aVar);
        this.mActivity = activity;
        this.mSnsAuthCallback = aVar;
        this.callbackManager = new CallbackManagerImpl();
        m mVarA = m.i.a();
        CallbackManagerImpl callbackManagerImpl = this.callbackManager;
        b bVar = new b();
        if (!(callbackManagerImpl instanceof CallbackManagerImpl)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        callbackManagerImpl.a.put(Integer.valueOf(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode()), new k(mVarA, bVar));
        try {
            currentAccessToken = AccessToken.getCurrentAccessToken();
        } catch (Exception e) {
            tm.b.c("FacebookUserPlugin_onError", e);
            currentAccessToken = null;
        }
        if (currentAccessToken != null && currentAccessToken.getToken() != null && !currentAccessToken.isExpired()) {
            tm.a.b(TAG, "snsAuthLogin user has logged in , token is valid , just get user info");
            getUserInfo(currentAccessToken);
            return;
        }
        tm.a.b(TAG, "snsAuthLogin user is not logged in , invoke login to authorize");
        FacebookConfig facebookConfigB = FacebookConfig.b.b();
        ISnsConfig snsConfig = getSnsConfig();
        if (snsConfig instanceof FacebookConfig) {
            facebookConfigB = (FacebookConfig) snsConfig;
        }
        if (facebookConfigB.isEnableReqMessengerContact()) {
            m.i.a().e(activity, Arrays.asList(SCOPE_EMAIL, SCOPE_PUBLIC_PROFILE, SCOPE_USER_MESSENGER_CONTACT));
        } else {
            m.i.a().e(activity, Arrays.asList(SCOPE_EMAIL, SCOPE_PUBLIC_PROFILE));
        }
    }
}
