package androidx.credentials;

import android.app.Activity;
import android.content.Context;
import android.credentials.ClearCredentialStateException;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialRequest;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialUnknownException;
import androidx.credentials.exceptions.ClearCredentialUnsupportedException;
import androidx.credentials.exceptions.CreateCredentialCancellationException;
import androidx.credentials.exceptions.CreateCredentialCustomException;
import androidx.credentials.exceptions.CreateCredentialInterruptedException;
import androidx.credentials.exceptions.CreateCredentialNoCreateOptionException;
import androidx.credentials.exceptions.CreateCredentialUnknownException;
import androidx.credentials.exceptions.CreateCredentialUnsupportedException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialCustomException;
import androidx.credentials.exceptions.GetCredentialInterruptedException;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import androidx.credentials.exceptions.GetCredentialUnsupportedException;
import androidx.credentials.exceptions.NoCredentialException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialDomException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialException;
import androidx.credentials.internal.FrameworkClassParsingException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(34)
@SourceDebugExtension({"SMAP\nCredentialProviderFrameworkImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CredentialProviderFrameworkImpl.kt\nandroidx/credentials/CredentialProviderFrameworkImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1855#2,2:398\n*S KotlinDebug\n*F\n+ 1 CredentialProviderFrameworkImpl.kt\nandroidx/credentials/CredentialProviderFrameworkImpl\n*L\n243#1:398,2\n*E\n"})
public final class CredentialProviderFrameworkImpl implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final CredentialManager f2062a;

    public static final class a implements OutcomeReceiver<Void, ClearCredentialStateException> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ o61.i.d f2063a;

        public a(o61.i.d dVar) {
            this.f2063a = dVar;
        }

        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th2) {
            kotlin.jvm.internal.i.f(q0.a(th2), "error");
            this.f2063a.a(new ClearCredentialUnknownException(null, 1, null));
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(Void r6) {
            this.f2063a.onResult(r6);
        }
    }

    public static final class b implements OutcomeReceiver<CreateCredentialResponse, CreateCredentialException> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k<androidx.credentials.c, androidx.credentials.exceptions.CreateCredentialException> f2064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.credentials.b f2065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CredentialProviderFrameworkImpl f2066c;

        public b(k<androidx.credentials.c, androidx.credentials.exceptions.CreateCredentialException> kVar, androidx.credentials.b bVar, CredentialProviderFrameworkImpl credentialProviderFrameworkImpl) {
            this.f2064a = kVar;
            this.f2065b = bVar;
            this.f2066c = credentialProviderFrameworkImpl;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:19:0x005e  */
        /* JADX WARN: Code duplicated, block: B:21:0x0070  */
        /* JADX WARN: Code duplicated, block: B:22:0x0085  */
        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th2) {
            androidx.credentials.exceptions.CreateCredentialException createCredentialCustomException;
            CreateCredentialException createCredentialExceptionA = r0.a(th2);
            kotlin.jvm.internal.i.f(createCredentialExceptionA, "error");
            k<androidx.credentials.c, androidx.credentials.exceptions.CreateCredentialException> kVar = this.f2064a;
            this.f2066c.getClass();
            switch (createCredentialExceptionA.getType()) {
                case "android.credentials.CreateCredentialException.TYPE_USER_CANCELED":
                    createCredentialCustomException = new CreateCredentialCancellationException(createCredentialExceptionA.getMessage());
                    break;
                case "android.credentials.CreateCredentialException.TYPE_UNKNOWN":
                    createCredentialCustomException = new CreateCredentialUnknownException(createCredentialExceptionA.getMessage());
                    break;
                case "android.credentials.CreateCredentialException.TYPE_INTERRUPTED":
                    createCredentialCustomException = new CreateCredentialInterruptedException(createCredentialExceptionA.getMessage());
                    break;
                case "android.credentials.CreateCredentialException.TYPE_NO_CREATE_OPTIONS":
                    createCredentialCustomException = new CreateCredentialNoCreateOptionException(createCredentialExceptionA.getMessage());
                    break;
                default:
                    String type = createCredentialExceptionA.getType();
                    kotlin.jvm.internal.i.e(type, "error.type");
                    if (!kotlin.text.t.t(type, CreatePublicKeyCredentialDomException.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION, false)) {
                        String type2 = createCredentialExceptionA.getType();
                        kotlin.jvm.internal.i.e(type2, "error.type");
                        createCredentialCustomException = new CreateCredentialCustomException(type2, createCredentialExceptionA.getMessage());
                    } else {
                        CreatePublicKeyCredentialException.Companion aVar = CreatePublicKeyCredentialException.INSTANCE;
                        String type3 = createCredentialExceptionA.getType();
                        kotlin.jvm.internal.i.e(type3, "error.type");
                        String message = createCredentialExceptionA.getMessage();
                        aVar.getClass();
                        createCredentialCustomException = CreatePublicKeyCredentialException.Companion.a(type3, message);
                    }
                    break;
            }
            kVar.a(createCredentialCustomException);
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(CreateCredentialResponse createCredentialResponse) {
            androidx.credentials.c dVar;
            CreateCredentialResponse createCredentialResponseA = s0.a(createCredentialResponse);
            kotlin.jvm.internal.i.f(createCredentialResponseA, "response");
            k<androidx.credentials.c, androidx.credentials.exceptions.CreateCredentialException> kVar = this.f2064a;
            String str = this.f2065b.f2069a;
            Bundle data = createCredentialResponseA.getData();
            kotlin.jvm.internal.i.e(data, "response.data");
            try {
                if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                    dVar = new g(data);
                } else {
                    if (!str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                        throw new FrameworkClassParsingException();
                    }
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
                        kotlin.jvm.internal.i.c(string);
                        dVar = new i(string, data);
                    } catch (Exception unused) {
                        throw new FrameworkClassParsingException();
                    }
                }
            } catch (FrameworkClassParsingException unused2) {
                dVar = new d(str, data);
                if (str.length() <= 0) {
                    throw new IllegalArgumentException("type should not be empty");
                }
            }
            kVar.onResult(dVar);
        }
    }

    public static final class c implements OutcomeReceiver<GetCredentialResponse, GetCredentialException> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k<y0, androidx.credentials.exceptions.GetCredentialException> f2067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CredentialProviderFrameworkImpl f2068b;

        public c(k<y0, androidx.credentials.exceptions.GetCredentialException> kVar, CredentialProviderFrameworkImpl credentialProviderFrameworkImpl) {
            this.f2067a = kVar;
            this.f2068b = credentialProviderFrameworkImpl;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:19:0x005e  */
        /* JADX WARN: Code duplicated, block: B:21:0x0070  */
        /* JADX WARN: Code duplicated, block: B:22:0x0085  */
        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th2) {
            androidx.credentials.exceptions.GetCredentialException getCredentialCustomException;
            GetCredentialException getCredentialExceptionA = u0.a(th2);
            kotlin.jvm.internal.i.f(getCredentialExceptionA, "error");
            k<y0, androidx.credentials.exceptions.GetCredentialException> kVar = this.f2067a;
            this.f2068b.getClass();
            switch (getCredentialExceptionA.getType()) {
                case "android.credentials.GetCredentialException.TYPE_UNKNOWN":
                    getCredentialCustomException = new GetCredentialUnknownException(getCredentialExceptionA.getMessage());
                    break;
                case "android.credentials.GetCredentialException.TYPE_INTERRUPTED":
                    getCredentialCustomException = new GetCredentialInterruptedException(getCredentialExceptionA.getMessage());
                    break;
                case "android.credentials.GetCredentialException.TYPE_USER_CANCELED":
                    getCredentialCustomException = new GetCredentialCancellationException(getCredentialExceptionA.getMessage());
                    break;
                case "android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL":
                    getCredentialCustomException = new NoCredentialException(getCredentialExceptionA.getMessage());
                    break;
                default:
                    String type = getCredentialExceptionA.getType();
                    kotlin.jvm.internal.i.e(type, "error.type");
                    if (!kotlin.text.t.t(type, GetPublicKeyCredentialDomException.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION, false)) {
                        String type2 = getCredentialExceptionA.getType();
                        kotlin.jvm.internal.i.e(type2, "error.type");
                        getCredentialCustomException = new GetCredentialCustomException(type2, getCredentialExceptionA.getMessage());
                    } else {
                        GetPublicKeyCredentialException.Companion aVar = GetPublicKeyCredentialException.INSTANCE;
                        String type3 = getCredentialExceptionA.getType();
                        kotlin.jvm.internal.i.e(type3, "error.type");
                        String message = getCredentialExceptionA.getMessage();
                        aVar.getClass();
                        getCredentialCustomException = GetPublicKeyCredentialException.Companion.a(type3, message);
                    }
                    break;
            }
            kVar.a(getCredentialCustomException);
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(GetCredentialResponse getCredentialResponse) {
            j w0Var;
            GetCredentialResponse getCredentialResponseA = v0.a(getCredentialResponse);
            kotlin.jvm.internal.i.f(getCredentialResponseA, "response");
            k<y0, androidx.credentials.exceptions.GetCredentialException> kVar = this.f2067a;
            this.f2068b.getClass();
            Credential credential = getCredentialResponseA.getCredential();
            kotlin.jvm.internal.i.e(credential, "response.credential");
            String type = credential.getType();
            kotlin.jvm.internal.i.e(type, "credential.type");
            Bundle data = credential.getData();
            kotlin.jvm.internal.i.e(data, "credential.data");
            try {
                if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_ID");
                        String string2 = data.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                        kotlin.jvm.internal.i.c(string);
                        kotlin.jvm.internal.i.c(string2);
                        w0Var = new c1(data, string, string2);
                    } catch (Exception unused) {
                        throw new FrameworkClassParsingException();
                    }
                } else {
                    if (!type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                        throw new FrameworkClassParsingException();
                    }
                    try {
                        String string3 = data.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                        kotlin.jvm.internal.i.c(string3);
                        w0Var = new h1(string3, data);
                    } catch (Exception unused2) {
                        throw new FrameworkClassParsingException();
                    }
                }
            } catch (FrameworkClassParsingException unused3) {
                w0Var = new w0(type, data);
            }
            kVar.onResult(new y0(w0Var));
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.CredentialProviderFrameworkImpl$onGetCredential$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    final class C02421 extends Lambda implements kv1.a<kotlin.l> {
        final /* synthetic */ k<y0, androidx.credentials.exceptions.GetCredentialException> $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02421(k<y0, androidx.credentials.exceptions.GetCredentialException> kVar) {
            super(0);
            this.$callback = kVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m16invoke();
            return kotlin.l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m16invoke() {
            this.$callback.a(new GetCredentialUnsupportedException("Your device doesn't support credential manager"));
        }
    }

    public CredentialProviderFrameworkImpl(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        this.f2062a = k0.a(context.getSystemService("credential"));
    }

    @Override // androidx.credentials.n
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.f2062a != null;
    }

    @Override // androidx.credentials.n
    public final void onClearCredential(@NotNull androidx.credentials.a aVar, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull final k<Void, ClearCredentialException> kVar) {
        kotlin.jvm.internal.i.f(executor, "executor");
        kv1.a<kotlin.l> aVar2 = new kv1.a<kotlin.l>() { // from class: androidx.credentials.CredentialProviderFrameworkImpl.onClearCredential.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m14invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m14invoke() {
                kVar.a(new ClearCredentialUnsupportedException("Your device doesn't support credential manager"));
            }
        };
        CredentialManager credentialManager = this.f2062a;
        if (credentialManager == null) {
            aVar2.invoke();
            return;
        }
        a aVar3 = new a((o61.i.d) kVar);
        kotlin.jvm.internal.i.c(credentialManager);
        a0.b();
        credentialManager.clearCredentialState(p.a(new Bundle()), cancellationSignal, (ExecutorService) executor, aVar3);
    }

    @Override // androidx.credentials.n
    public final void onCreateCredential(@NotNull Context context, @NotNull androidx.credentials.b bVar, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull final k<androidx.credentials.c, androidx.credentials.exceptions.CreateCredentialException> kVar) {
        int i10;
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(executor, "executor");
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: androidx.credentials.CredentialProviderFrameworkImpl.onCreateCredential.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m15invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m15invoke() {
                kVar.a(new CreateCredentialUnsupportedException("Your device doesn't support credential manager"));
            }
        };
        CredentialManager credentialManager = this.f2062a;
        if (credentialManager == null) {
            aVar.invoke();
            return;
        }
        b bVar2 = new b(kVar, bVar, this);
        kotlin.jvm.internal.i.c(credentialManager);
        q.a();
        androidx.credentials.b.a aVar2 = bVar.f2072d;
        Bundle bundle = new Bundle();
        bundle.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", aVar2.f2073a);
        String str = aVar2.f2074b;
        if (!TextUtils.isEmpty(str)) {
            bundle.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("androidx.credentials.BUNDLE_KEY_DEFAULT_PROVIDER", null);
        }
        if (bVar instanceof f) {
            i10 = 2131232414;
        } else {
            i10 = bVar instanceof h ? 2131232413 : 2131232408;
        }
        Activity activity = (Activity) context;
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(activity, i10));
        Bundle bundle2 = bVar.f2070b;
        bundle2.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = p0.a(bVar.f2069a, bundle2, bVar.f2071c).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        kotlin.jvm.internal.i.e(alwaysSendAppInfoToProvider, "Builder(request.type,\n  …ndAppInfoToProvider(true)");
        CreateCredentialRequest createCredentialRequestBuild = alwaysSendAppInfoToProvider.build();
        kotlin.jvm.internal.i.e(createCredentialRequestBuild, "createCredentialRequestBuilder.build()");
        credentialManager.createCredential(activity, createCredentialRequestBuild, cancellationSignal, (ExecutorService) executor, bVar2);
    }

    @Override // androidx.credentials.n
    public final void onGetCredential(@NotNull Context context, @NotNull x0 x0Var, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull final k<y0, androidx.credentials.exceptions.GetCredentialException> kVar) {
        kotlin.jvm.internal.i.f(executor, "executor");
        kv1.a<kotlin.l> aVar = new kv1.a<kotlin.l>() { // from class: androidx.credentials.CredentialProviderFrameworkImpl.onGetCredential.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m17invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m17invoke() {
                kVar.a(new GetCredentialUnsupportedException("Your device doesn't support credential manager"));
            }
        };
        CredentialManager credentialManager = this.f2062a;
        if (credentialManager == null) {
            aVar.invoke();
            return;
        }
        c cVar = new c(kVar, this);
        kotlin.jvm.internal.i.c(credentialManager);
        n0.a();
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", x0Var.f2211b);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builderA = l0.a(bundle);
        for (m mVar : x0Var.f2210a) {
            o0.a();
            builderA.addCredentialOption(m0.a(mVar.f2087a, mVar.f2088b, mVar.f2089c).setIsSystemProviderRequired(mVar.f2090d).setAllowedProviders(mVar.f2092f).build());
        }
        GetCredentialRequest getCredentialRequestBuild = builderA.build();
        kotlin.jvm.internal.i.e(getCredentialRequestBuild, "builder.build()");
        credentialManager.getCredential((Activity) context, getCredentialRequestBuild, cancellationSignal, (ExecutorService) executor, (OutcomeReceiver<GetCredentialResponse, GetCredentialException>) cVar);
    }
}
