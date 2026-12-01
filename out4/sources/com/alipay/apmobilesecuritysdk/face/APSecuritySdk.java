package com.alipay.apmobilesecuritysdk.face;

import android.annotation.SuppressLint;
import android.content.Context;
import c.a;
import com.ta.audid.store.Module;
import d.d;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import k.c;
import o.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class APSecuritySdk {
    public static final String KEY_ENCODE_UMID = "encodeUmid";
    public static final String KEY_TID = "tid";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_UTDID = "utdid";
    public static boolean getMediaId = false;

    @SuppressLint({"StaticFieldLeak"})
    private static APSecuritySdk mInstance;
    private Context mContext;
    private boolean mInited = false;

    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    private APSecuritySdk(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("APSecuritySdk initialization error: mContext is null.");
        }
        this.mContext = context;
    }

    private void baseInitToken(Map<String, String> map, final boolean z, final InitResultListener initResultListener) {
        b.b("SEC_SDK-apdid", 1, "start init sec token -> APSecuritySdk", true);
        Configuration configuration = a.a;
        if (configuration == null) {
            b.c("SEC_SDK-apdid", "configuration is null");
        } else {
            Objects.toString(configuration.locale);
            String str = a.a.gateway;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mInited = true;
        String strH = d.h("tid", map);
        String strH2 = d.h("utdid", map);
        String strH3 = d.h("userId", map);
        String strH4 = d.h(KEY_ENCODE_UMID, map);
        if (d.y(strH2)) {
            strH2 = d.x(this.mContext);
        }
        final HashMap map2 = new HashMap(8);
        map2.put("utdid", strH2);
        map2.put("tid", strH);
        map2.put("userId", strH3);
        map2.put(Module.MODULE_APPNAME, "");
        map2.put("appKeyClient", "");
        map2.put("appchannel", "");
        map2.put("rpcVersion", "");
        map2.put(KEY_ENCODE_UMID, strH4);
        q.a aVarA = q.a.a();
        aVarA.a.execute(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                int iE = new f.a(APSecuritySdk.this.mContext).e(map2, z);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
                b.b("SEC_SDK-apdid", 1, "callback finished, return code:" + iE, true);
                o.a.a("client_init", "callback_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
        b.b("SEC_SDK-apdid", 1, "initToken finished, waiting for callback.", true);
        o.a.a("client_init", "ent_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static APSecuritySdk getInstance(Context context) {
        if (mInstance == null) {
            synchronized (APSecuritySdk.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new APSecuritySdk(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public static void setGetMediaId(boolean z) {
        getMediaId = z;
    }

    public String getApdidToken() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strC = f.a.c(this.mContext, "");
        if (d.y(strC) || !this.mInited) {
            b.b("SEC_SDK-apdid", 1, "token in cache is null, recall init", true);
            try {
                initToken(null, null);
            } catch (Exception e) {
                b.d("SEC_SDK-apdid", "recall init error", e);
            }
        }
        b.b("SEC_SDK-apdid", 1, "apdidToken:  " + strC, true);
        o.a.a("client_token", "string_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return strC;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:6:0x0014, B:8:0x0034, B:10:0x003c, B:21:0x005c, B:23:0x0064, B:24:0x006c, B:26:0x0074, B:15:0x0047, B:17:0x0050, B:20:0x0055), top: B:37:0x0014, outer: #0, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:6:0x0014, B:8:0x0034, B:10:0x003c, B:21:0x005c, B:23:0x0064, B:24:0x006c, B:26:0x0074, B:15:0x0047, B:17:0x0050, B:20:0x0055), top: B:37:0x0014, outer: #0, inners: #2 }] */
    public synchronized TokenResult getTokenResult() {
        TokenResult tokenResult;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tokenResult = new TokenResult();
        try {
            tokenResult.apdidToken = f.a.c(this.mContext, "");
            tokenResult.clientKey = e.b.a(this.mContext);
            String strB = f.a.b(this.mContext);
            tokenResult.apdid = strB;
            if (d.y(strB) || d.y(tokenResult.apdidToken) || d.y(tokenResult.clientKey)) {
                b.b("SEC_SDK-apdid", 1, "token in cache is null, recall init", true);
                try {
                    initToken(null, null);
                } catch (Exception e) {
                    b.d("SEC_SDK-apdid", "recall init error", e);
                }
                if (d.y(tokenResult.apdid)) {
                    tokenResult.apdid = c.a(this.mContext);
                }
                if (a.a().needUmid) {
                    tokenResult.umidToken = h.a.a(this.mContext);
                }
                b.b("SEC_SDK-apdid", 1, "apdidToken:  " + tokenResult.apdidToken, true);
                b.b("SEC_SDK-apdid", 1, "apdid:       " + tokenResult.apdid, true);
                b.b("SEC_SDK-apdid", 1, "clientKey:   " + tokenResult.clientKey, true);
                b.b("SEC_SDK-apdid", 1, "umidToken:   " + tokenResult.umidToken, true);
                o.a.a("client_token", "object_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                if (d.y(tokenResult.apdid)) {
                    tokenResult.apdid = c.a(this.mContext);
                }
                if (a.a().needUmid) {
                    tokenResult.umidToken = h.a.a(this.mContext);
                }
                b.b("SEC_SDK-apdid", 1, "apdidToken:  " + tokenResult.apdidToken, true);
                b.b("SEC_SDK-apdid", 1, "apdid:       " + tokenResult.apdid, true);
                b.b("SEC_SDK-apdid", 1, "clientKey:   " + tokenResult.clientKey, true);
                b.b("SEC_SDK-apdid", 1, "umidToken:   " + tokenResult.umidToken, true);
                o.a.a("client_token", "object_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            b.e("SEC_SDK-apdid", th);
        }
        throw th;
        return tokenResult;
    }

    public void initToken(Map<String, String> map, InitResultListener initResultListener) {
        baseInitToken(map, false, initResultListener);
    }

    public void setConfiguration(Configuration configuration) {
        b.b("SEC_SDK-apdid", 1, "set local: " + configuration.locale + ", gateway:" + configuration.gateway + ", env:" + configuration.envMode, true);
        a.a = configuration;
    }

    public void updateToken(Map<String, String> map, InitResultListener initResultListener) {
        baseInitToken(map, true, initResultListener);
    }

    public void setConfiguration(Configuration.Locale locale, int i) {
        b.b("SEC_SDK-apdid", 1, "set local: " + locale + ", env:" + i, true);
        a.a = Configuration.getConfiguration(locale, i);
    }
}
