package com.facebook.result;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.d0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.iap.ac.android.common.utils.NetworkUtils;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 $2\u00020\u0001:\u0001%B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "loadCookieToken", "()Ljava/lang/String;", "token", "Lkotlin/l;", "saveCookieToken", "(Ljava/lang/String;)V", "getSSODevice", "Lcom/facebook/login/LoginClient$Request;", ProtocolConst.KEY_REQUEST, "Landroid/os/Bundle;", "getParameters", "(Lcom/facebook/login/LoginClient$Request;)Landroid/os/Bundle;", "parameters", "addExtraParameters", "(Landroid/os/Bundle;Lcom/facebook/login/LoginClient$Request;)Landroid/os/Bundle;", "values", "Lcom/facebook/FacebookException;", "error", "onComplete", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "e2e", "Ljava/lang/String;", "Lcom/facebook/AccessTokenSource;", "getTokenSource", "()Lcom/facebook/AccessTokenSource;", "tokenSource", "Companion", "a", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    @NotNull
    private static final String WEB_VIEW_AUTH_HANDLER_STORE = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY";

    @NotNull
    private static final String WEB_VIEW_AUTH_HANDLER_TOKEN_KEY = "TOKEN";

    @Nullable
    private String e2e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        i.f(loginClient, "loginClient");
    }

    private final String loadCookieToken() {
        Context activity = getLoginClient().getActivity();
        if (activity == null) {
            activity = p.a();
        }
        return activity.getSharedPreferences(WEB_VIEW_AUTH_HANDLER_STORE, 0).getString(WEB_VIEW_AUTH_HANDLER_TOKEN_KEY, "");
    }

    private final void saveCookieToken(String token) {
        Context activity = getLoginClient().getActivity();
        if (activity == null) {
            activity = p.a();
        }
        activity.getSharedPreferences(WEB_VIEW_AUTH_HANDLER_STORE, 0).edit().putString(WEB_VIEW_AUTH_HANDLER_TOKEN_KEY, token).apply();
    }

    @NotNull
    public Bundle addExtraParameters(@NotNull Bundle parameters, @NotNull LoginClient.Request request) {
        i.f(parameters, "parameters");
        i.f(request, ProtocolConst.KEY_REQUEST);
        parameters.putString(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, getValidRedirectURI());
        if (request.isInstagramLogin()) {
            parameters.putString(HiAnalyticsConstant.BI_KEY_APP_ID, request.getApplicationId());
        } else {
            parameters.putString(CommonConstant.ReqAccessTokenParam.CLIENT_ID, request.getApplicationId());
        }
        LoginClient.INSTANCE.getClass();
        parameters.putString("e2e", LoginClient.Companion.a());
        if (request.isInstagramLogin()) {
            parameters.putString(CommonConstant.ReqAccessTokenParam.RESPONSE_TYPE, "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.getPermissions().contains(CommonConstant.SCOPE.SCOPE_ACCOUNT_OPENID)) {
                parameters.putString(AuthenticationTokenClaims.JSON_KEY_NONCE, request.getNonce());
            }
            parameters.putString(CommonConstant.ReqAccessTokenParam.RESPONSE_TYPE, "id_token,token,signed_request,graph_domain");
        }
        parameters.putString("code_challenge", request.getCodeChallenge());
        CodeChallengeMethod codeChallengeMethod = request.getCodeChallengeMethod();
        parameters.putString("code_challenge_method", codeChallengeMethod == null ? null : codeChallengeMethod.name());
        parameters.putString("return_scopes", "true");
        parameters.putString("auth_type", request.getAuthType());
        parameters.putString("login_behavior", request.getLoginBehavior().name());
        p pVar = p.a;
        parameters.putString("sdk", i.l("17.0.2", NetworkUtils.NETWORK_TYPE_UNKOWN_PREFIX_STR));
        if (getSSODevice() != null) {
            parameters.putString("sso", getSSODevice());
        }
        boolean z = p.o;
        String str = ConnectionServiceManager.TYPE_NONE;
        parameters.putString("cct_prefetching", z ? "1" : ConnectionServiceManager.TYPE_NONE);
        if (request.getIsFamilyLogin()) {
            parameters.putString("fx_app", request.getLoginTargetApp().getTargetApp());
        }
        if (request.getShouldSkipAccountDeduplication()) {
            parameters.putString("skip_dedupe", "true");
        }
        if (request.getMessengerPageId() != null) {
            parameters.putString("messenger_page_id", request.getMessengerPageId());
            if (request.getResetMessengerState()) {
                str = "1";
            }
            parameters.putString("reset_messenger_state", str);
        }
        return parameters;
    }

    @NotNull
    public Bundle getParameters(@NotNull LoginClient.Request request) {
        i.f(request, ProtocolConst.KEY_REQUEST);
        Bundle bundle = new Bundle();
        p0 p0Var = p0.a;
        Set<String> permissions = request.getPermissions();
        if (permissions != null && !permissions.isEmpty()) {
            String strJoin = TextUtils.join(Constants.Symbol.COMMA, request.getPermissions());
            bundle.putString(CommonConstant.ReqAccessTokenParam.SCOPE_LABEL, strJoin);
            addLoggingExtra(CommonConstant.ReqAccessTokenParam.SCOPE_LABEL, strJoin);
        }
        DefaultAudience defaultAudience = request.getDefaultAudience();
        if (defaultAudience == null) {
            defaultAudience = DefaultAudience.NONE;
        }
        bundle.putString("default_audience", defaultAudience.getNativeProtocolAudience());
        bundle.putString(CommonConstant.ReqAccessTokenParam.STATE_LABEL, getClientState(request.getAuthId()));
        AccessToken.INSTANCE.getClass();
        AccessToken accessTokenD = AccessToken.Companion.d();
        String token = accessTokenD == null ? null : accessTokenD.getToken();
        String str = ConnectionServiceManager.TYPE_NONE;
        if (token == null || !token.equals(loadCookieToken())) {
            FragmentActivity activity = getLoginClient().getActivity();
            if (activity != null) {
                p0.c(activity);
            }
            addLoggingExtra(AccessToken.ACCESS_TOKEN_KEY, ConnectionServiceManager.TYPE_NONE);
        } else {
            bundle.putString(AccessToken.ACCESS_TOKEN_KEY, token);
            addLoggingExtra(AccessToken.ACCESS_TOKEN_KEY, "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        p pVar = p.a;
        if (d0.c()) {
            str = "1";
        }
        bundle.putString("ies", str);
        return bundle;
    }

    @Nullable
    public String getSSODevice() {
        return null;
    }

    @NotNull
    public abstract AccessTokenSource getTokenSource();

    @VisibleForTesting(otherwise = 4)
    public void onComplete(@NotNull LoginClient.Request request, @Nullable Bundle values, @Nullable FacebookException error) {
        String strValueOf;
        LoginClient.Result resultB;
        i.f(request, ProtocolConst.KEY_REQUEST);
        LoginClient loginClient = getLoginClient();
        this.e2e = null;
        if (values != null) {
            if (values.containsKey("e2e")) {
                this.e2e = values.getString("e2e");
            }
            try {
                LoginMethodHandler.Companion companion = LoginMethodHandler.INSTANCE;
                Set<String> permissions = request.getPermissions();
                AccessTokenSource tokenSource = getTokenSource();
                String applicationId = request.getApplicationId();
                companion.getClass();
                AccessToken accessTokenB = LoginMethodHandler.Companion.b(permissions, values, tokenSource, applicationId);
                AuthenticationToken authenticationTokenD = LoginMethodHandler.Companion.d(values, request.getNonce());
                LoginClient.Result.Companion companion2 = LoginClient.Result.INSTANCE;
                LoginClient.Request pendingRequest = loginClient.getPendingRequest();
                companion2.getClass();
                resultB = new LoginClient.Result(pendingRequest, LoginClient.Result.Code.SUCCESS, accessTokenB, authenticationTokenD, null, null);
                if (loginClient.getActivity() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClient.getActivity()).sync();
                    } catch (Exception unused) {
                    }
                    if (accessTokenB != null) {
                        saveCookieToken(accessTokenB.getToken());
                    }
                }
            } catch (FacebookException e) {
                resultB = LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, loginClient.getPendingRequest(), null, e.getMessage());
            }
        } else if (error instanceof FacebookOperationCanceledException) {
            LoginClient.Result.Companion companion3 = LoginClient.Result.INSTANCE;
            LoginClient.Request pendingRequest2 = loginClient.getPendingRequest();
            companion3.getClass();
            resultB = LoginClient.Result.Companion.a(pendingRequest2, LoginMethodHandler.USER_CANCELED_LOG_IN_ERROR_MESSAGE);
        } else {
            this.e2e = null;
            String message = error == null ? null : error.getMessage();
            if (error instanceof FacebookServiceException) {
                FacebookRequestError requestError = ((FacebookServiceException) error).getRequestError();
                strValueOf = String.valueOf(requestError.getErrorCode());
                message = requestError.toString();
            } else {
                strValueOf = null;
            }
            LoginClient.Result.Companion companion4 = LoginClient.Result.INSTANCE;
            LoginClient.Request pendingRequest3 = loginClient.getPendingRequest();
            companion4.getClass();
            resultB = LoginClient.Result.Companion.b(pendingRequest3, null, message, strValueOf);
        }
        p0 p0Var = p0.a;
        if (!p0.A(this.e2e)) {
            logWebLoginCompleted(this.e2e);
        }
        loginClient.completeAndValidate(resultB);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        i.f(parcel, "source");
    }
}
