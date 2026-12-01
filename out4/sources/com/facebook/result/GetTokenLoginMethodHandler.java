package com.facebook.result;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ca0.d;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.internal.g0;
import com.facebook.internal.p0;
import com.facebook.p;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.analysis.v3.Constants;
import com.taobao.analysis.v3.FalcoSpanStatus;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/facebook/login/GetTokenLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "Lkotlin/l;", FalcoSpanStatus.CANCEL, "()V", "Lcom/facebook/login/LoginClient$Request;", ProtocolConst.KEY_REQUEST, "", "tryAuthorize", "(Lcom/facebook/login/LoginClient$Request;)I", "Landroid/os/Bundle;", "result", "getTokenCompleted", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)V", "onComplete", "complete", "describeContents", "()I", "Lcom/facebook/login/g;", "getTokenClient", "Lcom/facebook/login/g;", "", "nameForLogging", "Ljava/lang/String;", "getNameForLogging", "()Ljava/lang/String;", "Companion", "b", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {

    @Nullable
    private g getTokenClient;

    @NotNull
    private final String nameForLogging;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new a();

    public static final class a implements Parcelable.Creator<GetTokenLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        public final GetTokenLoginMethodHandler createFromParcel(Parcel parcel) {
            i.f(parcel, "source");
            return new GetTokenLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final GetTokenLoginMethodHandler[] newArray(int i) {
            return new GetTokenLoginMethodHandler[i];
        }
    }

    public static final class c implements p0.a {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ GetTokenLoginMethodHandler b;
        public final /* synthetic */ LoginClient.Request c;

        public c(GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
            this.a = bundle;
            this.b = getTokenLoginMethodHandler;
            this.c = request;
        }

        @Override // com.facebook.internal.p0.a
        public final void a(@Nullable JSONObject jSONObject) {
            String string;
            Bundle bundle = this.a;
            GetTokenLoginMethodHandler getTokenLoginMethodHandler = this.b;
            if (jSONObject == null) {
                string = null;
            } else {
                try {
                    string = jSONObject.getString(ProtocolConst.KEY_ID);
                } catch (JSONException e) {
                    getTokenLoginMethodHandler.getLoginClient().complete(LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, getTokenLoginMethodHandler.getLoginClient().getPendingRequest(), "Caught exception", e.getMessage()));
                    return;
                }
            }
            bundle.putString("com.facebook.platform.extra.USER_ID", string);
            getTokenLoginMethodHandler.onComplete(this.c, bundle);
        }

        @Override // com.facebook.internal.p0.a
        public final void b(@Nullable FacebookException facebookException) {
            GetTokenLoginMethodHandler getTokenLoginMethodHandler = this.b;
            getTokenLoginMethodHandler.getLoginClient().complete(LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, getTokenLoginMethodHandler.getLoginClient().getPendingRequest(), "Caught exception", facebookException == null ? null : facebookException.getMessage()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        i.f(loginClient, "loginClient");
        this.nameForLogging = "get_token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tryAuthorize$lambda-1, reason: not valid java name */
    public static final void m54tryAuthorize$lambda1(GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        i.f(getTokenLoginMethodHandler, "this$0");
        i.f(request, "$request");
        getTokenLoginMethodHandler.getTokenCompleted(request, bundle);
    }

    @Override // com.facebook.result.LoginMethodHandler
    public void cancel() {
        g gVar = this.getTokenClient;
        if (gVar == null) {
            return;
        }
        gVar.d = false;
        gVar.c = null;
        this.getTokenClient = null;
    }

    public final void complete(@NotNull LoginClient.Request request, @NotNull Bundle result) {
        i.f(request, ProtocolConst.KEY_REQUEST);
        i.f(result, "result");
        String string = result.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            onComplete(request, result);
            return;
        }
        getLoginClient().notifyBackgroundProcessingStart();
        String string2 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        p0.q(new c(this, request, result), string2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.result.LoginMethodHandler
    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    public final void getTokenCompleted(@NotNull LoginClient.Request request, @Nullable Bundle result) {
        i.f(request, ProtocolConst.KEY_REQUEST);
        g gVar = this.getTokenClient;
        if (gVar != null) {
            gVar.c = null;
        }
        this.getTokenClient = null;
        getLoginClient().notifyBackgroundProcessingStop();
        if (result != null) {
            EmptyList stringArrayList = result.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = EmptyList.INSTANCE;
            }
            Set<String> permissions = request.getPermissions();
            if (permissions == null) {
                permissions = EmptySet.INSTANCE;
            }
            String string = result.getString("com.facebook.platform.extra.ID_TOKEN");
            if (permissions.contains(CommonConstant.SCOPE.SCOPE_ACCOUNT_OPENID) && (string == null || string.length() == 0)) {
                getLoginClient().tryNextHandler();
                return;
            }
            if (stringArrayList.containsAll(permissions)) {
                complete(request, result);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : permissions) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                addLoggingExtra("new_permissions", TextUtils.join(Constants.Symbol.COMMA, hashSet));
            }
            request.setPermissions(hashSet);
        }
        getLoginClient().tryNextHandler();
    }

    public final void onComplete(@NotNull LoginClient.Request request, @NotNull Bundle result) {
        LoginClient.Result resultC;
        i.f(request, ProtocolConst.KEY_REQUEST);
        i.f(result, "result");
        try {
            LoginMethodHandler.Companion aVar = LoginMethodHandler.INSTANCE;
            AccessTokenSource accessTokenSource = AccessTokenSource.FACEBOOK_APPLICATION_SERVICE;
            String applicationId = request.getApplicationId();
            aVar.getClass();
            AccessToken accessTokenA = LoginMethodHandler.Companion.a(result, accessTokenSource, applicationId);
            AuthenticationToken authenticationTokenC = LoginMethodHandler.Companion.c(result, request.getNonce());
            LoginClient.Result.INSTANCE.getClass();
            resultC = new LoginClient.Result(request, LoginClient.Result.Code.SUCCESS, accessTokenA, authenticationTokenC, null, null);
        } catch (FacebookException e) {
            resultC = LoginClient.Result.Companion.c(LoginClient.Result.INSTANCE, getLoginClient().getPendingRequest(), null, e.getMessage());
        }
        getLoginClient().completeAndValidate(resultC);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x008a, TRY_ENTER, TryCatch #1 {all -> 0x008a, blocks: (B:7:0x0024, B:12:0x002d, B:24:0x0054, B:27:0x0060, B:18:0x004b, B:15:0x003b), top: B:43:0x0024, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #1 {all -> 0x008a, blocks: (B:7:0x0024, B:12:0x002d, B:24:0x0054, B:27:0x0060, B:18:0x004b, B:15:0x003b), top: B:43:0x0024, inners: #0 }] */
    @Override // com.facebook.result.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request request) {
        int i;
        Intent intentE;
        boolean z;
        i.f(request, ProtocolConst.KEY_REQUEST);
        Context activity = getLoginClient().getActivity();
        if (activity == null) {
            activity = p.a();
        }
        g gVar = new g(activity, request.getApplicationId(), request.getNonce());
        this.getTokenClient = gVar;
        synchronized (gVar) {
            try {
                if (!gVar.d) {
                    g0 g0Var = g0.a;
                    int i2 = gVar.i;
                    if (dh1.a.b(g0.class)) {
                        i = 0;
                        if (i == -1) {
                            g0 g0Var2 = g0.a;
                            intentE = g0.e(gVar.a);
                            if (intentE == null) {
                                z = false;
                            } else {
                                gVar.d = true;
                                gVar.a.bindService(intentE, gVar, 1);
                                z = true;
                            }
                        }
                    } else {
                        try {
                            i = g0.a.k(g0.b, new int[]{i2}).b;
                        } catch (Throwable th) {
                            dh1.a.a(g0.class, th);
                            i = 0;
                        }
                        if (i == -1) {
                            g0 g0Var3 = g0.a;
                            intentE = g0.e(gVar.a);
                            if (intentE == null) {
                                z = false;
                            } else {
                                gVar.d = true;
                                gVar.a.bindService(intentE, gVar, 1);
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Boolean.valueOf(z).equals(Boolean.FALSE)) {
            return 0;
        }
        getLoginClient().notifyBackgroundProcessingStart();
        d dVar = new d(this, request);
        g gVar2 = this.getTokenClient;
        if (gVar2 != null) {
            gVar2.c = dVar;
        }
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        i.f(parcel, "source");
        this.nameForLogging = "get_token";
    }
}
