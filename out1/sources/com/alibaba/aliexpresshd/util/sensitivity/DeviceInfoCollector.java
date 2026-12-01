package com.alibaba.aliexpresshd.util.sensitivity;

import android.content.Context;
import android.os.PowerManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import dh.c;
import java.util.HashMap;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class DeviceInfoCollector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f8829a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e<DeviceInfoCollector> f8830b = f.b(new kv1.a<DeviceInfoCollector>() { // from class: com.alibaba.aliexpresshd.util.sensitivity.DeviceInfoCollector$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final DeviceInfoCollector m189invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1435521153") ? (DeviceInfoCollector) iSurgeon.surgeon$dispatch("1435521153", new Object[]{this}) : DeviceInfoCollector.b.f8831a.a();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final DeviceInfoCollector a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-104974153") ? (DeviceInfoCollector) iSurgeon.surgeon$dispatch("-104974153", new Object[]{this}) : (DeviceInfoCollector) DeviceInfoCollector.f8830b.getValue();
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f8831a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final DeviceInfoCollector f8832b = new DeviceInfoCollector();

        @NotNull
        public final DeviceInfoCollector a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "56524650") ? (DeviceInfoCollector) iSurgeon.surgeon$dispatch("56524650", new Object[]{this}) : f8832b;
        }
    }

    @NotNull
    public static final DeviceInfoCollector d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840045521") ? (DeviceInfoCollector) iSurgeon.surgeon$dispatch("-1840045521", new Object[0]) : f8829a.a();
    }

    @NotNull
    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027365226")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1027365226", new Object[]{this});
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            i.e(aEApp, "getContext()");
            b(aEApp);
            map.put("totalSetDoNotDisturbModeCount", String.valueOf(e()));
            ISurgeon iSurgeon2 = $surgeonFlag;
            map.put("totalSetPowerSaveModeWithoutLowBatteryCount", String.valueOf(InstrumentAPI.support(iSurgeon2, "-1594243639") ? ((Integer) iSurgeon2.surgeon$dispatch("-1594243639", new Object[]{this})).intValue() : xf.b.b(0, "total_set_power_save_mode_without_low_battery_count")));
            return map;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return new HashMap<>();
        }
    }

    public final void b(@NotNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945850645")) {
            iSurgeon.surgeon$dispatch("-945850645", new Object[]{this, aEApp});
            return;
        }
        i.f(aEApp, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "555615016")) {
            iSurgeon2.surgeon$dispatch("555615016", new Object[]{this, aEApp});
        } else {
            int iB = dh.e.b(aEApp);
            int iE = e();
            boolean z10 = iB != 1;
            if (z10) {
                iE++;
            }
            if (z10) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "430559573")) {
                    iSurgeon3.surgeon$dispatch("430559573", new Object[]{this, Integer.valueOf(iE)});
                } else {
                    xf.b.g("total_set_do_not_disturb_mode_count", iE);
                }
            }
        }
        c(aEApp, null);
    }

    public final void c(@NotNull Context context, @Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766164645")) {
            iSurgeon.surgeon$dispatch("-1766164645", new Object[]{this, context, num});
            return;
        }
        i.f(context, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon2, "-1594243639") ? ((Integer) iSurgeon2.surgeon$dispatch("-1594243639", new Object[]{this})).intValue() : xf.b.b(0, "total_set_power_save_mode_without_low_battery_count");
        if (g(context, num)) {
            iIntValue++;
        }
        if (g(context, null)) {
            xf.b.g("total_set_power_save_mode_without_low_battery_count", iIntValue);
        }
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015104809") ? ((Integer) iSurgeon.surgeon$dispatch("-1015104809", new Object[]{this})).intValue() : xf.b.b(0, "total_set_do_not_disturb_mode_count");
    }

    public final boolean f(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151285231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-151285231", new Object[]{this, context})).booleanValue();
        }
        try {
            Object systemService = context.getSystemService("power");
            if (systemService != null) {
                return ((PowerManager) systemService).isPowerSaveMode();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return false;
        }
    }

    public final boolean g(Context context, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109916685")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-109916685", new Object[]{this, context, num})).booleanValue();
        }
        if (num == null) {
            return f(context) && c.a(context) >= 50;
        }
        return f(context) && num.intValue() >= 50;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797129834")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-797129834", new Object[]{this})).intValue();
        }
        int iE = e();
        if (iE >= 3) {
            return 10;
        }
        return iE >= 1 ? 5 : 0;
    }
}
