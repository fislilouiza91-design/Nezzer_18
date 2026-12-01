package com.aliexpress.component.performance;

import android.app.Application;
import android.content.SharedPreferences;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitRemoteLaunchConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.performance.hardware.AEHardwareLauncher;
import com.aliexpress.framework.base.g;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import com.aliexpress.turtle.Tshell;
import g7.c;
import g7.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import wa0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DeviceEvaluateManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final DeviceEvaluateManager a = new DeviceEvaluateManager();

    @NotNull
    public static final e b = f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.component.performance.DeviceEvaluateManager$sp$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m968invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "627550353") ? (SharedPreferences) iSurgeon.surgeon$dispatch("627550353", new Object[]{this}) : a.a.getSharedPreferences("ae-DeviceEvaluateManager", 0);
        }
    });

    @NotNull
    public static final e c = f.b(new kv1.a<SharedPreferences.Editor>() { // from class: com.aliexpress.component.performance.DeviceEvaluateManager$spEditor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences.Editor m969invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1210262623") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-1210262623", new Object[]{this}) : DeviceEvaluateManager.a.i().edit();
        }
    });
    public static boolean d;

    public static final class a implements g7.e.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onDeviceLevelChanged(int i, float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2140126195")) {
                iSurgeon.surgeon$dispatch("2140126195", new Object[]{this, Integer.valueOf(i), Float.valueOf(f)});
                return;
            }
            DeviceEvaluateManager.a.b();
            g.g().q(f);
            g.g().p(i);
            Tshell.getInstance().onDeviceLevelChanged(i, f);
        }
    }

    public static void n(DeviceEvaluateManager deviceEvaluateManager) {
        deviceEvaluateManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324926755")) {
            iSurgeon.surgeon$dispatch("324926755", new Object[]{deviceEvaluateManager, false});
            return;
        }
        if (d) {
            return;
        }
        try {
            deviceEvaluateManager.j().putInt("deviceLevel", d.b()).apply();
            deviceEvaluateManager.j().putInt("deviceLevelEasy", c.e.a.e().b).apply();
            float fC = d.c();
            if (deviceEvaluateManager.m(fC)) {
                fC = deviceEvaluateManager.a();
            }
            deviceEvaluateManager.j().putFloat("deviceScore", fC).commit();
            d = true;
        } catch (Throwable unused) {
            l.c("DeviceEvaluateManager", "getSimplePerformanceInfo fail", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x0164  */
    /* JADX WARN: Code duplicated, block: B:74:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:81:0x0228 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x022b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0231 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final float a() {
        JSONObject object;
        JSONObject jSONObject;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        c.a aVarB;
        float f;
        c.b bVarC;
        float f2;
        c.c cVarD;
        double d2;
        float f3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1252982197")) {
            return ((Float) iSurgeon.surgeon$dispatch("1252982197", new Object[]{this})).floatValue();
        }
        float fC = d.c();
        HashMap map = new HashMap();
        ISurgeon iSurgeon2 = $surgeonFlag;
        kotlin.l lVar = null;
        if (InstrumentAPI.support(iSurgeon2, "838666049")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("838666049", new Object[]{this});
        } else {
            SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences(InitRemoteLaunchConfig.SP_NS_REMOTE_LAUNCH_CONFIG, 0);
            String string = sharedPreferences == null ? null : sharedPreferences.getString("device_score_coef", InitSecurityBridge.BLANK_STRING);
            if (x.f(string)) {
                try {
                    object = JSON.parseObject(string);
                    try {
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        th = th;
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    object = null;
                }
                jSONObject = object;
            } else {
                jSONObject = null;
            }
        }
        if (jSONObject != null && jSONObject.containsKey("on") && i.a(jSONObject.getBoolean("on"), Boolean.FALSE)) {
            map.put("deviceNativeScore", String.valueOf(fC));
            map.put("nativeCalculate", "false");
            ke.i.u("Device_Native_Score", map);
            return fC;
        }
        double dDoubleValue4 = -33.0d;
        if (jSONObject == null) {
            dDoubleValue = 3.26d;
            dDoubleValue2 = -6.0d;
            dDoubleValue3 = 24.0d;
        } else {
            try {
                if (jSONObject.containsKey("cpuScoreCoef")) {
                    Double d3 = jSONObject.getDouble("cpuScoreCoef");
                    i.e(d3, "it.getDouble(\"cpuScoreCoef\")");
                    dDoubleValue = d3.doubleValue();
                } else {
                    dDoubleValue = 3.26d;
                }
                try {
                    if (jSONObject.containsKey("densityScoreCoef")) {
                        Double d4 = jSONObject.getDouble("densityScoreCoef");
                        i.e(d4, "it.getDouble(\"densityScoreCoef\")");
                        dDoubleValue2 = d4.doubleValue();
                    } else {
                        dDoubleValue2 = -6.0d;
                    }
                    try {
                        if (jSONObject.containsKey("memoryScoreCoef")) {
                            Double d5 = jSONObject.getDouble("memoryScoreCoef");
                            i.e(d5, "it.getDouble(\"memoryScoreCoef\")");
                            dDoubleValue3 = d5.doubleValue();
                        } else {
                            dDoubleValue3 = 24.0d;
                        }
                        try {
                            if (jSONObject.containsKey("intercept")) {
                                Double d6 = jSONObject.getDouble("intercept");
                                i.e(d6, "it.getDouble(\"intercept\")");
                                dDoubleValue4 = d6.doubleValue();
                            }
                            lVar = kotlin.l.a;
                        } catch (Throwable th3) {
                            th = th3;
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        dDoubleValue3 = 24.0d;
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                } catch (Throwable th5) {
                    th = th5;
                    dDoubleValue2 = -6.0d;
                    dDoubleValue3 = 24.0d;
                    Result.constructor-impl(kotlin.g.a(th));
                    c cVar = c.e.a;
                    aVarB = cVar.b();
                    if (aVarB == null) {
                        f = 10.0f;
                    } else {
                        f = aVarB.b * aVarB.a;
                        map.put("cpuSumHz", String.valueOf(f));
                        map.put("cpuScoreCoef", String.valueOf(dDoubleValue));
                    }
                    bVarC = cVar.c();
                    if (bVarC == null) {
                        f2 = 2.5f;
                    } else {
                        f2 = bVarC.a;
                        map.put("density", String.valueOf(f2));
                        map.put("densityScoreCoef", String.valueOf(dDoubleValue2));
                    }
                    cVarD = cVar.d();
                    if (cVarD == null) {
                        d2 = 2.0d;
                    } else {
                        double dLog10 = (Math.log10(cVarD.a) / Math.log10(2.0d)) - ((double) 20);
                        map.put("deviceTotalMemory", String.valueOf(cVarD.a));
                        map.put("memoryScore", String.valueOf(dLog10));
                        map.put("memoryScoreCoef", String.valueOf(dDoubleValue3));
                        d2 = dLog10;
                    }
                    map.put("intercept", String.valueOf(dDoubleValue4));
                    f3 = (float) ((dDoubleValue3 * d2) + (((double) f2) * dDoubleValue2) + (((double) f) * dDoubleValue) + dDoubleValue4);
                    map.put("deviceNativeScore", String.valueOf(f3));
                    ke.i.u("Device_Native_Score", map);
                    l.a("DeviceEvaluateManager", "on Calculate native score: cpuScore: " + f + ", cpuCoef: " + dDoubleValue + ", memoryScore: " + d2 + ", memoryCoef: " + dDoubleValue3 + ", densityScore: " + f2 + ", densityCoef: " + dDoubleValue2 + ", total: " + f3, new Object[0]);
                    if (f3 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                        return 1.0f;
                    }
                    if (f3 > 100.0f) {
                        return 100.0f;
                    }
                    return f3;
                }
            } catch (Throwable th6) {
                th = th6;
                dDoubleValue = 3.26d;
            }
        }
        Result.constructor-impl(lVar);
        c cVar2 = c.e.a;
        aVarB = cVar2.b();
        if (aVarB == null) {
            f = 10.0f;
        } else {
            f = aVarB.b * aVarB.a;
            map.put("cpuSumHz", String.valueOf(f));
            map.put("cpuScoreCoef", String.valueOf(dDoubleValue));
        }
        bVarC = cVar2.c();
        if (bVarC == null) {
            f2 = 2.5f;
        } else {
            f2 = bVarC.a;
            map.put("density", String.valueOf(f2));
            map.put("densityScoreCoef", String.valueOf(dDoubleValue2));
        }
        cVarD = cVar2.d();
        if (cVarD == null) {
            d2 = 2.0d;
        } else {
            double dLog11 = (Math.log10(cVarD.a) / Math.log10(2.0d)) - ((double) 20);
            map.put("deviceTotalMemory", String.valueOf(cVarD.a));
            map.put("memoryScore", String.valueOf(dLog11));
            map.put("memoryScoreCoef", String.valueOf(dDoubleValue3));
            d2 = dLog11;
        }
        map.put("intercept", String.valueOf(dDoubleValue4));
        f3 = (float) ((dDoubleValue3 * d2) + (((double) f2) * dDoubleValue2) + (((double) f) * dDoubleValue) + dDoubleValue4);
        map.put("deviceNativeScore", String.valueOf(f3));
        ke.i.u("Device_Native_Score", map);
        l.a("DeviceEvaluateManager", "on Calculate native score: cpuScore: " + f + ", cpuCoef: " + dDoubleValue + ", memoryScore: " + d2 + ", memoryCoef: " + dDoubleValue3 + ", densityScore: " + f2 + ", densityCoef: " + dDoubleValue2 + ", total: " + f3, new Object[0]);
        if (f3 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            return 1.0f;
        }
        if (f3 > 100.0f) {
            return 100.0f;
        }
        return f3;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829174145")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-829174145", new Object[]{this})).intValue();
        }
        int iB = d.b();
        if (iB < 0) {
            return i().getInt("deviceLevel", -99);
        }
        n(this);
        return iB;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187041693")) {
            return ((Integer) iSurgeon.surgeon$dispatch("187041693", new Object[]{this})).intValue();
        }
        int i = c.e.a.e().b;
        if (i < 0) {
            return i().getInt("deviceLevelEasy", -99);
        }
        n(this);
        return i;
    }

    public final int d() {
        int iIntValue;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588166396")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1588166396", new Object[]{this})).intValue();
        }
        float fG = g();
        int iB = b();
        if (iB == 0 || iB == 1) {
            return iB;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "742491939")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("742491939", new Object[]{this})).intValue();
        } else {
            Map mapB = zg0.a.b("launcher_config");
            iIntValue = (mapB == null || (str = (String) mapB.get("deviceLowScore")) == null) ? 10 : Integer.parseInt(str);
        }
        if (fG >= iIntValue) {
            return 2;
        }
        if (fG >= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            return SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_DATA_FILE;
        }
        return -99;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730677642")) {
            return (String) iSurgeon.surgeon$dispatch("-730677642", new Object[]{this});
        }
        int iD = d();
        if (iD == 0) {
            return "high";
        }
        if (iD == 1) {
            return "middle";
        }
        if (iD != 2) {
            return iD != 1003 ? "unknown" : "ultralow";
        }
        return "low";
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695419121")) {
            return (String) iSurgeon.surgeon$dispatch("1695419121", new Object[]{this});
        }
        int iB = b();
        if (iB == 0) {
            return "high";
        }
        if (iB != 1) {
            return iB != 2 ? "unknown" : "low";
        }
        return "middle";
    }

    public final float g() {
        float fC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816949422")) {
            return ((Float) iSurgeon.surgeon$dispatch("816949422", new Object[]{this})).floatValue();
        }
        try {
            fC = d.c();
        } catch (Throwable th) {
            l.b("DeviceEvaluateManager", "onGetDeviceScore", th, new Object[0]);
            fC = -2.0f;
        }
        if (fC < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            return i().getFloat("deviceScore", -99.0f);
        }
        n(this);
        return fC;
    }

    public final HashMap<String, Object> h(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75726111")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-75726111", new Object[]{this, application});
        }
        String strC = ne.a.c(application);
        HashMap<String, Object> map = new HashMap<>();
        i.e(strC, "deviceId");
        map.put("deviceId", strC);
        String str = um.a.a;
        i.e(str, "APPKEY");
        map.put("onlineAppKey", str);
        String strC2 = b.c();
        i.e(strC2, "getVersionName()");
        map.put("appVersion", strC2);
        String strC3 = u.c(application);
        i.e(strC3, "myProcessName(application)");
        map.put("process", strC3);
        String strB = wa0.a.b();
        i.e(strB, "getTTID()");
        map.put("ttid", strB);
        String strA = wa0.a.a();
        i.e(strA, "getMainChannel()");
        map.put("channel", strA);
        return map;
    }

    public final SharedPreferences i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1535149625") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1535149625", new Object[]{this}) : (SharedPreferences) b.getValue();
    }

    public final SharedPreferences.Editor j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316907307") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("1316907307", new Object[]{this}) : (SharedPreferences.Editor) c.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952626892")) {
            iSurgeon.surgeon$dispatch("1952626892", new Object[]{this});
            return;
        }
        try {
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            if (baseInitApplication == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
            new AEHardwareLauncher().init(baseInitApplication, h(baseInitApplication), new a());
        } catch (Exception e) {
            l.c("DeviceEvaluateManager", i.l(e, InitSecurityBridge.BLANK_STRING), new Object[0]);
        }
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035758112")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1035758112", new Object[]{this})).booleanValue();
        }
        return d() == 1003;
    }

    public final boolean m(float f) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292940267")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1292940267", new Object[]{this, Float.valueOf(f)})).booleanValue();
        }
        if (f == 80.0f) {
            try {
                l7.c.b();
                z = !l7.c.a.contains("score");
                Result.constructor-impl(kotlin.l.a);
                return z;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return z;
    }
}
