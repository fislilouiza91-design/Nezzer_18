package anet.channel.session;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static double f3939a = 0.05000000074505806d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f3940b = 50;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f3941c = 180;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f3942d = 600;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f3943e = 200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f3944f = 300;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f3945g = 400;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f3946h = 1500;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList f3947i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, List<String>> f3948j = null;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1331513837") ? ((Integer) iSurgeon.surgeon$dispatch("1331513837", new Object[0])).intValue() : f3941c;
    }

    public static double b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-609632262") ? ((Double) iSurgeon.surgeon$dispatch("-609632262", new Object[0])).doubleValue() : f3943e;
    }

    public static double c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1132438656") ? ((Double) iSurgeon.surgeon$dispatch("1132438656", new Object[0])).doubleValue() : f3944f;
    }

    public static double d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1132587611") ? ((Double) iSurgeon.surgeon$dispatch("1132587611", new Object[0])).doubleValue() : f3945g;
    }

    public static double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1132706775") ? ((Double) iSurgeon.surgeon$dispatch("1132706775", new Object[0])).doubleValue() : f3946h;
    }

    public static int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-302962360") ? ((Integer) iSurgeon.surgeon$dispatch("-302962360", new Object[0])).intValue() : f3940b;
    }

    public static double g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1803249681") ? ((Double) iSurgeon.surgeon$dispatch("-1803249681", new Object[0])).doubleValue() : f3939a;
    }

    public static int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-369257244") ? ((Integer) iSurgeon.surgeon$dispatch("-369257244", new Object[0])).intValue() : f3942d;
    }

    public static boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1927258024") ? ((Boolean) iSurgeon.surgeon$dispatch("-1927258024", new Object[0])).booleanValue() : anet.channel.b.e0();
    }

    public static boolean j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900330431")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-900330431", new Object[]{str})).booleanValue();
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = f3948j;
        return concurrentHashMap != null && concurrentHashMap.containsKey(str);
    }

    public static boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1813737176") ? ((Boolean) iSurgeon.surgeon$dispatch("1813737176", new Object[0])).booleanValue() : anet.channel.b.f0();
    }

    public static boolean l(u3.i iVar) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707432096")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1707432096", new Object[]{iVar})).booleanValue();
        }
        if (iVar != null && (concurrentHashMap = f3948j) != null && (list = concurrentHashMap.get(iVar.f16356b)) != null) {
            if (list != f3947i) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (iVar.f16357c.startsWith(it.next())) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661741981")) {
            iSurgeon.surgeon$dispatch("661741981", new Object[]{str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ALog.f("awcn.SessionRaceContents", "setRaceSessionConfig", null, "config", str);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("whiteList")) {
                o(jSONObject.optJSONObject("whiteList"));
            }
            if (jSONObject.has("calcSmoothScoreInterval")) {
                f3941c = jSONObject.optInt("calcSmoothScoreInterval");
            }
            if (jSONObject.has("timeDecayWindow")) {
                f3942d = jSONObject.optInt("timeDecayWindow");
            }
            if (jSONObject.has("secondarySessionRadio")) {
                f3940b = jSONObject.optInt("secondarySessionRadio");
            }
            if (jSONObject.has("sortThreshold")) {
                f3939a = jSONObject.optDouble("sortThreshold");
            }
            if (jSONObject.has("netMean")) {
                f3943e = jSONObject.optInt("netMean");
            }
            if (jSONObject.has("netP90")) {
                f3944f = jSONObject.optInt("netP90");
            }
            if (jSONObject.has("netP95")) {
                f3945g = jSONObject.optInt("netP95");
            }
            if (jSONObject.has("netP99")) {
                f3946h = jSONObject.optInt("netP99");
            }
        } catch (Throwable unused) {
        }
    }

    public static void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333329696")) {
            iSurgeon.surgeon$dispatch("333329696", new Object[]{"{\"whiteList\":{\"acs.aliexpress.com\":[\"/gw/mtop.common.gettimestamp\",\"/gw/mtop.aliexpress.interactive.game.stay.time.report\",\"/gw/mtop.aliexpress.interactive.shareicon.get\",\"/gw/mtop.aliexpress.traffic.trace.crosstrace\",\"/gw/mtop.aliexpress.account.login.loginconfigs.get\"]},\"calcSmoothScoreInterval\":180,\"timeDecayWindow\":600,\"secondarySessionRadio\":50,\"sortThreshold\":0.05,\"netMean\":200,\"netP90\":300,\"netP95\":400,\"netP99\":1500}"});
        } else if (f3948j == null) {
            m("{\"whiteList\":{\"acs.aliexpress.com\":[\"/gw/mtop.common.gettimestamp\",\"/gw/mtop.aliexpress.interactive.game.stay.time.report\",\"/gw/mtop.aliexpress.interactive.shareicon.get\",\"/gw/mtop.aliexpress.traffic.trace.crosstrace\",\"/gw/mtop.aliexpress.account.login.loginconfigs.get\"]},\"calcSmoothScoreInterval\":180,\"timeDecayWindow\":600,\"secondarySessionRadio\":50,\"sortThreshold\":0.05,\"netMean\":200,\"netP90\":300,\"netP95\":400,\"netP99\":1500}");
        }
    }

    public static void o(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525154225")) {
            iSurgeon.surgeon$dispatch("-1525154225", new Object[]{jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if ("*".equals(obj)) {
                        concurrentHashMap.put(next, f3947i);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i10 = 0; i10 < length; i10++) {
                            Object obj2 = jSONArray.get(i10);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e10) {
            ALog.d("awcn.SessionRaceContents", "parse jsonObject failed", null, e10, new Object[0]);
        }
        f3948j = concurrentHashMap;
    }
}
