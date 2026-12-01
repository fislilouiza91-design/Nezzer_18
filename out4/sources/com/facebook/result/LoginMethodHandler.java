package com.facebook.result;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.c;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.d0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.common.Constants;
import com.taobao.agoo.control.data.BaseDO;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import kotlin.text.w;
import ng1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u000f\b'\u0018\u0000 B2\u00020\u0001:\u0001CB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020,2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u0010\u0016R4\u00106\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010\u0005R\u0014\u0010A\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010 ¨\u0006D"}, d2 = {"Lcom/facebook/login/LoginMethodHandler;", "Landroid/os/Parcelable;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "Lcom/facebook/login/LoginClient$Request;", ProtocolConst.KEY_REQUEST, "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", BaseDO.JSON_ERRORCODE, "Landroid/content/Intent;", "data", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "needsInternetPermission", "()Z", "Lkotlin/l;", FalcoSpanStatus.CANCEL, "()V", "Lorg/json/JSONObject;", RemoteMessageConst.MessageBody.PARAM, "putChallengeParam", "(Lorg/json/JSONObject;)V", "", "getRedirectUrl", "()Ljava/lang/String;", "authId", "getClientState", "(Ljava/lang/String;)Ljava/lang/String;", "key", "", "value", "addLoggingExtra", "(Ljava/lang/String;Ljava/lang/Object;)V", "e2e", "logWebLoginCompleted", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "values", "processCodeExchange", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)Landroid/os/Bundle;", "dest", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "shouldKeepTrackOfMultipleIntents", "", "methodLoggingExtras", "Ljava/util/Map;", "getMethodLoggingExtras", "()Ljava/util/Map;", "setMethodLoggingExtras", "(Ljava/util/Map;)V", "Lcom/facebook/login/LoginClient;", "getLoginClient", "()Lcom/facebook/login/LoginClient;", "setLoginClient", "getNameForLogging", "nameForLogging", "Companion", "a", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@VisibleForTesting(otherwise = 3)
public abstract class LoginMethodHandler implements Parcelable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String NO_SIGNED_REQUEST_ERROR_MESSAGE = "Authorization response does not contain the signed_request";

    @NotNull
    public static final String NO_USER_ID_ERROR_MESSAGE = "Failed to retrieve user_id from signed_request";

    @NotNull
    public static final String USER_CANCELED_LOG_IN_ERROR_MESSAGE = "User canceled log in.";
    public LoginClient loginClient;

    @Nullable
    private Map<String, String> methodLoggingExtras;

    /* JADX INFO: renamed from: com.facebook.login.LoginMethodHandler$a, reason: from kotlin metadata */
    public static final class Companion {
        @JvmStatic
        @Nullable
        public static AccessToken a(@NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) {
            String string;
            i.f(bundle, "bundle");
            i.f(str, "applicationId");
            p0 p0Var = p0.a;
            Date dateN = p0.n(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date dateN2 = p0.n(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
                return null;
            }
            return new AccessToken(string2, str, string, stringArrayList, null, null, accessTokenSource, dateN, new Date(), dateN2, bundle.getString(AccessToken.GRAPH_DOMAIN));
        }

        @JvmStatic
        @Nullable
        public static AccessToken b(@Nullable Collection collection, @NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) throws FacebookException {
            ArrayList arrayListC;
            ArrayList arrayListC2;
            i.f(bundle, "bundle");
            i.f(str, "applicationId");
            p0 p0Var = p0.a;
            Date dateN = p0.n(bundle, AccessToken.EXPIRES_IN_KEY, new Date());
            String string = bundle.getString(AccessToken.ACCESS_TOKEN_KEY);
            if (string != null) {
                Date dateN2 = p0.n(bundle, AccessToken.DATA_ACCESS_EXPIRATION_TIME, new Date(0L));
                String string2 = bundle.getString("granted_scopes");
                if (string2 != null && string2.length() > 0) {
                    Object[] array = w.M(string2, new String[]{com.taobao.analysis.v3.Constants.Symbol.COMMA}, 0, 6).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    collection = r.c(Arrays.copyOf(strArr, strArr.length));
                }
                String string3 = bundle.getString("denied_scopes");
                if (string3 == null || string3.length() <= 0) {
                    arrayListC = null;
                } else {
                    Object[] array2 = w.M(string3, new String[]{com.taobao.analysis.v3.Constants.Symbol.COMMA}, 0, 6).toArray(new String[0]);
                    if (array2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr2 = (String[]) array2;
                    arrayListC = r.c(Arrays.copyOf(strArr2, strArr2.length));
                }
                String string4 = bundle.getString("expired_scopes");
                if (string4 == null || string4.length() <= 0) {
                    arrayListC2 = null;
                } else {
                    Object[] array3 = w.M(string4, new String[]{com.taobao.analysis.v3.Constants.Symbol.COMMA}, 0, 6).toArray(new String[0]);
                    if (array3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr3 = (String[]) array3;
                    arrayListC2 = r.c(Arrays.copyOf(strArr3, strArr3.length));
                }
                if (!p0.A(string)) {
                    return new AccessToken(string, str, e(bundle.getString("signed_request")), collection, arrayListC, arrayListC2, accessTokenSource, dateN, new Date(), dateN2, bundle.getString(AccessToken.GRAPH_DOMAIN));
                }
            }
            return null;
        }

        @JvmStatic
        @Nullable
        public static AuthenticationToken c(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
            i.f(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e) {
                throw new FacebookException(e.getMessage());
            }
        }

        @JvmStatic
        @Nullable
        public static AuthenticationToken d(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
            i.f(bundle, "bundle");
            String string = bundle.getString(AuthenticationToken.AUTHENTICATION_TOKEN_KEY);
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e) {
                throw new FacebookException(e.getMessage(), e);
            }
        }

        @JvmStatic
        @NotNull
        public static String e(@Nullable String str) throws FacebookException {
            if (str == null || str.length() == 0) {
                throw new FacebookException(LoginMethodHandler.NO_SIGNED_REQUEST_ERROR_MESSAGE);
            }
            try {
                Object[] array = w.M(str, new String[]{"."}, 0, 6).toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr = (String[]) array;
                if (strArr.length == 2) {
                    byte[] bArrDecode = Base64.decode(strArr[1], 0);
                    i.e(bArrDecode, "data");
                    String string = new JSONObject(new String(bArrDecode, d.b)).getString(AccessToken.USER_ID_KEY);
                    i.e(string, "jsonObject.getString(\"user_id\")");
                    return string;
                }
                throw new FacebookException(LoginMethodHandler.NO_USER_ID_ERROR_MESSAGE);
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
        }
    }

    public LoginMethodHandler(@NotNull LoginClient loginClient) {
        i.f(loginClient, "loginClient");
        setLoginClient(loginClient);
    }

    @JvmStatic
    @Nullable
    public static final AccessToken createAccessTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) {
        INSTANCE.getClass();
        return Companion.a(bundle, accessTokenSource, str);
    }

    @JvmStatic
    @Nullable
    public static final AccessToken createAccessTokenFromWebBundle(@Nullable Collection<String> collection, @NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) throws FacebookException {
        INSTANCE.getClass();
        return Companion.b(collection, bundle, accessTokenSource, str);
    }

    @JvmStatic
    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
        INSTANCE.getClass();
        return Companion.c(bundle, str);
    }

    @JvmStatic
    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromWebBundle(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
        INSTANCE.getClass();
        return Companion.d(bundle, str);
    }

    @JvmStatic
    @NotNull
    public static final String getUserIDFromSignedRequest(@Nullable String str) throws FacebookException {
        INSTANCE.getClass();
        return Companion.e(str);
    }

    public void addLoggingExtra(@Nullable String key, @Nullable Object value) {
        if (this.methodLoggingExtras == null) {
            this.methodLoggingExtras = new HashMap();
        }
        Map<String, String> map = this.methodLoggingExtras;
        if (map == null) {
            return;
        }
        map.put(key, value == null ? null : value.toString());
    }

    public void cancel() {
    }

    @NotNull
    public String getClientState(@NotNull String authId) {
        i.f(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", getNameForLogging());
            putChallengeParam(jSONObject);
        } catch (JSONException e) {
            i.l(e.getMessage(), "Error creating client state json: ");
        }
        String string = jSONObject.toString();
        i.e(string, "param.toString()");
        return string;
    }

    @NotNull
    public final LoginClient getLoginClient() {
        LoginClient loginClient = this.loginClient;
        if (loginClient != null) {
            return loginClient;
        }
        i.o("loginClient");
        throw null;
    }

    @Nullable
    public final Map<String, String> getMethodLoggingExtras() {
        return this.methodLoggingExtras;
    }

    @NotNull
    public abstract String getNameForLogging();

    @NotNull
    /* JADX INFO: renamed from: getRedirectUrl */
    public String getValidRedirectURI() {
        return "fb" + p.b() + "://authorize/";
    }

    public void logWebLoginCompleted(@Nullable String e2e) {
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        String applicationId = pendingRequest == null ? null : pendingRequest.getApplicationId();
        if (applicationId == null) {
            applicationId = p.b();
        }
        l lVar = new l((Context) getLoginClient().getActivity(), applicationId);
        Bundle bundleA = c.a("fb_web_login_e2e", e2e);
        bundleA.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundleA.putString(HiAnalyticsConstant.BI_KEY_APP_ID, applicationId);
        p pVar = p.a;
        if (d0.c()) {
            lVar.f(bundleA, "fb_dialogs_web_login_dialog_complete");
        }
    }

    public boolean needsInternetPermission() {
        return false;
    }

    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        return false;
    }

    @NotNull
    public Bundle processCodeExchange(@NotNull LoginClient.Request request, @NotNull Bundle values) throws Throwable {
        GraphRequest graphRequestG;
        i.f(request, ProtocolConst.KEY_REQUEST);
        i.f(values, "values");
        String string = values.getString("code");
        if (p0.A(string)) {
            throw new FacebookException("No code param found from the request");
        }
        if (string == null) {
            graphRequestG = null;
        } else {
            String validRedirectURI = getValidRedirectURI();
            String codeVerifier = request.getCodeVerifier();
            if (codeVerifier == null) {
                codeVerifier = "";
            }
            i.f(validRedirectURI, "redirectUri");
            Bundle bundle = new Bundle();
            bundle.putString("code", string);
            bundle.putString(CommonConstant.ReqAccessTokenParam.CLIENT_ID, p.b());
            bundle.putString(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, validRedirectURI);
            bundle.putString("code_verifier", codeVerifier);
            String str = GraphRequest.j;
            graphRequestG = GraphRequest.c.g(null, "oauth/access_token", null);
            graphRequestG.k(HttpMethod.GET);
            graphRequestG.d = bundle;
        }
        if (graphRequestG == null) {
            throw new FacebookException("Failed to create code exchange request");
        }
        GraphResponse graphResponseC = graphRequestG.c();
        FacebookRequestError facebookRequestError = graphResponseC.c;
        if (facebookRequestError != null) {
            throw new FacebookServiceException(facebookRequestError, facebookRequestError.getErrorMessage());
        }
        try {
            JSONObject jSONObject = graphResponseC.b;
            String string2 = jSONObject != null ? jSONObject.getString(AccessToken.ACCESS_TOKEN_KEY) : null;
            if (jSONObject == null || p0.A(string2)) {
                throw new FacebookException("No access token found from result");
            }
            values.putString(AccessToken.ACCESS_TOKEN_KEY, string2);
            if (!jSONObject.has(AuthenticationToken.AUTHENTICATION_TOKEN_KEY)) {
                return values;
            }
            values.putString(AuthenticationToken.AUTHENTICATION_TOKEN_KEY, jSONObject.getString(AuthenticationToken.AUTHENTICATION_TOKEN_KEY));
            return values;
        } catch (JSONException e) {
            throw new FacebookException(i.l(e.getMessage(), "Fail to process code exchange response: "));
        }
    }

    public void putChallengeParam(@NotNull JSONObject param) throws JSONException {
        i.f(param, RemoteMessageConst.MessageBody.PARAM);
    }

    public final void setLoginClient(@NotNull LoginClient loginClient) {
        i.f(loginClient, "<set-?>");
        this.loginClient = loginClient;
    }

    public final void setMethodLoggingExtras(@Nullable Map<String, String> map) {
        this.methodLoggingExtras = map;
    }

    public boolean shouldKeepTrackOfMultipleIntents() {
        return false;
    }

    public abstract int tryAuthorize(@NotNull LoginClient.Request request);

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        i.f(dest, "dest");
        p0 p0Var = p0.a;
        Map<String, String> map = this.methodLoggingExtras;
        if (map == null) {
            dest.writeInt(-1);
            return;
        }
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            dest.writeString(key);
            dest.writeString(value);
        }
    }

    public LoginMethodHandler(@NotNull Parcel parcel) {
        HashMap map;
        i.f(parcel, "source");
        p0 p0Var = p0.a;
        int i = parcel.readInt();
        if (i < 0) {
            map = null;
        } else {
            map = new HashMap();
            if (i > 0) {
                int i2 = 0;
                do {
                    i2++;
                    map.put(parcel.readString(), parcel.readString());
                } while (i2 < i);
            }
        }
        this.methodLoggingExtras = map != null ? i0.s(map) : null;
    }
}
