package com.alibaba.snsauth.user.google;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Looper;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.google.bean.GoogleUserInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GooglePlayServicesAvailabilityException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.j;
import com.google.android.gms.common.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GoogleUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String GET_GOOGLE_ACCOUNT_USER_INFO_URL = "https://www.googleapis.com/oauth2/v1/userinfo?access_token=";
    private static final int GOOGLE_DIALOG_THEME_DARK = 0;
    private static final int GOOLGE_DIALOG_THEME_LIGHT = 1;
    static final int REQUEST_CODE_PICK_ACCOUNT = 1000;
    static final int REQUEST_CODE_RECOVER_FROM_AUTH_ERROR = 1001;
    static final int REQUEST_CODE_RECOVER_FROM_PLAY_SERVICES_ERROR = 1002;
    private static final String SCOPE = "oauth2:https://www.googleapis.com/auth/userinfo.profile";
    private static final String TAG = "GoogleUserPlugin";
    private static boolean sAlwaysPromptForAccount = true;
    private Activity mActivity;
    private String mEmail;
    private im.a mSnsAuthCallback;

    public class a implements DialogInterface.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1312011896")) {
                iSurgeon.surgeon$dispatch("-1312011896", new Object[]{this, dialogInterface});
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "dialog onDismiss");
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY;
            snsAuthErrorInfo.err_msg = "snsAuthLogin google play service is not available but can be recovery by user";
            GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    public class b extends AsyncTask<String, Integer, String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // android.os.AsyncTask
        public final String doInBackground(String[] strArr) {
            String[] strArr2 = strArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1471740701")) {
                return (String) iSurgeon.surgeon$dispatch("-1471740701", new Object[]{this, strArr2});
            }
            GoogleUserPlugin.this.authLoginImpl(this.a);
            return null;
        }
    }

    public class c implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public class a extends AsyncTask<String, Integer, String> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.os.AsyncTask
            public final String doInBackground(String[] strArr) {
                String[] strArr2 = strArr;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-431637035")) {
                    return (String) iSurgeon.surgeon$dispatch("-431637035", new Object[]{this, strArr2});
                }
                c cVar = c.this;
                GoogleUserPlugin.this.handleTokenIsInvalid(cVar.c);
                return null;
            }
        }

        public c(long j, String str, String str2) {
            this.a = j;
            this.b = str;
            this.c = str2;
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.f
        public final void a(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "746511567")) {
                iSurgeon.surgeon$dispatch("746511567", new Object[]{this, Integer.valueOf(i), str});
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed err_code: " + i + " err_msg: " + str);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo need " + jCurrentTimeMillis + "ms");
            GoogleUserPlugin googleUserPlugin = GoogleUserPlugin.this;
            if (i != 1000) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED;
                snsAuthErrorInfo.err_msg = "get user info failed token is valid err_code: " + i + " err_msg: " + str;
                googleUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed token is expired");
            try {
                tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed clearToken begin");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.google.android.gms.auth.a.h(googleUserPlugin.mActivity, this.b);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed clearToken need " + jCurrentTimeMillis3 + "ms");
                tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed clearToken end");
            } catch (Exception e) {
                tm.b.c("GoogleUserPlugin_getToken_clearToken_Exception", e);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new a().execute(new String[0]);
            } else {
                googleUserPlugin.handleTokenIsInvalid(this.c);
            }
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.f
        public final void b(GoogleUserInfo googleUserInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1046733338")) {
                iSurgeon.surgeon$dispatch("-1046733338", new Object[]{this, googleUserInfo});
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoSuccess userInfo: " + googleUserInfo);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            tm.a.b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo need " + jCurrentTimeMillis + "ms");
            GoogleUserPlugin.this.onSnsAuthSuccessCallback(googleUserInfo);
        }
    }

    public class d implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;
        public final /* synthetic */ String b;

        public d(long j, String str) {
            this.a = j;
            this.b = str;
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.f
        public final void a(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-278182354")) {
                iSurgeon.surgeon$dispatch("-278182354", new Object[]{this, Integer.valueOf(i), str});
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed err_code: " + i + " err_msg: " + str);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo need " + jCurrentTimeMillis + "ms");
            GoogleUserPlugin googleUserPlugin = GoogleUserPlugin.this;
            if (i != 1000) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_USER_INFO_FAILED;
                snsAuthErrorInfo.err_msg = "token is invalid reauthorize get user failed token is valid";
                googleUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed token is expired");
            try {
                tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken begin");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.google.android.gms.auth.a.h(googleUserPlugin.mActivity, this.b);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken need " + jCurrentTimeMillis3 + "ms");
                tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken end");
            } catch (Exception e) {
                tm.b.c("GoogleUserPlugin_clearToken_Exception", e);
            }
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_USER_INFO_FAILED_TOKEN_INVALID;
            snsAuthErrorInfo2.err_msg = "token is invalid reauthorize get user failed token is invalid";
            googleUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo2);
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.f
        public final void b(GoogleUserInfo googleUserInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-926613465")) {
                iSurgeon.surgeon$dispatch("-926613465", new Object[]{this, googleUserInfo});
                return;
            }
            tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoSuccess userInfo: " + googleUserInfo);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            tm.a.b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo need " + jCurrentTimeMillis + "ms");
            GoogleUserPlugin.this.onSnsAuthSuccessCallback(googleUserInfo);
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Exception a;
        public final /* synthetic */ Activity b;

        public class a implements DialogInterface.OnDismissListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1952316777")) {
                    iSurgeon.surgeon$dispatch("-1952316777", new Object[]{this, dialogInterface});
                    return;
                }
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_GOOGLE_PLAY_SERVICES_AVAILABILITY_EXCEPTION;
                snsAuthErrorInfo.err_msg = "handleGetTokenException The Google Play services APK is old disabled or not present";
                GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
            }
        }

        public e(Exception exc, Activity activity) {
            this.a = exc;
            this.b = activity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-659359550")) {
                iSurgeon.surgeon$dispatch("-659359550", new Object[]{this});
                return;
            }
            GooglePlayServicesAvailabilityException googlePlayServicesAvailabilityException = this.a;
            boolean z = googlePlayServicesAvailabilityException instanceof GooglePlayServicesAvailabilityException;
            Activity activity = this.b;
            if (z) {
                tm.a.b(GoogleUserPlugin.TAG, "handleGetTokenException The Google Play services APK is old, disabled, or not present");
                AlertDialog alertDialogE = j.e(googlePlayServicesAvailabilityException.getConnectionStatusCode(), 1002, activity);
                alertDialogE.setOnDismissListener(new a());
                alertDialogE.show();
                return;
            }
            if (googlePlayServicesAvailabilityException instanceof UserRecoverableAuthException) {
                tm.a.b(GoogleUserPlugin.TAG, "handleGetTokenException Unable to authenticate, such as when the user has not yet granted the app access to the account, but the user can fix this.");
                activity.startActivityForResult(((UserRecoverableAuthException) googlePlayServicesAvailabilityException).getIntent(), 1002);
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_OTHER_EXCEPTION;
                snsAuthErrorInfo.err_msg = "handleGetTokenException other exception";
                GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
            }
        }
    }

    public interface f {
        void a(int i, String str);

        void b(GoogleUserInfo googleUserInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authLoginImpl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "984582501")) {
            iSurgeon.surgeon$dispatch("984582501", new Object[]{this, str});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strI = null;
        try {
            String str2 = TAG;
            tm.a.b(str2, "authLoginImpl getToken begin");
            strI = com.google.android.gms.auth.a.i(this.mActivity, str);
            tm.a.b(str2, "authLoginImpl getToken success token: " + strI);
            tm.a.b(str2, "authLoginImpl getToken end");
        } catch (IOException e2) {
            tm.b.c("GoogleUserPlugin_getToken_IOException", e2);
            tm.a.b(TAG, "authLoginImpl getToken end exception: " + e2);
            e2.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_IO_EXCEPTION;
            snsAuthErrorInfo.err_msg = "get token failed IOException";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        } catch (UserRecoverableAuthException e3) {
            tm.b.c("GoogleUserPlugin_getToken_UserRecoverableAuthException", e3);
            tm.a.b(TAG, "authLoginImpl getToken end exception: " + e3);
            handleGetTokenException(e3);
            e3.printStackTrace();
        } catch (GoogleAuthException e4) {
            tm.b.c("GoogleUserPlugin_getToken_GoogleAuthException", e4);
            e4.printStackTrace();
            tm.a.b(TAG, "authLoginImpl getToken end exception: " + e4);
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_GOOGLE_AUTH_EXCEPTION;
            snsAuthErrorInfo2.err_msg = "get token failed GoogleAuthException";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
        } catch (Exception e5) {
            tm.b.c("GoogleUserPlugin_getToken_Exception", e5);
            tm.a.b(TAG, "authLoginImpl getToken end exception: " + e5);
            e5.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_OTHER_EXCEPTION;
            snsAuthErrorInfo3.err_msg = "get token failed other Exception";
            onSnsAuthFailedCallback(snsAuthErrorInfo3);
        }
        String str3 = strI;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        tm.a.b(TAG, "authLoginImpl getToken need " + jCurrentTimeMillis2 + "ms");
        if (str3 != null) {
            getUserInfo(str3, new c(System.currentTimeMillis(), str3, str));
        }
    }

    private void doAuthLogin(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085781584")) {
            iSurgeon.surgeon$dispatch("2085781584", new Object[]{this, str});
            return;
        }
        String str2 = TAG;
        tm.a.b(str2, "doAuthLogin email: " + str);
        if (isDeviceOnline()) {
            tm.a.b(str2, "doAuthLogin network is ok");
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new b(str).execute(new String[0]);
                return;
            } else {
                authLoginImpl(str);
                return;
            }
        }
        tm.a.b(str2, "doAuthLogin network is not ok");
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_NETWORK_IS_NOT_OK;
        snsAuthErrorInfo.err_msg = "doAuthLogin network is not ok";
        onSnsAuthFailedCallback(snsAuthErrorInfo);
    }

    private void getUserInfo(String str, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509672172")) {
            iSurgeon.surgeon$dispatch("-509672172", new Object[]{this, str, fVar});
            return;
        }
        String str2 = TAG;
        tm.a.b(str2, "getUserInfo begin");
        tm.a.b(str2, "getUserInfo accessToken: " + str + " callback: " + fVar);
        if (str != null) {
            String str3 = InitSecurityBridge.BLANK_STRING;
            if (!InitSecurityBridge.BLANK_STRING.equals(str)) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(GET_GOOGLE_ACCOUNT_USER_INFO_URL.concat(str)).openConnection();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = null;
                        try {
                            try {
                                inputStream = httpURLConnection.getInputStream();
                                JSONObject jSONObject = new JSONObject(readResponse(inputStream));
                                GoogleUserInfo googleUserInfo = new GoogleUserInfo();
                                googleUserInfo.from = "google";
                                googleUserInfo.accessToken = str;
                                googleUserInfo.email = this.mEmail;
                                googleUserInfo.userId = jSONObject.optString("id");
                                googleUserInfo.firstName = jSONObject.optString("given_name");
                                googleUserInfo.lastName = jSONObject.optString("family_name");
                                String strOptString = jSONObject.optString("gender");
                                if ("male".equals(strOptString)) {
                                    str3 = "M";
                                } else if ("female".equals(strOptString)) {
                                    str3 = "F";
                                }
                                googleUserInfo.gender = str3;
                                googleUserInfo.name = jSONObject.optString("name");
                                googleUserInfo.link = jSONObject.optString("link");
                                googleUserInfo.picture = jSONObject.optString("picture");
                                googleUserInfo.locale = jSONObject.optString("locale");
                                tm.a.b(str2, "getUserInfo get user info success origin Google UserInfo: " + jSONObject);
                                tm.a.b(str2, "getUserInfo get user info success transform UserInfo: " + googleUserInfo);
                                if (fVar != null) {
                                    fVar.b(googleUserInfo);
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } catch (Exception e2) {
                                tm.b.c("GoogleUserPlugin_getUserInfo_Exception", e2);
                                tm.a.b(TAG, "getUserInfo http code " + responseCode + " get user info failed exception: " + e2);
                                e2.printStackTrace();
                                if (fVar != null) {
                                    fVar.a(1002, "exception");
                                }
                                if (inputStream != null) {
                                }
                            }
                        } catch (Throwable th) {
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th;
                        }
                    } else if (responseCode == 401) {
                        tm.a.b(str2, "getUserInfo http code " + responseCode + " get user info failed token is expired");
                        if (fVar != null) {
                            fVar.a(1000, "token is expired");
                        }
                    } else {
                        tm.a.b(str2, "getUserInfo http code " + responseCode + " get user info failed token is expired");
                        if (fVar != null) {
                            fVar.a(1002, "exception");
                        }
                    }
                } catch (Exception e3) {
                    tm.b.c("GoogleUserPlugin_getUserInfo_Exception", e3);
                    tm.a.b(TAG, "getUserInfo get user info failed exception: " + e3);
                    if (fVar != null) {
                        fVar.a(1002, "exception");
                    }
                }
                tm.a.b(TAG, "getUserInfo end");
                return;
            }
        }
        if (fVar != null) {
            fVar.a(1001, "accessToken is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTokenIsInvalid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265299268")) {
            iSurgeon.surgeon$dispatch("-1265299268", new Object[]{this, str});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strI = null;
        try {
            String str2 = TAG;
            tm.a.b(str2, "handleTokenIsInvalid getToken begin");
            strI = com.google.android.gms.auth.a.i(this.mActivity, str);
            tm.a.b(str2, "handleTokenIsInvalid getToken success token: " + strI);
            tm.a.b(str2, "handleTokenIsInvalid getToken end");
        } catch (UserRecoverableAuthException e2) {
            tm.b.c("GoogleUserPlugin_getToken_UserRecoverableAuthException", e2);
            tm.a.b(TAG, "handleTokenIsInvalid getToken end exception: " + e2);
            handleGetTokenException(e2);
            e2.printStackTrace();
        } catch (IOException e3) {
            tm.b.c("GoogleUserPlugin_getToken_IOException", e3);
            tm.a.b(TAG, "handleTokenIsInvalid getToken end exception: " + e3);
            e3.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_IO_EXCEPTION;
            snsAuthErrorInfo.err_msg = "token is invalid reauthorize get token failed IOException";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        } catch (GoogleAuthException e4) {
            tm.b.c("GoogleUserPlugin_getToken_GoogleAuthException", e4);
            e4.printStackTrace();
            tm.a.b(TAG, "handleTokenIsInvalid getToken end exception: " + e4);
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_GOOGLE_AUTH_EXCEPTION;
            snsAuthErrorInfo2.err_msg = "token is invalid reauthorize get token failed GoogleAuthException";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
        } catch (Exception e5) {
            tm.b.c("GoogleUserPlugin_getToken_Exception", e5);
            tm.a.b(TAG, "handleTokenIsInvalid getToken end exception: " + e5);
            e5.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_INVALID_HANDLE_TOKEN_IS_INVALID_GET_TOKEN_OTHER_EXCEPTION;
            snsAuthErrorInfo3.err_msg = "token is invalid reauthorize get token failed other Exception";
            onSnsAuthFailedCallback(snsAuthErrorInfo3);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        tm.a.b(TAG, "handleTokenIsInvalid getToken need " + jCurrentTimeMillis2 + "ms");
        if (strI != null) {
            getUserInfo(strI, new d(System.currentTimeMillis(), strI));
        }
    }

    private boolean isDeviceOnline() {
        NetworkInfo activeNetworkInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935588351")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1935588351", new Object[]{this})).booleanValue();
        }
        Activity activity = this.mActivity;
        return (activity == null || (activeNetworkInfo = ((ConnectivityManager) activity.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    private void onGetUserEmail(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377823074")) {
            iSurgeon.surgeon$dispatch("-1377823074", new Object[]{this, str});
        } else {
            doAuthLogin(str);
        }
    }

    private void onSnsAuthCancelCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920091644")) {
            iSurgeon.surgeon$dispatch("920091644", new Object[]{this});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).a("google");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311533365")) {
            iSurgeon.surgeon$dispatch("-311533365", new Object[]{this, snsAuthErrorInfo});
            return;
        }
        snsAuthErrorInfo.from = "google";
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).b(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(GoogleUserInfo googleUserInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1937500075")) {
            iSurgeon.surgeon$dispatch("1937500075", new Object[]{this, googleUserInfo});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).c(googleUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    private void pickUserAccount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480745467")) {
            iSurgeon.surgeon$dispatch("1480745467", new Object[]{this});
            return;
        }
        try {
            String str = TAG;
            tm.a.b(str, "pickUserAccount begin");
            Intent intentA = com.google.android.gms.common.a.a(new String[]{"com.google"});
            Activity activity = this.mActivity;
            if (activity != null) {
                activity.startActivityForResult(intentA, 1000);
            }
            tm.a.b(str, "pickUserAccount end");
        } catch (Exception e2) {
            tm.b.c("GoogleUserPlugin_pickUserAccount_Exception", e2);
            e2.printStackTrace();
        }
    }

    private static String readResponse(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420430724")) {
            return (String) iSurgeon.surgeon$dispatch("420430724", new Object[]{inputStream});
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int i = inputStream.read(bArr, 0, 2048);
            if (i < 0) {
                return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142861848") ? (String) iSurgeon.surgeon$dispatch("2142861848", new Object[]{this}) : "google";
    }

    public void handleGetTokenException(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397996654")) {
            iSurgeon.surgeon$dispatch("397996654", new Object[]{this, exc});
            return;
        }
        String str = TAG;
        tm.a.b(str, "handleGetTokenException begin");
        tm.a.b(str, "handleGetTokenException exception: " + exc);
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(new e(exc, activity));
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_HANDLE_USER_RECOVERABLE_AUTH_EXCEPTION_ACTIVITY_IS_NULL;
            snsAuthErrorInfo.err_msg = "handleGetTokenException activity is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
        tm.a.b(str, "handleGetTokenException end");
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530567844")) {
            iSurgeon.surgeon$dispatch("530567844", new Object[]{this});
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682646560")) {
            iSurgeon.surgeon$dispatch("-682646560", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        String str = TAG;
        tm.a.b(str, "onActivityResult requestCode: " + i + " resultCode: " + i2);
        if (i == 1000) {
            if (i2 == -1) {
                this.mEmail = intent.getStringExtra("authAccount");
                tm.a.b(str, "onActivityResult pickUserAccount, user select account: " + this.mEmail);
                onGetUserEmail(this.mEmail);
                return;
            }
            if (i2 == 0) {
                tm.a.b(str, "onActivityResult pickUserAccount, user not select any account");
                onSnsAuthCancelCallback();
                return;
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_ON_ACTIVITY_RESULT_PICK_ACCOUNT_FAILED;
                snsAuthErrorInfo.err_msg = "onActivityResult pickUserAccount other error";
                onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
        }
        if (i == 1001) {
            if (i2 == -1) {
                tm.a.b(str, "onActivityResult user recovery from auth error, auth login retry");
                doAuthLogin(this.mEmail);
                return;
            } else if (i2 == 0) {
                tm.a.b(str, "onActivityResult auth cancel");
                onSnsAuthCancelCallback();
                return;
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
                snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_REQUEST_CODE_RECOVER_FROM_AUTH_ERROR;
                snsAuthErrorInfo2.err_msg = "onActivityResult auth error";
                onSnsAuthFailedCallback(snsAuthErrorInfo2);
                return;
            }
        }
        if (i != 1002) {
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_OTHER_ERROR;
            snsAuthErrorInfo3.err_msg = "onActivityResult other error";
            onSnsAuthFailedCallback(snsAuthErrorInfo3);
            return;
        }
        if (i2 == -1) {
            tm.a.b(str, "onActivityResult user recovery from google play services error, auth login retry");
            doAuthLogin(this.mEmail);
        } else if (i2 == 0) {
            tm.a.b(str, "onActivityResult google play services error");
            onSnsAuthCancelCallback();
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo4 = new SnsAuthErrorInfo();
            snsAuthErrorInfo4.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_ON_ACTIVITY_RESULT_REQUEST_CODE_RECOVER_FROM_PLAY_SERVICES_ERROR;
            snsAuthErrorInfo4.err_msg = "onActivityResult google play services error";
            onSnsAuthFailedCallback(snsAuthErrorInfo4);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, im.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139522301")) {
            iSurgeon.surgeon$dispatch("2139522301", new Object[]{this, activity, aVar});
            return;
        }
        String str = TAG;
        tm.a.b(str, "snsAuthLogin activity: " + activity + ", callback: " + aVar);
        if (activity == null) {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL;
            snsAuthErrorInfo.err_msg = "snsAuthLogin activity is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
            return;
        }
        this.mActivity = activity;
        this.mSnsAuthCallback = aVar;
        int i = j.e;
        int iC = k.c(12451000, activity);
        if (iC == 0) {
            tm.a.b(str, "snsAuthLogin google play service is available email: " + this.mEmail);
            String str2 = this.mEmail;
            if (str2 == null || InitSecurityBridge.BLANK_STRING.equals(str2)) {
                pickUserAccount();
                return;
            } else {
                onGetUserEmail(this.mEmail);
                return;
            }
        }
        if (iC != 1 && iC != 2 && iC != 3 && iC != 9) {
            tm.a.b(str, "snsAuthLogin google play service is not available, can not be recovery");
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_NOT_RECOVERY;
            snsAuthErrorInfo2.err_msg = "snsAuthLogin google play service is not available can not be recovery";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
            return;
        }
        tm.a.b(str, "snsAuthLogin google play service is not available, but can be recovery by user");
        try {
            AlertDialog alertDialogE = j.e(iC, 0, activity);
            alertDialogE.setOnDismissListener(new a());
            alertDialogE.show();
        } catch (Exception e2) {
            tm.b.c("GoogleUserPlugin_snsAuthLogin", e2);
            tm.a.a(TAG, e2);
        }
    }
}
