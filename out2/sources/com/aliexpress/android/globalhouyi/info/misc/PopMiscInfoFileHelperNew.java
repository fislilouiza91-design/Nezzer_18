package com.aliexpress.android.globalhouyi.info.misc;

import android.os.Looper;
import b30.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.globalhouyi.exception.PoplayerException;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PopMiscInfoFileHelperNew implements d30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile JSONObject a;
    public final c b = new c("global_houyi_misc_page");

    public static class ConfigPersistentInfo implements Serializable {
        public boolean enable = true;
        public int lastP = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
    }

    public static class a {
        public static final PopMiscInfoFileHelperNew a = new PopMiscInfoFileHelperNew();
    }

    public static String e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439526585")) {
            return (String) iSurgeon.surgeon$dispatch("-1439526585", new Object[]{Boolean.valueOf(z)});
        }
        return "config_persistent_info".concat(z ? "_incremental" : InitSecurityBridge.BLANK_STRING);
    }

    public static d30.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2104481382") ? (d30.a) iSurgeon.surgeon$dispatch("2104481382", new Object[0]) : a.a;
    }

    @Override // d30.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069683674")) {
            iSurgeon.surgeon$dispatch("2069683674", new Object[]{this});
        } else {
            this.a = this.b.e();
        }
    }

    @Override // d30.a
    public final synchronized boolean b(int i, int i2, String str) {
        JSONObject jSONObject;
        boolean z = true;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-933916599")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-933916599", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            try {
                JSONObject jSONObjectF = f();
                if (jSONObjectF == null) {
                    return true;
                }
                ConfigPersistentInfo configPersistentInfo = null;
                if (i2 == 0) {
                    jSONObject = jSONObjectF.getJSONObject(e(false));
                } else {
                    jSONObject = i2 == 1 ? jSONObjectF.getJSONObject(e(true)) : null;
                }
                if (jSONObject == null) {
                    return true;
                }
                if (jSONObject.get(str) instanceof ConfigPersistentInfo) {
                    configPersistentInfo = (ConfigPersistentInfo) jSONObject.get(str);
                } else if (jSONObject.get(str) instanceof JSONObject) {
                    configPersistentInfo = (ConfigPersistentInfo) jSONObject.getJSONObject(str).toJavaObject(ConfigPersistentInfo.class);
                } else if (jSONObject.get(str) instanceof String) {
                    configPersistentInfo = (ConfigPersistentInfo) JSON.parseObject(jSONObject.getString(str), ConfigPersistentInfo.class);
                }
                if (configPersistentInfo != null && !configPersistentInfo.enable) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                f.h("PopMiscInfoFileHelper getConfigPercentEnableFor error.", th);
                return true;
            }
        }
    }

    @Override // d30.a
    public final synchronized void c(int i, List list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505006308")) {
            iSurgeon.surgeon$dispatch("1505006308", new Object[]{this, list, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new PoplayerException("Please don't execute on UI Thread.");
            }
            JSONObject jSONObjectF = f();
            if (jSONObjectF == null) {
                return;
            }
            String strE = e(z);
            JSONObject jSONObject = jSONObjectF.getJSONObject(strE);
            JSONObject jSONObject2 = new JSONObject();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BaseConfigItem baseConfigItem = (BaseConfigItem) it.next();
                ConfigPersistentInfo configPersistentInfo = new ConfigPersistentInfo();
                if (jSONObject != null) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(baseConfigItem.indexID);
                    if (jSONObject3 != null && jSONObject3.containsKey("lastP") && jSONObject3.containsKey("enable") && jSONObject3.getInteger("lastP").intValue() == baseConfigItem.enablePercent) {
                        ConfigPersistentInfo configPersistentInfo2 = (ConfigPersistentInfo) jSONObject3.toJavaObject(ConfigPersistentInfo.class);
                        configPersistentInfo.lastP = configPersistentInfo2.lastP;
                        configPersistentInfo.enable = configPersistentInfo2.enable;
                    } else {
                        int i2 = baseConfigItem.enablePercent;
                        configPersistentInfo.lastP = i2;
                        configPersistentInfo.enable = d(i2);
                    }
                } else {
                    int i3 = baseConfigItem.enablePercent;
                    configPersistentInfo.lastP = i3;
                    configPersistentInfo.enable = d(i3);
                }
                jSONObject2.put(baseConfigItem.indexID, configPersistentInfo);
            }
            jSONObjectF.put(strE, jSONObject2);
            this.b.g(jSONObjectF.toJSONString());
        } catch (Throwable th) {
            f.h("PopMiscInfoFileHelper putConfigPercentEnableFor error.", th);
        }
    }

    @Override // d30.a
    public final synchronized void clearConfigPercentInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241541906")) {
            iSurgeon.surgeon$dispatch("241541906", new Object[]{this});
            return;
        }
        try {
            if (this.a != null) {
                this.a.remove(e(false));
                this.a.remove(e(true));
            }
            this.b.g(this.a.toJSONString());
        } catch (Throwable th) {
            f.h("PopMiscInfoFileHelper clearConfigPercentInfo error.", th);
        }
    }

    public final boolean d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677054675")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1677054675", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        Random random = new Random(System.nanoTime());
        if (i < 0) {
            i = 0;
        }
        if (i > 1000) {
            i = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        }
        return i != 0 && Math.abs(random.nextLong()) % 1000 <= ((long) (i - 1));
    }

    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607342807")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("607342807", new Object[]{this});
        }
        if (this.a == null) {
            this.a = new JSONObject(new ConcurrentHashMap());
        }
        return this.a;
    }

    @Override // d30.a
    public final synchronized Map getPercentEnableInfo() {
        ConfigPersistentInfo configPersistentInfo;
        ConfigPersistentInfo configPersistentInfo2;
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1146509954")) {
                return (Map) iSurgeon.surgeon$dispatch("1146509954", new Object[]{this, 2});
            }
            try {
                JSONObject jSONObjectF = f();
                if (jSONObjectF == null) {
                    return new HashMap();
                }
                String strE = e(false);
                String strE2 = e(true);
                JSONObject jSONObject = jSONObjectF.getJSONObject(strE);
                JSONObject jSONObject2 = jSONObjectF.getJSONObject(strE2);
                HashMap map = new HashMap();
                if (jSONObject != null) {
                    for (String str : jSONObject.keySet()) {
                        if (jSONObject.get(str) instanceof ConfigPersistentInfo) {
                            configPersistentInfo2 = (ConfigPersistentInfo) jSONObject.get(str);
                        } else if (jSONObject.get(str) instanceof JSONObject) {
                            configPersistentInfo2 = (ConfigPersistentInfo) jSONObject.getJSONObject(str).toJavaObject(ConfigPersistentInfo.class);
                        } else {
                            configPersistentInfo2 = jSONObject.get(str) instanceof String ? (ConfigPersistentInfo) JSON.parseObject(jSONObject.getString(str), ConfigPersistentInfo.class) : null;
                        }
                        if (configPersistentInfo2 != null) {
                            map.put(str, Boolean.valueOf(configPersistentInfo2.enable));
                        }
                    }
                }
                if (jSONObject2 != null) {
                    for (String str2 : jSONObject2.keySet()) {
                        if (jSONObject2.get(str2) instanceof ConfigPersistentInfo) {
                            configPersistentInfo = (ConfigPersistentInfo) jSONObject2.get(str2);
                        } else if (jSONObject2.get(str2) instanceof JSONObject) {
                            configPersistentInfo = (ConfigPersistentInfo) jSONObject2.getJSONObject(str2).toJavaObject(ConfigPersistentInfo.class);
                        } else {
                            configPersistentInfo = jSONObject2.get(str2) instanceof String ? (ConfigPersistentInfo) JSON.parseObject(jSONObject2.getString(str2), ConfigPersistentInfo.class) : null;
                        }
                        if (configPersistentInfo != null) {
                            map.put(str2, Boolean.valueOf(configPersistentInfo.enable));
                        }
                    }
                }
                return map;
            } catch (Throwable th) {
                f.h("PopMiscInfoFileHelper getPopCountsInfo error.", th);
                return new HashMap();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
