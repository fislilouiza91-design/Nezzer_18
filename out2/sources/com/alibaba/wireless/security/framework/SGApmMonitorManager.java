package com.alibaba.wireless.security.framework;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeAdapter;
import com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.ut.device.UTDevice;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SGApmMonitorManager {
    private static volatile SGApmMonitorManager q = null;
    private static boolean r = false;
    private static int s = 5000;
    private static ScheduledExecutorService t;
    private static ScheduledExecutorService u;
    private static JSONObject v = new JSONObject();
    private static long w;
    private com.alibaba.wireless.security.framework.d e;
    private ConcurrentHashMap<String, Number> a = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Number> b = new ConcurrentHashMap<>();
    private volatile int c = 0;
    private Context d = null;
    private String f = null;
    private volatile boolean g = false;
    private boolean h = false;
    private int i = 0;
    private boolean j = true;
    private long k = 0;
    private long l = 0;
    private long m = 0;
    private long n = 0;
    private boolean o = false;
    private String p = null;

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            SGApmMonitorManager.b(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.i == 1) {
                SGApmMonitorManager.this.j = true;
                if (SGApmMonitorManager.this.n > 0) {
                    SGApmMonitorManager sGApmMonitorManager = SGApmMonitorManager.this;
                    sGApmMonitorManager.m = (System.currentTimeMillis() - SGApmMonitorManager.this.n) + sGApmMonitorManager.m;
                }
                SGApmMonitorManager.this.l = System.currentTimeMillis();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            SGApmMonitorManager.c(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.i == 0) {
                SGApmMonitorManager.this.j = false;
                if (SGApmMonitorManager.this.l == 0) {
                    SGApmMonitorManager.this.l = SGApmMonitorManager.w;
                }
                SGApmMonitorManager sGApmMonitorManager = SGApmMonitorManager.this;
                sGApmMonitorManager.k = (System.currentTimeMillis() - SGApmMonitorManager.this.l) + sGApmMonitorManager.k;
                SGApmMonitorManager.this.n = System.currentTimeMillis();
            }
        }
    }

    public class b implements ThreadFactory {
        public b(SGApmMonitorManager sGApmMonitorManager) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGApmMonitor-1");
        }
    }

    public class c implements ThreadFactory {
        public c(SGApmMonitorManager sGApmMonitorManager) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGApmMonitor-2");
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SGApmMonitorManager.this.f();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            SGApmMonitorManager.this.q();
        }
    }

    public class f implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public f(boolean z, String str, String str2) {
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserTrackMethodJniBridge.addUtRecord("100171", 0, 1, SGApmMonitorManager.this.f, 0L, null, SGApmMonitorManager.this.p, InitSecurityBridge.BLANK_STRING + this.a, this.b, this.c);
        }
    }

    public class g implements Runnable {
        private String a;

        public g(String str, int i) {
            this.a = Base64.encodeToString(SGApmMonitorManager.this.a(str, i).getBytes(), 2);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str = this.a;
            if (str == null) {
                return;
            }
            SGApmMonitorManager.this.b(str);
        }
    }

    public class h implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SGApmMonitorManager.this.g = false;
                JSONObject unused = SGApmMonitorManager.v = null;
                SGApmMonitorManager.t.shutdown();
                SGApmMonitorManager.u.shutdown();
            }
        }

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SGApmMonitorManager.this.h || SGApmMonitorManager.this.b.contains("1000")) {
                SGApmMonitorManager.u.submit(SGApmMonitorManager.this.new g("always", 1));
            }
            if (SGApmMonitorManager.this.c == 0 && SGApmMonitorManager.this.isAllPluginLoaded()) {
                SGApmMonitorManager.this.g();
            }
            SGApmMonitorManager.u.schedule(new a(), 20L, TimeUnit.SECONDS);
        }
    }

    public class i implements Runnable {
        private String a;
        private int b;
        private int c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SGApmMonitorManager.this.h();
            }
        }

        public i(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null || !SGApmMonitorManager.this.g || SGApmMonitorManager.v == null || this.b > 5 || TextUtils.equals("1004", this.a)) {
                return;
            }
            if (TextUtils.equals("plugin", this.a) && this.b == 1) {
                return;
            }
            try {
                if (((Number) SGApmMonitorManager.this.b.get(this.a)) != null) {
                    if (this.b > 1) {
                        SGApmMonitorManager.u.submit(SGApmMonitorManager.this.new g(this.a + "_s", this.b));
                        return;
                    }
                    return;
                }
                SGApmMonitorManager.u.submit(new a());
                SGApmMonitorManager.u.submit(SGApmMonitorManager.this.new g(this.a + "_f", this.b));
                synchronized (SGApmMonitorManager.class) {
                    SGApmMonitorManager.i(SGApmMonitorManager.this);
                }
                SGApmMonitorManager.t.schedule(SGApmMonitorManager.this.new i(this.a, this.b + 1, this.c), this.c, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ int b(SGApmMonitorManager sGApmMonitorManager) {
        int i2 = sGApmMonitorManager.i;
        sGApmMonitorManager.i = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int c(SGApmMonitorManager sGApmMonitorManager) {
        int i2 = sGApmMonitorManager.i;
        sGApmMonitorManager.i = i2 - 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Context context = this.d;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("sgloadfailed", 0);
            int i2 = sharedPreferences.getInt("times", 0);
            if (i2 <= 5) {
                sharedPreferences.edit().putInt("times", i2 + 1).commit();
                return;
            }
            File file = new File(this.d.getDir("SGLib", 0), ".nt");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static SGApmMonitorManager getInstance() {
        if (q == null) {
            synchronized (SGApmMonitorManager.class) {
                try {
                    if (q == null) {
                        q = new SGApmMonitorManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return q;
    }

    public static /* synthetic */ int i(SGApmMonitorManager sGApmMonitorManager) {
        int i2 = sGApmMonitorManager.c;
        sGApmMonitorManager.c = i2 + 1;
        return i2;
    }

    private String k() throws Throwable {
        if (this.p == null) {
            try {
                com.alibaba.wireless.security.framework.b bVarA = com.alibaba.wireless.security.framework.b.a(new File(b(this.d), "init.config"));
                if (bVarA != null) {
                    this.p = InitSecurityBridge.BLANK_STRING + bVarA.b();
                }
            } catch (Exception unused) {
            }
        }
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() throws Throwable {
        String str;
        HttpURLConnection httpURLConnection;
        String strDecode = InitSecurityBridge.BLANK_STRING;
        Context context = this.d;
        if (context == null) {
            return;
        }
        String packageName = context.getPackageName();
        try {
            str = this.d.getPackageManager().getPackageInfo(packageName, 0).versionName;
            try {
                strDecode = URLDecoder.decode(new String(Base64.decode("aHR0cCUzQS8vY2RuLW11bS5hbGliYWJhY2hlbmdkdW4uY29tL3NnN3NYMS9yWXhVL3BERHcv", 0)), "utf-8");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        String strK = k();
        if (strK == null) {
            return;
        }
        String str2 = strDecode + strK + "?pn=" + packageName + "&pv=" + str;
        BufferedReader bufferedReader = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setConnectTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                httpURLConnection.setReadTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                httpURLConnection.setRequestMethod(NetType.GET);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                if (httpURLConnection.getResponseCode() == 200) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        char[] cArr = new char[SecExceptionCode.SEC_ERROR_OPENSDK];
                        StringBuffer stringBuffer = new StringBuffer();
                        int i2 = bufferedReader2.read(cArr);
                        if (i2 < 1024) {
                            stringBuffer.append(cArr, 0, i2);
                        }
                        a(str2, stringBuffer.toString());
                        bufferedReader = bufferedReader2;
                    } catch (Exception unused3) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (Exception unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused5) {
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
    }

    public synchronized void addTrackInfo(String str) {
        JSONArray jSONArray;
        if (str != null) {
            try {
                if (this.g) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("@");
                    sb.append(this.j ? "1" : "0");
                    String string = sb.toString();
                    String str2 = InitSecurityBridge.BLANK_STRING + Process.myPid() + "_" + Process.myTid();
                    try {
                        jSONArray = (JSONArray) v.get(str2);
                    } catch (Exception unused) {
                        jSONArray = new JSONArray();
                        try {
                            v.put(str2, jSONArray);
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", string);
                        jSONObject.put("ts", System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void init(Context context) {
        synchronized (SGApmMonitorManager.class) {
            try {
                if (r) {
                    return;
                }
                r = true;
                this.d = context;
                w = System.currentTimeMillis();
                Context context2 = this.d;
                if (context2 == null || !com.alibaba.wireless.security.framework.utils.e.b(context2)) {
                    return;
                }
                t = Executors.newSingleThreadScheduledExecutor(new b(this));
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new c(this));
                u = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                if (t == null || scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                    return;
                }
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new d(), 5L, TimeUnit.SECONDS);
                boolean zL = l();
                this.h = a();
                if (zL) {
                    this.g = true;
                    this.o = isEnableFullTrackRecord();
                    c(this.d);
                    t.schedule(new h(), s * 5, TimeUnit.MILLISECONDS);
                    u.submit(new e());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isAllPluginLoaded() {
        return this.b.containsKey("getInstance") && this.b.containsKey("securitybody") && this.b.containsKey("middletier");
    }

    public boolean isEnableFullTrackRecord() {
        if (this.d == null) {
            return false;
        }
        if (o()) {
            return true;
        }
        return new File(this.d.getDir("SGLib", 0), ".nt").exists();
    }

    public boolean isForeground() {
        return this.j;
    }

    public void monitorEnd(String str) {
        if (str == null || !this.g) {
            return;
        }
        addTrackInfo("j_" + str + "_e");
        Number number = this.a.get(str);
        if (number != null && this.b.get(str) == null) {
            if (u.c("/sdcard/CSV/gubed")) {
                System.currentTimeMillis();
                number.longValue();
            }
            this.b.put(str, Long.valueOf(System.currentTimeMillis() - number.longValue()));
        }
    }

    public void monitorStart(String str) {
        monitorStartWithTimeout(str, s);
    }

    public void monitorStartWithTimeout(String str, int i2) {
        if (str == null || !this.g) {
            return;
        }
        addTrackInfo("j_" + str + "_s");
        if (this.a.get(str) != null) {
            return;
        }
        this.a.put(str, Long.valueOf(System.currentTimeMillis()));
        t.schedule(new i(str, 1, i2), i2, TimeUnit.MILLISECONDS);
    }

    public void setMainPluginVersion(String str) {
        this.f = str;
    }

    public void setSGPluginManager(com.alibaba.wireless.security.framework.d dVar) {
        this.e = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str;
        String str2;
        String str3 = n() ? "1" : "0";
        String str4 = null;
        try {
            Method method = OrangeListener.class.getMethod("getOrangeConfig", String.class, String.class, String.class);
            if (method != null) {
                str = (String) method.invoke(OrangeListener.class, OrangeAdapter.SECURITYGUARD_ORANGE_NAMESPACE, "128", str3);
                try {
                    str2 = (String) method.invoke(OrangeListener.class, OrangeAdapter.SECURITYGUARD_ORANGE_NAMESPACE, "129", "1");
                } catch (Throwable unused) {
                    str2 = null;
                }
                str4 = str;
            } else {
                str2 = null;
            }
        } catch (Throwable unused2) {
            str = null;
        }
        try {
            File file = new File(b(this.d), ".pma_" + i());
            boolean zExists = file.exists();
            if ("1".equals(str4)) {
                if (!zExists) {
                    file.createNewFile();
                }
            } else if (zExists) {
                file.delete();
            }
            File file2 = new File(b(this.d), ".istbg_" + i());
            boolean zExists2 = file2.exists();
            if ("1".equals(str2)) {
                if (zExists2) {
                    return;
                }
                file2.createNewFile();
            } else if (zExists2) {
                file2.delete();
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.d == null) {
            return;
        }
        File file = new File(this.d.getDir("SGLib", 0), ".nt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        try {
            SharedPreferences sharedPreferences = this.d.getSharedPreferences("sgloadfailed", 0);
            if (sharedPreferences.getInt("times", 0) != 0) {
                sharedPreferences.edit().putInt("times", 0).commit();
            }
        } catch (Exception unused) {
        }
    }

    private String i() {
        try {
            return this.d.getPackageManager().getPackageInfo(this.d.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    private String j() {
        Context context = this.d;
        try {
            String str = (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            if (str != null) {
                try {
                    if (!str.isEmpty() && !str.contains("?")) {
                        return str;
                    }
                } catch (Exception unused) {
                    return str;
                }
            }
            String str2 = (String) com.ta.utdid2.device.UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            try {
                return str2.contains("?") ? InitSecurityBridge.BLANK_STRING : str2;
            } catch (Exception unused2) {
                return str2;
            }
        } catch (Exception unused3) {
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    private boolean l() {
        if (m()) {
            return true;
        }
        File fileB = b(this.d);
        StringBuilder sb = new StringBuilder(".pma_");
        sb.append(i());
        return new File(fileB, sb.toString()).exists();
    }

    private boolean m() {
        Context context = this.d;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.alibaba.wireless.securityguard".equals(packageName) || "com.taobao.securityguardlib.gradle".equals(packageName);
    }

    private boolean n() {
        if (this.d == null) {
            return false;
        }
        String strA = a("ttid");
        if (TextUtils.equals(strA, "10004868") || TextUtils.equals(strA, "212200")) {
            return false;
        }
        String packageName = this.d.getPackageName();
        return "com.taobao.taobao".equals(packageName) || "com.alibaba.wireless.securityguard".equals(packageName);
    }

    private boolean o() {
        try {
            return n() && p() && i().split("\\.").length == 4;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean p() {
        File fileB = b(this.d);
        StringBuilder sb = new StringBuilder(".istbg_");
        sb.append(i());
        return new File(fileB, sb.toString()).exists();
    }

    private String a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    private File b(Context context) {
        String str;
        File dir;
        if (context == null) {
            return null;
        }
        try {
            String str2 = context.getApplicationInfo().sourceDir;
            if (str2 != null) {
                File file = new File(str2);
                if (file.exists()) {
                    str = (file.lastModified() / 1000) + InitSecurityBridge.BLANK_STRING;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        } catch (Throwable unused) {
        }
        if (str == null || (dir = context.getDir("SGLib", 0)) == null) {
            return null;
        }
        return new File(dir, "app_".concat(str));
    }

    private JSONObject c(String str) {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    private String a(String str) {
        Context context = this.d;
        if (context == null) {
            return null;
        }
        try {
            return this.d.getResources().getString(context.getResources().getIdentifier(str, "string", this.d.getPackageName()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) throws Throwable {
        Context context;
        String str2;
        String strDecode;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        if (str == null || (context = this.d) == null) {
            return;
        }
        String packageName = context.getPackageName();
        BufferedReader bufferedReader = null;
        try {
            str2 = this.d.getPackageManager().getPackageInfo(packageName, 0).versionName;
            try {
                strDecode = URLDecoder.decode(new String(Base64.decode("aHR0cHMlM0EvL3VtZGMuYWxpYmFiYWNoZW5nZHVuLmNvbS9yZXBUZC5qc29uJTNG", 0)), "utf-8");
            } catch (Exception unused) {
                strDecode = null;
            }
        } catch (Exception unused2) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        try {
            httpURLConnection = (HttpURLConnection) new URL(strDecode + "e=2040&pn=" + packageName + "&os=0&pv=" + str2 + "&pt=1").openConnection();
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.setConnectTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                    httpURLConnection.setReadTimeout(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                    httpURLConnection.setRequestMethod(NetType.POST);
                    httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                    httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        try {
                            outputStream.write(str.getBytes());
                            outputStream.flush();
                            if (httpURLConnection.getResponseCode() != 200) {
                                try {
                                    outputStream.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                }
                            } else {
                                InputStream inputStream = httpURLConnection.getInputStream();
                                if (inputStream == null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e3) {
                                        e = e3;
                                        e.printStackTrace();
                                    }
                                } else {
                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                                    do {
                                        try {
                                        } catch (Exception e4) {
                                            e = e4;
                                            bufferedReader = bufferedReader2;
                                            e.printStackTrace();
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (IOException e5) {
                                                    e5.printStackTrace();
                                                }
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException e6) {
                                                    e6.printStackTrace();
                                                }
                                            }
                                            if (httpURLConnection == null) {
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            bufferedReader = bufferedReader2;
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (IOException e7) {
                                                    e7.printStackTrace();
                                                }
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException e8) {
                                                    e8.printStackTrace();
                                                }
                                            }
                                            if (httpURLConnection == null) {
                                                throw th;
                                            }
                                            httpURLConnection.disconnect();
                                            throw th;
                                        }
                                    } while (bufferedReader2.readLine() != null);
                                    bufferedReader = bufferedReader2;
                                }
                            }
                        } catch (Exception e9) {
                            e = e9;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    outputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = null;
                }
                httpURLConnection.disconnect();
            }
            outputStream = null;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            if (httpURLConnection == null) {
                return;
            }
        } catch (Exception e14) {
            e = e14;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            outputStream = null;
        }
        httpURLConnection.disconnect();
    }

    private void c(Context context) {
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        ((Application) context).registerActivityLifecycleCallbacks(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, int i2) {
        String str2;
        String packageName = this.d.getPackageName();
        try {
            str2 = this.d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        long jCurrentTimeMillis = this.k;
        long jCurrentTimeMillis2 = this.m;
        if (this.l == 0) {
            this.l = w;
        }
        if (this.j) {
            jCurrentTimeMillis += System.currentTimeMillis() - this.l;
        } else if (this.n > 0) {
            jCurrentTimeMillis2 += System.currentTimeMillis() - this.n;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InitSecurityBridge.ARGS_UTDID, j());
            jSONObject.put("sysver", Build.VERSION.RELEASE);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("brand", Build.BRAND);
            jSONObject.put("reason", str);
            jSONObject.put("wsv", this.f);
            jSONObject.put("wsd", k());
            jSONObject.put("foreground", this.j);
            jSONObject.put("foregroundtime", jCurrentTimeMillis);
            jSONObject.put("backgroundtime", jCurrentTimeMillis2);
            jSONObject.put("fulltrack", this.o);
            jSONObject.put("sample", this.h);
            jSONObject.put("tryround", i2);
            jSONObject.put("initts", w);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("appver", str2);
            jSONObject.put("pkgname", packageName);
            jSONObject.put("pid", Process.myPid());
            jSONObject.put("process", a(this.d));
            jSONObject.put("tracklog", v);
            jSONObject.put("avgcostlog", c((String) this.e.getRouter().doCommand(11155, new Object[0])));
            jSONObject.put("costlog", a(this.b));
            jSONObject.put("nt", this.e.getRouter().doCommand(11154, new Object[0]));
        } catch (Exception unused2) {
        }
        return jSONObject.toString();
    }

    private JSONObject a(ConcurrentHashMap<String, Number> concurrentHashMap) {
        try {
            ArrayList<String> arrayList = new ArrayList(concurrentHashMap.keySet());
            Collections.sort(arrayList);
            JSONObject jSONObject = new JSONObject();
            for (String str : arrayList) {
                jSONObject.put(str, concurrentHashMap.get(str));
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private void a(String str, String str2) {
        try {
            if (TextUtils.equals(str2, "7L2OvtRdxzOJAe7ImU+4I2bAxvq1oDLyTCzRgSPGufNIb7ZY5FsHDFaEzD98Mn7K")) {
                boolean zDelete = new File(b(this.d), "init.config").delete();
                this.e.a(k());
                u.schedule(new f(zDelete, str, str2), 5L, TimeUnit.SECONDS);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    private boolean a() throws Throwable {
        double d2;
        if (o()) {
            return true;
        }
        File file = new File(b(this.d), "." + i());
        if (file.exists()) {
            String strA = com.alibaba.wireless.security.framework.utils.a.a(file);
            try {
                if (TextUtils.isEmpty(strA)) {
                    d2 = 0.001d;
                } else {
                    d2 = Double.parseDouble(strA);
                }
            } catch (Exception unused) {
            }
        } else {
            d2 = 0.001d;
        }
        return new Random().nextDouble() < d2;
    }
}
