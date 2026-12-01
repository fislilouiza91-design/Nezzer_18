package com.facebook.result;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.activity.result.d;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.j0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.agoo.control.data.BaseDO;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 J7\u0010%\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b'\u0010\u000fJ!\u0010(\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u0014H\u0014¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u0004\u0018\u00010!2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010!2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b,\u0010+J!\u0010-\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u0019H\u0014¢\u0006\u0004\b-\u0010.R\u001a\u00100\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/facebook/login/NativeAppLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "Lcom/facebook/login/LoginClient$Request;", ProtocolConst.KEY_REQUEST, "Landroid/os/Bundle;", "extras", "Lkotlin/l;", "processSuccessResponse", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)V", "Lcom/facebook/login/LoginClient$Result;", "outcome", "completeLogin", "(Lcom/facebook/login/LoginClient$Result;)V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "isCallable", "(Landroid/content/Intent;)Z", "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", BaseDO.JSON_ERRORCODE, "data", "onActivityResult", "(IILandroid/content/Intent;)Z", "", "error", ErrorResponseData.JSON_ERROR_MESSAGE, "errorCode", "handleResultError", "(Lcom/facebook/login/LoginClient$Request;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "handleResultOk", "handleResultCancel", "(Lcom/facebook/login/LoginClient$Request;Landroid/content/Intent;)V", "getError", "(Landroid/os/Bundle;)Ljava/lang/String;", "getErrorMessage", "tryIntent", "(Landroid/content/Intent;I)Z", "Lcom/facebook/AccessTokenSource;", "tokenSource", "Lcom/facebook/AccessTokenSource;", "getTokenSource", "()Lcom/facebook/AccessTokenSource;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@VisibleForTesting(otherwise = 3)
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    @NotNull
    private final AccessTokenSource tokenSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        i.f(loginClient, "loginClient");
        this.tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    private final void completeLogin(LoginClient.Result outcome) {
        if (outcome != null) {
            getLoginClient().completeAndValidate(outcome);
        } else {
            getLoginClient().tryNextHandler();
        }
    }

    private final boolean isCallable(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = p.a().getPackageManager().queryIntentActivities(intent, 65536);
        i.e(listQueryIntentActivities, "FacebookSdk.getApplicationContext()\n            .packageManager\n            .queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
        return !listQueryIntentActivities.isEmpty();
    }

    private final void processSuccessResponse(final LoginClient.Request request, final Bundle extras) {
        if (extras.containsKey("code")) {
            p0 p0Var = p0.a;
            if (!p0.A(extras.getString("code"))) {
                p.d().execute(new Runnable() { // from class: com.facebook.login.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        NativeAppLoginMethodHandler.m55processSuccessResponse$lambda0(this.a, request, extras);
                    }
                });
                return;
            }
        }
        handleResultOk(request, extras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processSuccessResponse$lambda-0, reason: not valid java name */
    public static final void m55processSuccessResponse$lambda0(NativeAppLoginMethodHandler nativeAppLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        i.f(nativeAppLoginMethodHandler, "this$0");
        i.f(request, "$request");
        i.f(bundle, "$extras");
        try {
            nativeAppLoginMethodHandler.handleResultOk(request, nativeAppLoginMethodHandler.processCodeExchange(request, bundle));
        } catch (FacebookServiceException e) {
            FacebookRequestError requestError = e.getRequestError();
            nativeAppLoginMethodHandler.handleResultError(request, requestError.getErrorType(), requestError.getErrorMessage(), String.valueOf(requestError.getErrorCode()));
        } catch (FacebookException e2) {
            nativeAppLoginMethodHandler.handleResultError(request, null, e2.getMessage(), null);
        }
    }

    @Nullable
    public String getError(@Nullable Bundle extras) {
        String string = extras == null ? null : extras.getString("error");
        if (string != null) {
            return string;
        }
        if (extras == null) {
            return null;
        }
        return extras.getString("error_type");
    }

    @Nullable
    public String getErrorMessage(@Nullable Bundle extras) {
        String string = extras == null ? null : extras.getString("error_message");
        if (string != null) {
            return string;
        }
        if (extras == null) {
            return null;
        }
        return extras.getString("error_description");
    }

    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    public void handleResultCancel(@Nullable LoginClient.Request request, @NotNull Intent data) {
        Object obj;
        i.f(data, "data");
        Bundle extras = data.getExtras();
        String error = getError(extras);
        String string = null;
        if (extras != null && (obj = extras.get("error_code")) != null) {
            string = obj.toString();
        }
        int i = j0.a;
        if (!"CONNECTION_FAILURE".equals(string)) {
            LoginClient.Result.INSTANCE.getClass();
            completeLogin(LoginClient.Result.Companion.a(request, error));
        } else {
            String errorMessage = getErrorMessage(extras);
            LoginClient.Result.INSTANCE.getClass();
            completeLogin(LoginClient.Result.Companion.b(request, error, errorMessage, string));
        }
    }

    public void handleResultError(@Nullable LoginClient.Request request, @Nullable String error, @Nullable String errorMessage, @Nullable String errorCode) {
        if (error != null && error.equals("logged_out")) {
            CustomTabLoginMethodHandler.calledThroughLoggedOutAppSwitch = true;
            completeLogin(null);
            return;
        }
        int i = j0.a;
        if (y.A(r.g(new String[]{"service_disabled", "AndroidAuthKillSwitchException"}), error)) {
            completeLogin(null);
        } else if (y.A(r.g(new String[]{"access_denied", "OAuthAccessDeniedException"}), error)) {
            LoginClient.Result.INSTANCE.getClass();
            completeLogin(LoginClient.Result.Companion.a(request, null));
        } else {
            LoginClient.Result.INSTANCE.getClass();
            completeLogin(LoginClient.Result.Companion.b(request, error, errorMessage, errorCode));
        }
    }

    public void handleResultOk(@NotNull LoginClient.Request request, @NotNull Bundle extras) {
        LoginClient.Request request2;
        i.f(request, ProtocolConst.KEY_REQUEST);
        i.f(extras, "extras");
        try {
            LoginMethodHandler.Companion companion = LoginMethodHandler.INSTANCE;
            Set<String> permissions = request.getPermissions();
            AccessTokenSource tokenSource = getTokenSource();
            String applicationId = request.getApplicationId();
            companion.getClass();
            AccessToken accessTokenB = LoginMethodHandler.Companion.b(permissions, extras, tokenSource, applicationId);
            AuthenticationToken authenticationTokenD = LoginMethodHandler.Companion.d(extras, request.getNonce());
            LoginClient.Result.INSTANCE.getClass();
            request2 = request;
            try {
                completeLogin(new LoginClient.Result(request2, LoginClient.Result.Code.SUCCESS, accessTokenB, authenticationTokenD, null, null));
            } catch (FacebookException e) {
                e = e;
                completeLogin(LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, request2, null, e.getMessage()));
            }
        } catch (FacebookException e2) {
            e = e2;
            request2 = request;
        }
    }

    @Override // com.facebook.result.LoginMethodHandler
    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        if (data == null) {
            LoginClient.Result.INSTANCE.getClass();
            completeLogin(LoginClient.Result.Companion.a(pendingRequest, "Operation canceled"));
            return true;
        }
        if (resultCode == 0) {
            handleResultCancel(pendingRequest, data);
            return true;
        }
        if (resultCode != -1) {
            completeLogin(LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, pendingRequest, "Unexpected resultCode from authorization.", null));
            return true;
        }
        Bundle extras = data.getExtras();
        if (extras == null) {
            completeLogin(LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, pendingRequest, "Unexpected null from returned authorization data.", null));
            return true;
        }
        String error = getError(extras);
        Object obj = extras.get("error_code");
        String string = obj != null ? obj.toString() : null;
        String errorMessage = getErrorMessage(extras);
        String string2 = extras.getString("e2e");
        if (!p0.A(string2)) {
            logWebLoginCompleted(string2);
        }
        if (error == null && string == null && errorMessage == null && pendingRequest != null) {
            processSuccessResponse(pendingRequest, extras);
            return true;
        }
        handleResultError(pendingRequest, error, errorMessage, string);
        return true;
    }

    @Override // com.facebook.result.LoginMethodHandler
    public abstract int tryAuthorize(@NotNull LoginClient.Request request);

    public boolean tryIntent(@Nullable Intent intent, int requestCode) {
        if (intent == null || !isCallable(intent)) {
            return false;
        }
        Fragment fragment = getLoginClient().getFragment();
        l lVar = null;
        i iVar = fragment instanceof i ? (i) fragment : null;
        if (iVar != null) {
            d<Intent> dVar = iVar.d;
            if (dVar == null) {
                i.o("launcher");
                throw null;
            }
            dVar.b(intent);
            lVar = l.a;
        }
        return lVar != null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        i.f(parcel, "source");
        this.tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }
}
