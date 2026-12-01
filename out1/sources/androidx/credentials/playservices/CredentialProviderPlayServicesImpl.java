package androidx.credentials.playservices;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.g1;
import androidx.credentials.m;
import androidx.credentials.n;
import androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController;
import androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController;
import androidx.credentials.x0;
import androidx.credentials.y0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.gms.auth.api.identity.r;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.o;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010!\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u001e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020 0\u000fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R(\u0010%\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006."}, d2 = {"Landroidx/credentials/playservices/CredentialProviderPlayServicesImpl;", "Landroidx/credentials/n;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", CodeInputView.EMPTY_TEXT, "isGooglePlayServicesAvailable", "(Landroid/content/Context;)I", "Landroidx/credentials/x0;", "request", "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Landroidx/credentials/k;", "Landroidx/credentials/y0;", "Landroidx/credentials/exceptions/GetCredentialException;", "callback", "Lkotlin/l;", "onGetCredential", "(Landroid/content/Context;Landroidx/credentials/x0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroidx/credentials/k;)V", "Landroidx/credentials/b;", "Landroidx/credentials/c;", "Landroidx/credentials/exceptions/CreateCredentialException;", "onCreateCredential", "(Landroid/content/Context;Landroidx/credentials/b;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroidx/credentials/k;)V", CodeInputView.EMPTY_TEXT, "isAvailableOnDevice", "()Z", "Landroidx/credentials/a;", "Ljava/lang/Void;", "Landroidx/credentials/exceptions/ClearCredentialException;", "onClearCredential", "(Landroidx/credentials/a;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Landroidx/credentials/k;)V", "Landroid/content/Context;", "Lcom/google/android/gms/common/h;", "googleApiAvailability", "Lcom/google/android/gms/common/h;", "getGoogleApiAvailability", "()Lcom/google/android/gms/common/h;", "setGoogleApiAvailability", "(Lcom/google/android/gms/common/h;)V", "getGoogleApiAvailability$annotations", "()V", "Companion", "credentials-play-services-auth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class CredentialProviderPlayServicesImpl implements n {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "PlayServicesImpl";

    @NotNull
    private final Context context;

    @NotNull
    private com.google.android.gms.common.h googleApiAvailability;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/credentials/playservices/CredentialProviderPlayServicesImpl$Companion;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Landroid/os/CancellationSignal;", "cancellationSignal", "Lkotlin/Function0;", "Lkotlin/l;", "callback", "cancellationReviewerWithCallback$credentials_play_services_auth_release", "(Landroid/os/CancellationSignal;Lkv1/a;)V", "cancellationReviewerWithCallback", CodeInputView.EMPTY_TEXT, "cancellationReviewer$credentials_play_services_auth_release", "(Landroid/os/CancellationSignal;)Z", "cancellationReviewer", "Landroidx/credentials/x0;", "request", "isGetSignInIntentRequest$credentials_play_services_auth_release", "(Landroidx/credentials/x0;)Z", "isGetSignInIntentRequest", CodeInputView.EMPTY_TEXT, "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean cancellationReviewer$credentials_play_services_auth_release(@Nullable CancellationSignal cancellationSignal) {
            return cancellationSignal != null && cancellationSignal.isCanceled();
        }

        public final void cancellationReviewerWithCallback$credentials_play_services_auth_release(@Nullable CancellationSignal cancellationSignal, @NotNull kv1.a<l> callback) {
            kotlin.jvm.internal.i.f(callback, "callback");
            if (cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            callback.invoke();
        }

        public final boolean isGetSignInIntentRequest$credentials_play_services_auth_release(@NotNull x0 request) {
            kotlin.jvm.internal.i.f(request, "request");
            Iterator<m> it = request.f2210a.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof zi1.b) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public CredentialProviderPlayServicesImpl(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        this.context = context;
        this.googleApiAvailability = com.google.android.gms.common.h.d;
    }

    @VisibleForTesting
    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    private final int isGooglePlayServicesAvailable(Context context) {
        return this.googleApiAvailability.b(com.google.android.gms.common.i.a, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$0(kv1.l lVar, Object obj) {
        kotlin.jvm.internal.i.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$2(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, androidx.credentials.k kVar, Exception exc) {
        kotlin.jvm.internal.i.f(credentialProviderPlayServicesImpl, "this$0");
        kotlin.jvm.internal.i.f(executor, "$executor");
        kotlin.jvm.internal.i.f(kVar, "$callback");
        kotlin.jvm.internal.i.f(exc, "e");
        INSTANCE.cancellationReviewerWithCallback$credentials_play_services_auth_release(cancellationSignal, new CredentialProviderPlayServicesImpl$onClearCredential$2$1$1(exc, executor, kVar));
    }

    @NotNull
    public final com.google.android.gms.common.h getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // androidx.credentials.n
    public boolean isAvailableOnDevice() {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context);
        boolean z10 = iIsGooglePlayServicesAvailable == 0;
        if (!z10) {
            new ConnectionResult(iIsGooglePlayServicesAvailable).toString();
        }
        return z10;
    }

    @Override // androidx.credentials.n
    public void onClearCredential(@NotNull androidx.credentials.a request, @Nullable final CancellationSignal cancellationSignal, @NotNull final Executor executor, @NotNull final androidx.credentials.k<Void, ClearCredentialException> callback) {
        int i10 = 0;
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(executor, "executor");
        kotlin.jvm.internal.i.f(callback, "callback");
        if (INSTANCE.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        Context context = this.context;
        com.google.android.gms.common.internal.g.i(context);
        com.google.android.gms.internal.auth-api.i iVar = new com.google.android.gms.internal.auth-api.i(context, new r());
        ((com.google.android.gms.common.api.d) iVar).a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = com.google.android.gms.common.api.e.a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((com.google.android.gms.common.api.e) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        com.google.android.gms.common.api.internal.g.a();
        o.a aVarA = o.a();
        aVarA.c = new Feature[]{com.google.android.gms.internal.auth-api.k.a};
        aVarA.a = new com.google.android.gms.internal.auth-api.e(iVar);
        aVarA.b = false;
        aVarA.d = 1554;
        b0 b0VarB = iVar.b(1, aVarA.a());
        a aVar = new a(new kv1.l<Void, l>() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl.onClearCredential.1

            /* JADX INFO: renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            public static final class C00191 extends Lambda implements kv1.a<l> {
                final /* synthetic */ androidx.credentials.k<Void, ClearCredentialException> $callback;
                final /* synthetic */ Executor $executor;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00191(Executor executor, androidx.credentials.k<Void, ClearCredentialException> kVar) {
                    super(0);
                    this.$executor = executor;
                    this.$callback = kVar;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$0(androidx.credentials.k kVar) {
                    kotlin.jvm.internal.i.f(kVar, "$callback");
                    kVar.onResult(null);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m24invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m24invoke() {
                    Executor executor = this.$executor;
                    final androidx.credentials.k<Void, ClearCredentialException> kVar = this.$callback;
                    executor.execute(new Runnable() { // from class: androidx.credentials.playservices.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            CredentialProviderPlayServicesImpl.AnonymousClass1.C00191.invoke$lambda$0(kVar);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Void) obj);
                return l.a;
            }

            public final void invoke(Void r6) {
                CredentialProviderPlayServicesImpl.INSTANCE.cancellationReviewerWithCallback$credentials_play_services_auth_release(cancellationSignal, new C00191(executor, callback));
            }
        }, i10);
        b0VarB.getClass();
        b0VarB.f(xi1.i.a, aVar);
        b0VarB.e(new xi1.d() { // from class: androidx.credentials.playservices.b
            public final void onFailure(Exception exc) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$2(this.f2096a, cancellationSignal, executor, callback, exc);
            }
        });
    }

    @Override // androidx.credentials.n
    public void onCreateCredential(@NotNull Context context, @NotNull androidx.credentials.b request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull androidx.credentials.k<androidx.credentials.c, CreateCredentialException> callback) {
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(executor, "executor");
        kotlin.jvm.internal.i.f(callback, "callback");
        if (INSTANCE.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (request instanceof androidx.credentials.f) {
            CredentialProviderCreatePasswordController.INSTANCE.getInstance(context).invokePlayServices((androidx.credentials.f) request, callback, executor, cancellationSignal);
        } else {
            if (!(request instanceof androidx.credentials.h)) {
                throw new UnsupportedOperationException("Create Credential request is unsupported, not password or publickeycredential");
            }
            CredentialProviderCreatePublicKeyCredentialController.INSTANCE.getInstance(context).invokePlayServices((androidx.credentials.h) request, callback, executor, cancellationSignal);
        }
    }

    @RequiresApi(34)
    public void onGetCredential(@NotNull Context context, @NotNull g1 g1Var, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull androidx.credentials.k kVar) {
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(g1Var, "pendingGetCredentialHandle");
        kotlin.jvm.internal.i.f(executor, "executor");
        kotlin.jvm.internal.i.f(kVar, "callback");
    }

    @RequiresApi(34)
    public void onPrepareCredential(@NotNull x0 x0Var, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull androidx.credentials.k kVar) {
        kotlin.jvm.internal.i.f(x0Var, "request");
        kotlin.jvm.internal.i.f(executor, "executor");
        kotlin.jvm.internal.i.f(kVar, "callback");
    }

    public final void setGoogleApiAvailability(@NotNull com.google.android.gms.common.h hVar) {
        kotlin.jvm.internal.i.f(hVar, "<set-?>");
        this.googleApiAvailability = hVar;
    }

    @Override // androidx.credentials.n
    public void onGetCredential(@NotNull Context context, @NotNull x0 request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull androidx.credentials.k<y0, GetCredentialException> callback) {
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(executor, "executor");
        kotlin.jvm.internal.i.f(callback, "callback");
        Companion companion = INSTANCE;
        if (companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (companion.isGetSignInIntentRequest$credentials_play_services_auth_release(request)) {
            new CredentialProviderGetSignInIntentController(context).invokePlayServices(request, callback, executor, cancellationSignal);
        } else {
            new CredentialProviderBeginSignInController(context).invokePlayServices(request, callback, executor, cancellationSignal);
        }
    }
}
