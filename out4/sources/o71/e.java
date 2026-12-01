package o71;

import aj1.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.utl.UTMini;
import com.taobao.tao.log.TLog;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761831518")) {
            return (String) iSurgeon.surgeon$dispatch("761831518", new Object[]{"c_id", Boolean.TRUE, map});
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkName", "Firebase");
            jSONObject.put("eventName", "c_id");
            jSONObject.put("isRegister", "false");
            String strValueOf = String.valueOf(a.a());
            jSONObject.put("isHidden", strValueOf);
            jSONObject.put("isSuccess", Boolean.TRUE);
            jSONObject.put("isGDPRAllowed", strValueOf);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putAll(map);
            jSONObject.put("params", jSONObject2.toJSONString());
            return jSONObject.toJSONString();
        } catch (Throwable th) {
            TLog.loge("TrackHelper", "buildEventExportParams error:" + th);
            HashMap map2 = new HashMap();
            map2.put("errorMsg", th.getMessage());
            j.f("event_export", "buildEventExportParams_error", map2);
            return "";
        }
    }

    public static void b(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389186310")) {
            iSurgeon.surgeon$dispatch("-1389186310", new Object[]{"c_id", map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-115056870")) {
            iSurgeon2.surgeon$dispatch("-115056870", new Object[]{"c_id", map, Boolean.TRUE});
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("eventExportParams", a(map));
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("event_export", UTMini.EVENTID_AGOO, "Firebase_c_id", "", "", map2);
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(uTOriginalCustomHitBuilder.build());
            }
        } catch (Throwable th) {
            TLog.loge("TrackHelper", "trackUTEvent error:" + th);
            HashMap map3 = new HashMap();
            map3.put("errorMsg", th.getMessage());
            j.f("event_export", "trackUTEvent_error", map3);
        }
    }
}
