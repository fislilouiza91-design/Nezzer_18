package com.facebook.result;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.h;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.f;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.q0;
import com.facebook.j;
import com.facebook.p;
import com.facebook.w;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class m {

    @NotNull
    public static final b i = new b();

    @NotNull
    public static final Set<String> j = o.A(new String[]{"ads_management", "create_event", "rsvp_event"});
    public static volatile m k;

    @NotNull
    public final SharedPreferences c;

    @Nullable
    public String e;
    public boolean f;
    public boolean h;

    @NotNull
    public LoginBehavior a = LoginBehavior.NATIVE_WITH_FALLBACK;

    @NotNull
    public DefaultAudience b = DefaultAudience.FRIENDS;

    @NotNull
    public String d = "rerequest";

    @NotNull
    public LoginTargetApp g = LoginTargetApp.FACEBOOK;

    public static final class a implements q {

        @NotNull
        public final Activity a;

        public a(@NotNull Activity activity) {
            i.f(activity, "activity");
            this.a = activity;
        }

        @Override // com.facebook.result.q
        @NotNull
        public final Activity a() {
            return this.a;
        }

        @Override // com.facebook.result.q
        public final void startActivityForResult(@NotNull Intent intent, int i) {
            this.a.startActivityForResult(intent, i);
        }
    }

    public static final class b {
        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static boolean b(@Nullable String str) {
            return str != null && (t.t(str, "publish", false) || t.t(str, "manage", false) || m.j.contains(str));
        }

        @JvmStatic
        @NotNull
        public final m a() {
            if (m.k == null) {
                synchronized (this) {
                    m.k = new m();
                    l lVar = l.a;
                }
            }
            m mVar = m.k;
            if (mVar != null) {
                return mVar;
            }
            i.o("instance");
            throw null;
        }
    }

    public final class c extends e1.a<Collection<? extends String>, com.facebook.i.a> {

        @Nullable
        public com.facebook.i a;

        @Nullable
        public final String b;

        public c(@Nullable com.facebook.i iVar, String str) {
            this.a = iVar;
            this.b = str;
        }

        public final Intent a(Context context, Object obj) {
            Collection collection = (Collection) obj;
            i.f(collection, "permissions");
            LoginClient.Request requestA = m.this.a(new h(collection));
            String str = this.b;
            if (str != null) {
                requestA.setAuthId(str);
            }
            m.g(context, requestA);
            Intent intentB = m.b(requestA);
            if (p.a().getPackageManager().resolveActivity(intentB, 0) != null) {
                return intentB;
            }
            FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            m.c(context, LoginClient.Result.Code.ERROR, null, facebookException, false, requestA);
            throw facebookException;
        }

        public final Object c(int i, Intent intent) {
            m mVar = m.this;
            b bVar = m.i;
            mVar.h(i, intent, null);
            int requestCode = CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
            com.facebook.i iVar = this.a;
            if (iVar != null) {
                iVar.onActivityResult(requestCode, i, intent);
            }
            return new com.facebook.i.a(requestCode, i, intent);
        }
    }

    public static final class d implements q {

        @NotNull
        public final com.facebook.internal.t a;

        @Nullable
        public final Activity b;

        public d(@NotNull com.facebook.internal.t tVar) {
            FragmentActivity activity;
            this.a = tVar;
            Fragment fragment = tVar.a;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                android.app.Fragment fragment2 = tVar.b;
                activity = fragment2 == null ? null : fragment2.getActivity();
            }
            this.b = activity;
        }

        @Override // com.facebook.result.q
        @Nullable
        public final Activity a() {
            return this.b;
        }

        @Override // com.facebook.result.q
        public final void startActivityForResult(@NotNull Intent intent, int i) {
            com.facebook.internal.t tVar = this.a;
            Fragment fragment = tVar.a;
            if (fragment != null) {
                fragment.startActivityForResult(intent, i);
                return;
            }
            android.app.Fragment fragment2 = tVar.b;
            if (fragment2 == null) {
                return;
            }
            fragment2.startActivityForResult(intent, i);
        }
    }

    public static final class e {

        @NotNull
        public static final e a = new e();

        @Nullable
        public static j b;

        @Nullable
        public final synchronized j a(@Nullable Context context) {
            if (context == null) {
                try {
                    context = p.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (b == null) {
                b = new j(context, p.b());
            }
            return b;
        }
    }

    static {
        i.e(m.class.toString(), "LoginManager::class.java.toString()");
    }

    public m() {
        q0.g();
        SharedPreferences sharedPreferences = p.a().getSharedPreferences("com.facebook.loginManager", 0);
        i.e(sharedPreferences, "getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)");
        this.c = sharedPreferences;
        if (!p.o || com.facebook.internal.d.a() == null) {
            return;
        }
        androidx.browser.customtabs.c.a(p.a(), "com.android.chrome", new com.facebook.result.b());
        Context contextA = p.a();
        String packageName = p.a().getPackageName();
        if (packageName == null) {
            return;
        }
        Context applicationContext = contextA.getApplicationContext();
        try {
            androidx.browser.customtabs.c.a(applicationContext, packageName, new androidx.browser.customtabs.b(applicationContext));
        } catch (SecurityException unused) {
        }
    }

    @NotNull
    public static Intent b(@NotNull LoginClient.Request request) {
        Intent intent = new Intent();
        intent.setClass(p.a(), FacebookActivity.class);
        intent.setAction(request.getLoginBehavior().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable(ProtocolConst.KEY_REQUEST, request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    public static void c(Context context, LoginClient.Result.Code code, Map map, FacebookException facebookException, boolean z, LoginClient.Request request) {
        j jVarA = e.a.a(context);
        if (jVarA == null) {
            return;
        }
        if (request == null) {
            ScheduledExecutorService scheduledExecutorService = j.d;
            if (dh1.a.b(j.class)) {
                return;
            }
            try {
                jVarA.a("fb_mobile_login_complete", "");
                return;
            } catch (Throwable th) {
                dh1.a.a(j.class, th);
                return;
            }
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z ? "1" : ConnectionServiceManager.TYPE_NONE);
        String authId = request.getAuthId();
        String str = request.getIsFamilyLogin() ? "foa_mobile_login_complete" : "fb_mobile_login_complete";
        if (dh1.a.b(jVarA)) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService2 = j.d;
        try {
            Bundle bundleA = j.a.a(authId);
            if (code != null) {
                bundleA.putString("2_result", code.getLoggingValue());
            }
            if ((facebookException == null ? null : facebookException.getMessage()) != null) {
                bundleA.putString("5_error_message", facebookException.getMessage());
            }
            JSONObject jSONObject = map2.isEmpty() ? null : new JSONObject(map2);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (str2 != null) {
                            jSONObject.put(str2, str3);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleA.putString("6_extras", jSONObject.toString());
            }
            jVarA.b.a(bundleA, str);
            if (code != LoginClient.Result.Code.SUCCESS || dh1.a.b(jVarA)) {
                return;
            }
            try {
                j.d.schedule(new a9.b(jVarA, j.a.a(authId), 2), 5L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                dh1.a.a(jVarA, th2);
            }
        } catch (Throwable th3) {
            dh1.a.a(jVarA, th3);
        }
    }

    public static void g(Context context, LoginClient.Request request) {
        j jVarA = e.a.a(context);
        if (jVarA != null) {
            String str = request.getIsFamilyLogin() ? "foa_mobile_login_start" : "fb_mobile_login_start";
            if (dh1.a.b(jVarA)) {
                return;
            }
            try {
                ScheduledExecutorService scheduledExecutorService = j.d;
                Bundle bundleA = j.a.a(request.getAuthId());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("login_behavior", request.getLoginBehavior().toString());
                    LoginClient.INSTANCE.getClass();
                    jSONObject.put("request_code", CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode());
                    jSONObject.put("permissions", TextUtils.join(Constants.Symbol.COMMA, request.getPermissions()));
                    jSONObject.put("default_audience", request.getDefaultAudience().toString());
                    jSONObject.put("isReauthorize", request.getIsRerequest());
                    String str2 = jVarA.c;
                    if (str2 != null) {
                        jSONObject.put("facebookVersion", str2);
                    }
                    if (request.getLoginTargetApp() != null) {
                        jSONObject.put("target_app", request.getLoginTargetApp().getTargetApp());
                    }
                    bundleA.putString("6_extras", jSONObject.toString());
                } catch (JSONException unused) {
                }
                jVarA.b.a(bundleA, str);
            } catch (Throwable th) {
                dh1.a.a(jVarA, th);
            }
        }
    }

    @NotNull
    public final LoginClient.Request a(@NotNull h hVar) {
        String strA = hVar.c;
        CodeChallengeMethod codeChallengeMethod = CodeChallengeMethod.S256;
        try {
            strA = p.a(strA, codeChallengeMethod);
        } catch (FacebookException unused) {
            codeChallengeMethod = CodeChallengeMethod.PLAIN;
        }
        String str = strA;
        CodeChallengeMethod codeChallengeMethod2 = codeChallengeMethod;
        LoginBehavior loginBehavior = this.a;
        Set setM0 = y.m0(hVar.a);
        DefaultAudience defaultAudience = this.b;
        String str2 = this.d;
        String strB = p.b();
        String string = UUID.randomUUID().toString();
        i.e(string, "randomUUID().toString()");
        LoginClient.Request request = new LoginClient.Request(loginBehavior, setM0, defaultAudience, str2, strB, string, this.g, hVar.b, hVar.c, str, codeChallengeMethod2);
        AccessToken.INSTANCE.getClass();
        request.setRerequest(AccessToken.Companion.f());
        request.setMessengerPageId(this.e);
        request.setResetMessengerState(this.f);
        request.setFamilyLogin(false);
        request.setShouldSkipAccountDeduplication(this.h);
        return request;
    }

    public final void d(@NotNull com.facebook.internal.t tVar, @Nullable List list, @Nullable String str) {
        LoginClient.Request requestA = a(new h(list));
        if (str != null) {
            requestA.setAuthId(str);
        }
        i(new d(tVar), requestA);
    }

    public final void e(@NotNull Activity activity, @Nullable List list) {
        i.f(activity, "activity");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (b.b(str)) {
                    throw new FacebookException(android.taobao.windvane.extra.uc.i.b("Cannot pass a publish or manage permission (", str, ") to a request for read authorization"));
                }
            }
        }
        h hVar = new h(list);
        boolean z = activity instanceof h;
        i(new a(activity), a(hVar));
    }

    public final void f() {
        AccessToken.INSTANCE.getClass();
        f.f.a().d(null, true);
        AuthenticationToken.INSTANCE.getClass();
        AuthenticationToken.Companion.a(null);
        Profile.INSTANCE.getClass();
        w.d.a().a(null, true);
        SharedPreferences.Editor editorEdit = this.c.edit();
        editorEdit.putBoolean("express_login_allowed", false);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @VisibleForTesting(otherwise = 3)
    public final void h(int i2, @Nullable Intent intent, @Nullable j jVar) {
        LoginClient.Result.Code code;
        FacebookException facebookException;
        AccessToken accessToken;
        Map<String, String> map;
        LoginClient.Request request;
        AuthenticationToken authenticationToken;
        boolean z;
        AccessToken accessToken2;
        Object obj;
        boolean z2;
        LoginClient.Result.Code code2 = LoginClient.Result.Code.ERROR;
        n nVar = null;
        if (intent != null) {
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (result != null) {
                LoginClient.Request request2 = result.request;
                code = result.code;
                if (i2 != -1) {
                    if (i2 != 0) {
                        facebookException = null;
                        accessToken2 = null;
                    } else {
                        facebookException = null;
                        accessToken2 = null;
                        obj = null;
                        z2 = true;
                    }
                    request = request2;
                    z = z2;
                    authenticationToken = obj;
                    map = result.loggingExtras;
                    accessToken = accessToken2;
                } else {
                    if (code == LoginClient.Result.Code.SUCCESS) {
                        accessToken2 = result.token;
                        facebookException = null;
                        obj = result.authenticationToken;
                    } else {
                        facebookException = new FacebookAuthorizationException(result.errorMessage);
                        accessToken2 = null;
                    }
                    z2 = false;
                    request = request2;
                    z = z2;
                    authenticationToken = obj;
                    map = result.loggingExtras;
                    accessToken = accessToken2;
                }
                obj = accessToken2;
                z2 = false;
                request = request2;
                z = z2;
                authenticationToken = obj;
                map = result.loggingExtras;
                accessToken = accessToken2;
            } else {
                code = code2;
                facebookException = null;
                accessToken = null;
                map = null;
                request = null;
                authenticationToken = 0;
                z = false;
            }
        } else if (i2 == 0) {
            code = LoginClient.Result.Code.CANCEL;
            facebookException = null;
            accessToken = null;
            map = null;
            request = null;
            authenticationToken = 0;
            z = true;
        } else {
            code = code2;
            facebookException = null;
            accessToken = null;
            map = null;
            request = null;
            authenticationToken = 0;
            z = false;
        }
        if (facebookException == null && accessToken == null && !z) {
            facebookException = new FacebookException("Unexpected call to LoginManager.onActivityResult");
        }
        FacebookException facebookException2 = facebookException;
        c(null, code, map, facebookException2, true, request);
        if (accessToken != null) {
            AccessToken.INSTANCE.getClass();
            f.f.a().d(accessToken, true);
            Profile.INSTANCE.getClass();
            Profile.Companion.a();
        }
        if (authenticationToken != 0) {
            AuthenticationToken.INSTANCE.getClass();
            AuthenticationToken.Companion.a(authenticationToken);
        }
        if (jVar != null) {
            if (accessToken != null && request != null) {
                Set<String> permissions = request.getPermissions();
                Set setL0 = y.l0(y.E(accessToken.getPermissions()));
                if (request.getIsRerequest()) {
                    setL0.retainAll(permissions);
                }
                Set setL1 = y.l0(y.E(permissions));
                setL1.removeAll(setL0);
                nVar = new n(accessToken, authenticationToken, setL0, setL1);
            }
            if (z || (nVar != null && nVar.c.isEmpty())) {
                jVar.onCancel();
                return;
            }
            if (facebookException2 != null) {
                jVar.a(facebookException2);
                return;
            }
            if (accessToken == null || nVar == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("express_login_allowed", true);
            editorEdit.apply();
            jVar.onSuccess(nVar);
        }
    }

    public final void i(q qVar, LoginClient.Request request) throws FacebookException {
        g(qVar.a(), request);
        CallbackManagerImpl.b bVar = CallbackManagerImpl.b;
        CallbackManagerImpl.RequestCodeOffset requestCodeOffset = CallbackManagerImpl.RequestCodeOffset.Login;
        bVar.a(requestCodeOffset.toRequestCode(), new CallbackManagerImpl.a() { // from class: com.facebook.login.l
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i2, Intent intent) {
                m mVar = this.a;
                i.f(mVar, "this$0");
                mVar.h(i2, intent, null);
                return true;
            }
        });
        Intent intentB = b(request);
        if (p.a().getPackageManager().resolveActivity(intentB, 0) != null) {
            try {
                LoginClient.INSTANCE.getClass();
                qVar.startActivityForResult(intentB, requestCodeOffset.toRequestCode());
                return;
            } catch (ActivityNotFoundException unused) {
            }
        }
        FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        c(qVar.a(), LoginClient.Result.Code.ERROR, null, facebookException, false, request);
        throw facebookException;
    }
}
