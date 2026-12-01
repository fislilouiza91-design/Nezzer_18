package com.aliexpress.module.navigation;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f33031d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f33032e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static String f33033f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f33034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f33035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f33036i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f33038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33039c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final Nav a(@Nullable Nav nav) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1239765435")) {
                return (Nav) iSurgeon.surgeon$dispatch("1239765435", new Object[]{this, nav});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1223864855")) {
                iSurgeon2.surgeon$dispatch("-1223864855", new Object[]{this, Boolean.TRUE});
                return nav;
            }
            b.f33032e = true;
            return nav;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1872442563") ? (String) iSurgeon.surgeon$dispatch("-1872442563", new Object[]{this}) : b.f33033f;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "887991363") ? ((Boolean) iSurgeon.surgeon$dispatch("887991363", new Object[]{this})).booleanValue() : b.f33032e;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-646745324") ? ((Long) iSurgeon.surgeon$dispatch("-646745324", new Object[]{this})).longValue() : b.f33036i;
        }

        @JvmStatic
        @Nullable
        public final String e(@Nullable Intent intent) {
            Uri data;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1852830797")) {
                return (String) iSurgeon.surgeon$dispatch("-1852830797", new Object[]{this, intent});
            }
            String string = (intent == null || (data = intent.getData()) == null) ? null : data.toString();
            if (string != null) {
                return string;
            }
            if (intent == null) {
                return null;
            }
            return intent.getStringExtra("url");
        }

        @JvmStatic
        public final void f(long j12, @Nullable String str) {
            yr0.b bVar = yr0.b.f74869a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1334666093")) {
                iSurgeon.surgeon$dispatch("-1334666093", new Object[]{this, Long.valueOf(j12), str});
                return;
            }
            try {
                HashMap map = new HashMap();
                map.put("targetURL", str == null ? "" : str);
                map.put("launchStartTimestamp", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.f32222b.get()));
                JSONObject jSONObject = new JSONObject(dh0.q.f51348b.a());
                map.put("launchEndTimestamp", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.f32222b.get() + (jSONObject.has("applicationCost") ? jSONObject.getLong("applicationCost") : 0L)));
                map.put("forkStartTimestamp", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.f32222b.get() - (jSONObject.has("forkProcessCost") ? jSONObject.getLong("forkProcessCost") : 0L)));
                map.put("onBoardStartTimestamp", String.valueOf(b.f33034g));
                map.put("shipToStartTimestamp", String.valueOf(d()));
                ISurgeon iSurgeon2 = $surgeonFlag;
                map.put("shipToShowTimestamp", String.valueOf(InstrumentAPI.support(iSurgeon2, "800687953") ? ((Long) iSurgeon2.surgeon$dispatch("800687953", new Object[]{this})).longValue() : 0L));
                ISurgeon iSurgeon3 = $surgeonFlag;
                map.put("shipToLoadCost", String.valueOf((InstrumentAPI.support(iSurgeon3, "800687953") ? ((Long) iSurgeon3.surgeon$dispatch("800687953", new Object[]{this})).longValue() : 0L) - d()));
                map.put("onBoardFinishedTimestamp", String.valueOf(b.f33035h));
                map.put("landingOpenTimestamp", String.valueOf(j12));
                String string = jSONObject.toString();
                kotlin.jvm.internal.i.e(string, "jsonObject.toString()");
                map.put("launch_info", string);
                aj1.j.e("onBoardingPerformance", map);
                String string2 = map.toString();
                kotlin.jvm.internal.i.e(string2, "params.toString()");
                bVar.a("reportActiveStat", string2);
            } catch (Exception e12) {
                eu0.i.a("reportActiveStat", e12);
                bVar.b("reportActiveStat", e12.toString());
            }
        }

        public final void g(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "118617817")) {
                iSurgeon.surgeon$dispatch("118617817", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "<set-?>");
                b.f33033f = str;
            }
        }

        @JvmStatic
        public final void h(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "308505999")) {
                iSurgeon.surgeon$dispatch("308505999", new Object[]{this, Long.valueOf(j12)});
            } else {
                b.f33035h = j12;
            }
        }

        @JvmStatic
        public final void i(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2135119933")) {
                iSurgeon.surgeon$dispatch("2135119933", new Object[]{this, Long.valueOf(j12)});
            } else {
                b.f33034g = j12;
            }
        }

        public final void j(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "80228528")) {
                iSurgeon.surgeon$dispatch("80228528", new Object[]{this, Long.valueOf(j12)});
            } else {
                b.f33036i = j12;
            }
        }

        @JvmStatic
        public final void k(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-230957914")) {
                iSurgeon.surgeon$dispatch("-230957914", new Object[]{this, Long.valueOf(j12)});
            }
        }
    }

    public b(@Nullable Intent intent) {
        String strE = f33031d.e(intent);
        strE = strE == null ? "" : strE;
        this.f33038b = strE;
        yr0.b.f74869a.a("IntentData", "DDLTracker url: " + ((Object) strE) + ", set time: " + System.currentTimeMillis());
        if (f33032e) {
            this.f33037a = true;
        }
        f33032e = false;
    }

    @JvmStatic
    @Nullable
    public static final Nav a(@Nullable Nav nav) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773456451") ? (Nav) iSurgeon.surgeon$dispatch("1773456451", new Object[]{nav}) : f33031d.a(nav);
    }

    @NotNull
    public static final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255248459") ? (String) iSurgeon.surgeon$dispatch("-1255248459", new Object[0]) : f33031d.b();
    }

    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "114353355") ? ((Boolean) iSurgeon.surgeon$dispatch("114353355", new Object[0])).booleanValue() : f33031d.c();
    }

    @JvmStatic
    @Nullable
    public static final String d(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1345126357") ? (String) iSurgeon.surgeon$dispatch("-1345126357", new Object[]{intent}) : f33031d.e(intent);
    }

    @JvmStatic
    public static final void e(long j12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672758517")) {
            iSurgeon.surgeon$dispatch("-672758517", new Object[]{Long.valueOf(j12), str});
        } else {
            f33031d.f(j12, str);
        }
    }

    public static final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2071765857")) {
            iSurgeon.surgeon$dispatch("2071765857", new Object[]{str});
        } else {
            f33031d.g(str);
        }
    }

    @JvmStatic
    public static final void h(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019340793")) {
            iSurgeon.surgeon$dispatch("-2019340793", new Object[]{Long.valueOf(j12)});
        } else {
            f33031d.h(j12);
        }
    }

    @JvmStatic
    public static final void i(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842607419")) {
            iSurgeon.surgeon$dispatch("-1842607419", new Object[]{Long.valueOf(j12)});
        } else {
            f33031d.i(j12);
        }
    }

    @JvmStatic
    public static final void k(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004595922")) {
            iSurgeon.surgeon$dispatch("-1004595922", new Object[]{Long.valueOf(j12)});
        } else {
            f33031d.k(j12);
        }
    }

    public final void f() {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040332393")) {
            iSurgeon.surgeon$dispatch("2040332393", new Object[]{this});
            return;
        }
        if (this.f33037a) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-727234269")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-727234269", new Object[]{this})).booleanValue();
            } else if (TextUtils.isEmpty(this.f33038b) || TextUtils.isEmpty(f33033f) || f33034g <= 0 || f33035h <= 0 || this.f33039c <= 0) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                HashMap map = new HashMap();
                String str = this.f33038b;
                if (str == null) {
                    str = "";
                }
                map.put("targetURL", str);
                map.put("_launchTID", f33033f);
                long j12 = com.aliexpress.module.launcher.monitor.util.b.f32222b.get();
                map.put("launchStartTimestamp", String.valueOf(j12));
                JSONObject jSONObject = new JSONObject(dh0.q.f51348b.a());
                long j13 = com.aliexpress.module.launcher.monitor.util.b.f32222b.get() + (jSONObject.has("applicationCost") ? jSONObject.getLong("applicationCost") : 0L);
                map.put("launchEndTimestamp", String.valueOf(j13));
                map.put("forkStartTimestamp", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.f32222b.get() - (jSONObject.has("forkProcessCost") ? jSONObject.getLong("forkProcessCost") : 0L)));
                map.put("onBoardStartTimetamp", String.valueOf(f33034g));
                map.put("onBoardFinishedTimetamp", String.valueOf(f33035h));
                map.put("uiInitTimetamp", String.valueOf(j13));
                map.put("targetOpenTimetamp", String.valueOf(this.f33039c));
                map.put("launchToOnBoardStart", String.valueOf(f33034g - j12));
                map.put("launchToOnBoardFinished", String.valueOf(f33035h - j12));
                map.put("onBoardFinishedToOpen", String.valueOf(this.f33039c - f33035h));
                map.put("launchToOpen", String.valueOf(this.f33039c - j12));
                String string = jSONObject.toString();
                kotlin.jvm.internal.i.e(string, "jsonObject.toString()");
                map.put("launch_info", string);
                aj1.j.e("ddlPerformance", map);
                yr0.b bVar = yr0.b.f74869a;
                String string2 = map.toString();
                kotlin.jvm.internal.i.e(string2, "params.toString()");
                bVar.a("reportPerformanceStat", string2);
                this.f33037a = false;
                f33033f = "";
                f33034g = 0L;
                f33035h = 0L;
                this.f33039c = 0L;
            }
        }
    }

    public final void j(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40944588")) {
            iSurgeon.surgeon$dispatch("-40944588", new Object[]{this, Long.valueOf(j12)});
        } else if (this.f33039c == 0 && this.f33037a) {
            this.f33039c = j12;
        }
    }
}
