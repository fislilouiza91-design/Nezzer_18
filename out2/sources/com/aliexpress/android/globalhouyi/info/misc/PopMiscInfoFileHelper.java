package com.aliexpress.android.globalhouyi.info.misc;

import android.os.Looper;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.exception.PoplayerException;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import d30.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PopMiscInfoFileHelper extends b30.a implements d30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class ConfigPersistentInfo implements Serializable {
        public boolean enable = true;
        public int lastP = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
    }

    public static class a {
        public static final PopMiscInfoFileHelper a = new PopMiscInfoFileHelper();
    }

    public static String l(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137560163")) {
            return (String) iSurgeon.surgeon$dispatch("137560163", new Object[]{Boolean.valueOf(z)});
        }
        return "config_persistent_info".concat(z ? "_incremental" : InitSecurityBridge.BLANK_STRING);
    }

    public static d30.a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144022986")) {
            return (d30.a) iSurgeon.surgeon$dispatch("2144022986", new Object[0]);
        }
        if (!PopLayer.m().x()) {
            return b.d();
        }
        IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
        return (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isFileHelperFixEnable()) ? a.a : PopMiscInfoFileHelperNew.g();
    }

    @Override // d30.a
    public final synchronized boolean b(int i, int i2, String str) {
        JSONObject jSONObject;
        boolean z = true;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-346702675")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-346702675", new Object[]{this, str, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
            }
            try {
                JSONObject jSONObjectH = h();
                if (jSONObjectH == null) {
                    return true;
                }
                ConfigPersistentInfo configPersistentInfo = null;
                if (i2 == 0) {
                    jSONObject = jSONObjectH.getJSONObject(l(false));
                } else {
                    jSONObject = i2 == 1 ? jSONObjectH.getJSONObject(l(true)) : null;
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
        if (InstrumentAPI.support(iSurgeon, "651987016")) {
            iSurgeon.surgeon$dispatch("651987016", new Object[]{this, list, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new PoplayerException("Please don't execute on UI Thread.");
            }
            if (!this.b) {
                a();
            }
            JSONObject jSONObjectH = h();
            if (jSONObjectH == null) {
                return;
            }
            String strL = l(z);
            JSONObject jSONObject = jSONObjectH.getJSONObject(strL);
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
                        configPersistentInfo.enable = k(i2);
                    }
                } else {
                    int i3 = baseConfigItem.enablePercent;
                    configPersistentInfo.lastP = i3;
                    configPersistentInfo.enable = k(i3);
                }
                jSONObject2.put(baseConfigItem.indexID, configPersistentInfo);
            }
            jSONObjectH.put(strL, jSONObject2);
            j();
        } catch (Throwable th) {
            f.h("PopMiscInfoFileHelper putConfigPercentEnableFor error.", th);
        }
    }

    @Override // d30.a
    public final synchronized void clearConfigPercentInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421776686")) {
            iSurgeon.surgeon$dispatch("1421776686", new Object[]{this});
            return;
        }
        try {
            if (this.a != null) {
                this.a.remove(l(false));
                this.a.remove(l(true));
            }
            j();
        } catch (Throwable th) {
            f.h("PopMiscInfoFileHelper clearConfigPercentInfo error.", th);
        }
    }

    @Override // b30.a
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "942649477") ? (String) iSurgeon.surgeon$dispatch("942649477", new Object[]{this}) : "global_houyi_misc_page";
    }

    @Override // d30.a
    public final synchronized Map getPercentEnableInfo() {
        ConfigPersistentInfo configPersistentInfo;
        ConfigPersistentInfo configPersistentInfo2;
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "627831782")) {
                return (Map) iSurgeon.surgeon$dispatch("627831782", new Object[]{this, 2});
            }
            try {
                JSONObject jSONObjectH = h();
                if (jSONObjectH == null) {
                    return new HashMap();
                }
                String strL = l(false);
                String strL2 = l(true);
                JSONObject jSONObject = jSONObjectH.getJSONObject(strL);
                JSONObject jSONObject2 = jSONObjectH.getJSONObject(strL2);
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

    public final boolean k(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85988553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-85988553", new Object[]{this, Integer.valueOf(i)})).booleanValue();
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
}
