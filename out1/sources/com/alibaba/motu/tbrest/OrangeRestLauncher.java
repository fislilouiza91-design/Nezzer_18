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
        public final cl.a f12676a = cl.a.C0050a.f4744a;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            Map configs = OrangeConfig.getInstance().getConfigs(OrangeRestLauncher.TB_BIZ_REST_ORANGE);
            if (configs == null || configs.size() <= 0) {
                return;
            }
            for (Map.Entry entry : configs.entrySet()) {
                String str2 = (String) entry.getKey();
                if (!TextUtils.isEmpty(str2)) {
                    float safeFloat = OrangeRestLauncher.getSafeFloat((String) entry.getValue(), OrangeRestLauncher.DEFAULT_SAMPLE);
                    ConcurrentHashMap concurrentHashMap = this.f12676a.f4743a;
                    if (safeFloat < 0.0f || safeFloat > OrangeRestLauncher.DEFAULT_SAMPLE) {
                        concurrentHashMap.put(str2, Float.valueOf(OrangeRestLauncher.DEFAULT_SAMPLE));
                    } else {
                        concurrentHashMap.put(str2, Float.valueOf(safeFloat));
                    }
                }
            }
        }
    }

    public static class b implements OConfigListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f12677a = e.a.f4763a;

        public final void onConfigUpdate(String str, Map<String, String> map) {
            int iIntValue;
            int iIntValue2;
            boolean zBooleanValue;
            char cCharAt;
            Map configs = OrangeConfig.getInstance().getConfigs(OrangeRestLauncher.TB_REST_ORANGE);
            if (configs == null || configs.size() <= 0) {
                return;
            }
            float safeFloat = OrangeRestLauncher.getSafeFloat((String) configs.get(OrangeRestLauncher.ALL_SAMPLE), OrangeRestLauncher.DEFAULT_SAMPLE);
            e eVar = this.f12677a;
            eVar.getClass();
            if (safeFloat < 0.0f || safeFloat > OrangeRestLauncher.DEFAULT_SAMPLE) {
                eVar.f4759b = OrangeRestLauncher.DEFAULT_SAMPLE;
            } else {
                eVar.f4759b = safeFloat;
            }
            String str2 = (String) configs.get(OrangeRestLauncher.DATA_SIZE);
            try {
                iIntValue = !TextUtils.isEmpty(str2) ? Integer.valueOf(str2).intValue() : OrangeRestLauncher.DEFAULT_DATA_SIZE;
            } catch (Exception unused) {
            }
            if (iIntValue <= 0 || iIntValue > 1048576) {
                eVar.f4758a = OrangeRestLauncher.DEFAULT_DATA_SIZE;
            } else {
                eVar.f4758a = iIntValue;
            }
            String str3 = (String) configs.get(OrangeRestLauncher.MESSAGE_COUNT);
            try {
                iIntValue2 = !TextUtils.isEmpty(str3) ? Integer.valueOf(str3).intValue() : 50;
            } catch (Exception unused2) {
            }
            if (iIntValue2 <= 0 || iIntValue2 > 500) {
                eVar.f4762e = 50;
            } else {
                eVar.f4762e = iIntValue2;
            }
            String str4 = (String) configs.get(OrangeRestLauncher.USE_OLD_LOGIC);
            try {
                zBooleanValue = !TextUtils.isEmpty(str4) ? Boolean.valueOf(str4).booleanValue() : false;
            } catch (Exception unused3) {
            }
            eVar.f4761d = zBooleanValue;
            for (Map.Entry entry : configs.entrySet()) {
                String str5 = (String) entry.getKey();
                if (!TextUtils.isEmpty(str5) && str5.length() > 0 && (cCharAt = str5.charAt(0)) >= '0' && cCharAt <= '9') {
                    float safeFloat2 = OrangeRestLauncher.getSafeFloat((String) entry.getValue(), OrangeRestLauncher.DEFAULT_SAMPLE);
                    ConcurrentHashMap concurrentHashMap = eVar.f4760c;
                    if (safeFloat2 < 0.0f || safeFloat2 > OrangeRestLauncher.DEFAULT_SAMPLE) {
                        concurrentHashMap.put(str5, Float.valueOf(OrangeRestLauncher.DEFAULT_SAMPLE));
                    } else {
                        concurrentHashMap.put(str5, Float.valueOf(safeFloat2));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getSafeFloat(String str, float f10) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Float.valueOf(str).floatValue();
            }
        } catch (Exception unused) {
        }
        return f10;
    }

    public void init(Application application, HashMap<String, Object> map) {
        if (initOrange) {
            return;
        }
        initOrange = true;
        bl.b.f4557m.f4567j = UTABTest.getAppActivateTrackId();
        OrangeConfig.getInstance().getConfigs(TB_REST_ORANGE);
        OrangeConfig.getInstance().registerListener(new String[]{TB_REST_ORANGE}, new b(), true);
        OrangeConfig.getInstance().getConfigs(TB_BIZ_REST_ORANGE);
        OrangeConfig.getInstance().registerListener(new String[]{TB_BIZ_REST_ORANGE}, new a(), true);
    }
}
