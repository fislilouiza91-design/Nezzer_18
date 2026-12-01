package g40;

import android.content.Context;
import c40.l;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerAHEView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(k kVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567367427")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-567367427", new Object[]{kVar, jSONObject})).booleanValue();
        }
        String strC = k.C(kVar);
        if (!"popNotice".equalsIgnoreCase(strC)) {
            return "floatNotice".equalsIgnoreCase(strC) || "snackBar".equalsIgnoreCase(strC);
        }
        String strD = d(jSONObject);
        return "topBanner".equals(strD) || "bottomRightBanner".equals(strD);
    }

    public static void b(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257467548")) {
            iSurgeon.surgeon$dispatch("257467548", new Object[]{gVar});
        } else if (gVar != null) {
            gVar.c();
        }
    }

    public static int c(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-874362974") ? ((Integer) iSurgeon.surgeon$dispatch("-874362974", new Object[]{kVar})).intValue() : k.A(kVar);
    }

    public static String d(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1371179268")) {
            return (String) iSurgeon.surgeon$dispatch("1371179268", new Object[]{jSONObject});
        }
        return (jSONObject == null || !jSONObject.containsKey("positionId")) ? InitSecurityBridge.BLANK_STRING : jSONObject.getString("positionId");
    }

    public static boolean e(k kVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-685839881")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-685839881", new Object[]{kVar, jSONObject})).booleanValue();
        }
        if ("popNotice".equalsIgnoreCase(k.C(kVar))) {
            return "bottomRightBanner".equals(d(jSONObject));
        }
        return false;
    }

    public static boolean f(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "556510584") ? ((Boolean) iSurgeon.surgeon$dispatch("556510584", new Object[]{kVar})).booleanValue() : "floatNotice".equalsIgnoreCase(k.C(kVar));
    }

    public static boolean g(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "94723309") ? ((Boolean) iSurgeon.surgeon$dispatch("94723309", new Object[]{kVar})).booleanValue() : "popNotice".equalsIgnoreCase(k.C(kVar));
    }

    public static boolean h(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2033555311") ? ((Boolean) iSurgeon.surgeon$dispatch("2033555311", new Object[]{kVar})).booleanValue() : "snackBar".equalsIgnoreCase(k.C(kVar));
    }

    public static boolean i(k kVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182131245")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-182131245", new Object[]{kVar, jSONObject})).booleanValue();
        }
        if ("popNotice".equalsIgnoreCase(k.C(kVar))) {
            return "topBanner".equals(d(jSONObject));
        }
        return false;
    }

    public static void j(g gVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045432503")) {
            iSurgeon.surgeon$dispatch("-2045432503", new Object[]{gVar, Integer.valueOf(i)});
        } else if (gVar != null) {
            gVar.h(i);
        }
    }

    public static g k(Context context, k kVar, JSONObject jSONObject, PopLayerAHEView popLayerAHEView, AHERootView aHERootView) {
        long longValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301342480")) {
            return (g) iSurgeon.surgeon$dispatch("-301342480", new Object[]{context, kVar, jSONObject, popLayerAHEView, aHERootView, 150L});
        }
        g gVar = new g(context, kVar, jSONObject, popLayerAHEView, aHERootView);
        try {
            longValue = jSONObject.getLongValue("showDuration") * 1000;
        } catch (Throwable th) {
            l.b("Message_showInfo", th);
            LogUtil.e("MessageManager", th, new Object[0]);
            longValue = 0;
        }
        gVar.j(longValue);
        return gVar;
    }
}
