package com.aliexpress.android.downgrade.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.alibaba.droid.ripper.c;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.update.service.IUpdateService;
import com.taobao.application.common.ApmManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.jvm.internal.i;
import m20.d;
import m20.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AppStatesUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;

    @Nullable
    public String b;

    @Nullable
    public Context c;
    public boolean d;
    public static final a f = new a();

    @NotNull
    public static final Object e = f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<AppStatesUtils>() { // from class: com.aliexpress.android.downgrade.util.AppStatesUtils$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AppStatesUtils m603invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1002617779") ? (AppStatesUtils) iSurgeon.surgeon$dispatch("1002617779", new Object[]{this}) : new AppStatesUtils();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @NotNull
        public final AppStatesUtils a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "90051517") ? (AppStatesUtils) iSurgeon.surgeon$dispatch("90051517", new Object[]{this}) : (AppStatesUtils) AppStatesUtils.e.getValue();
        }
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "679761940") ? (String) iSurgeon.surgeon$dispatch("679761940", new Object[]{this}) : this.a;
    }

    public final float b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1839857711") ? ((Float) iSurgeon.surgeon$dispatch("1839857711", new Object[]{this})).floatValue() : ApmManager.getAppPreferences().getFloat("coldLaunchTime", -1.0f);
    }

    public final float c(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118517274")) {
            return ((Float) iSurgeon.surgeon$dispatch("1118517274", new Object[]{this, list})).floatValue();
        }
        i.g(list, "coldLaunchScoreLevel");
        return s(list, b());
    }

    @Nullable
    public final Context d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-450278480") ? (Context) iSurgeon.surgeon$dispatch("-450278480", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312560993")) {
            return (String) iSurgeon.surgeon$dispatch("-1312560993", new Object[]{this});
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()));
        i.b(str, "simpleDateFormat.format(date)");
        return str;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1430589928") ? ((Boolean) iSurgeon.surgeon$dispatch("-1430589928", new Object[]{this})).booleanValue() : this.d;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560168916")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1560168916", new Object[]{this})).intValue();
        }
        IUpdateService serviceInstance = c.getServiceInstance(IUpdateService.class);
        int deviceLevel = serviceInstance != null ? serviceInstance.getDeviceLevel() : DeviceEvaluateManager.a.b();
        d.b.a("AppStatesUtils", androidx.appcompat.view.menu.c.a(deviceLevel, "deviceLevel is "));
        return deviceLevel;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65623349")) {
            return ((Long) iSurgeon.surgeon$dispatch("65623349", new Object[]{this})).longValue();
        }
        g7.c cVar = g7.c.e.a;
        i.b(cVar, "AliHAHardware.getInstance()");
        return cVar.d().a - cVar.d().b;
    }

    public final float i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963364627")) {
            return ((Float) iSurgeon.surgeon$dispatch("-963364627", new Object[]{this})).floatValue();
        }
        g7.c cVar = g7.c.e.a;
        i.b(cVar, "AliHAHardware.getInstance()");
        float f2 = cVar.d().b;
        i.b(cVar, "AliHAHardware.getInstance()");
        return f2 / cVar.d().a;
    }

    public final float j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85954651")) {
            return ((Float) iSurgeon.surgeon$dispatch("85954651", new Object[]{this})).floatValue();
        }
        IUpdateService serviceInstance = c.getServiceInstance(IUpdateService.class);
        float deviceScore = serviceInstance != null ? serviceInstance.getDeviceScore() : DeviceEvaluateManager.a.g();
        d.b.a("AppStatesUtils", "deviceScore is " + deviceScore);
        return deviceScore;
    }

    public final int k(@NotNull Map<String, Integer> map, float f2, float f3, float f4, float f5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002212668")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1002212668", new Object[]{this, map, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5)})).intValue();
        }
        if (map.isEmpty() || map.get("cold_launch") == null || map.get("cold_launch") == null || map.get("cold_launch") == null || map.get("cold_launch") == null) {
            return (int) f5;
        }
        Integer num = map.get("cold_launch");
        if (num == null) {
            i.m();
            throw null;
        }
        float fFloatValue = num.floatValue() * f2;
        float f6 = 100;
        float f7 = fFloatValue / f6;
        Integer num2 = map.get("runtime_CPU");
        if (num2 == null) {
            i.m();
            throw null;
        }
        float fFloatValue2 = ((num2.floatValue() * f3) / f6) + f7;
        Integer num3 = map.get("runtime_MEM");
        if (num3 == null) {
            i.m();
            throw null;
        }
        float fFloatValue3 = ((num3.floatValue() * f4) / f6) + fFloatValue2;
        Integer num4 = map.get("hardware");
        if (num4 == null) {
            i.m();
            throw null;
        }
        int iFloatValue = (int) (((num4.floatValue() * f5) / f6) + fFloatValue3);
        d.b.a("AppStatesUtils", androidx.appcompat.view.menu.c.a(iFloatValue, "runDeviceScore: "));
        return iFloatValue <= 0 ? (int) f5 : iFloatValue;
    }

    @NotNull
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768908482")) {
            return (String) iSurgeon.surgeon$dispatch("-768908482", new Object[]{this});
        }
        String str = Build.BRAND;
        d.b.a("AppStatesUtils", android.taobao.windvane.embed.a.c("mobileBrand is ", str));
        i.b(str, "brand");
        return str;
    }

    @Nullable
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350416352")) {
            return (String) iSurgeon.surgeon$dispatch("350416352", new Object[]{this});
        }
        String string = ApmManager.getAppPreferences().getString("mobileModel", Build.MODEL);
        d.b.a("AppStatesUtils", android.taobao.windvane.embed.a.c("mobileModel is ", string));
        return string;
    }

    @Nullable
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094766873")) {
            return (String) iSurgeon.surgeon$dispatch("2094766873", new Object[]{this});
        }
        Activity topActivity = ApmManager.getTopActivity();
        if (topActivity == null) {
            return null;
        }
        Intent intent = topActivity.getIntent();
        i.b(intent, "activity.intent");
        return intent.getDataString();
    }

    public final float o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781547609")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1781547609", new Object[]{this})).floatValue();
        }
        String str = this.b;
        return str != null ? (float) (((double) (Math.abs(str.hashCode()) % SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL)) / 10000.0d) : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }

    @NotNull
    public final String p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880721216")) {
            return (String) iSurgeon.surgeon$dispatch("880721216", new Object[]{this});
        }
        String str = Build.VERSION.RELEASE;
        d.b.a("AppStatesUtils", android.taobao.windvane.embed.a.c("version release is ", str));
        i.b(str, "release");
        return str;
    }

    public final float q(@NotNull List<String> list) {
        float fFloatValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759352666")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1759352666", new Object[]{this, list})).floatValue();
        }
        i.g(list, "runtimeCPUScoreLevel");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1233638476")) {
            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("-1233638476", new Object[]{this, Boolean.TRUE})).floatValue();
        } else {
            g7.c cVar = g7.c.e.a;
            i.b(cVar, "AliHAHardware.getInstance()");
            fFloatValue = cVar.b().d;
            if (fFloatValue < 0) {
                fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            }
        }
        return s(list, fFloatValue * 100);
    }

    public final float r(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604852179")) {
            return ((Float) iSurgeon.surgeon$dispatch("1604852179", new Object[]{this, list})).floatValue();
        }
        i.g(list, "runtimeMEMScoreLevel");
        return s(list, i() * 100);
    }

    public final float s(List<String> list, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249524591")) {
            return ((Float) iSurgeon.surgeon$dispatch("1249524591", new Object[]{this, list, Float.valueOf(f2)})).floatValue();
        }
        try {
            e eVar = e.a;
            String str = list.get(0);
            if (str == null) {
                i.m();
                throw null;
            }
            float fB = eVar.b(str, 10.0f);
            String str2 = list.get(1);
            if (str2 == null) {
                i.m();
                throw null;
            }
            float fB2 = eVar.b(str2, 1.0f);
            String str3 = list.get(2);
            if (str3 == null) {
                i.m();
                throw null;
            }
            float fB3 = eVar.b(str3, 0.1f);
            String str4 = list.get(3);
            if (str4 == null) {
                i.m();
                throw null;
            }
            float fB4 = eVar.b(str4, 50.0f);
            String str5 = list.get(4);
            if (str5 != null) {
                return ((float) (((double) 10) - (((double) fB) / (((double) fB2) + Math.pow((float) 2.718281828459045d, (f2 - fB4) * (-fB3)))))) * eVar.b(str5, 10.0f);
            }
            i.m();
            throw null;
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return -1;
        }
    }

    public final void t(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782867530")) {
            iSurgeon.surgeon$dispatch("1782867530", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void u(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324446332")) {
            iSurgeon.surgeon$dispatch("-1324446332", new Object[]{this, context});
        } else {
            this.c = context;
        }
    }

    public final void v(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150423476")) {
            iSurgeon.surgeon$dispatch("150423476", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322039412")) {
            iSurgeon.surgeon$dispatch("-1322039412", new Object[]{this, str});
        }
    }

    public final void x(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258320590")) {
            iSurgeon.surgeon$dispatch("1258320590", new Object[]{this, str});
        }
    }

    public final void y(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721883685")) {
            iSurgeon.surgeon$dispatch("-1721883685", new Object[]{this, str});
        }
    }

    public final void z(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659007043")) {
            iSurgeon.surgeon$dispatch("-1659007043", new Object[]{this, str});
        } else {
            this.b = str;
        }
    }
}
