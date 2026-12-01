package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import c.a;
import com.ta.audid.store.Module;
import d.d;
import java.util.HashMap;
import java.util.Objects;
import o.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DeviceTokenClient {
    private static DeviceTokenClient mInstance;
    private Context mContext;
    private boolean mInited = false;

    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private DeviceTokenClient(Context context) {
        this.mContext = null;
        if (context == null) {
            throw new IllegalArgumentException("DeviceTokenClient initialization error: mContext is null.");
        }
        this.mContext = context;
    }

    private void baseInitToken(final String str, String str2, final boolean z, final InitResultListener initResultListener) {
        b.b("SEC_SDK-apdid", 1, "start init sec token -> DeviceTokenClient", true);
        Configuration configuration = a.a;
        if (configuration == null) {
            b.c("SEC_SDK-apdid", "configuration is null");
        } else {
            Objects.toString(configuration.locale);
            String str3 = a.a.gateway;
        }
        if (d.y(str)) {
            if (initResultListener != null) {
                initResultListener.onResult("", 2);
                return;
            }
            return;
        }
        if (d.y(str2)) {
            if (initResultListener != null) {
                initResultListener.onResult("", 3);
                return;
            }
            return;
        }
        this.mInited = true;
        String strX = d.x(this.mContext);
        final HashMap map = new HashMap(8);
        map.put("utdid", strX);
        map.put("tid", "");
        map.put("userId", "");
        map.put(Module.MODULE_APPNAME, str);
        map.put("appKeyClient", str2);
        map.put("appchannel", "openapi");
        map.put("rpcVersion", "");
        q.a aVarA = q.a.a();
        aVarA.a.execute(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.DeviceTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int iE = new f.a(DeviceTokenClient.this.mContext).e(map, z);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (iE == 0) {
                        initResultListener.onResult(f.a.c(DeviceTokenClient.this.mContext, str), 0);
                    } else {
                        initResultListener2.onResult("", iE);
                    }
                }
                b.b("SEC_SDK-apdid", 1, "callback finished, return code:" + iE, true);
            }
        });
    }

    public static DeviceTokenClient getInstance(Context context) {
        if (mInstance == null) {
            synchronized (DeviceTokenClient.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new DeviceTokenClient(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public String getApdidToken(String str, String str2) {
        String strC = f.a.c(this.mContext, str);
        if (d.y(strC) || !this.mInited) {
            b.b("SEC_SDK-apdid", 1, "token in cache is null, recall init", true);
            try {
                initToken(str, str2, null);
                return strC;
            } catch (Exception e) {
                b.d("SEC_SDK-apdid", "recall init error", e);
            }
        }
        return strC;
    }

    public void initToken(String str, String str2, InitResultListener initResultListener) {
        baseInitToken(str, str2, false, initResultListener);
    }

    public void setConfiguration(Configuration configuration) {
        b.b("SEC_SDK-apdid", 1, "set local: " + configuration.locale + ", env:" + configuration.envMode, true);
        a.a = configuration;
    }

    public void updateToken(String str, String str2, InitResultListener initResultListener) {
        baseInitToken(str, str2, true, initResultListener);
    }

    public void setConfiguration(Configuration.Locale locale, int i) {
        b.b("SEC_SDK-apdid", 1, "set local: " + locale + ", env:" + i, true);
        a.a = Configuration.getConfiguration(locale, i);
    }
}
