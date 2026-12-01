package com.taobao.mtop;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class SsrOrange {
    private static final String LOG_TAG = "ssr_SsrOrange";
    private static Context sContext = null;
    private static boolean sOrangeValid = true;
    private static volatile SsrOrange sSsrOrange;
    private Map<String, String> mSsrConfig = new HashMap();
    private AtomicBoolean mInit = new AtomicBoolean(false);

    private SsrOrange() {
    }

    public static SsrOrange getConfigInstance() {
        if (sSsrOrange == null) {
            synchronized (SsrOrange.class) {
                try {
                    if (sSsrOrange == null) {
                        sSsrOrange = new SsrOrange();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sSsrOrange;
    }

    public static Context getContext() {
        Context context = sContext;
        if (context != null) {
            return context;
        }
        synchronized (SsrOrange.class) {
            Context context2 = sContext;
            if (context2 != null) {
                return context2;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                sContext = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return sContext;
        }
    }

    public String getConfig(String str, String str2) {
        if (!sOrangeValid) {
            return "";
        }
        Map<String, String> map = this.mSsrConfig;
        if (map == null || map.size() == 0) {
            this.mSsrConfig = SsrSPUtil.getInstance(sContext).getMapData(SsrConstants.SSR_CONFIG);
        }
        Map<String, String> map2 = this.mSsrConfig;
        if (map2 != null && map2.size() != 0) {
            String str3 = this.mSsrConfig.get(str);
            if (!TextUtils.isEmpty(str3)) {
                return str3;
            }
        }
        return str2;
    }

    public void initOrange(Context context) {
        if (this.mInit.compareAndSet(false, true)) {
            sContext = context;
            if (context == null) {
                sContext = getContext();
            }
            if (!sOrangeValid || sContext == null) {
                return;
            }
            OrangeConfig.getInstance().registerListener(new String[]{SsrConstants.SSR_CONFIG}, new OConfigListener() { // from class: com.taobao.mtop.SsrOrange.1
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str, Map<String, String> map) {
                    Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                    Objects.toString(configs);
                    SsrOrange.this.mSsrConfig = configs;
                    SsrSPUtil.getInstance(SsrOrange.sContext).putMapData(SsrConstants.SSR_CONFIG, configs);
                }
            }, false);
            OrangeConfig.getInstance().getConfigs(SsrConstants.SSR_CONFIG);
        }
    }
}
