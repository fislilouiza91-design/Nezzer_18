package com.ut.mini.behavior.config;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.ut.mini.behavior.module.ModulesConfig;
import com.ut.mini.behavior.module.ModulesMgr;
import com.ut.mini.behavior.trigger.TriggerConfig;
import com.ut.mini.behavior.trigger.TriggerMgr;
import fh.a;
import io.reactivex.internal.util.c;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Random;
import ph.e;
import ph.m;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTBehaviorConfigMgr {
    private static final int MAX_SAMPLING_SEED = 10000;
    private static final String TAG = "UTBehaviorConfigMgr";
    private static final String UT_BEHAVIOR_CONFIG_FILE = "3c080a1447baf9ff";
    private static final int VERSION = 1;
    private static boolean bInit = false;
    private static int mSampleSeed = 0;
    private static long mTimestamp = 0;
    private static boolean mUpdatingConfig = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:85:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static void downloadConfig(String str) throws Throwable {
        Object obj;
        DataInputStream dataInputStream;
        IOException e;
        if (m.e(str)) {
            return;
        }
        String strB = d.b(str, "/v1.json");
        oh.d.a aVar = new oh.d.a();
        ?? r4 = 0;
        aVar.a = null;
        if (!TextUtils.isEmpty(strB)) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strB).openConnection();
                if (httpURLConnection != null) {
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setDoInput(true);
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(60000);
                        String str2 = "close";
                        httpURLConnection.setRequestProperty("Connection", "close");
                        httpURLConnection.setInstanceFollowRedirects(true);
                        System.currentTimeMillis();
                        try {
                            httpURLConnection.connect();
                            try {
                                httpURLConnection.getResponseCode();
                                obj = str2;
                            } catch (IOException e2) {
                                Object[] objArr = {e2};
                                e.f("HttpsUtil", objArr);
                                obj = objArr;
                            }
                            System.currentTimeMillis();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                try {
                                    dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                    try {
                                        byte[] bArr = new byte[2048];
                                        while (true) {
                                            int i = dataInputStream.read(bArr, 0, 2048);
                                            if (i != -1) {
                                                byteArrayOutputStream.write(bArr, 0, i);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e3) {
                                                    e.f("HttpsUtil", new Object[]{e3});
                                                }
                                            }
                                        }
                                        dataInputStream.close();
                                        if (byteArrayOutputStream.size() > 0) {
                                            aVar.a = byteArrayOutputStream.toByteArray();
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                        e.h("HttpsUtil", e, new Object[0]);
                                        if (dataInputStream != null) {
                                            try {
                                                dataInputStream.close();
                                            } catch (Exception e5) {
                                                e.f("HttpsUtil", new Object[]{e5});
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    r4 = obj;
                                    if (r4 != 0) {
                                        try {
                                            r4.close();
                                        } catch (Exception e6) {
                                            e.f("HttpsUtil", new Object[]{e6});
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e7) {
                                dataInputStream = null;
                                e = e7;
                            } catch (Throwable th2) {
                                th = th2;
                                if (r4 != 0) {
                                    r4.close();
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e.h("HttpsUtil", e8, new Object[0]);
                            System.currentTimeMillis();
                        }
                    } catch (ProtocolException e9) {
                        e.h("HttpsUtil", e9, new Object[0]);
                    }
                }
            } catch (MalformedURLException e10) {
                e.h("HttpsUtil", e10, new Object[0]);
            } catch (IOException e11) {
                e.h("HttpsUtil", e11, new Object[0]);
            }
        }
        e.f(TAG, new Object[]{"downloadConfig url", strB, "response", aVar});
        byte[] bArr2 = aVar.a;
        if (bArr2 != null) {
            try {
                String str3 = new String(bArr2, 0, bArr2.length);
                if (init(str3)) {
                    c.b(getUTBehaviorConfigFilePath(), str3);
                }
            } catch (Throwable th3) {
                e.h(TAG, th3, new Object[0]);
            }
        }
    }

    public static boolean enableSample(long j) {
        return ((long) mSampleSeed) < j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getUTBehaviorConfigFilePath() {
        Context context = fh.c.E.b;
        if (context == null) {
            context = a.a().a;
        }
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str = File.separator;
        String strB = a0.b(sb, str, ".fa4fe598cb947ffc");
        if (!TextUtils.isEmpty(strB)) {
            File file = new File(strB);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return com.aliexpress.framework.base.a.a(strB, str, UT_BEHAVIOR_CONFIG_FILE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean init(String str) {
        if (m.e(str)) {
            initNull();
            return false;
        }
        try {
            UTBehaviorConfig uTBehaviorConfig = (UTBehaviorConfig) JSON.parseObject(str, UTBehaviorConfig.class);
            if (uTBehaviorConfig != null && uTBehaviorConfig.v == 1) {
                mTimestamp = uTBehaviorConfig.timestamp;
                ModulesMgr.getInstance().init(uTBehaviorConfig.modulesConfig);
                TriggerMgr.getInstance().init(uTBehaviorConfig.triggerConfig);
                e.f(TAG, new Object[]{"init config timestamp", Long.valueOf(mTimestamp)});
                return true;
            }
        } catch (Exception e) {
            e.h(TAG, e, new Object[0]);
        }
        initNull();
        return false;
    }

    public static synchronized void initConfig() {
        if (bInit) {
            return;
        }
        bInit = true;
        e.f(TAG, new Object[]{"init"});
        mSampleSeed = new Random().nextInt(10000);
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.behavior.config.UTBehaviorConfigMgr.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String uTBehaviorConfigFilePath = UTBehaviorConfigMgr.getUTBehaviorConfigFilePath();
                if (uTBehaviorConfigFilePath != null) {
                    String str = "";
                    InputStreamReader inputStreamReader = null;
                    try {
                        InputStreamReader inputStreamReader2 = new InputStreamReader(new FileInputStream(uTBehaviorConfigFilePath));
                        try {
                            char[] cArr = new char[100];
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                int i = inputStreamReader2.read(cArr);
                                if (i == -1) {
                                    break;
                                } else {
                                    sb.append(cArr, 0, i);
                                }
                            }
                            String string = sb.toString();
                            try {
                                inputStreamReader2.close();
                            } catch (Exception e) {
                                e.h("", e, new Object[0]);
                            }
                            str = string;
                        } catch (Exception unused) {
                            inputStreamReader = inputStreamReader2;
                            if (inputStreamReader != null) {
                                try {
                                    inputStreamReader.close();
                                } catch (Exception e2) {
                                    e.h("", e2, new Object[0]);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStreamReader = inputStreamReader2;
                            if (inputStreamReader != null) {
                                try {
                                    inputStreamReader.close();
                                } catch (Exception e3) {
                                    e.h("", e3, new Object[0]);
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    UTBehaviorConfigMgr.init(str);
                }
                UTBehaviorConfigListener.init();
            }
        };
        oVarB.getClass();
        o.d(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initNull() {
        mTimestamp = 0L;
        ModulesMgr.getInstance().init((ModulesConfig) null);
        TriggerMgr.getInstance().init((TriggerConfig) null);
        e.f(TAG, new Object[]{"init null config"});
    }

    public static void updateConfig(final String str, final long j) {
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.behavior.config.UTBehaviorConfigMgr.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (UTBehaviorConfigMgr.mUpdatingConfig) {
                    e.f(UTBehaviorConfigMgr.TAG, new Object[]{"Config is updating..."});
                    return;
                }
                boolean unused = UTBehaviorConfigMgr.mUpdatingConfig = true;
                e.f(UTBehaviorConfigMgr.TAG, new Object[]{"updateConfig host", str, "timestamp", Long.valueOf(j)});
                if (!m.e(str)) {
                    e.f(UTBehaviorConfigMgr.TAG, new Object[]{"File Timestamp", Long.valueOf(UTBehaviorConfigMgr.mTimestamp)});
                    if (j > UTBehaviorConfigMgr.mTimestamp) {
                        UTBehaviorConfigMgr.downloadConfig(str);
                    } else {
                        e.f(UTBehaviorConfigMgr.TAG, new Object[]{"Do not need update Config"});
                    }
                    boolean unused2 = UTBehaviorConfigMgr.mUpdatingConfig = false;
                    return;
                }
                UTBehaviorConfigMgr.initNull();
                String uTBehaviorConfigFilePath = UTBehaviorConfigMgr.getUTBehaviorConfigFilePath();
                if (uTBehaviorConfigFilePath != null) {
                    try {
                        File file = new File(uTBehaviorConfigFilePath);
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        };
        oVarB.getClass();
        o.d(runnable);
    }
}
