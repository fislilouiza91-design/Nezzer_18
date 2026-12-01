package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.aliexpress.adc.utils.t;
import com.aliexpress.adc.utils.u;
import com.google.android.gms.common.internal.g;
import com.google.firebase.components.l;
import com.google.firebase.concurrent.SequentialExecutor;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.remote.c;
import com.taobao.analysis.v3.Constants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import mk1.e;
import org.json.JSONException;
import org.json.JSONObject;
import xi1.b0;
import xk1.b;
import xk1.d;
import xk1.f;
import xk1.h;
import xk1.i;
import xk1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements d {
    public static final Object m = new Object();
    public final e a;
    public final c b;
    public final PersistedInstallation c;
    public final j d;
    public final l<zk1.a> e;
    public final h f;
    public final Object g;
    public final ExecutorService h;
    public final SequentialExecutor i;

    @GuardedBy("this")
    public String j;

    @GuardedBy("FirebaseInstallations.this")
    public final HashSet k;

    @GuardedBy("lock")
    public final ArrayList l;

    /* JADX INFO: renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0040a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new AtomicInteger(1);
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a() {
        throw null;
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a(final e eVar, @NonNull wk1.a aVar, @NonNull ExecutorService executorService, @NonNull SequentialExecutor sequentialExecutor) {
        eVar.a();
        c cVar = new c(eVar.a, aVar);
        PersistedInstallation persistedInstallation = new PersistedInstallation(eVar);
        if (bl1.a.a == null) {
            bl1.a.a = new bl1.a();
        }
        bl1.a aVar2 = bl1.a.a;
        if (j.d == null) {
            j.d = new j(aVar2);
        }
        j jVar = j.d;
        l<zk1.a> lVar = new l<>(new wk1.a() { // from class: xk1.c
            @Override // wk1.a
            public final Object get() {
                return new zk1.a(eVar);
            }
        });
        h hVar = new h();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = eVar;
        this.b = cVar;
        this.c = persistedInstallation;
        this.d = jVar;
        this.e = lVar;
        this.f = hVar;
        this.h = executorService;
        this.i = sequentialExecutor;
    }

    @Override // xk1.d
    @NonNull
    public final b0 a() {
        f();
        xi1.h hVar = new xi1.h();
        b(new xk1.e(this.d, hVar));
        this.h.execute(new u(this, 5));
        return hVar.a;
    }

    public final void b(i iVar) {
        synchronized (this.g) {
            this.l.add(iVar);
        }
    }

    public final void c() {
        com.google.firebase.installations.local.a aVarC;
        synchronized (m) {
            try {
                e eVar = this.a;
                eVar.a();
                b bVarA = b.a(eVar.a);
                try {
                    aVarC = this.c.c();
                    PersistedInstallation.RegistrationStatus registrationStatus = PersistedInstallation.RegistrationStatus.NOT_GENERATED;
                    PersistedInstallation.RegistrationStatus registrationStatus2 = aVarC.c;
                    if (registrationStatus2 == registrationStatus || registrationStatus2 == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                        String strG = g(aVarC);
                        PersistedInstallation persistedInstallation = this.c;
                        com.google.firebase.installations.local.a.C0041a c0041aH = aVarC.h();
                        c0041aH.a = strG;
                        c0041aH.b(PersistedInstallation.RegistrationStatus.UNREGISTERED);
                        aVarC = c0041aH.a();
                        persistedInstallation.b(aVarC);
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        j(aVarC);
        this.i.execute(new com.ahe.jscore.sdk.module.timer.a(this, 3));
    }

    public final com.google.firebase.installations.local.a d(@NonNull com.google.firebase.installations.local.a aVar) throws FirebaseInstallationsException {
        HttpURLConnection httpURLConnectionC;
        com.google.firebase.installations.remote.b bVarF;
        e eVar = this.a;
        eVar.a();
        String str = eVar.c.a;
        eVar.a();
        String str2 = eVar.c.g;
        String str3 = aVar.e;
        c cVar = this.b;
        al1.a aVar2 = cVar.c;
        if (!aVar2.b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = c.a("projects/" + str2 + "/installations/" + aVar.b + "/authTokens:generate");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = cVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str3);
                    httpURLConnectionC.setDoOutput(true);
                    c.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    aVar2.d(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        bVarF = c.f(httpURLConnectionC);
                        break;
                    }
                    c.b(httpURLConnectionC, null, str, str2);
                    if (responseCode == 401 || responseCode == 404) {
                        com.google.firebase.installations.remote.b.a aVarA = TokenResult.a();
                        aVarA.c = TokenResult.ResponseCode.AUTH_ERROR;
                        bVarF = aVarA.a();
                        break;
                    }
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        com.google.firebase.installations.remote.b.a aVarA2 = TokenResult.a();
                        aVarA2.c = TokenResult.ResponseCode.BAD_CONFIG;
                        bVarF = aVarA2.a();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i2 = C0040a.b[bVarF.c.ordinal()];
        if (i2 == 1) {
            j jVar = this.d;
            jVar.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVar.a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            com.google.firebase.installations.local.a.C0041a c0041aH = aVar.h();
            c0041aH.c = bVarF.a;
            c0041aH.e = Long.valueOf(bVarF.b);
            c0041aH.f = Long.valueOf(seconds);
            return c0041aH.a();
        }
        if (i2 == 2) {
            com.google.firebase.installations.local.a.C0041a c0041aH2 = aVar.h();
            c0041aH2.g = "BAD CONFIG";
            c0041aH2.b(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
            return c0041aH2.a();
        }
        if (i2 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        k(null);
        com.google.firebase.installations.local.a.C0041a c0041aH3 = aVar.h();
        c0041aH3.b(PersistedInstallation.RegistrationStatus.NOT_GENERATED);
        return c0041aH3.a();
    }

    public final void e(com.google.firebase.installations.local.a aVar) {
        synchronized (m) {
            try {
                e eVar = this.a;
                eVar.a();
                b bVarA = b.a(eVar.a);
                try {
                    this.c.b(aVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f() {
        e eVar = this.a;
        eVar.a();
        g.f(eVar.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        eVar.a();
        g.f(eVar.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        eVar.a();
        g.f(eVar.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        eVar.a();
        String str = eVar.c.b;
        Pattern pattern = j.c;
        g.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(Constants.Symbol.COLON));
        eVar.a();
        g.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", j.c.matcher(eVar.c.a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035 A[Catch: all -> 0x0037, DONT_GENERATE, TryCatch #0 {all -> 0x0037, blocks: (B:10:0x002f, B:12:0x0035, B:16:0x0039, B:17:0x003d), top: B:27:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:10:0x002f, B:12:0x0035, B:16:0x0039, B:17:0x003d), top: B:27:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public final String g(com.google.firebase.installations.local.a aVar) {
        zk1.a aVar2;
        String strA;
        e eVar = this.a;
        eVar.a();
        if (!eVar.b.equals("CHIME_ANDROID_SDK")) {
            e eVar2 = this.a;
            eVar2.a();
            if ("[DEFAULT]".equals(eVar2.b)) {
                if (aVar.c == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                    aVar2 = this.e.get();
                    synchronized (aVar2.a) {
                        try {
                            strA = aVar2.a();
                            if (strA != null) {
                                strA = aVar2.b();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (TextUtils.isEmpty(strA)) {
                        return strA;
                    }
                    this.f.getClass();
                    return h.a();
                }
            }
        } else if (aVar.c == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
            aVar2 = this.e.get();
            synchronized (aVar2.a) {
                strA = aVar2.a();
                if (strA != null) {
                    strA = aVar2.b();
                }
                if (TextUtils.isEmpty(strA)) {
                    return strA;
                }
                this.f.getClass();
                return h.a();
            }
        }
        this.f.getClass();
        return h.a();
    }

    @Override // xk1.d
    @NonNull
    public final b0 getId() {
        String str;
        f();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return xi1.j.e(str);
        }
        xi1.h hVar = new xi1.h();
        b(new f(hVar));
        b0 b0Var = hVar.a;
        this.h.execute(new t(this, 6));
        return b0Var;
    }

    public final com.google.firebase.installations.local.a h(com.google.firebase.installations.local.a aVar) throws FirebaseInstallationsException {
        com.google.firebase.installations.remote.a aVarE;
        String str = aVar.b;
        String string = null;
        if (str != null && str.length() == 11) {
            zk1.a aVar2 = this.e.get();
            synchronized (aVar2.a) {
                try {
                    String[] strArr = zk1.a.c;
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            break;
                        }
                        String str2 = strArr[i];
                        String string2 = aVar2.a.getString("|T|" + aVar2.b + "|" + str2, null);
                        if (string2 != null && !string2.isEmpty()) {
                            if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c cVar = this.b;
        e eVar = this.a;
        eVar.a();
        String str3 = eVar.c.a;
        String str4 = aVar.b;
        e eVar2 = this.a;
        eVar2.a();
        String str5 = eVar2.c.g;
        e eVar3 = this.a;
        eVar3.a();
        String str6 = eVar3.c.b;
        al1.a aVar3 = cVar.c;
        if (!aVar3.b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlA = c.a("projects/" + str5 + "/installations");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    c.g(httpURLConnectionC, str4, str6);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    aVar3.d(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        aVarE = c.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    c.b(httpURLConnectionC, str6, str3, str5);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        com.google.firebase.installations.remote.a aVar4 = new com.google.firebase.installations.remote.a(null, null, null, null, InstallationResponse.ResponseCode.BAD_CONFIG);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        aVarE = aVar4;
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i2++;
                } catch (IOException | AssertionError unused2) {
                }
            } catch (Throwable th2) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        int i3 = C0040a.a[aVarE.e.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            com.google.firebase.installations.local.a.C0041a c0041aH = aVar.h();
            c0041aH.g = "BAD CONFIG";
            c0041aH.b(PersistedInstallation.RegistrationStatus.REGISTER_ERROR);
            return c0041aH.a();
        }
        String str7 = aVarE.b;
        String str8 = aVarE.c;
        j jVar = this.d;
        jVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jVar.a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        com.google.firebase.installations.remote.b bVar = aVarE.d;
        String str9 = bVar.a;
        long j = bVar.b;
        com.google.firebase.installations.local.a.C0041a c0041aH2 = aVar.h();
        c0041aH2.a = str7;
        c0041aH2.b(PersistedInstallation.RegistrationStatus.REGISTERED);
        c0041aH2.c = str9;
        c0041aH2.d = str8;
        c0041aH2.e = Long.valueOf(j);
        c0041aH2.f = Long.valueOf(seconds);
        return c0041aH2.a();
    }

    public final void i(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(com.google.firebase.installations.local.a aVar) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).a(aVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void k(String str) {
        this.j = str;
    }

    public final synchronized void l(com.google.firebase.installations.local.a aVar, com.google.firebase.installations.local.a aVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(aVar.b, aVar2.b)) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                ((yk1.a) it.next()).a();
            }
        }
    }
}
