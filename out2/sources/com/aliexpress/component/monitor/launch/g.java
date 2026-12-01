package com.aliexpress.component.monitor.launch;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.t;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-753749786") ? (String) iSurgeon.surgeon$dispatch("-753749786", new Object[]{this}) : "full_page_name";
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1461858361") ? (String) iSurgeon.surgeon$dispatch("1461858361", new Object[]{this}) : "install_type";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "906703080") ? (String) iSurgeon.surgeon$dispatch("906703080", new Object[]{this}) : "launchType";
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1974103650") ? (String) iSurgeon.surgeon$dispatch("1974103650", new Object[]{this}) : "launch_source";
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "960132449")) {
                return ((Integer) iSurgeon.surgeon$dispatch("960132449", new Object[]{this})).intValue();
            }
            return 5;
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-217725936")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-217725936", new Object[]{this})).intValue();
            }
            return 0;
        }

        public final int g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "20901753")) {
                return ((Integer) iSurgeon.surgeon$dispatch("20901753", new Object[]{this})).intValue();
            }
            return 4;
        }

        public final int h() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1774505070")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1774505070", new Object[]{this})).intValue();
            }
            return 3;
        }

        public final int i() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1889024024")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1889024024", new Object[]{this})).intValue();
            }
            return 2;
        }

        public final int j() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1805332367")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1805332367", new Object[]{this})).intValue();
            }
            return 1;
        }

        @NotNull
        public final String k() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-797121418") ? (String) iSurgeon.surgeon$dispatch("-797121418", new Object[]{this}) : "page_name";
        }

        @NotNull
        public final String l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1920419492") ? (String) iSurgeon.surgeon$dispatch("-1920419492", new Object[]{this}) : "parent_session";
        }

        @NotNull
        public final String m() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-631057071") ? (String) iSurgeon.surgeon$dispatch("-631057071", new Object[]{this}) : "session";
        }

        @NotNull
        public final String n() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-145184342") ? (String) iSurgeon.surgeon$dispatch("-145184342", new Object[]{this}) : DialogData.ActionBtn.ACTION_URL;
        }

        @NotNull
        public final String o() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2108689832") ? (String) iSurgeon.surgeon$dispatch("2108689832", new Object[]{this}) : "is_first_install";
        }

        @NotNull
        public final String p() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1418823156") ? (String) iSurgeon.surgeon$dispatch("1418823156", new Object[]{this}) : "is_push";
        }
    }

    public final void a(@NotNull String str, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290210589")) {
            iSurgeon.surgeon$dispatch("-290210589", new Object[]{this, str, obj});
            return;
        }
        i.f(str, "name");
        i.f(obj, "value");
        this.a.put(str, obj);
    }

    public final void b(int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776122306")) {
            iSurgeon.surgeon$dispatch("776122306", new Object[]{this, Integer.valueOf(i), Long.valueOf(j)});
        } else {
            c(System.currentTimeMillis(), SystemClock.uptimeMillis(), j, i);
        }
    }

    public final void c(long j, long j2, long j3, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469800510")) {
            iSurgeon.surgeon$dispatch("-1469800510", new Object[]{this, Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)});
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        linkedHashMap.put("timestamp", Long.valueOf(j));
        linkedHashMap.put("system_up_time", Long.valueOf(j2));
        linkedHashMap.put("total_time", Long.valueOf(j3));
        linkedHashMap.put("launch_node", Integer.valueOf(i));
        if (t.a) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "450372047")) {
            iSurgeon2.surgeon$dispatch("450372047", new Object[]{this});
            return;
        }
        try {
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("AppLauncherMonitor", 1012, "AppLauncherMonitor", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, ph.g.a(linkedHashMap));
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker == null) {
                return;
            }
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
