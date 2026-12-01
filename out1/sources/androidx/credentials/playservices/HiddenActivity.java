package androidx.credentials.playservices;

import ah.w;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import kotlin.Metadata;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xi1.b0;
import xi1.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\bJ)\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/credentials/playservices/HiddenActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "restoreState", "(Landroid/os/Bundle;)V", "handleCreatePublicKeyCredential", "Landroid/os/ResultReceiver;", "resultReceiver", CodeInputView.EMPTY_TEXT, "errName", "errMsg", "setupFailure", "(Landroid/os/ResultReceiver;Ljava/lang/String;Ljava/lang/String;)V", "handleGetSignInIntent", "handleBeginSignIn", "handleCreatePassword", "onCreate", "outState", "onSaveInstanceState", CodeInputView.EMPTY_TEXT, "requestCode", "resultCode", "Landroid/content/Intent;", AHEScrollableLayout.MSG_PROPERTY_data, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/os/ResultReceiver;", CodeInputView.EMPTY_TEXT, "mWaitingForActivityResult", "Z", "Companion", "credentials-play-services-auth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class HiddenActivity extends Activity {
    private static final int DEFAULT_VALUE = 1;

    @NotNull
    private static final String KEY_AWAITING_RESULT = "androidx.credentials.playservices.AWAITING_RESULT";

    @NotNull
    private static final String TAG = "HiddenActivity";
    private boolean mWaitingForActivityResult;

    @Nullable
    private ResultReceiver resultReceiver;

    private final void handleBeginSignIn() {
        b0 b0VarB;
        int i10 = 0;
        BeginSignInRequest parcelableExtra = getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        final int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (parcelableExtra != null) {
            com.google.android.gms.internal.auth-api.i iVarA = com.google.android.gms.auth.api.identity.a.a(this);
            BeginSignInRequest.a aVarZba = BeginSignInRequest.zba(parcelableExtra);
            String str = iVarA.k;
            aVarZba.getClass();
            BeginSignInRequest beginSignInRequest = new BeginSignInRequest(aVarZba.a, aVarZba.b, str, aVarZba.e, aVarZba.f, aVarZba.c, aVarZba.d, aVarZba.g);
            o.a aVarA = o.a();
            aVarA.c = new Feature[]{new Feature("auth_api_credentials_begin_sign_in", 8L)};
            aVarA.a = new com.google.android.gms.internal.auth-api.f(iVarA, beginSignInRequest);
            aVarA.b = false;
            aVarA.d = 1553;
            b0VarB = iVarA.b(0, aVarA.a());
            j jVar = new j(new l<BeginSignInResult, kotlin.l>() { // from class: androidx.credentials.playservices.HiddenActivity$handleBeginSignIn$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((BeginSignInResult) obj);
                    return kotlin.l.a;
                }

                public final void invoke(BeginSignInResult beginSignInResult) {
                    try {
                        this.this$0.mWaitingForActivityResult = true;
                        this.this$0.startIntentSenderForResult(beginSignInResult.getPendingIntent().getIntentSender(), intExtra, null, 0, 0, 0, null);
                    } catch (IntentSender.SendIntentException e10) {
                        HiddenActivity hiddenActivity = this.this$0;
                        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
                        kotlin.jvm.internal.i.c(resultReceiver);
                        hiddenActivity.setupFailure(resultReceiver, CredentialProviderBaseController.GET_UNKNOWN, "During begin sign in, one tap ui intent sender failure: " + e10.getMessage());
                    }
                }
            }, i10);
            b0VarB.getClass();
            z zVar = xi1.i.a;
            b0VarB.f(zVar, jVar);
            b0VarB.d(zVar, new k(this));
        } else {
            b0VarB = null;
        }
        if (b0VarB == null) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleBeginSignIn$lambda$10$lambda$8(l lVar, Object obj) {
        kotlin.jvm.internal.i.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleBeginSignIn$lambda$10$lambda$9(HiddenActivity hiddenActivity, Exception exc) {
        kotlin.jvm.internal.i.f(hiddenActivity, "this$0");
        kotlin.jvm.internal.i.f(exc, "e");
        String str = ((exc instanceof ApiException) && CredentialProviderBaseController.INSTANCE.getRetryables().contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? CredentialProviderBaseController.GET_INTERRUPTED : CredentialProviderBaseController.GET_NO_CREDENTIALS;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        kotlin.jvm.internal.i.c(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, ah1.d.a(exc, new StringBuilder("During begin sign in, failure response from one tap: ")));
    }

    private final void handleCreatePassword() {
        b0 b0VarB;
        int i10 = 0;
        SavePasswordRequest parcelableExtra = getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        final int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (parcelableExtra != null) {
            com.google.android.gms.internal.auth-api.c cVar = new com.google.android.gms.internal.auth-api.c(this, new com.google.android.gms.auth.api.identity.f());
            SavePasswordRequest.a aVarZba = SavePasswordRequest.zba(parcelableExtra);
            String str = cVar.k;
            aVarZba.b = str;
            SavePasswordRequest savePasswordRequest = new SavePasswordRequest(aVarZba.a, str, aVarZba.c);
            o.a aVarA = o.a();
            aVarA.c = new Feature[]{com.google.android.gms.internal.auth-api.k.b};
            aVarA.a = new com.google.android.gms.internal.auth-api.a(cVar, savePasswordRequest);
            aVarA.b = false;
            aVarA.d = 1536;
            b0VarB = cVar.b(0, aVarA.a());
            g gVar = new g(new l<SavePasswordResult, kotlin.l>() { // from class: androidx.credentials.playservices.HiddenActivity$handleCreatePassword$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SavePasswordResult) obj);
                    return kotlin.l.a;
                }

                public final void invoke(SavePasswordResult savePasswordResult) {
                    try {
                        this.this$0.mWaitingForActivityResult = true;
                        this.this$0.startIntentSenderForResult(savePasswordResult.getPendingIntent().getIntentSender(), intExtra, null, 0, 0, 0, null);
                    } catch (IntentSender.SendIntentException e10) {
                        HiddenActivity hiddenActivity = this.this$0;
                        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
                        kotlin.jvm.internal.i.c(resultReceiver);
                        hiddenActivity.setupFailure(resultReceiver, CredentialProviderBaseController.CREATE_UNKNOWN, "During save password, found UI intent sender failure: " + e10.getMessage());
                    }
                }
            });
            b0VarB.getClass();
            z zVar = xi1.i.a;
            b0VarB.f(zVar, gVar);
            b0VarB.d(zVar, new h(this, i10));
        } else {
            b0VarB = null;
        }
        if (b0VarB == null) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreatePassword$lambda$14$lambda$12(l lVar, Object obj) {
        kotlin.jvm.internal.i.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreatePassword$lambda$14$lambda$13(HiddenActivity hiddenActivity, Exception exc) {
        kotlin.jvm.internal.i.f(hiddenActivity, "this$0");
        kotlin.jvm.internal.i.f(exc, "e");
        String str = ((exc instanceof ApiException) && CredentialProviderBaseController.INSTANCE.getRetryables().contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? CredentialProviderBaseController.CREATE_INTERRUPTED : CredentialProviderBaseController.CREATE_UNKNOWN;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        kotlin.jvm.internal.i.c(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, ah1.d.a(exc, new StringBuilder("During save password, found password failure response from one tap ")));
    }

    private final void handleCreatePublicKeyCredential() {
        b0 b0VarB;
        PublicKeyCredentialCreationOptions parcelableExtra = getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        final int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (parcelableExtra != null) {
            int i10 = ji1.a.a;
            com.google.android.gms.common.api.a.d.c cVar = com.google.android.gms.common.api.a.d.b0;
            com.google.android.gms.common.api.internal.a aVar = new com.google.android.gms.common.api.internal.a();
            Looper mainLooper = getMainLooper();
            com.google.android.gms.common.internal.g.j(mainLooper, "Looper must not be null.");
            com.google.android.gms.fido.fido2.a aVar2 = new com.google.android.gms.fido.fido2.a(this, this, com.google.android.gms.fido.fido2.a.k, cVar, new com.google.android.gms.common.api.d.a(aVar, mainLooper));
            o.a aVarA = o.a();
            aVarA.a = new com.google.android.gms.fido.fido2.c(aVar2, parcelableExtra);
            aVarA.d = 5407;
            b0VarB = aVar2.b(0, aVarA.a());
            e eVar = new e(new l<PendingIntent, kotlin.l>() { // from class: androidx.credentials.playservices.HiddenActivity$handleCreatePublicKeyCredential$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PendingIntent) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull PendingIntent pendingIntent) {
                    kotlin.jvm.internal.i.f(pendingIntent, "result");
                    try {
                        this.this$0.mWaitingForActivityResult = true;
                        this.this$0.startIntentSenderForResult(pendingIntent.getIntentSender(), intExtra, null, 0, 0, 0, null);
                    } catch (IntentSender.SendIntentException e10) {
                        HiddenActivity hiddenActivity = this.this$0;
                        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
                        kotlin.jvm.internal.i.c(resultReceiver);
                        hiddenActivity.setupFailure(resultReceiver, CredentialProviderBaseController.CREATE_UNKNOWN, "During public key credential, found IntentSender failure on public key creation: " + e10.getMessage());
                    }
                }
            });
            b0VarB.getClass();
            z zVar = xi1.i.a;
            b0VarB.f(zVar, eVar);
            b0VarB.d(zVar, new f(this));
        } else {
            b0VarB = null;
        }
        if (b0VarB == null) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreatePublicKeyCredential$lambda$2$lambda$0(l lVar, Object obj) {
        kotlin.jvm.internal.i.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreatePublicKeyCredential$lambda$2$lambda$1(HiddenActivity hiddenActivity, Exception exc) {
        kotlin.jvm.internal.i.f(hiddenActivity, "this$0");
        kotlin.jvm.internal.i.f(exc, "e");
        String str = ((exc instanceof ApiException) && CredentialProviderBaseController.INSTANCE.getRetryables().contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? CredentialProviderBaseController.CREATE_INTERRUPTED : CredentialProviderBaseController.CREATE_UNKNOWN;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        kotlin.jvm.internal.i.c(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, ah1.d.a(exc, new StringBuilder("During create public key credential, fido registration failure: ")));
    }

    private final void handleGetSignInIntent() {
        b0 b0VarB;
        GetSignInIntentRequest parcelableExtra = getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        int i10 = 1;
        final int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (parcelableExtra != null) {
            com.google.android.gms.internal.auth-api.i iVarA = com.google.android.gms.auth.api.identity.a.a(this);
            GetSignInIntentRequest.a aVarZba = GetSignInIntentRequest.zba(parcelableExtra);
            String str = iVarA.k;
            aVarZba.getClass();
            GetSignInIntentRequest getSignInIntentRequest = new GetSignInIntentRequest(aVarZba.a, aVarZba.b, str, aVarZba.c, aVarZba.d, aVarZba.e);
            o.a aVarA = o.a();
            aVarA.c = new Feature[]{com.google.android.gms.internal.auth-api.k.c};
            aVarA.a = new com.google.android.gms.internal.auth-api.g(iVarA, getSignInIntentRequest);
            aVarA.d = 1555;
            b0VarB = iVarA.b(0, aVarA.a());
            w wVar = new w(new l<PendingIntent, kotlin.l>() { // from class: androidx.credentials.playservices.HiddenActivity$handleGetSignInIntent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PendingIntent) obj);
                    return kotlin.l.a;
                }

                public final void invoke(PendingIntent pendingIntent) {
                    try {
                        this.this$0.mWaitingForActivityResult = true;
                        this.this$0.startIntentSenderForResult(pendingIntent.getIntentSender(), intExtra, null, 0, 0, 0, null);
                    } catch (IntentSender.SendIntentException e10) {
                        HiddenActivity hiddenActivity = this.this$0;
                        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
                        kotlin.jvm.internal.i.c(resultReceiver);
                        hiddenActivity.setupFailure(resultReceiver, CredentialProviderBaseController.GET_UNKNOWN, "During get sign-in intent, one tap ui intent sender failure: " + e10.getMessage());
                    }
                }
            }, i10);
            b0VarB.getClass();
            z zVar = xi1.i.a;
            b0VarB.f(zVar, wVar);
            b0VarB.d(zVar, new i(this));
        } else {
            b0VarB = null;
        }
        if (b0VarB == null) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetSignInIntent$lambda$6$lambda$4(l lVar, Object obj) {
        kotlin.jvm.internal.i.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetSignInIntent$lambda$6$lambda$5(HiddenActivity hiddenActivity, Exception exc) {
        kotlin.jvm.internal.i.f(hiddenActivity, "this$0");
        kotlin.jvm.internal.i.f(exc, "e");
        String str = ((exc instanceof ApiException) && CredentialProviderBaseController.INSTANCE.getRetryables().contains(Integer.valueOf(((ApiException) exc).getStatusCode()))) ? CredentialProviderBaseController.GET_INTERRUPTED : CredentialProviderBaseController.GET_NO_CREDENTIALS;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        kotlin.jvm.internal.i.c(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, ah1.d.a(exc, new StringBuilder("During get sign-in intent, failure response from one tap: ")));
    }

    private final void restoreState(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            this.mWaitingForActivityResult = savedInstanceState.getBoolean(KEY_AWAITING_RESULT, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupFailure(ResultReceiver resultReceiver, String errName, String errMsg) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(CredentialProviderBaseController.FAILURE_RESPONSE_TAG, true);
        bundle.putString(CredentialProviderBaseController.EXCEPTION_TYPE_TAG, errName);
        bundle.putString(CredentialProviderBaseController.EXCEPTION_MESSAGE_TAG, errMsg);
        resultReceiver.send(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, bundle);
        finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Bundle bundle = new Bundle();
        bundle.putBoolean(CredentialProviderBaseController.FAILURE_RESPONSE_TAG, false);
        bundle.putInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, requestCode);
        bundle.putParcelable(CredentialProviderBaseController.RESULT_DATA_TAG, data);
        ResultReceiver resultReceiver = this.resultReceiver;
        if (resultReceiver != null) {
            resultReceiver.send(resultCode, bundle);
        }
        this.mWaitingForActivityResult = false;
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra(CredentialProviderBaseController.TYPE_TAG);
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra(CredentialProviderBaseController.RESULT_RECEIVER_TAG);
        this.resultReceiver = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        restoreState(savedInstanceState);
        if (this.mWaitingForActivityResult) {
            return;
        }
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals(CredentialProviderBaseController.BEGIN_SIGN_IN_TAG)) {
                        handleBeginSignIn();
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals(CredentialProviderBaseController.CREATE_PUBLIC_KEY_CREDENTIAL_TAG)) {
                        handleCreatePublicKeyCredential();
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals(CredentialProviderBaseController.CREATE_PASSWORD_TAG)) {
                        handleCreatePassword();
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals(CredentialProviderBaseController.SIGN_IN_INTENT_TAG)) {
                        handleGetSignInIntent();
                        return;
                    }
                    break;
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        kotlin.jvm.internal.i.f(outState, "outState");
        outState.putBoolean(KEY_AWAITING_RESULT, this.mWaitingForActivityResult);
        super.onSaveInstanceState(outState);
    }
}
