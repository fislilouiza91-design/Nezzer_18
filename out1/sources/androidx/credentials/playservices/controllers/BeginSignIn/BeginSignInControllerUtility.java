package androidx.credentials.playservices.controllers.BeginSignIn;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.credentials.a1;
import androidx.credentials.b1;
import androidx.credentials.m;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.PublicKeyCredentialControllerUtility;
import androidx.credentials.x0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.common.internal.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/credentials/playservices/controllers/BeginSignIn/BeginSignInControllerUtility;", CodeInputView.EMPTY_TEXT, "()V", "Companion", "credentials-play-services-auth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BeginSignInControllerUtility {
    private static final long AUTH_MIN_VERSION_JSON_PARSING = 231815000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "BeginSignInUtility";

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/credentials/playservices/controllers/BeginSignIn/BeginSignInControllerUtility$Companion;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Landroid/content/Context;", "context", CodeInputView.EMPTY_TEXT, "determineDeviceGMSVersionCode", "(Landroid/content/Context;)J", "curAuthVersion", CodeInputView.EMPTY_TEXT, "needsBackwardsCompatibleRequest", "(J)Z", "Lzi1/a;", "option", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions;", "convertToGoogleIdTokenOption", "(Lzi1/a;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions;", "Landroidx/credentials/x0;", "request", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "constructBeginSignInRequest$credentials_play_services_auth_release", "(Landroidx/credentials/x0;Landroid/content/Context;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "constructBeginSignInRequest", "AUTH_MIN_VERSION_JSON_PARSING", "J", CodeInputView.EMPTY_TEXT, "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final BeginSignInRequest.GoogleIdTokenRequestOptions convertToGoogleIdTokenOption(zi1.a option) {
            BeginSignInRequest.GoogleIdTokenRequestOptions.a aVarBuilder = BeginSignInRequest.GoogleIdTokenRequestOptions.builder();
            option.getClass();
            aVarBuilder.c = false;
            String str = option.g;
            g.e(str);
            aVarBuilder.b = str;
            aVarBuilder.a = true;
            return aVarBuilder.a();
        }

        private final long determineDeviceGMSVersionCode(Context context) {
            PackageManager packageManager = context.getPackageManager();
            i.e(packageManager, "context.packageManager");
            return packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        }

        private final boolean needsBackwardsCompatibleRequest(long curAuthVersion) {
            return curAuthVersion < BeginSignInControllerUtility.AUTH_MIN_VERSION_JSON_PARSING;
        }

        @NotNull
        public final BeginSignInRequest constructBeginSignInRequest$credentials_play_services_auth_release(@NotNull x0 request, @NotNull Context context) throws JSONException {
            i.f(request, "request");
            i.f(context, "context");
            BeginSignInRequest.PasswordRequestOptions.builder().getClass();
            BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = new BeginSignInRequest.PasswordRequestOptions(false);
            BeginSignInRequest.GoogleIdTokenRequestOptions.a aVarBuilder = BeginSignInRequest.GoogleIdTokenRequestOptions.builder();
            aVarBuilder.a = false;
            BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptionsA = aVarBuilder.a();
            BeginSignInRequest.PasskeysRequestOptions.builder().getClass();
            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = new BeginSignInRequest.PasskeysRequestOptions(false, (byte[]) null, (String) null);
            BeginSignInRequest.PasskeyJsonRequestOptions.builder().getClass();
            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = new BeginSignInRequest.PasskeyJsonRequestOptions(false, (String) null);
            BeginSignInRequest.PasswordRequestOptions passwordRequestOptions2 = passwordRequestOptions;
            BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptionsConvertToGoogleIdTokenOption = googleIdTokenRequestOptionsA;
            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions2 = passkeysRequestOptions;
            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions2 = passkeyJsonRequestOptions;
            boolean z10 = false;
            while (true) {
                boolean z11 = false;
                for (m mVar : request.f2210a) {
                    if (mVar instanceof a1) {
                        passwordRequestOptions2 = new BeginSignInRequest.PasswordRequestOptions(true);
                        if (!z11 && !mVar.f2091e) {
                        }
                        z11 = true;
                    } else if ((mVar instanceof b1) && !z10) {
                        if (needsBackwardsCompatibleRequest(determineDeviceGMSVersionCode(context))) {
                            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptionsConvertToPlayAuthPasskeyRequest = PublicKeyCredentialControllerUtility.INSTANCE.convertToPlayAuthPasskeyRequest((b1) mVar);
                            g.i(passkeysRequestOptionsConvertToPlayAuthPasskeyRequest);
                            passkeysRequestOptions2 = passkeysRequestOptionsConvertToPlayAuthPasskeyRequest;
                        } else {
                            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptionsConvertToPlayAuthPasskeyJsonRequest = PublicKeyCredentialControllerUtility.INSTANCE.convertToPlayAuthPasskeyJsonRequest((b1) mVar);
                            g.i(passkeyJsonRequestOptionsConvertToPlayAuthPasskeyJsonRequest);
                            passkeyJsonRequestOptions2 = passkeyJsonRequestOptionsConvertToPlayAuthPasskeyJsonRequest;
                        }
                        z10 = true;
                    } else if (mVar instanceof zi1.a) {
                        zi1.a aVar = (zi1.a) mVar;
                        googleIdTokenRequestOptionsConvertToGoogleIdTokenOption = convertToGoogleIdTokenOption(aVar);
                        g.i(googleIdTokenRequestOptionsConvertToGoogleIdTokenOption);
                        if (!z11 && !aVar.h) {
                        }
                        z11 = true;
                    } else {
                        continue;
                    }
                }
                return new BeginSignInRequest(passwordRequestOptions2, googleIdTokenRequestOptionsConvertToGoogleIdTokenOption, (String) null, z11, 0, passkeysRequestOptions2, passkeyJsonRequestOptions2, false);
            }
        }

        private Companion() {
        }
    }
}
