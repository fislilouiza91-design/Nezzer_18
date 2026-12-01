package com.aliexpress.android.aeflash.health.hardware;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.taobao.windvane.webview.c;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.io.b;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.d;
import kotlin.text.s;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HardWareInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> m = r.g(new String[]{"/sys/devices/system/cpu/cpu0/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu1/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu2/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu3/cpufreq/cpu_temp", "/sys/devices/platform/tegra-thermal/thermal_zone0/temp", "/sys/devices/platform/tegra-thermal/thermal_zone1/temp", "/sys/devices/platform/tegra-thermal/thermal_zone2/temp", "/sys/devices/platform/tegra-thermal/thermal_zone3/temp", "/sys/devices/virtual/thermal/thermal_zone0/temp", "/sys/devices/virtual/thermal/thermal_zone1/temp", "/sys/devices/virtual/thermal/thermal_zone2/temp", "/sys/devices/virtual/thermal/thermal_zone3/temp", "/sys/class/thermal/thermal_zone0/temp", "/sys/class/thermal/thermal_zone1/temp", "/sys/class/thermal/thermal_zone2/temp", "/sys/class/thermal/thermal_zone3/temp", "/sys/class/thermal/thermal_zone4/temp", "/sys/devices/platform/tegra-i2c.3/i2c-4/4-004c/temperature", "/sys/devices/platform/tegra-i2c.3/i2c-4/4-004c/ext_temperature", "/sys/devices/platform/s5p-tmu/temperature", "/sys/devices/platform/s5p-tmu/curr_temp", "/sys/devices/platform/tegra_tmon/temp1_input", "/sys/devices/platform/tegra-tsensor/tsensor_temperature", "/sys/devices/platform/omap/omap_temp_sensor.0/temperature", "/sys/devices/system/cpu/cpu0/cpufreq/FakeShmoo_cpu_temp", "/sys/class/hwmon/hwmon0/device/temp1_input", "/sys/class/hwmon/hwmon0/temp1_input", "/sys/class/hwmon/hwmonX/temp1_input", "/sys/devices/virtual/hwmon/hwmon1/temp1_input", "/sys/class/i2c-adapter/i2c-4/4-004c/temperature", "/sys/kernel/debug/tegra_thermal/temp_tj", "/sys/htc/cpu_temp"});

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final float h;
    public long i;
    public long j;

    @NotNull
    public final e k;

    @NotNull
    public final e l;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final float a;
        public final int b;

        public a(float f, int i) {
            this.a = f;
            this.b = i;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1285305080") ? ((Integer) iSurgeon.surgeon$dispatch("1285305080", new Object[]{this})).intValue() : this.b;
        }

        public final float b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1703609349") ? ((Float) iSurgeon.surgeon$dispatch("1703609349", new Object[]{this})).floatValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1014394324")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1014394324", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.valueOf(this.a).equals(Float.valueOf(aVar.a)) && this.b == aVar.b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-970946165") ? ((Integer) iSurgeon.surgeon$dispatch("-970946165", new Object[]{this})).intValue() : (Float.floatToIntBits(this.a) * 31) + this.b;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1801838119")) {
                return (String) iSurgeon.surgeon$dispatch("-1801838119", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("BatteryInfo(temperature=");
            sb.append(this.a);
            sb.append(", level=");
            return c.a(sb, this.b, ')');
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    public HardWareInfo() {
        String str = InitSecurityBridge.BLANK_STRING;
        this.a = InitSecurityBridge.BLANK_STRING;
        this.b = InitSecurityBridge.BLANK_STRING;
        this.c = InitSecurityBridge.BLANK_STRING;
        this.d = InitSecurityBridge.BLANK_STRING;
        this.k = f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.android.aeflash.health.hardware.HardWareInfo$sharedPreferences$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences m167invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2055065737") ? (SharedPreferences) iSurgeon.surgeon$dispatch("2055065737", new Object[]{this}) : a.a.getSharedPreferences("safemode_native", 0);
            }
        });
        this.l = f.b(new kv1.a<PowerManager>() { // from class: com.aliexpress.android.aeflash.health.hardware.HardWareInfo$powerManager$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final PowerManager m166invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "931465098")) {
                    return (PowerManager) iSurgeon.surgeon$dispatch("931465098", new Object[]{this});
                }
                Object systemService = a.a.getSystemService("power");
                if (systemService != null) {
                    return (PowerManager) systemService;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
            }
        });
        try {
            DisplayMetrics displayMetrics = com.aidc.immortal.a.a.getResources().getDisplayMetrics();
            this.h = displayMetrics.density;
            this.f = displayMetrics.widthPixels;
            this.g = displayMetrics.heightPixels;
        } catch (Exception unused) {
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289419243")) {
            ((Integer) iSurgeon.surgeon$dispatch("-1289419243", new Object[]{this})).getClass();
        } else if (this.e == 0) {
            this.e = Runtime.getRuntime().availableProcessors();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1353612788")) {
            iSurgeon2.surgeon$dispatch("1353612788", new Object[]{this});
        } else if (Build.VERSION.SDK_INT >= 31) {
            String str2 = Build.SOC_MODEL;
            i.e(str2, "SOC_MODEL");
            this.c = str2;
            String str3 = Build.SOC_MANUFACTURER;
            i.e(str3, "SOC_MANUFACTURER");
            this.d = str3;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-298777933")) {
            iSurgeon3.surgeon$dispatch("-298777933", new Object[]{this});
        } else {
            String str4 = Build.HARDWARE;
            i.e(str4, "HARDWARE");
            Locale locale = Locale.getDefault();
            i.e(locale, "getDefault()");
            String upperCase = str4.toUpperCase(locale);
            i.e(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            if (!TextUtils.isEmpty(upperCase) && (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.a))) {
                if (w.u(upperCase, "EXYNOS", false)) {
                    upperCase = t.p(upperCase, "samsung", InitSecurityBridge.BLANK_STRING);
                } else {
                    try {
                        Method declaredMethod = Class.forName("android.os.Build").getDeclaredMethod("getString", String.class);
                        declaredMethod.setAccessible(true);
                        Object objInvoke = declaredMethod.invoke(Build.class, "ro.board.platform");
                        str = objInvoke instanceof String ? (String) objInvoke : null;
                        if (str != null && str.equals("mtk")) {
                            str = upperCase;
                        }
                    } catch (Exception unused2) {
                    }
                    if (upperCase.length() < 4) {
                        upperCase = str;
                    } else if (!TextUtils.isEmpty(str) && !i.a(str, "unknown")) {
                        i.c(str);
                        if (!w.u(str, "samsungexynos", false) && !w.u(str, "mrvl", false)) {
                            upperCase = str;
                        }
                    }
                }
                if (upperCase != null) {
                    Locale locale2 = Locale.getDefault();
                    i.e(locale2, "getDefault()");
                    upperCase = upperCase.toUpperCase(locale2);
                    i.e(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                }
                if (upperCase != null) {
                    String strC = c(upperCase);
                    this.a = strC;
                    if (TextUtils.isEmpty(strC)) {
                        this.a = c(this.c);
                    }
                    this.b = upperCase;
                }
            }
        }
        p();
    }

    @NotNull
    public final a a() {
        float intExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126253731")) {
            return (a) iSurgeon.surgeon$dispatch("2126253731", new Object[]{this});
        }
        Intent intentRegisterReceiver = com.aidc.immortal.a.a.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i = -1;
        if (intentRegisterReceiver != null) {
            intExtra = intentRegisterReceiver.getIntExtra("temperature", -1) / 10.0f;
            int intExtra2 = intentRegisterReceiver.getIntExtra("level", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("scale", 100);
            if (intExtra3 > 0) {
                i = (intExtra2 * 100) / intExtra3;
            }
        } else {
            intExtra = -1.0f;
        }
        return new a(intExtra, i);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1037236821") ? (String) iSurgeon.surgeon$dispatch("1037236821", new Object[]{this}) : this.a;
    }

    public final String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625212277")) {
            return (String) iSurgeon.surgeon$dispatch("-1625212277", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        i.c(str);
        if (w.u(str, "SM", false) || w.u(str, "QCOM", false) || w.u(str, "QUALCOMM", false) || w.u(str, "MSM", false) || w.u(str, "APQ", false) || w.u(str, "QSD", false) || w.u(str, "SDM", false)) {
            return "Qualcomm";
        }
        if (w.u(str, "MT", false) || w.u(str, "MEDIATEK", false)) {
            return "MediaTek";
        }
        if (w.u(str, "EXYNOS", false) || w.u(str, "SMDK", false) || w.u(str, "UNIVERSAL", false)) {
            return "Samsung";
        }
        if (w.u(str, "KIRIN", false) || w.u(str, "HI", false) || w.u(str, "K3V", false)) {
            return "Huawei";
        }
        if (w.u(str, "MOOREFIELD", false) || w.u(str, "MERRIFIELD", false) || w.u(str, "CLOVERTRAIL", false) || w.u(str, "REDHOOKBAY", false)) {
            return "Intel";
        }
        if (w.u(str, "OMAP", false)) {
            return "Texas Instruments";
        }
        if (w.u(str, "PXA", false)) {
            return "Marvell";
        }
        if (w.u(str, "SP", false)) {
            return "Spreadtrum";
        }
        if (w.u(str, "TEGRA", false) || w.u(str, "NVIDIA", false)) {
            return "NVIDIA";
        }
        if (t.t(str, "LC", false)) {
            return "Leadcore";
        }
        if (t.t(str, "UMS", false) || t.t(str, "UNISOC", false) || w.u(str, "SC", false)) {
            return "Unisoc";
        }
        if (t.t(str, "RK", false)) {
            return "Rockchip";
        }
        if (t.t(str, "JLQ", false) || t.t(str, "JR", false)) {
            return "JLQ";
        }
        return t.t(str, "ICX", false) ? "Freescale" : InitSecurityBridge.BLANK_STRING;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-405908714") ? ((Integer) iSurgeon.surgeon$dispatch("-405908714", new Object[]{this})).intValue() : this.e;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1925523981") ? (String) iSurgeon.surgeon$dispatch("-1925523981", new Object[]{this}) : this.b;
    }

    @Nullable
    public final Float f() throws IOException {
        String string;
        Double dValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246515929")) {
            return (Float) iSurgeon.surgeon$dispatch("-246515929", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-101174544")) {
            string = (String) iSurgeon2.surgeon$dispatch("-101174544", new Object[]{this});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "-210878175");
            e eVar = this.k;
            string = (zSupport ? (SharedPreferences) iSurgeon3.surgeon$dispatch("-210878175", new Object[]{this}) : (SharedPreferences) eVar.getValue()).getString("cpu_temp_location", null);
            if (string == null) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon4, "-222727634")) {
                    Iterator<String> it = m.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            string = null;
                            break;
                        }
                        String next = it.next();
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(next)), d.b), 8192);
                            try {
                                String line = bufferedReader.readLine();
                                i.e(line, "it.readLine()");
                                Double dF = s.f(line);
                                bufferedReader.close();
                                if (dF == null) {
                                    dValueOf = null;
                                } else {
                                    double dDoubleValue = dF.doubleValue();
                                    if (!o(dDoubleValue)) {
                                        dDoubleValue /= 1000.0d;
                                    }
                                    dValueOf = Double.valueOf(dDoubleValue);
                                }
                                if (dValueOf != null && o(dValueOf.doubleValue())) {
                                    string = next;
                                    break;
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    b.a(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    string = (String) iSurgeon4.surgeon$dispatch("-222727634", new Object[]{this});
                }
                if (string != null) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    (InstrumentAPI.support(iSurgeon5, "-210878175") ? (SharedPreferences) iSurgeon5.surgeon$dispatch("-210878175", new Object[]{this}) : (SharedPreferences) eVar.getValue()).edit().putString("cpu_temp_location", string).apply();
                }
            }
        }
        if (string == null) {
            return null;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1264643727")) {
            return (Float) iSurgeon6.surgeon$dispatch("-1264643727", new Object[]{this, string});
        }
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(new File(string)), d.b), 8192);
        try {
            String line2 = bufferedReader2.readLine();
            i.e(line2, "it.readLine()");
            Double dF2 = s.f(line2);
            bufferedReader2.close();
            if (dF2 == null) {
                return null;
            }
            double dDoubleValue2 = dF2.doubleValue();
            if (!o(dDoubleValue2)) {
                dDoubleValue2 /= (double) SecExceptionCode.SEC_ERROR_ATLAS_ENC;
            }
            return Float.valueOf((float) dDoubleValue2);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                b.a(bufferedReader2, th3);
                throw th4;
            }
        }
    }

    public final float g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1180206171") ? ((Float) iSurgeon.surgeon$dispatch("-1180206171", new Object[]{this})).floatValue() : this.h;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1537254902") ? ((Integer) iSurgeon.surgeon$dispatch("-1537254902", new Object[]{this})).intValue() : this.g;
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "693522841") ? ((Integer) iSurgeon.surgeon$dispatch("693522841", new Object[]{this})).intValue() : this.f;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "339653400") ? (String) iSurgeon.surgeon$dispatch("339653400", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "855773688") ? (String) iSurgeon.surgeon$dispatch("855773688", new Object[]{this}) : this.c;
    }

    public final long l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1601438041") ? ((Long) iSurgeon.surgeon$dispatch("-1601438041", new Object[]{this})).longValue() : this.j;
    }

    public final long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710174789") ? ((Long) iSurgeon.surgeon$dispatch("-1710174789", new Object[]{this})).longValue() : this.i;
    }

    public final float n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800668199")) {
            return ((Float) iSurgeon.surgeon$dispatch("1800668199", new Object[]{this})).floatValue();
        }
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return (InstrumentAPI.support(iSurgeon2, "1592249152") ? (PowerManager) iSurgeon2.surgeon$dispatch("1592249152", new Object[]{this}) : (PowerManager) this.l.getValue()).getCurrentThermalStatus();
            }
            Result.constructor-impl(l.a);
            return -1.0f;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return -1.0f;
        }
    }

    public final boolean o(double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781087702")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1781087702", new Object[]{this, Double.valueOf(d)})).booleanValue();
        }
        return -50.0d <= d && d <= 250.0d;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455037530")) {
            iSurgeon.surgeon$dispatch("1455037530", new Object[]{this});
            return;
        }
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long blockSizeLong = statFs.getBlockSizeLong();
            long blockCountLong = (statFs.getBlockCountLong() * blockSizeLong) / 1024;
            long availableBlocksLong = (blockSizeLong * statFs.getAvailableBlocksLong()) / 1024;
            this.i = blockCountLong;
            this.j = availableBlocksLong;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
