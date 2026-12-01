package b40;

import aj1.j;
import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Map a(BaseConfigItem baseConfigItem) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        BaseConfigItem.GlobalExtension globalExtension;
        String[] strArr;
        BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182818210")) {
            return (Map) iSurgeon.surgeon$dispatch("182818210", new Object[]{baseConfigItem, null, null});
        }
        HashMap map = new HashMap(32);
        map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (baseConfigItem == null || (str = baseConfigItem.uuid) == null) {
            str = "none_value";
        }
        map.put("uuid", str);
        Activity activityR = AEHouyiProcessor.s().r();
        map.put(DictionaryKeys.V2_PAGENAME, activityR != null ? activityR.getClass().getSimpleName() : "none_value");
        if (baseConfigItem == null || (str2 = baseConfigItem.uuid) == null) {
            str2 = "none_value";
        }
        map.put("cfg_uuid", str2);
        if (baseConfigItem == null || (str3 = baseConfigItem.activityUuid) == null) {
            str3 = "none_value";
        }
        map.put("cfg_activityUuid", str3);
        if (baseConfigItem == null || (str4 = baseConfigItem.trackUuid) == null) {
            str4 = "none_value";
        }
        map.put("cfg_trackUuid", str4);
        if (baseConfigItem == null || (str5 = baseConfigItem.layerType) == null) {
            str5 = "none_value";
        }
        map.put("cfg_layerType", str5);
        map.put("cfg_times", baseConfigItem != null ? String.valueOf(baseConfigItem.times) : "none_value");
        map.put("cfg_appear", baseConfigItem != null ? String.valueOf(baseConfigItem.appear) : "none_value");
        if (baseConfigItem == null || (str6 = baseConfigItem.startTime) == null) {
            str6 = "none_value";
        }
        map.put("cfg_startTime", str6);
        if (baseConfigItem == null || (str7 = baseConfigItem.endTime) == null) {
            str7 = "none_value";
        }
        map.put("cfg_endTime", str7);
        map.put("cfg_pageFreqIntervalSecs", baseConfigItem != null ? String.valueOf(baseConfigItem.pageFreqIntervalSecs) : "none_value");
        if (baseConfigItem == null || (frequencyConfigInfo = baseConfigItem.freq) == null) {
            map.put("cfg_freqSecs", "none_value");
            map.put("cfg_freqMaxCount", "none_value");
            map.put("cfg_freqIntervalSecs", "none_value");
        } else {
            map.put("cfg_freqSecs", String.valueOf(frequencyConfigInfo.freqSecs));
            map.put("cfg_freqMaxCount", String.valueOf(baseConfigItem.freq.freqMaxCount));
            map.put("cfg_freqIntervalSecs", String.valueOf(baseConfigItem.freq.freqIntervalSecs));
        }
        map.put("cfg_priority", baseConfigItem != null ? String.valueOf(baseConfigItem.priority) : "none_value");
        map.put("cfg_exclusive", baseConfigItem != null ? String.valueOf(baseConfigItem.exclusive) : "none_value");
        map.put("cfg_oneTimePerDay", baseConfigItem != null ? String.valueOf(baseConfigItem.oneTimePerDay) : "none_value");
        map.put("cfg_skipGlobalIntervalControl", baseConfigItem != null ? String.valueOf(baseConfigItem.skipGlobalIntervalControl) : "none_value");
        if (baseConfigItem == null || (str8 = baseConfigItem.uri) == null) {
            str8 = "none_value";
        }
        map.put("cfg_uri", str8);
        if (baseConfigItem == null || (str9 = baseConfigItem.paramContains) == null) {
            str9 = "none_value";
        }
        map.put("cfg_paramContains", str9);
        if (baseConfigItem == null || (strArr = baseConfigItem.uris) == null || strArr.length <= 0) {
            map.put("cfg_uris", "none_value");
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = 0; i12 < baseConfigItem.uris.length; i12++) {
                if (i12 > 0) {
                    sb2.append(';');
                }
                sb2.append(baseConfigItem.uris[i12]);
            }
            map.put("cfg_uris", sb2.toString());
        }
        if (baseConfigItem == null || (globalExtension = baseConfigItem.globalExtension) == null) {
            map.put("cfg_interactionType", "none_value");
            map.put("cfg_fatigueConsumeType", "none_value");
        } else {
            String str10 = globalExtension.interactionType;
            if (str10 == null) {
                str10 = "none_value";
            }
            map.put("cfg_interactionType", str10);
            map.put("cfg_fatigueConsumeType", String.valueOf(baseConfigItem.globalExtension.fatigueConsumeType));
        }
        try {
            int iG = com.aliexpress.android.globalhouyi.layermanager.c.g(baseConfigItem);
            int iK = com.aliexpress.android.globalhouyi.layermanager.c.k(baseConfigItem);
            map.put("cfg_globalMaxCountOneDay", iG > 0 ? String.valueOf(iG) : "none_value");
            map.put("cfg_pageMaxCountOneDay", iK > 0 ? String.valueOf(iK) : "none_value");
            return map;
        } catch (Throwable unused) {
            map.put("cfg_globalMaxCountOneDay", "none_value");
            map.put("cfg_pageMaxCountOneDay", "none_value");
            return map;
        }
    }

    public static void b(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085215146")) {
            iSurgeon.surgeon$dispatch("2085215146", new Object[]{str, map});
            return;
        }
        try {
            if (str.isEmpty()) {
                return;
            }
            map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            map.put("fatigueTz", t30.a.b());
            t30.b.L(str, map);
            j.e(str, map);
        } catch (Throwable th2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1809894931")) {
                iSurgeon2.surgeon$dispatch("-1809894931", new Object[]{str, th2});
                return;
            }
            try {
                HashMap map2 = new HashMap(8);
                map2.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                map2.put("original_event", str);
                map2.put("error_msg", th2.getMessage() != null ? th2.getMessage() : "none_value");
                map2.put("error_type", th2.getClass().getSimpleName());
                j.g("pop_track_exception", map2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void c(BaseConfigItem baseConfigItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765338215")) {
            iSurgeon.surgeon$dispatch("1765338215", new Object[]{baseConfigItem, null, str});
            return;
        }
        try {
            Map mapA = a(baseConfigItem);
            if (str.isEmpty()) {
                str = "none_value";
            }
            mapA.put("caller_tag", str);
            b("AEPLFatigueWrite", mapA);
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
            j.g("trackIncreaseReadTimes", map);
        }
    }
}
