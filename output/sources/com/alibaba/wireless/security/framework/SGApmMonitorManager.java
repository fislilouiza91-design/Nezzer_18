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
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeAdapter;
import com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.accs.common.Constants;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.message.kit.monitor.TraceMonitor;
import com.taobao.orange.OConstant;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.tao.log.statistics.TLogEventConst;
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

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile SGApmMonitorManager f15000q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f15001r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f15002s = 5000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static ScheduledExecutorService f15003t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static ScheduledExecutorService f15004u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static JSONObject f15005v = new JSONObject();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static long f15006w;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.alibaba.wireless.security.framework.d f15011e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, Number> f15007a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, Number> f15008b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f15009c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f15010d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f15012f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f15013g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f15014h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15015i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f15016j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f15017k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f15018l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f15019m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f15020n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f15021o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f15022p = null;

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
            if (SGApmMonitorManager.this.f15015i == 1) {
                SGApmMonitorManager.this.f15016j = true;
                if (SGApmMonitorManager.this.f15020n > 0) {
                    SGApmMonitorManager sGApmMonitorManager = SGApmMonitorManager.this;
                    sGApmMonitorManager.f15019m = (System.currentTimeMillis() - SGApmMonitorManager.this.f15020n) + sGApmMonitorManager.f15019m;
                }
                SGApmMonitorManager.this.f15018l = System.currentTimeMillis();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            SGApmMonitorManager.c(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.f15015i == 0) {
                SGApmMonitorManager.this.f15016j = false;
                if (SGApmMonitorManager.this.f15018l == 0) {
                    SGApmMonitorManager.this.f15018l = SGApmMonitorManager.f15006w;
                }
                SGApmMonitorManager sGApmMonitorManager = SGApmMonitorManager.this;
                sGApmMonitorManager.f15017k = (System.currentTimeMillis() - SGApmMonitorManager.this.f15018l) + sGApmMonitorManager.f15017k;
                SGApmMonitorManager.this.f15020n = System.currentTimeMillis();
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f15027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f15028c;

        public f(boolean z12, String str, String str2) {
            this.f15026a = z12;
            this.f15027b = str;
            this.f15028c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserTrackMethodJniBridge.addUtRecord("100171", 0, 1, SGApmMonitorManager.this.f15012f, 0L, null, SGApmMonitorManager.this.f15022p, "" + this.f15026a, this.f15027b, this.f15028c);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15030a;

        public g(String str, int i12) {
            this.f15030a = Base64.encodeToString(SGApmMonitorManager.this.a(str, i12).getBytes(), 2);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str = this.f15030a;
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
                SGApmMonitorManager.this.f15013g = false;
                JSONObject unused = SGApmMonitorManager.f15005v = null;
                SGApmMonitorManager.f15003t.shutdown();
                SGApmMonitorManager.f15004u.shutdown();
            }
        }

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SGApmMonitorManager.this.f15014h || SGApmMonitorManager.this.f15008b.contains(TraceMonitor.NET_ERROR_CODE)) {
                SGApmMonitorManager.f15004u.submit(SGApmMonitorManager.this.new g("always", 1));
            }
            if (SGApmMonitorManager.this.f15009c == 0 && SGApmMonitorManager.this.isAllPluginLoaded()) {
                SGApmMonitorManager.this.g();
            }
            SGApmMonitorManager.f15004u.schedule(new a(), 20L, TimeUnit.SECONDS);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f15034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f15036c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SGApmMonitorManager.this.h();
            }
        }

        public i(String str, int i12, int i13) {
            this.f15034a = str;
            this.f15035b = i12;
            this.f15036c = i13;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15034a == null || !SGApmMonitorManager.this.f15013g || SGApmMonitorManager.f15005v == null || this.f15035b > 5 || TextUtils.equals("1004", this.f15034a)) {
                return;
            }
            if (TextUtils.equals("plugin", this.f15034a) && this.f15035b == 1) {
                return;
            }
            try {
                if (((Number) SGApmMonitorManager.this.f15008b.get(this.f15034a)) != null) {
                    if (this.f15035b > 1) {
                        SGApmMonitorManager.f15004u.submit(SGApmMonitorManager.this.new g(this.f15034a + "_s", this.f15035b));
                        return;
                    }
                    return;
                }
                SGApmMonitorManager.f15004u.submit(new a());
                SGApmMonitorManager.f15004u.submit(SGApmMonitorManager.this.new g(this.f15034a + "_f", this.f15035b));
                synchronized (SGApmMonitorManager.class) {
                    SGApmMonitorManager.i(SGApmMonitorManager.this);
                }
                SGApmMonitorManager.f15003t.schedule(SGApmMonitorManager.this.new i(this.f15034a, this.f15035b + 1, this.f15036c), this.f15036c, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ int b(SGApmMonitorManager sGApmMonitorManager) {
        int i12 = sGApmMonitorManager.f15015i;
        sGApmMonitorManager.f15015i = i12 + 1;
        return i12;
    }

    public static /* synthetic */ int c(SGApmMonitorManager sGApmMonitorManager) {
        int i12 = sGApmMonitorManager.f15015i;
        sGApmMonitorManager.f15015i = i12 - 1;
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Context context = this.f15010d;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("sgloadfailed", 0);
            int i12 = sharedPreferences.getInt(Constants.KEY_TIMES, 0);
            if (i12 <= 5) {
                sharedPreferences.edit().putInt(Constants.KEY_TIMES, i12 + 1).commit();
                return;
            }
            File file = new File(this.f15010d.getDir("SGLib", 0), ".nt");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static SGApmMonitorManager getInstance() {
        if (f15000q == null) {
            synchronized (SGApmMonitorManager.class) {
                try {
                    if (f15000q == null) {
                        f15000q = new SGApmMonitorManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15000q;
    }

    public static /* synthetic */ int i(SGApmMonitorManager sGApmMonitorManager) {
        int i12 = sGApmMonitorManager.f15009c;
        sGApmMonitorManager.f15009c = i12 + 1;
        return i12;
    }

    private String k() throws Throwable {
        if (this.f15022p == null) {
            try {
                com.alibaba.wireless.security.framework.b bVarA = com.alibaba.wireless.security.framework.b.a(new File(b(this.f15010d), "init.config"));
                if (bVarA != null) {
                    this.f15022p = "" + bVarA.b();
                }
            } catch (Exception unused) {
            }
        }
        return this.f15022p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() throws Throwable {
        String str;
        HttpURLConnection httpURLConnection;
        String strDecode = "";
        Context context = this.f15010d;
        if (context == null) {
            return;
        }
        String packageName = context.getPackageName();
        try {
            str = this.f15010d.getPackageManager().getPackageInfo(packageName, 0).versionName;
            try {
                strDecode = URLDecoder.decode(new String(Base64.decode("aHR0cCUzQS8vY2RuLW11bS5hbGliYWJhY2hlbmdkdW4uY29tL3NnN3NYMS9yWXhVL3BERHcv", 0)), OConstant.UTF_8);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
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
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, "text/plain;charset=UTF-8");
                httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                if (httpURLConnection.getResponseCode() == 200) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        char[] cArr = new char[SecExceptionCode.SEC_ERROR_OPENSDK];
                        StringBuffer stringBuffer = new StringBuffer();
                        int i12 = bufferedReader2.read(cArr);
                        if (i12 < 1024) {
                            stringBuffer.append(cArr, 0, i12);
                        }
                        a(str2, stringBuffer.toString());
                        bufferedReader = bufferedReader2;
                    } catch (Exception unused3) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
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
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
            } catch (Exception unused4) {
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused5) {
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
    }

    public synchronized void addTrackInfo(String str) {
        JSONArray jSONArray;
        if (str != null) {
            try {
                if (this.f15013g) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("@");
                    sb2.append(this.f15016j ? "1" : "0");
                    String string = sb2.toString();
                    String str2 = "" + Process.myPid() + BaseParamBuilder.DIVIDER + Process.myTid();
                    try {
                        jSONArray = (JSONArray) f15005v.get(str2);
                    } catch (Exception unused) {
                        jSONArray = new JSONArray();
                        try {
                            f15005v.put(str2, jSONArray);
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", string);
                        jSONObject.put(BodyFields.TS, System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void init(Context context) {
        synchronized (SGApmMonitorManager.class) {
            try {
                if (f15001r) {
                    return;
                }
                f15001r = true;
                this.f15010d = context;
                f15006w = System.currentTimeMillis();
                Context context2 = this.f15010d;
                if (context2 == null || !com.alibaba.wireless.security.framework.utils.e.b(context2)) {
                    return;
                }
                f15003t = Executors.newSingleThreadScheduledExecutor(new b(this));
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new c(this));
                f15004u = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                if (f15003t == null || scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                    return;
                }
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new d(), 5L, TimeUnit.SECONDS);
                boolean zL = l();
                this.f15014h = a();
                if (zL) {
                    this.f15013g = true;
                    this.f15021o = isEnableFullTrackRecord();
                    c(this.f15010d);
                    f15003t.schedule(new h(), f15002s * 5, TimeUnit.MILLISECONDS);
                    f15004u.submit(new e());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isAllPluginLoaded() {
        return this.f15008b.containsKey("getInstance") && this.f15008b.containsKey("securitybody") && this.f15008b.containsKey("middletier");
    }

    public boolean isEnableFullTrackRecord() {
        if (this.f15010d == null) {
            return false;
        }
        if (o()) {
            return true;
        }
        return new File(this.f15010d.getDir("SGLib", 0), ".nt").exists();
    }

    public boolean isForeground() {
        return this.f15016j;
    }

    public void monitorEnd(String str) {
        if (str == null || !this.f15013g) {
            return;
        }
        addTrackInfo("j_" + str + "_e");
        Number number = this.f15007a.get(str);
        if (number != null && this.f15008b.get(str) == null) {
            if (u.c("/sdcard/CSV/gubed")) {
                System.currentTimeMillis();
                number.longValue();
            }
            this.f15008b.put(str, Long.valueOf(System.currentTimeMillis() - number.longValue()));
        }
    }

    public void monitorStart(String str) {
        monitorStartWithTimeout(str, f15002s);
    }

    public void monitorStartWithTimeout(String str, int i12) {
        if (str == null || !this.f15013g) {
            return;
        }
        addTrackInfo("j_" + str + "_s");
        if (this.f15007a.get(str) != null) {
            return;
        }
        this.f15007a.put(str, Long.valueOf(System.currentTimeMillis()));
        f15003t.schedule(new i(str, 1, i12), i12, TimeUnit.MILLISECONDS);
    }

    public void setMainPluginVersion(String str) {
        this.f15012f = str;
    }

    public void setSGPluginManager(com.alibaba.wireless.security.framework.d dVar) {
        this.f15011e = dVar;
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
            File file = new File(b(this.f15010d), ".pma_" + i());
            boolean zExists = file.exists();
            if ("1".equals(str4)) {
                if (!zExists) {
                    file.createNewFile();
                }
            } else if (zExists) {
                file.delete();
            }
            File file2 = new File(b(this.f15010d), ".istbg_" + i());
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
        if (this.f15010d == null) {
            return;
        }
        File file = new File(this.f15010d.getDir("SGLib", 0), ".nt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        try {
            SharedPreferences sharedPreferences = this.f15010d.getSharedPreferences("sgloadfailed", 0);
            if (sharedPreferences.getInt(Constants.KEY_TIMES, 0) != 0) {
                sharedPreferences.edit().putInt(Constants.KEY_TIMES, 0).commit();
            }
        } catch (Exception unused) {
        }
    }

    private String i() {
        try {
            return this.f15010d.getPackageManager().getPackageInfo(this.f15010d.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    private String j() {
        Context context = this.f15010d;
        try {
            String str = (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            if (str != null) {
                try {
                    if (!str.isEmpty() && !str.contains(WVUtils.URL_DATA_CHAR)) {
                        return str;
                    }
                } catch (Exception unused) {
                    return str;
                }
            }
            String str2 = (String) com.ta.utdid2.device.UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            try {
                return str2.contains(WVUtils.URL_DATA_CHAR) ? "" : str2;
            } catch (Exception unused2) {
                return str2;
            }
        } catch (Exception unused3) {
            return "";
        }
    }

    private boolean l() {
        if (m()) {
            return true;
        }
        File fileB = b(this.f15010d);
        StringBuilder sb2 = new StringBuilder(".pma_");
        sb2.append(i());
        return new File(fileB, sb2.toString()).exists();
    }

    private boolean m() {
        Context context = this.f15010d;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.alibaba.wireless.securityguard".equals(packageName) || "com.taobao.securityguardlib.gradle".equals(packageName);
    }

    private boolean n() {
        if (this.f15010d == null) {
            return false;
        }
        String strA = a("ttid");
        if (TextUtils.equals(strA, "10004868") || TextUtils.equals(strA, "212200")) {
            return false;
        }
        String packageName = this.f15010d.getPackageName();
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
        File fileB = b(this.f15010d);
        StringBuilder sb2 = new StringBuilder(".istbg_");
        sb2.append(i());
        return new File(fileB, sb2.toString()).exists();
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
                    str = (file.lastModified() / 1000) + "";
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
        Context context = this.f15010d;
        if (context == null) {
            return null;
        }
        try {
            return this.f15010d.getResources().getString(context.getResources().getIdentifier(str, com.ahe.jscore.sdk.render.common.Constants.DefType.DEF_TYPE_STRING, this.f15010d.getPackageName()));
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
        if (str == null || (context = this.f15010d) == null) {
            return;
        }
        String packageName = context.getPackageName();
        BufferedReader bufferedReader = null;
        try {
            str2 = this.f15010d.getPackageManager().getPackageInfo(packageName, 0).versionName;
            try {
                strDecode = URLDecoder.decode(new String(Base64.decode("aHR0cHMlM0EvL3VtZGMuYWxpYmFiYWNoZW5nZHVuLmNvbS9yZXBUZC5qc29uJTNG", 0)), OConstant.UTF_8);
            } catch (Exception unused) {
                strDecode = null;
            }
        } catch (Exception unused2) {
            str2 = "";
        }
        try {
            httpURLConnection = (HttpURLConnection) new URL(strDecode + "e=2040&pn=" + packageName + "&os=0&pv=" + str2 + "&pt=1").openConnection();
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.setConnectTimeout(20000);
                    httpURLConnection.setReadTimeout(20000);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, "text/plain;charset=UTF-8");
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
                                } catch (IOException e12) {
                                    e = e12;
                                    e.printStackTrace();
                                }
                            } else {
                                InputStream inputStream = httpURLConnection.getInputStream();
                                if (inputStream == null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e13) {
                                        e = e13;
                                        e.printStackTrace();
                                    }
                                } else {
                                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                                    do {
                                        try {
                                        } catch (Exception e14) {
                                            e = e14;
                                            bufferedReader = bufferedReader2;
                                            e.printStackTrace();
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (IOException e15) {
                                                    e15.printStackTrace();
                                                }
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException e16) {
                                                    e16.printStackTrace();
                                                }
                                            }
                                            if (httpURLConnection == null) {
                                                return;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bufferedReader = bufferedReader2;
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (IOException e17) {
                                                    e17.printStackTrace();
                                                }
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (IOException e18) {
                                                    e18.printStackTrace();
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
                        } catch (Exception e19) {
                            e = e19;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e22) {
                    e = e22;
                    outputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStream = null;
                }
                httpURLConnection.disconnect();
            }
            outputStream = null;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e23) {
                    e23.printStackTrace();
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e24) {
                    e24.printStackTrace();
                }
            }
            if (httpURLConnection == null) {
                return;
            }
        } catch (Exception e25) {
            e = e25;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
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
    public String a(String str, int i12) {
        String str2;
        String packageName = this.f15010d.getPackageName();
        try {
            str2 = this.f15010d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "";
        }
        long jCurrentTimeMillis = this.f15017k;
        long jCurrentTimeMillis2 = this.f15019m;
        if (this.f15018l == 0) {
            this.f15018l = f15006w;
        }
        if (this.f15016j) {
            jCurrentTimeMillis += System.currentTimeMillis() - this.f15018l;
        } else if (this.f15020n > 0) {
            jCurrentTimeMillis2 += System.currentTimeMillis() - this.f15020n;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("utdid", j());
            jSONObject.put("sysver", Build.VERSION.RELEASE);
            jSONObject.put(Constants.KEY_MODEL, Build.MODEL);
            jSONObject.put(Constants.KEY_BRAND, Build.BRAND);
            jSONObject.put(TLogEventConst.PARAM_UPLOAD_REASON, str);
            jSONObject.put("wsv", this.f15012f);
            jSONObject.put("wsd", k());
            jSONObject.put("foreground", this.f15016j);
            jSONObject.put("foregroundtime", jCurrentTimeMillis);
            jSONObject.put("backgroundtime", jCurrentTimeMillis2);
            jSONObject.put("fulltrack", this.f15021o);
            jSONObject.put("sample", this.f15014h);
            jSONObject.put("tryround", i12);
            jSONObject.put("initts", f15006w);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put(DictionaryKeys.V2_APPVER, str2);
            jSONObject.put("pkgname", packageName);
            jSONObject.put(IpcMessageConstants.EXTRA_PID, Process.myPid());
            jSONObject.put("process", a(this.f15010d));
            jSONObject.put("tracklog", f15005v);
            jSONObject.put("avgcostlog", c((String) this.f15011e.getRouter().doCommand(11155, new Object[0])));
            jSONObject.put("costlog", a(this.f15008b));
            jSONObject.put("nt", this.f15011e.getRouter().doCommand(11154, new Object[0]));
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
                boolean zDelete = new File(b(this.f15010d), "init.config").delete();
                this.f15011e.a(k());
                f15004u.schedule(new f(zDelete, str, str2), 5L, TimeUnit.SECONDS);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    private boolean a() throws Throwable {
        double d12;
        if (o()) {
            return true;
        }
        File file = new File(b(this.f15010d), TrackImpl.PARAM_INTERNAL_SPM_SPLIT + i());
        if (file.exists()) {
            String strA = com.alibaba.wireless.security.framework.utils.a.a(file);
            try {
                if (TextUtils.isEmpty(strA)) {
                    d12 = 0.001d;
                } else {
                    d12 = Double.parseDouble(strA);
                }
            } catch (Exception unused) {
            }
        } else {
            d12 = 0.001d;
        }
        return new Random().nextDouble() < d12;
    }
}
