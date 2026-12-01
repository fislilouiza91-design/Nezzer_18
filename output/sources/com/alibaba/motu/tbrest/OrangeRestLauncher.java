package com.alibaba.motu.tbrest;

import android.app.Application;
import android.text.TextUtils;
import cl.e;
import com.alibaba.ut.abtest.UTABTest;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrangeRestLauncher implements Serializable {
    private static final String ALL_SAMPLE = "all";
    private static final String DATA_SIZE = "dataSize";
    private static final int DEFAULT_DATA_SIZE = 40960;
    private static final int DEFAULT_MESSAGE_COUNT = 50;
    private static final float DEFAULT_SAMPLE = 1.0f;
    private static final String MESSAGE_COUNT = "messageCount";
    private static final String TB_BIZ_REST_ORANGE = "TBBizRestOrange";
    private static final String TB_REST_ORANGE = "TBRestOrange";
    private static final String USE_OLD_LOGIC = "useOldLogic";
    private static volatile boolean initOrange = false;

    public static class a implements OConfigListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final cl.a f14793a = cl.a.C0089a.f6780a;

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(OrangeRestLauncher.TB_BIZ_REST_ORANGE);
            if (configs == null || configs.size() <= 0) {
                return;
            }
            for (Map.Entry<String, String> entry : configs.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    float safeFloat = OrangeRestLauncher.getSafeFloat(entry.getValue(), 1.0f);
                    ConcurrentHashMap concurrentHashMap = this.f14793a.f6779a;
                    if (safeFloat < 0.0f || safeFloat > 1.0f) {
                        concurrentHashMap.put(key, Float.valueOf(1.0f));
                    } else {
                        concurrentHashMap.put(key, Float.valueOf(safeFloat));
                    }
                }
            }
        }
    }

    public static class b implements OConfigListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f14794a = e.a.f6799a;

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            int iIntValue;
            int iIntValue2;
            boolean zBooleanValue;
            char cCharAt;
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(OrangeRestLauncher.TB_REST_ORANGE);
            if (configs == null || configs.size() <= 0) {
                return;
            }
            float safeFloat = OrangeRestLauncher.getSafeFloat(configs.get("all"), 1.0f);
            e eVar = this.f14794a;
            eVar.getClass();
            if (safeFloat < 0.0f || safeFloat > 1.0f) {
                eVar.f6795b = 1.0f;
            } else {
                eVar.f6795b = safeFloat;
            }
            String str2 = configs.get(OrangeRestLauncher.DATA_SIZE);
            try {
                iIntValue = !TextUtils.isEmpty(str2) ? Integer.valueOf(str2).intValue() : OrangeRestLauncher.DEFAULT_DATA_SIZE;
            } catch (Exception unused) {
            }
            if (iIntValue <= 0 || iIntValue > 1048576) {
                eVar.f6794a = OrangeRestLauncher.DEFAULT_DATA_SIZE;
            } else {
                eVar.f6794a = iIntValue;
            }
            String str3 = configs.get(OrangeRestLauncher.MESSAGE_COUNT);
            try {
                iIntValue2 = !TextUtils.isEmpty(str3) ? Integer.valueOf(str3).intValue() : 50;
            } catch (Exception unused2) {
            }
            if (iIntValue2 <= 0 || iIntValue2 > 500) {
                eVar.f6798e = 50;
            } else {
                eVar.f6798e = iIntValue2;
            }
            String str4 = configs.get(OrangeRestLauncher.USE_OLD_LOGIC);
            try {
                zBooleanValue = !TextUtils.isEmpty(str4) ? Boolean.valueOf(str4).booleanValue() : false;
            } catch (Exception unused3) {
            }
            eVar.f6797d = zBooleanValue;
            for (Map.Entry<String, String> entry : configs.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key) && key.length() > 0 && (cCharAt = key.charAt(0)) >= '0' && cCharAt <= '9') {
                    float safeFloat2 = OrangeRestLauncher.getSafeFloat(entry.getValue(), 1.0f);
                    ConcurrentHashMap concurrentHashMap = eVar.f6796c;
                    if (safeFloat2 < 0.0f || safeFloat2 > 1.0f) {
                        concurrentHashMap.put(key, Float.valueOf(1.0f));
                    } else {
                        concurrentHashMap.put(key, Float.valueOf(safeFloat2));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getSafeFloat(String str, float f12) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Float.valueOf(str).floatValue();
            }
        } catch (Exception unused) {
        }
        return f12;
    }

    public void init(Application application, HashMap<String, Object> map) {
        if (initOrange) {
            return;
        }
        initOrange = true;
        bl.b.f5961m.f5971j = UTABTest.getAppActivateTrackId();
        OrangeConfig.getInstance().getConfigs(TB_REST_ORANGE);
        OrangeConfig.getInstance().registerListener(new String[]{TB_REST_ORANGE}, new b(), true);
        OrangeConfig.getInstance().getConfigs(TB_BIZ_REST_ORANGE);
        OrangeConfig.getInstance().registerListener(new String[]{TB_BIZ_REST_ORANGE}, new a(), true);
    }
}
