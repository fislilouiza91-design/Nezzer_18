package androidx.credentials.provider;

import android.app.slice.Slice;
import android.credentials.ClearCredentialStateException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.BeginCreateCredentialResponse;
import android.service.credentials.BeginGetCredentialOption;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.BeginGetCredentialResponse;
import android.service.credentials.CallingAppInfo;
import android.service.credentials.ClearCredentialStateRequest;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.internal.FrameworkClassParsingException;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(34)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\b¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\b¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u001a0\bH&¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\bH&¢\u0006\u0004\b \u0010!J3\u0010%\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\bH&¢\u0006\u0004\b%\u0010&R*\u0010+\u001a\u00020'2\u0006\u0010(\u001a\u00020'8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00105\u001a\u0004\u0018\u00010\"2\b\u0010(\u001a\u0004\u0018\u00010\"8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R.\u0010<\u001a\u0004\u0018\u00010\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001d8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R.\u0010C\u001a\u0004\u0018\u00010\u00192\b\u0010(\u001a\u0004\u0018\u00010\u00198G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006D"}, d2 = {"Landroidx/credentials/provider/CredentialProviderService;", "Landroid/service/credentials/CredentialProviderService;", "<init>", "()V", "Landroid/service/credentials/BeginGetCredentialRequest;", "request", "Landroid/os/CancellationSignal;", "cancellationSignal", "Landroid/os/OutcomeReceiver;", "Landroid/service/credentials/BeginGetCredentialResponse;", "Landroid/credentials/GetCredentialException;", "callback", "Lkotlin/l;", "onBeginGetCredential", "(Landroid/service/credentials/BeginGetCredentialRequest;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "Landroid/service/credentials/BeginCreateCredentialRequest;", "Landroid/service/credentials/BeginCreateCredentialResponse;", "Landroid/credentials/CreateCredentialException;", "onBeginCreateCredential", "(Landroid/service/credentials/BeginCreateCredentialRequest;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "Landroid/service/credentials/ClearCredentialStateRequest;", "Ljava/lang/Void;", "Landroid/credentials/ClearCredentialStateException;", "onClearCredentialState", "(Landroid/service/credentials/ClearCredentialStateRequest;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "Landroidx/credentials/provider/z0;", "Landroidx/credentials/exceptions/ClearCredentialException;", "onClearCredentialStateRequest", "(Landroidx/credentials/provider/z0;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "Landroidx/credentials/provider/a0;", "Landroidx/credentials/provider/b0;", "Landroidx/credentials/exceptions/GetCredentialException;", "onBeginGetCredentialRequest", "(Landroidx/credentials/provider/a0;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", "Landroidx/credentials/provider/u;", "Landroidx/credentials/provider/v;", "Landroidx/credentials/exceptions/CreateCredentialException;", "onBeginCreateCredentialRequest", "(Landroidx/credentials/provider/u;Landroid/os/CancellationSignal;Landroid/os/OutcomeReceiver;)V", CodeInputView.EMPTY_TEXT, "<set-?>", "a", "Z", "isTestMode", "()Z", "setTestMode", "(Z)V", "b", "Landroidx/credentials/provider/u;", "getLastCreateRequest", "()Landroidx/credentials/provider/u;", "setLastCreateRequest", "(Landroidx/credentials/provider/u;)V", "lastCreateRequest", "c", "Landroidx/credentials/provider/a0;", "getLastGetRequest", "()Landroidx/credentials/provider/a0;", "setLastGetRequest", "(Landroidx/credentials/provider/a0;)V", "lastGetRequest", "d", "Landroidx/credentials/provider/z0;", "getLastClearRequest", "()Landroidx/credentials/provider/z0;", "setLastClearRequest", "(Landroidx/credentials/provider/z0;)V", "lastClearRequest", "credentials_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CredentialProviderService extends android.service.credentials.CredentialProviderService {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public boolean isTestMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public u lastCreateRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public a0 lastGetRequest;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public z0 lastClearRequest;

    public static final class a implements OutcomeReceiver<v, CreateCredentialException> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ OutcomeReceiver<BeginCreateCredentialResponse, android.credentials.CreateCredentialException> f2164a;

        public a(OutcomeReceiver<BeginCreateCredentialResponse, android.credentials.CreateCredentialException> outcomeReceiver) {
            this.f2164a = outcomeReceiver;
        }

        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th2) {
            CreateCredentialException createCredentialException = (CreateCredentialException) th2;
            kotlin.jvm.internal.i.f(createCredentialException, "error");
            OutcomeReceiver<BeginCreateCredentialResponse, android.credentials.CreateCredentialException> outcomeReceiver = this.f2164a;
            aa0.t.a();
            outcomeReceiver.onError(l0.a(createCredentialException.getType(), createCredentialException.getMessage()));
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(v vVar) {
            v vVar2 = vVar;
            kotlin.jvm.internal.i.f(vVar2, "response");
            OutcomeReceiver<BeginCreateCredentialResponse, android.credentials.CreateCredentialException> outcomeReceiver = this.f2164a;
            BeginCreateCredentialResponse.Builder builderA = androidx.credentials.provider.utils.i.a();
            for (f0 f0Var : vVar2.f2206a) {
                kotlin.jvm.internal.i.f(f0Var, "createEntry");
                Slice sliceC = Build.VERSION.SDK_INT >= 28 ? f0.a.c(f0Var) : null;
                if (sliceC != null) {
                    builderA.addCreateEntry(androidx.credentials.provider.utils.g.a(sliceC));
                }
            }
            BeginCreateCredentialResponse beginCreateCredentialResponseBuild = builderA.build();
            kotlin.jvm.internal.i.e(beginCreateCredentialResponseBuild, "frameworkBuilder.build()");
            outcomeReceiver.onResult(beginCreateCredentialResponseBuild);
        }
    }

    public static final class b implements OutcomeReceiver<b0, GetCredentialException> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ OutcomeReceiver<BeginGetCredentialResponse, android.credentials.GetCredentialException> f2165a;

        public b(OutcomeReceiver<BeginGetCredentialResponse, android.credentials.GetCredentialException> outcomeReceiver) {
            this.f2165a = outcomeReceiver;
        }

        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th2) {
            GetCredentialException getCredentialException = (GetCredentialException) th2;
            kotlin.jvm.internal.i.f(getCredentialException, "error");
            OutcomeReceiver<BeginGetCredentialResponse, android.credentials.GetCredentialException> outcomeReceiver = this.f2165a;
            n0.a();
            outcomeReceiver.onError(m0.a(getCredentialException.getType(), getCredentialException.getMessage()));
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(b0 b0Var) {
            b0 b0Var2 = b0Var;
            kotlin.jvm.internal.i.f(b0Var2, "response");
            OutcomeReceiver<BeginGetCredentialResponse, android.credentials.GetCredentialException> outcomeReceiver = this.f2165a;
            BeginGetCredentialResponse.Builder builderB = androidx.credentials.p.b();
            for (i0 i0Var : b0Var2.f2174a) {
                kotlin.jvm.internal.i.f(i0Var, "entry");
                Slice sliceB = null;
                if (i0Var instanceof s0) {
                    s0 s0Var = (s0) i0Var;
                    if (Build.VERSION.SDK_INT >= 28) {
                        sliceB = s0.a.b(s0Var);
                    }
                } else if (i0Var instanceof a1) {
                    a1 a1Var = (a1) i0Var;
                    if (Build.VERSION.SDK_INT >= 28) {
                        sliceB = a1.a.b(a1Var);
                    }
                } else if (i0Var instanceof r0) {
                    r0 r0Var = (r0) i0Var;
                    if (Build.VERSION.SDK_INT >= 28) {
                        sliceB = r0.a.b(r0Var);
                    }
                }
                if (sliceB != null) {
                    androidx.credentials.provider.utils.q.a();
                    androidx.credentials.z.b();
                    z zVar = i0Var.f2185b;
                    String strA = i0Var.a();
                    Bundle bundle = Bundle.EMPTY;
                    builderB.addCredentialEntry(androidx.credentials.provider.utils.p.a(androidx.credentials.provider.utils.o.a(zVar.f2207a, strA), sliceB));
                }
            }
            for (n nVar : b0Var2.f2175b) {
                androidx.credentials.b0.b();
                kotlin.jvm.internal.i.f(nVar, "action");
                a10.e.b();
                Uri uri = Uri.EMPTY;
                androidx.credentials.provider.a.b();
                Slice.Builder builderAddText = l.a(k.a()).addText(nVar.f2186a, null, kotlin.collections.q.b("androidx.credentials.provider.action.HINT_ACTION_TITLE")).addText(nVar.f2188c, null, kotlin.collections.q.b("androidx.credentials.provider.action.HINT_ACTION_SUBTEXT"));
                builderAddText.addAction(nVar.f2187b, m.a(builderAddText).addHints(Collections.singletonList("androidx.credentials.provider.action.SLICE_HINT_PENDING_INTENT")).build(), null);
                Slice sliceBuild = builderAddText.build();
                kotlin.jvm.internal.i.e(sliceBuild, "sliceBuilder.build()");
                builderB.addAction(androidx.credentials.a0.a(sliceBuild));
            }
            for (t tVar : b0Var2.f2176c) {
                androidx.credentials.b0.b();
                kotlin.jvm.internal.i.f(tVar, "authenticationAction");
                a10.e.b();
                Uri uri2 = Uri.EMPTY;
                androidx.credentials.provider.a.b();
                Slice.Builder builderA = l.a(q.a());
                builderA.addAction(tVar.f2205b, m.a(builderA).addHints(Collections.singletonList("androidx.credentials.provider.authenticationAction.SLICE_HINT_PENDING_INTENT")).build(), null).addText(tVar.f2204a, null, kotlin.collections.q.b("androidx.credentials.provider.authenticationAction.SLICE_HINT_TITLE"));
                Slice sliceBuild2 = builderA.build();
                kotlin.jvm.internal.i.e(sliceBuild2, "sliceBuilder.build()");
                builderB.addAuthenticationAction(androidx.credentials.a0.a(sliceBuild2));
            }
            BeginGetCredentialResponse beginGetCredentialResponseBuild = builderB.build();
            kotlin.jvm.internal.i.e(beginGetCredentialResponseBuild, "frameworkBuilder.build()");
            outcomeReceiver.onResult(beginGetCredentialResponseBuild);
        }
    }

    public static final class c implements OutcomeReceiver<Void, ClearCredentialException> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ OutcomeReceiver<Void, ClearCredentialStateException> f2166a;

        public c(OutcomeReceiver<Void, ClearCredentialStateException> outcomeReceiver) {
            this.f2166a = outcomeReceiver;
        }

        @Override // android.os.OutcomeReceiver
        public final void onError(Throwable th2) {
            ClearCredentialException clearCredentialException = (ClearCredentialException) th2;
            kotlin.jvm.internal.i.f(clearCredentialException, "error");
            OutcomeReceiver<Void, ClearCredentialStateException> outcomeReceiver = this.f2166a;
            q0.a();
            outcomeReceiver.onError(p0.a(clearCredentialException.getType(), clearCredentialException.getMessage()));
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(Void r6) {
            this.f2166a.onResult(r6);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    @Nullable
    public final z0 getLastClearRequest() {
        return this.lastClearRequest;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    @Nullable
    public final u getLastCreateRequest() {
        return this.lastCreateRequest;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    @Nullable
    public final a0 getLastGetRequest() {
        return this.lastGetRequest;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    /* JADX INFO: renamed from: isTestMode, reason: from getter */
    public final boolean getIsTestMode() {
        return this.isTestMode;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f4 A[Catch: FrameworkClassParsingException -> 0x006f, TryCatch #1 {FrameworkClassParsingException -> 0x006f, blocks: (B:3:0x0026, B:40:0x00e0, B:42:0x00f4, B:45:0x010c, B:46:0x0111, B:47:0x0112, B:8:0x003a, B:11:0x0044, B:13:0x0051, B:16:0x0069, B:17:0x006e, B:25:0x009c, B:26:0x00a1, B:27:0x00a2, B:29:0x00a8, B:31:0x00b5, B:34:0x00cd, B:35:0x00d2, B:38:0x00da, B:39:0x00df, B:19:0x0072, B:22:0x008e, B:23:0x0093, B:24:0x009b, B:36:0x00d3), top: B:64:0x0026, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c A[Catch: FrameworkClassParsingException -> 0x006f, TryCatch #1 {FrameworkClassParsingException -> 0x006f, blocks: (B:3:0x0026, B:40:0x00e0, B:42:0x00f4, B:45:0x010c, B:46:0x0111, B:47:0x0112, B:8:0x003a, B:11:0x0044, B:13:0x0051, B:16:0x0069, B:17:0x006e, B:25:0x009c, B:26:0x00a1, B:27:0x00a2, B:29:0x00a8, B:31:0x00b5, B:34:0x00cd, B:35:0x00d2, B:38:0x00da, B:39:0x00df, B:19:0x0072, B:22:0x008e, B:23:0x0093, B:24:0x009b, B:36:0x00d3), top: B:64:0x0026, inners: #0, #2 }] */
    @Override // android.service.credentials.CredentialProviderService
    public final void onBeginCreateCredential(@NotNull BeginCreateCredentialRequest request, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<BeginCreateCredentialResponse, android.credentials.CreateCredentialException> callback) {
        u wVar;
        CallingAppInfo callingAppInfo;
        String packageName;
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(cancellationSignal, "cancellationSignal");
        kotlin.jvm.internal.i.f(callback, "callback");
        a aVar = new a(callback);
        try {
            String type = request.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -543568185) {
                if (iHashCode == -95037569 && type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    Bundle data = request.getData();
                    kotlin.jvm.internal.i.e(data, "request.data");
                    CallingAppInfo callingAppInfo2 = request.getCallingAppInfo();
                    if (callingAppInfo2 != null) {
                        String packageName2 = callingAppInfo2.getPackageName();
                        kotlin.jvm.internal.i.e(packageName2, "it.packageName");
                        kotlin.jvm.internal.i.e(callingAppInfo2.getSigningInfo(), "it.signingInfo");
                        callingAppInfo2.getOrigin();
                        if (packageName2.length() <= 0) {
                            throw new IllegalArgumentException("packageName must not be empty");
                        }
                    }
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        data.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        kotlin.jvm.internal.i.c(string);
                        wVar = new y();
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                                data.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", string);
                            } catch (Exception unused) {
                            }
                        }
                        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
                    } catch (Exception unused2) {
                        throw new FrameworkClassParsingException();
                    }
                }
                String type2 = request.getType();
                kotlin.jvm.internal.i.e(type2, "request.type");
                Bundle data2 = request.getData();
                kotlin.jvm.internal.i.e(data2, "request.data");
                callingAppInfo = request.getCallingAppInfo();
                if (callingAppInfo != null) {
                    packageName = callingAppInfo.getPackageName();
                    kotlin.jvm.internal.i.e(packageName, "it.packageName");
                    kotlin.jvm.internal.i.e(callingAppInfo.getSigningInfo(), "it.signingInfo");
                    callingAppInfo.getOrigin();
                    if (packageName.length() > 0) {
                        throw new IllegalArgumentException("packageName must not be empty");
                    }
                }
                wVar = new w(type2, data2);
            } else if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                kotlin.jvm.internal.i.e(request.getData(), "request.data");
                CallingAppInfo callingAppInfo3 = request.getCallingAppInfo();
                if (callingAppInfo3 != null) {
                    String packageName3 = callingAppInfo3.getPackageName();
                    kotlin.jvm.internal.i.e(packageName3, "it.packageName");
                    kotlin.jvm.internal.i.e(callingAppInfo3.getSigningInfo(), "it.signingInfo");
                    callingAppInfo3.getOrigin();
                    if (packageName3.length() <= 0) {
                        throw new IllegalArgumentException("packageName must not be empty");
                    }
                }
                try {
                    wVar = new x();
                } catch (Exception unused3) {
                    throw new FrameworkClassParsingException();
                }
            } else {
                String type3 = request.getType();
                kotlin.jvm.internal.i.e(type3, "request.type");
                Bundle data3 = request.getData();
                kotlin.jvm.internal.i.e(data3, "request.data");
                callingAppInfo = request.getCallingAppInfo();
                if (callingAppInfo != null) {
                    packageName = callingAppInfo.getPackageName();
                    kotlin.jvm.internal.i.e(packageName, "it.packageName");
                    kotlin.jvm.internal.i.e(callingAppInfo.getSigningInfo(), "it.signingInfo");
                    callingAppInfo.getOrigin();
                    if (packageName.length() > 0) {
                        throw new IllegalArgumentException("packageName must not be empty");
                    }
                }
                wVar = new w(type3, data3);
            }
        } catch (FrameworkClassParsingException unused4) {
            String type4 = request.getType();
            kotlin.jvm.internal.i.e(type4, "request.type");
            Bundle data4 = request.getData();
            kotlin.jvm.internal.i.e(data4, "request.data");
            CallingAppInfo callingAppInfo4 = request.getCallingAppInfo();
            if (callingAppInfo4 != null) {
                String packageName4 = callingAppInfo4.getPackageName();
                kotlin.jvm.internal.i.e(packageName4, "it.packageName");
                kotlin.jvm.internal.i.e(callingAppInfo4.getSigningInfo(), "it.signingInfo");
                callingAppInfo4.getOrigin();
                if (packageName4.length() <= 0) {
                    throw new IllegalArgumentException("packageName must not be empty");
                }
            }
            wVar = new w(type4, data4);
        }
        if (this.isTestMode) {
            this.lastCreateRequest = wVar;
        }
        onBeginCreateCredentialRequest(wVar, cancellationSignal, aVar);
    }

    public abstract void onBeginCreateCredentialRequest(@NotNull u request, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<v, CreateCredentialException> callback);

    @Override // android.service.credentials.CredentialProviderService
    public final void onBeginGetCredential(@NotNull BeginGetCredentialRequest request, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<BeginGetCredentialResponse, android.credentials.GetCredentialException> callback) throws FrameworkClassParsingException {
        Object e0Var;
        Set setM0;
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(cancellationSignal, "cancellationSignal");
        kotlin.jvm.internal.i.f(callback, "callback");
        ArrayList arrayList = new ArrayList();
        List beginGetCredentialOptions = request.getBeginGetCredentialOptions();
        kotlin.jvm.internal.i.e(beginGetCredentialOptions, "request.beginGetCredentialOptions");
        Iterator it = beginGetCredentialOptions.iterator();
        while (it.hasNext()) {
            BeginGetCredentialOption beginGetCredentialOptionB = androidx.credentials.t.b(it.next());
            String id = beginGetCredentialOptionB.getId();
            kotlin.jvm.internal.i.e(id, "it.id");
            String type = beginGetCredentialOptionB.getType();
            kotlin.jvm.internal.i.e(type, "it.type");
            Bundle candidateQueryData = beginGetCredentialOptionB.getCandidateQueryData();
            kotlin.jvm.internal.i.e(candidateQueryData, "it.candidateQueryData");
            if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                ArrayList<String> stringArrayList = candidateQueryData.getStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS");
                if (stringArrayList == null || (setM0 = kotlin.collections.y.m0(stringArrayList)) == null) {
                    setM0 = EmptySet.INSTANCE;
                }
                kotlin.jvm.internal.i.f(setM0, "allowedUserIds");
                e0Var = new d0(candidateQueryData, id, "android.credentials.TYPE_PASSWORD_CREDENTIAL");
            } else if (type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                try {
                    String string = candidateQueryData.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                    candidateQueryData.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                    kotlin.jvm.internal.i.c(string);
                    e0Var = new e0(candidateQueryData, id, string);
                } catch (Exception unused) {
                    throw new FrameworkClassParsingException();
                }
            } else {
                e0Var = new c0(candidateQueryData, id, type);
            }
            arrayList.add(e0Var);
        }
        CallingAppInfo callingAppInfo = request.getCallingAppInfo();
        if (callingAppInfo != null) {
            String packageName = callingAppInfo.getPackageName();
            kotlin.jvm.internal.i.e(packageName, "it.packageName");
            kotlin.jvm.internal.i.e(callingAppInfo.getSigningInfo(), "it.signingInfo");
            callingAppInfo.getOrigin();
            if (packageName.length() <= 0) {
                throw new IllegalArgumentException("packageName must not be empty");
            }
        }
        a0 a0Var = new a0();
        b bVar = new b(callback);
        if (this.isTestMode) {
            this.lastGetRequest = a0Var;
        }
        onBeginGetCredentialRequest(a0Var, cancellationSignal, bVar);
    }

    public abstract void onBeginGetCredentialRequest(@NotNull a0 request, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<b0, GetCredentialException> callback);

    @Override // android.service.credentials.CredentialProviderService
    public final void onClearCredentialState(@NotNull ClearCredentialStateRequest request, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<Void, ClearCredentialStateException> callback) {
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(cancellationSignal, "cancellationSignal");
        kotlin.jvm.internal.i.f(callback, "callback");
        c cVar = new c(callback);
        String packageName = request.getCallingAppInfo().getPackageName();
        kotlin.jvm.internal.i.e(packageName, "request.callingAppInfo.packageName");
        kotlin.jvm.internal.i.e(request.getCallingAppInfo().getSigningInfo(), "request.callingAppInfo.signingInfo");
        request.getCallingAppInfo().getOrigin();
        if (packageName.length() <= 0) {
            throw new IllegalArgumentException("packageName must not be empty");
        }
        z0 z0Var = new z0();
        if (this.isTestMode) {
            this.lastClearRequest = z0Var;
        }
        onClearCredentialStateRequest(z0Var, cancellationSignal, cVar);
    }

    public abstract void onClearCredentialStateRequest(@NotNull z0 request, @NotNull CancellationSignal cancellationSignal, @NotNull OutcomeReceiver<Void, ClearCredentialException> callback);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public final void setLastClearRequest(@Nullable z0 z0Var) {
        this.lastClearRequest = z0Var;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public final void setLastCreateRequest(@Nullable u uVar) {
        this.lastCreateRequest = uVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public final void setLastGetRequest(@Nullable a0 a0Var) {
        this.lastGetRequest = a0Var;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public final void setTestMode(boolean z10) {
        this.isTestMode = z10;
    }
}
