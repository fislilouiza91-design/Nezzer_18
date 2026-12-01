package com.aliexpress.android.aeflash.health;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import androidx.fragment.app.g0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.hardware.HardWareInfo;
import com.aliexpress.android.aeflash.health.tools.HealthAbUtils;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.android.health.manager.HealthManager;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.app.BaseApplication;
import com.taobao.android.tcrash.utils.MemoryTracker;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HealthWatcher implements Application.ActivityLifecycleCallbacks, BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long A;
    public static int C;
    public static long D;

    @Nullable
    public static String E;

    @Nullable
    public static String F;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static boolean p;
    public static boolean q;
    public static boolean r;
    public static int s;
    public static boolean u;
    public static long v;
    public static boolean w;
    public static boolean x;
    public static boolean y;
    public static boolean z;

    @NotNull
    public static final HealthWatcher a = new HealthWatcher();

    @NotNull
    public static final ArrayList e = new ArrayList();
    public static boolean f = true;
    public static int k = 100;
    public static boolean l = true;
    public static boolean t = true;
    public static long B = System.currentTimeMillis();

    @NotNull
    public static final kotlin.e G = kotlin.f.b(HealthWatcher$singleThreadExecutor$2.INSTANCE);

    @NotNull
    public static final kotlin.e H = kotlin.f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$sharedPreferences$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m163invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1107812187") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1107812187", new Object[]{this}) : com.aidc.immortal.a.a.getSharedPreferences("safemode_native", 0);
        }
    });

    @NotNull
    public static final kotlin.e I = kotlin.f.b(new kv1.a<HardWareInfo>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$hardwareInfo$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final HardWareInfo m162invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2108011927") ? (HardWareInfo) iSurgeon.surgeon$dispatch("2108011927", new Object[]{this}) : new HardWareInfo();
        }
    });

    @NotNull
    public static final kotlin.e J = kotlin.f.b(new kv1.a<Boolean>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$binderOptimize$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m160invoke() {
            SharedPreferences sharedPreferences;
            boolean zEquals = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "277553006")) {
                return (Boolean) iSurgeon.surgeon$dispatch("277553006", new Object[]{this});
            }
            try {
                AEApp aEApp = com.aidc.immortal.a.a;
                String string = null;
                if (aEApp != null && (sharedPreferences = aEApp.getSharedPreferences("ae_enable_startup_optimize_sp", 0)) != null) {
                    string = sharedPreferences.getString("is_broadcast_receiver_optimize", "false");
                }
                zEquals = "true".equals(string);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            return Boolean.valueOf(zEquals);
        }
    });

    @NotNull
    public static final com.aliexpress.android.aeflash.health.a K = new com.aliexpress.android.aeflash.health.a();

    @NotNull
    public static final LinkedHashMap L = new LinkedHashMap();

    @NotNull
    public static final ConcurrentHashMap<String, q> M = new ConcurrentHashMap<>(3);

    @NotNull
    public static final ArrayList N = new ArrayList();

    @NotNull
    public static final c O = new c();

    @NotNull
    public static final kotlin.e P = kotlin.f.b(new kv1.a<HealthWatcher$framesReportListener$2.a>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$framesReportListener$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, float f, long j, int i, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i2, long j9, int i3, long j11, int i4, long j12, int i5, long j13, int i6, long j14, int i7, long j15, long j16, long j17, long j18, boolean z, long j19, @NotNull ArrayList arrayList, @NotNull ArrayList arrayList2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1857714223")) {
                    iSurgeon.surgeon$dispatch("-1857714223", new Object[]{this, str, str2, str3, Float.valueOf(f), Long.valueOf(j), Integer.valueOf(i), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i2), Long.valueOf(j9), Integer.valueOf(i3), Long.valueOf(j11), Integer.valueOf(i4), Long.valueOf(j12), Integer.valueOf(i5), Long.valueOf(j13), Integer.valueOf(i6), Long.valueOf(j14), Integer.valueOf(i7), Long.valueOf(j15), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), Boolean.valueOf(z), Long.valueOf(j19), arrayList, arrayList2});
                } else if (HealthWatcher.b && HealthWatcher.m) {
                    HealthWatcher.a.q().execute(new HealthWatcher.HealthFramesRunnable(str, str2, str3, f, j, i, j2, j3, j4, j5, j6, j7, j8, i2, j9, i3, j11, i4, j12, i5, j13, i6, j14, i7, j15, j16, j17, j18, z, j19, arrayList, arrayList2));
                }
            }
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m161invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-248218707") ? (a) iSurgeon.surgeon$dispatch("-248218707", new Object[]{this}) : new a();
        }
    });

    public static final class HealthFramesRunnable extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long A;
        public final long B;
        public final boolean C;
        public final long D;

        @NotNull
        public final ArrayList E;

        @NotNull
        public final ArrayList F;

        @NotNull
        public final String b;

        @NotNull
        public final String c;
        public final float d;
        public final long e;
        public final int f;
        public final long g;
        public final long h;
        public final long i;
        public final long j;
        public final long k;
        public final long l;
        public final long m;
        public final int n;
        public final long o;
        public final int p;
        public final long q;
        public final int r;
        public final long s;
        public final int t;
        public final long u;
        public final int v;
        public final long w;
        public final int x;
        public final long y;
        public final long z;

        public HealthFramesRunnable(@NotNull String str, @NotNull String str2, @NotNull String str3, float f, long j, int i, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i2, long j9, int i3, long j11, int i4, long j12, int i5, long j13, int i6, long j14, int i7, long j15, long j16, long j17, long j18, boolean z, long j19, @NotNull ArrayList arrayList, @NotNull ArrayList arrayList2) {
            super(str);
            this.b = str2;
            this.c = str3;
            this.d = f;
            this.e = j;
            this.f = i;
            this.g = j2;
            this.h = j3;
            this.i = j4;
            this.j = j5;
            this.k = j6;
            this.l = j7;
            this.m = j8;
            this.n = i2;
            this.o = j9;
            this.p = i3;
            this.q = j11;
            this.r = i4;
            this.s = j12;
            this.t = i5;
            this.u = j13;
            this.v = i6;
            this.w = j14;
            this.x = i7;
            this.y = j15;
            this.z = j16;
            this.A = j17;
            this.B = j18;
            this.C = z;
            this.D = j19;
            this.E = arrayList;
            this.F = arrayList2;
        }

        @Override // com.aliexpress.android.aeflash.health.HealthWatcher.b
        @NotNull
        public final Map<String, String> a() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i11;
            long j = this.z;
            float f = this.d;
            long j2 = this.q;
            long j3 = this.g;
            long j4 = this.u;
            int i12 = this.f;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1138444927")) {
                return (Map) iSurgeon.surgeon$dispatch("-1138444927", new Object[]{this});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            try {
                List activities = BaseApplication.getActivities();
                Activity topActivity = BaseApplication.getTopActivity();
                linkedHashMap.put("page_top", topActivity == null ? "NULL" : topActivity.getClass().getName());
                linkedHashMap.put("page_count", String.valueOf(activities.size()));
                if (HealthWatcher.f) {
                    List list = activities;
                    ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
                    for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                        arrayList.add(((Activity) it.next()).getClass().getName());
                    }
                    linkedHashMap.put("page_list", kotlin.collections.y.N(arrayList, "|", (String) null, (String) null, (kv1.l) null, 62));
                }
                kotlin.l lVar = kotlin.l.a;
                kotlin.jvm.internal.i.e(baseInitApplication, "app");
                p.b(baseInitApplication, linkedHashMap);
                linkedHashMap.put("page_stop", this.b);
                linkedHashMap.put("page_url", com.aliexpress.android.aeflash.health.tools.b.a.a(this.c));
                linkedHashMap.put("refresh_rate", String.valueOf((int) f));
                linkedHashMap.put("page_start", String.valueOf(this.e));
                linkedHashMap.put("fm_count", String.valueOf(i12));
                linkedHashMap.put("fm_ms", String.valueOf(j3));
                linkedHashMap.put("fm_jank_ms", String.valueOf(this.h));
                linkedHashMap.put("fm_layout_measure_ms", String.valueOf(this.i));
                linkedHashMap.put("fm_draw_ms", String.valueOf(this.j));
                linkedHashMap.put("fm_input_handling_ms", String.valueOf(this.k));
                linkedHashMap.put("fm_animation_ms", String.valueOf(this.l));
                linkedHashMap.put("fm_unknown_ms", String.valueOf(this.m));
                double dMax = 1000.0d / ((double) Math.max(f, 60.0f));
                int i13 = this.p;
                if (i13 > 0) {
                    linkedHashMap.put("fm_input_jank_ms", String.valueOf(this.o));
                    linkedHashMap.put("fm_input_count", String.valueOf(i13));
                    linkedHashMap.put("fm_input_ms", String.valueOf(j2));
                    linkedHashMap.put("fm_input_frozen_count", String.valueOf(this.r));
                    linkedHashMap.put("fm_input_frozen_ms", String.valueOf(this.s));
                    double d = j2 / ((double) i13);
                    linkedHashMap.put("frame_input_avg", String.valueOf(Math.max(d, dMax)));
                    linkedHashMap.put("frame_input_avg_60", String.valueOf(Math.max(d, 16.6666667d)));
                    long j5 = this.B;
                    if (j5 >= 0) {
                        linkedHashMap.put("first_input_time", String.valueOf(j5));
                    }
                }
                int i14 = this.t;
                if (i14 > 0) {
                    linkedHashMap.put("fm_scroll_count", String.valueOf(i14));
                    linkedHashMap.put("fm_scroll_ms", String.valueOf(j4));
                    linkedHashMap.put("fm_scroll_jank_count", String.valueOf(this.v));
                    linkedHashMap.put("fm_scroll_jank_ms", String.valueOf(this.w));
                    linkedHashMap.put("fm_scroll_frozen_count", String.valueOf(this.x));
                    linkedHashMap.put("fm_scroll_frozen_ms", String.valueOf(this.y));
                    linkedHashMap.put("fm_scroll_hitch_ms", String.valueOf(j));
                    double d2 = j4;
                    linkedHashMap.put("fm_scroll_hitch_rate", String.valueOf((int) ((j / d2) * ((double) 1000.0f))));
                    double d3 = d2 / ((double) i14);
                    linkedHashMap.put("frame_scroll_avg", String.valueOf(Math.max(d3, dMax)));
                    linkedHashMap.put("frame_scroll_avg_60", String.valueOf(Math.max(d3, 16.6666667d)));
                    long j6 = this.A;
                    if (j6 >= 0) {
                        linkedHashMap.put("first_scroll_time", String.valueOf(j6));
                    }
                }
                linkedHashMap.put("page_duration", String.valueOf(this.D));
                double d4 = i12;
                double d5 = j3 / d4;
                linkedHashMap.put("frame_avg", String.valueOf(Math.max(d5, dMax)));
                linkedHashMap.put("frame_avg_60", String.valueOf(Math.max(d5, 16.6666667d)));
                ArrayList arrayList2 = this.E;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Long.valueOf(((Number) it2.next()).longValue() >> 20));
                }
                boolean z = HealthWatcher.n;
                String strN = InitSecurityBridge.BLANK_STRING;
                linkedHashMap.put("frames", z ? kotlin.collections.y.N(arrayList3, "|", (String) null, (String) null, (kv1.l) null, 62) : InitSecurityBridge.BLANK_STRING);
                boolean z2 = HealthWatcher.o;
                ArrayList arrayList4 = this.F;
                linkedHashMap.put("frames_jank", z2 ? kotlin.collections.y.N(arrayList4, "|", (String) null, (String) null, new kv1.l<gv.f, CharSequence>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$HealthFramesRunnable$buildTrackMap$1$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final CharSequence invoke(@NotNull gv.f fVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1348718127")) {
                            return (CharSequence) iSurgeon2.surgeon$dispatch("-1348718127", new Object[]{this, fVar});
                        }
                        kotlin.jvm.internal.i.f(fVar, "it");
                        return fVar.f();
                    }
                }, 30) : InitSecurityBridge.BLANK_STRING);
                linkedHashMap.put("frames_jank_20", HealthWatcher.p ? kotlin.collections.y.N(kotlin.collections.y.f0(arrayList4, 20), "|", (String) null, (String) null, new kv1.l<gv.f, CharSequence>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$HealthFramesRunnable$buildTrackMap$1$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final CharSequence invoke(@NotNull gv.f fVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "2012894832")) {
                            return (CharSequence) iSurgeon2.surgeon$dispatch("2012894832", new Object[]{this, fVar});
                        }
                        kotlin.jvm.internal.i.f(fVar, "it");
                        return fVar.f();
                    }
                }, 30) : InitSecurityBridge.BLANK_STRING);
                if (HealthWatcher.q) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : arrayList4) {
                        if (((gv.f) obj).b() > 700000000) {
                            arrayList5.add(obj);
                        }
                    }
                    strN = kotlin.collections.y.N(arrayList5, "|", (String) null, (String) null, new kv1.l<gv.f, CharSequence>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$HealthFramesRunnable$buildTrackMap$1$5
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @NotNull
                        public final CharSequence invoke(@NotNull gv.f fVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "146186158")) {
                                return (CharSequence) iSurgeon2.surgeon$dispatch("146186158", new Object[]{this, fVar});
                            }
                            kotlin.jvm.internal.i.f(fVar, "it");
                            return fVar.f();
                        }
                    }, 30);
                }
                linkedHashMap.put("frames_frozen", strN);
                if (arrayList3.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it3 = arrayList3.iterator();
                    i = 0;
                    while (it3.hasNext()) {
                        if (((Number) it3.next()).longValue() <= 16 && (i = i + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm16", String.valueOf(i));
                if (arrayList3.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it4 = arrayList3.iterator();
                    i2 = 0;
                    while (it4.hasNext()) {
                        long jLongValue = ((Number) it4.next()).longValue();
                        if (17 <= jLongValue && jLongValue <= 24 && (i2 = i2 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm24", String.valueOf(i2));
                if (arrayList3.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it5 = arrayList3.iterator();
                    i3 = 0;
                    while (it5.hasNext()) {
                        long jLongValue2 = ((Number) it5.next()).longValue();
                        if (25 <= jLongValue2 && jLongValue2 <= 33 && (i3 = i3 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm33", String.valueOf(i3));
                if (arrayList3.isEmpty()) {
                    i4 = 0;
                } else {
                    Iterator it6 = arrayList3.iterator();
                    i4 = 0;
                    while (it6.hasNext()) {
                        long jLongValue3 = ((Number) it6.next()).longValue();
                        if (34 <= jLongValue3 && jLongValue3 <= 50 && (i4 = i4 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm50", String.valueOf(i4));
                if (arrayList3.isEmpty()) {
                    i5 = 0;
                } else {
                    Iterator it7 = arrayList3.iterator();
                    i5 = 0;
                    while (it7.hasNext()) {
                        long jLongValue4 = ((Number) it7.next()).longValue();
                        if (51 <= jLongValue4 && jLongValue4 <= 66 && (i5 = i5 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm66", String.valueOf(i5));
                if (arrayList3.isEmpty()) {
                    i6 = 0;
                } else {
                    Iterator it8 = arrayList3.iterator();
                    i6 = 0;
                    while (it8.hasNext()) {
                        long jLongValue5 = ((Number) it8.next()).longValue();
                        if (67 <= jLongValue5 && jLongValue5 <= 100 && (i6 = i6 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm100", String.valueOf(i6));
                if (arrayList3.isEmpty()) {
                    i7 = 0;
                } else {
                    Iterator it9 = arrayList3.iterator();
                    i7 = 0;
                    while (it9.hasNext()) {
                        long jLongValue6 = ((Number) it9.next()).longValue();
                        if (101 <= jLongValue6 && jLongValue6 <= 200 && (i7 = i7 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm200", String.valueOf(i7));
                if (arrayList3.isEmpty()) {
                    i8 = 0;
                } else {
                    Iterator it10 = arrayList3.iterator();
                    i8 = 0;
                    while (it10.hasNext()) {
                        long jLongValue7 = ((Number) it10.next()).longValue();
                        if (201 <= jLongValue7 && jLongValue7 <= 500 && (i8 = i8 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm500", String.valueOf(i8));
                if (arrayList3.isEmpty()) {
                    i9 = 0;
                } else {
                    Iterator it11 = arrayList3.iterator();
                    i9 = 0;
                    while (it11.hasNext()) {
                        if (((Number) it11.next()).longValue() > 500 && (i9 = i9 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                }
                linkedHashMap.put("fm500_", String.valueOf(i9));
                int size = arrayList4.size();
                if (arrayList4.isEmpty()) {
                    i11 = 0;
                } else {
                    Iterator it12 = arrayList4.iterator();
                    int i15 = 0;
                    while (it12.hasNext()) {
                        if (((gv.f) it12.next()).b() > 700000000 && (i15 = i15 + 1) < 0) {
                            kotlin.collections.r.k();
                            throw null;
                        }
                    }
                    i11 = i15;
                }
                linkedHashMap.put("fm_jank_count", String.valueOf(size));
                linkedHashMap.put("fm_frozen_count", String.valueOf(i11));
                linkedHashMap.put("fm_input_jank_count", String.valueOf(this.n));
                linkedHashMap.put("page_slow", ((double) arrayList4.size()) > 0.5d * d4 ? "1" : "0");
                linkedHashMap.put("page_frozen", ((double) i11) > d4 * 0.001d ? "1" : "0");
                if (HealthWatcher.t) {
                    linkedHashMap.put("cpu_count", String.valueOf(HealthWatcher.f().d()));
                    linkedHashMap.put("cpu_brand", HealthWatcher.f().b());
                    linkedHashMap.put("cpu_name", HealthWatcher.f().e());
                    if (!TextUtils.isEmpty(HealthWatcher.f().k()) && !TextUtils.isEmpty(HealthWatcher.f().j())) {
                        linkedHashMap.put("soc_model", HealthWatcher.f().k());
                        linkedHashMap.put("soc_manuf", HealthWatcher.f().j());
                    }
                    linkedHashMap.put("dp_density", String.valueOf(HealthWatcher.f().g()));
                    linkedHashMap.put("dp_width", String.valueOf(HealthWatcher.f().i()));
                    linkedHashMap.put("dp_height", String.valueOf(HealthWatcher.f().h()));
                }
                if (HealthWatcher.w) {
                    linkedHashMap.put("cpu_temp", String.valueOf(HealthWatcher.f().f()));
                    HardWareInfo.a aVarA = HealthWatcher.f().a();
                    linkedHashMap.put("bat_temp", String.valueOf(aVarA.b()));
                    linkedHashMap.put("bat_level", String.valueOf(aVarA.a()));
                }
                linkedHashMap.put("scroll_opt", String.valueOf(HealthWatcher.s));
                linkedHashMap.put("binder_opt", String.valueOf(HealthWatcher.e()));
                linkedHashMap.put("first_frame", String.valueOf(kotlin.collections.y.I(arrayList3)));
                linkedHashMap.put("frames_0-50", kotlin.collections.y.N(kotlin.collections.y.f0(arrayList3, 50), "|", (String) null, (String) null, (kv1.l) null, 62));
                linkedHashMap.put("page_cold", String.valueOf(this.C));
                HealthAbUtils healthAbUtils = HealthAbUtils.a;
                linkedHashMap.put("home_opt", String.valueOf(healthAbUtils.b()));
                linkedHashMap.put("rcmd_opt", String.valueOf(healthAbUtils.c()));
                Result.constructor-impl(kotlin.l.a);
                return linkedHashMap;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return linkedHashMap;
            }
        }
    }

    public static final class a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String b;

        @Nullable
        public final Map<String, String> c;

        public a(String str) {
            super(str);
            this.b = str;
            this.c = null;
        }

        public static void c(LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2079046951")) {
                iSurgeon.surgeon$dispatch("2079046951", new Object[]{linkedHashMap});
            } else {
                ToastUtil.b(com.aidc.immortal.a.a, 1, kotlin.jvm.internal.i.l(" 页面增长内存过高，联系@沂风-sky", (String) linkedHashMap.get("page_stop")));
            }
        }

        @Override // com.aliexpress.android.aeflash.health.HealthWatcher.b
        @NotNull
        public final Map<String, String> a() {
            String string;
            int iIntValue = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1719514171")) {
                return (Map) iSurgeon.surgeon$dispatch("1719514171", new Object[]{this});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            try {
                linkedHashMap.put("scene", (g0.b(baseInitApplication) && baseInitApplication.isApplicationForground()) ? "fg" : "bg");
                linkedHashMap.put("stay_time", String.valueOf(System.currentTimeMillis() - HealthWatcher.B));
                kotlin.jvm.internal.i.e(baseInitApplication, "app");
                p.b(baseInitApplication, linkedHashMap);
                String str = "0";
                if (Build.VERSION.SDK_INT >= 23) {
                    String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
                    kotlin.jvm.internal.i.e(runtimeStat, "getRuntimeStat(\"art.gc.gc-count\")");
                    linkedHashMap.put("gc", runtimeStat);
                    String runtimeStat2 = Debug.getRuntimeStat("art.gc.blocking-gc-count");
                    kotlin.jvm.internal.i.e(runtimeStat2, "getRuntimeStat(\"art.gc.blocking-gc-count\")");
                    linkedHashMap.put("block_gc", runtimeStat2);
                    String runtimeStat3 = Debug.getRuntimeStat("art.gc.blocking-gc-time");
                    kotlin.jvm.internal.i.e(runtimeStat3, "getRuntimeStat(\"art.gc.blocking-gc-time\")");
                    linkedHashMap.put("block_gc_time", runtimeStat3);
                    String runtimeStat4 = Debug.getRuntimeStat("art.gc.bytes-allocated");
                    if (runtimeStat4 == null || (string = Long.valueOf(Long.parseLong(runtimeStat4) >> 10).toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("art_size", string);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Map<String, String> mapF = f(MemoryTracker.getMemoryInfo(baseInitApplication));
                if (mapF != null) {
                    linkedHashMap2.putAll(mapF);
                    kotlin.l lVar = kotlin.l.a;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                Map<String, String> mapA = InstrumentAPI.support(iSurgeon2, "-1850092139") ? (Map) iSurgeon2.surgeon$dispatch("-1850092139", new Object[]{this}) : z.a();
                if (mapA != null) {
                    linkedHashMap2.putAll(mapA);
                    kotlin.l lVar2 = kotlin.l.a;
                }
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    if (entry.getValue() != null) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        kotlin.jvm.internal.i.c(value);
                        linkedHashMap.put(key, value);
                    }
                }
                String str2 = (String) linkedHashMap2.get("VmRSS");
                String strP = str2 == null ? null : kotlin.text.t.p(kotlin.text.t.p(str2, "kB", InitSecurityBridge.BLANK_STRING), "KB", InitSecurityBridge.BLANK_STRING);
                if (strP != null) {
                    str = strP;
                }
                linkedHashMap.put("app_mem", str);
                HealthManager.a.k(strP == null ? 0 : Integer.parseInt(strP));
                if ("onPageEnd".equals(this.b)) {
                    d(linkedHashMap, strP);
                }
                List activities = BaseApplication.getActivities();
                Activity topActivity = BaseApplication.getTopActivity();
                linkedHashMap.put("page_top", topActivity == null ? "NULL" : topActivity.getClass().getName());
                linkedHashMap.put("page_count", String.valueOf(activities.size()));
                if (HealthWatcher.f) {
                    List list = activities;
                    ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Activity) it.next()).getClass().getName());
                    }
                    linkedHashMap.put("page_list", kotlin.collections.y.N(arrayList, "|", (String) null, (String) null, (kv1.l) null, 62));
                }
                kotlin.l lVar3 = kotlin.l.a;
                if (HealthWatcher.g) {
                    ConcurrentHashMap<String, q> concurrentHashMap = HealthWatcher.M;
                    ArrayList arrayList2 = new ArrayList(concurrentHashMap.size());
                    for (Map.Entry<String, q> entry2 : concurrentHashMap.entrySet()) {
                        arrayList2.add(entry2.getKey() + '.' + entry2.getValue().getMaxSize() + '.' + entry2.getValue().getCacheSize());
                    }
                    linkedHashMap.put("cache_map", kotlin.collections.y.N(arrayList2, "|", (String) null, (String) null, (kv1.l) null, 62));
                    ArrayList arrayList3 = new ArrayList(concurrentHashMap.size());
                    Iterator<Map.Entry<String, q>> it2 = concurrentHashMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(Integer.valueOf(it2.next().getValue().getCacheSize()));
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        iIntValue += ((Number) it3.next()).intValue();
                    }
                    linkedHashMap.put("cache_size", String.valueOf(iIntValue));
                }
                if (HealthWatcher.j) {
                    linkedHashMap.put("fd_size", String.valueOf(e()));
                }
                if (HealthWatcher.t) {
                    linkedHashMap.put("cpu_count", String.valueOf(HealthWatcher.f().d()));
                    linkedHashMap.put("cpu_brand", HealthWatcher.f().b());
                    linkedHashMap.put("cpu_name", HealthWatcher.f().e());
                    if (!TextUtils.isEmpty(HealthWatcher.f().k()) && !TextUtils.isEmpty(HealthWatcher.f().j())) {
                        linkedHashMap.put("soc_model", HealthWatcher.f().k());
                        linkedHashMap.put("soc_manuf", HealthWatcher.f().j());
                    }
                    linkedHashMap.put("dp_density", String.valueOf(HealthWatcher.f().g()));
                    linkedHashMap.put("dp_width", String.valueOf(HealthWatcher.f().i()));
                    linkedHashMap.put("dp_height", String.valueOf(HealthWatcher.f().h()));
                    if (HealthWatcher.u) {
                        HealthWatcher.f().p();
                        long j = HealthWatcher.v;
                        if (j > 0) {
                            linkedHashMap.put("store_grow", String.valueOf(j - HealthWatcher.f().l()));
                        }
                        HealthWatcher.v = HealthWatcher.f().l();
                    }
                    linkedHashMap.put("store_total", String.valueOf(HealthWatcher.f().m()));
                    linkedHashMap.put("store_free", String.valueOf(HealthWatcher.f().l()));
                    HealthManager.a.i(HealthWatcher.f().l());
                }
                if (HealthWatcher.w) {
                    Float f = HealthWatcher.f().f();
                    linkedHashMap.put("cpu_temp", String.valueOf(f));
                    if (f != null) {
                        HealthManager.a.h(f.floatValue());
                    }
                    HardWareInfo.a aVarA = HealthWatcher.f().a();
                    linkedHashMap.put("bat_temp", String.valueOf(aVarA.b()));
                    linkedHashMap.put("bat_level", String.valueOf(aVarA.a()));
                    HealthManager healthManager = HealthManager.a;
                    healthManager.g(aVarA.b(), aVarA.a());
                    float fN = HealthWatcher.f().n();
                    linkedHashMap.put("thermal_st", String.valueOf(fN));
                    healthManager.j(fN);
                }
                linkedHashMap.put("scroll_opt", String.valueOf(HealthWatcher.s));
                linkedHashMap.put("home_opt", String.valueOf(HealthAbUtils.a.b()));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            Map<String, String> map = this.c;
            if (map != null) {
                linkedHashMap.putAll(map);
                kotlin.l lVar4 = kotlin.l.a;
            }
            return linkedHashMap;
        }

        public final void d(LinkedHashMap linkedHashMap, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1482234")) {
                iSurgeon.surgeon$dispatch("-1482234", new Object[]{this, str, linkedHashMap});
                return;
            }
            if (str == null || !TextUtils.isDigitsOnly(str)) {
                return;
            }
            int i = Integer.parseInt(str);
            int i2 = i - HealthWatcher.C;
            linkedHashMap.put("page_grow", String.valueOf(i2));
            HealthWatcher.C = i;
            if (!HealthWatcher.z || Math.abs(i2) <= 204800) {
                return;
            }
            kotlin.jvm.internal.i.l(str, "page memory grow too much !!! ");
            if (Math.abs(i2) > 1024000) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.android.abtest.v2.d(linkedHashMap, 1));
            }
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-335137661")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-335137661", new Object[]{this})).intValue();
            }
            try {
                File[] fileArrListFiles = new File("/proc/" + Process.myPid() + "/fd").listFiles();
                if (fileArrListFiles != null) {
                    return fileArrListFiles.length;
                }
                Result.constructor-impl(kotlin.l.a);
                return 0;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final Map<String, String> f(Debug.MemoryInfo memoryInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-829381557")) {
                return (Map) iSurgeon.surgeon$dispatch("-829381557", new Object[]{this, memoryInfo});
            }
            if (memoryInfo != null) {
                return i0.k(new Pair[]{new Pair("totalPss", String.valueOf(memoryInfo.getTotalPss() >> 10)), new Pair("dalvikPss", String.valueOf(memoryInfo.dalvikPss >> 10)), new Pair("nativePss", String.valueOf(memoryInfo.nativePss >> 10))});
            }
            return null;
        }

        public a(@NotNull String str, @Nullable Map<String, String> map) {
            super(str);
            this.b = str;
            this.c = map;
        }
    }

    public static abstract class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public b(@NotNull String str) {
            this.a = str;
        }

        @NotNull
        public abstract Map<String, String> a();

        public final void b(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-160585378")) {
                iSurgeon.surgeon$dispatch("-160585378", new Object[]{this, str, map});
                return;
            }
            map.putAll(HealthWatcher.L);
            ke.i.u(str, map);
            if (HealthWatcher.z) {
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(entry.getKey() + '=' + entry.getValue());
                }
                kotlin.collections.y.N(arrayList, ",", (String) null, (String) null, (kv1.l) null, 62);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "854898237")) {
                iSurgeon.surgeon$dispatch("854898237", new Object[]{this});
                return;
            }
            ArrayList arrayList = HealthWatcher.e;
            String str = this.a;
            if (arrayList.contains(str)) {
                return;
            }
            try {
                b(kotlin.jvm.internal.i.l(str, "PerfHealth_"), a());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final class c implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(@Nullable String str, @Nullable Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1392188362")) {
                iSurgeon.surgeon$dispatch("1392188362", new Object[]{this, str, map});
            } else if ("health_watcher_android".equals(str)) {
                HealthWatcher.a.o(OrangeConfig.getInstance().getConfigs("health_watcher_android"));
                OrangeConfig.getInstance().unregisterListener(new String[]{"health_watcher_android"}, this);
            }
        }
    }

    public static void a(Map map) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455537780")) {
            iSurgeon.surgeon$dispatch("1455537780", new Object[]{map});
            return;
        }
        SharedPreferences sharedPreferencesP = a.p();
        if (sharedPreferencesP == null || (editorEdit = sharedPreferencesP.edit()) == null || (editorPutString = editorEdit.putString("health_watcher_config", JSON.toJSONString(map))) == null) {
            return;
        }
        editorPutString.commit();
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810033618")) {
            iSurgeon.surgeon$dispatch("-1810033618", new Object[0]);
        } else if (r) {
            HealthAbUtils.a.g();
        }
    }

    public static void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84236929")) {
            iSurgeon.surgeon$dispatch("-84236929", new Object[]{str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$pageUrl");
        try {
            SharedPreferences sharedPreferencesP = a.p();
            Boolean boolValueOf = null;
            SharedPreferences.Editor editorEdit = sharedPreferencesP == null ? null : sharedPreferencesP.edit();
            if (editorEdit != null) {
                editorEdit.putString("last_page_url", str);
            }
            if (editorEdit != null) {
                boolValueOf = Boolean.valueOf(editorEdit.commit());
            }
            Result.constructor-impl(boolValueOf);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864482653")) {
            iSurgeon.surgeon$dispatch("-864482653", new Object[]{str});
            return;
        }
        try {
            SharedPreferences sharedPreferencesP = a.p();
            Boolean boolValueOf = null;
            SharedPreferences.Editor editorEdit = sharedPreferencesP == null ? null : sharedPreferencesP.edit();
            if (editorEdit != null) {
                editorEdit.putString("last_launch", str);
            }
            if (editorEdit != null) {
                boolValueOf = Boolean.valueOf(editorEdit.commit());
            }
            Result.constructor-impl(boolValueOf);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831061397") ? ((Boolean) iSurgeon.surgeon$dispatch("-831061397", new Object[]{a})).booleanValue() : ((Boolean) J.getValue()).booleanValue();
    }

    public static final HardWareInfo f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2090997709") ? (HardWareInfo) iSurgeon.surgeon$dispatch("2090997709", new Object[]{a}) : (HardWareInfo) I.getValue();
    }

    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137229978")) {
            iSurgeon.surgeon$dispatch("2137229978", new Object[]{this});
            return;
        }
        if (y) {
            return;
        }
        y = true;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorQ = q();
        a aVar = new a("second_10");
        long j2 = 10000 - A;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        scheduledThreadPoolExecutorQ.schedule(aVar, j2, timeUnit);
        q().schedule(new a("second_30"), 30000 - A, timeUnit);
        q().schedule(new a("minute_1"), 60000 - A, timeUnit);
        q().schedule(new a("minute_2"), 120000 - A, timeUnit);
        q().schedule(new a("minute_3"), 180000 - A, timeUnit);
        q().schedule(new a("minute_5"), 300000 - A, timeUnit);
        q().schedule(new a("minute_10"), 600000 - A, timeUnit);
        q().schedule(new a("minute_20"), 1200000 - A, timeUnit);
        q().schedule(new a("minute_30"), 1800000 - A, timeUnit);
        q().schedule(new a("hour_1"), 3600000 - A, timeUnit);
        q().schedule(new a("hour_2"), 7200000 - A, timeUnit);
        q().schedule(new a("hour_3"), 10800000 - A, timeUnit);
        q().schedule(new a("hour_6"), 21600000 - A, timeUnit);
        q().schedule(new a("hour_12"), 43200000 - A, timeUnit);
        q().schedule(new a("hour_18"), 64800000 - A, timeUnit);
        q().schedule(new a("day_1"), 86400000 - A, timeUnit);
        q().execute(new a("start"));
    }

    public final void o(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889081877")) {
            iSurgeon.surgeon$dispatch("1889081877", new Object[]{this, map});
            return;
        }
        if (map == null) {
            return;
        }
        try {
            b = "true".equals(map.get("enable"));
            c = "true".equals(map.get("enableCrashReport"));
            d = "true".equals(map.get("enableExitInfo"));
            String str = map.get("pageListEnable");
            f = str == null ? true : str.equals("true");
            String str2 = map.get("blackList");
            if (str2 != null) {
                e.addAll(kotlin.text.w.M(str2, new String[]{","}, 0, 6));
            }
            K.a(map);
            g = "true".equals(map.get("enableMemoryClear"));
            h = "true".equals(map.get("enablePageUrl"));
            i = "true".equals(map.get("enableCrashPageUrl"));
            j = "true".equals(map.get("enableFdSize"));
            String str3 = map.get("pageEndSampl");
            k = str3 == null ? 100 : Integer.parseInt(str3);
            l = com.aliexpress.android.aeflash.health.tools.a.a.a(k);
            m = "true".equals(map.get("enableFW"));
            String str4 = map.get("framesAll");
            Boolean boolValueOf = null;
            Boolean boolValueOf2 = str4 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str4));
            n = boolValueOf2 == null ? n : boolValueOf2.booleanValue();
            String str5 = map.get("framesJank");
            Boolean boolValueOf3 = str5 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str5));
            o = boolValueOf3 == null ? o : boolValueOf3.booleanValue();
            String str6 = map.get("framesJank20");
            Boolean boolValueOf4 = str6 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str6));
            p = boolValueOf4 == null ? p : boolValueOf4.booleanValue();
            String str7 = map.get("framesFrozen");
            Boolean boolValueOf5 = str7 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str7));
            q = boolValueOf5 == null ? q : boolValueOf5.booleanValue();
            String str8 = map.get("hardwareInfo");
            Boolean boolValueOf6 = str8 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str8));
            t = boolValueOf6 == null ? t : boolValueOf6.booleanValue();
            String str9 = map.get("storeInfoRefresh");
            Boolean boolValueOf7 = str9 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str9));
            u = boolValueOf7 == null ? u : boolValueOf7.booleanValue();
            String str10 = map.get("temperature");
            Boolean boolValueOf8 = str10 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str10));
            w = boolValueOf8 == null ? w : boolValueOf8.booleanValue();
            String str11 = map.get("perfLevelEnable");
            Boolean boolValueOf9 = str11 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str11));
            x = boolValueOf9 == null ? x : boolValueOf9.booleanValue();
            HealthManager.a.a(map);
            String str12 = map.get("scrollOpt");
            if (str12 != null) {
                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str12));
            }
            r = boolValueOf == null ? r : boolValueOf.booleanValue();
            a.q().execute(new androidx.appcompat.widget.l(map, 1));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183671912")) {
            iSurgeon.surgeon$dispatch("-183671912", new Object[]{this, activity, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        if (b && !y) {
            A();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904086635")) {
            iSurgeon.surgeon$dispatch("1904086635", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627388252")) {
            iSurgeon.surgeon$dispatch("627388252", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880665005")) {
            iSurgeon.surgeon$dispatch("1880665005", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62309137")) {
            iSurgeon.surgeon$dispatch("-62309137", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            kotlin.jvm.internal.i.f(bundle, "outState");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066409027")) {
            iSurgeon.surgeon$dispatch("1066409027", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        if (b && i) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) activity.getClass().getName());
            sb.append(':');
            Intent intent = activity.getIntent();
            sb.append((Object) (intent == null ? null : intent.getDataString()));
            String string = sb.toString();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1820661883")) {
                iSurgeon2.surgeon$dispatch("-1820661883", new Object[]{this, string});
            } else {
                q().execute(new androidx.appcompat.widget.m(string, 2));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intent intent;
        String dataString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857577591")) {
            iSurgeon.surgeon$dispatch("857577591", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        if (b && l) {
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("page_stop", activity.getClass().getName())});
            if (h && (intent = activity.getIntent()) != null && (dataString = intent.getDataString()) != null) {
            }
            q().execute(new a("onPageEnd", linkedHashMapK));
        }
    }

    public final void onApplicationEnterBackground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780224430")) {
            iSurgeon.surgeon$dispatch("780224430", new Object[]{this, application});
        } else if (b) {
            D = System.currentTimeMillis();
            q().execute(new a("onBackground"));
            q().execute(new s());
            K.c();
        }
    }

    public final void onApplicationEnterForeground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "765008451")) {
            iSurgeon.surgeon$dispatch("765008451", new Object[]{this, application});
            return;
        }
        K.d();
        if (b && D > 0) {
            q().execute(new a("onForeground", com.alibaba.global.payment.cards.d.a("bg_life", String.valueOf(System.currentTimeMillis() - D))));
        }
    }

    public final SharedPreferences p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1266821571") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1266821571", new Object[]{this}) : (SharedPreferences) H.getValue();
    }

    public final ScheduledThreadPoolExecutor q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1684305874") ? (ScheduledThreadPoolExecutor) iSurgeon.surgeon$dispatch("-1684305874", new Object[]{this}) : (ScheduledThreadPoolExecutor) G.getValue();
    }

    @NotNull
    public final Map<String, String> r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "135239241") ? (Map) iSurgeon.surgeon$dispatch("135239241", new Object[]{this}) : L;
    }

    public final void s(@NotNull Application application, long j2, boolean z2) {
        Object obj;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927896985")) {
            iSurgeon.surgeon$dispatch("927896985", new Object[]{this, application, Long.valueOf(j2), Boolean.valueOf(z2)});
            return;
        }
        if (com.aliexpress.service.utils.u.a(application)) {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("health_watcher_android");
            if (configs == null) {
                configs = y();
            }
            if (configs == null) {
                configs = y();
            }
            o(configs);
            OrangeConfig.getInstance().registerListener(new String[]{"health_watcher_android"}, O, false);
            A = j2 <= 10000 ? j2 : 10000L;
            B = System.currentTimeMillis() - A;
            z = z2;
            fv.a.a.e(z2);
            boolean z3 = b;
            HealthWatcher healthWatcher = a;
            if (z3) {
                kv.f fVar = kv.f.a;
                StartupContext startupContextJ = fVar.j();
                String str2 = "NULL";
                if (startupContextJ != null && (str = startupContextJ.launchSource) != null) {
                    str2 = str;
                }
                LinkedHashMap linkedHashMap = L;
                linkedHashMap.put("start_time", String.valueOf(B));
                linkedHashMap.put("start_delay", String.valueOf(j2));
                linkedHashMap.put("from_service", String.valueOf(fVar.o()));
                linkedHashMap.put("launch_source", str2);
                lv.i iVar = lv.i.a;
                SharedPreferences sharedPreferencesP = p();
                kotlin.jvm.internal.i.e(sharedPreferencesP, "sharedPreferences");
                linkedHashMap.put("multi_process", String.valueOf(iVar.o(sharedPreferencesP)));
                SharedPreferences sharedPreferencesP2 = p();
                kotlin.jvm.internal.i.e(sharedPreferencesP2, "sharedPreferences");
                linkedHashMap.put("ut_multi", String.valueOf(iVar.m(sharedPreferencesP2)));
                linkedHashMap.put("anr_hack", String.valueOf(dv.b.a.d()));
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2066354973")) {
                    iSurgeon2.surgeon$dispatch("2066354973", new Object[]{this, application});
                } else {
                    if (BaseApplication.hasOpenActivity()) {
                        A();
                    }
                    application.registerActivityLifecycleCallbacks(this);
                    if (application instanceof BaseApplication) {
                        ((BaseApplication) application).registerApplicationCallbacks(this);
                    }
                }
                try {
                    if (i) {
                        String string = healthWatcher.p().getString("last_page_url", null);
                        String str3 = "-";
                        if (string == null) {
                            string = "-";
                        }
                        E = string;
                        String string2 = healthWatcher.p().getString("last_launch", null);
                        if (string2 != null) {
                            str3 = string2;
                        }
                        F = str3;
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1820661883")) {
                            iSurgeon3.surgeon$dispatch("-1820661883", new Object[]{healthWatcher, "launch"});
                        } else {
                            healthWatcher.q().execute(new androidx.appcompat.widget.m("launch", 2));
                        }
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "280452843")) {
                            iSurgeon4.surgeon$dispatch("280452843", new Object[]{healthWatcher, str2});
                        } else {
                            healthWatcher.q().execute(new t(str2, 0));
                        }
                    }
                    K.b(healthWatcher.q());
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            try {
                if (c && Build.VERSION.SDK_INT >= 30) {
                    o oVar = new o();
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorQ = healthWatcher.q();
                    SharedPreferences sharedPreferencesP3 = healthWatcher.p();
                    kotlin.jvm.internal.i.e(sharedPreferencesP3, "sharedPreferences");
                    oVar.a(application, scheduledThreadPoolExecutorQ, sharedPreferencesP3, d);
                }
                if (m) {
                    com.aliexpress.android.aeflash.health.rendering.c cVar = new com.aliexpress.android.aeflash.health.rendering.c(z);
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    cVar.c(application, configs, InstrumentAPI.support(iSurgeon5, "-552363721") ? (HealthWatcher$framesReportListener$2.a) iSurgeon5.surgeon$dispatch("-552363721", new Object[]{healthWatcher}) : (HealthWatcher$framesReportListener$2.a) P.getValue());
                }
                if (r) {
                    HealthAbUtils healthAbUtils = HealthAbUtils.a;
                    s = healthAbUtils.d();
                    healthAbUtils.g();
                } else {
                    s = 0;
                    HealthAbUtils.a.f();
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                th3.printStackTrace();
            }
        }
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1179293827") ? ((Boolean) iSurgeon.surgeon$dispatch("1179293827", new Object[]{this})).booleanValue() : z;
    }

    @Nullable
    public final String u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1530758551") ? (String) iSurgeon.surgeon$dispatch("-1530758551", new Object[]{this}) : E;
    }

    @Nullable
    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1317505183") ? (String) iSurgeon.surgeon$dispatch("-1317505183", new Object[]{this}) : F;
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1186177102")) {
            iSurgeon.surgeon$dispatch("1186177102", new Object[]{this});
        }
    }

    public final void x(int i2) {
        int i3;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957377887")) {
            iSurgeon.surgeon$dispatch("1957377887", new Object[]{this, Integer.valueOf(i2)});
            return;
        }
        if (b) {
            ArrayList arrayList = N;
            arrayList.add(new Pair(Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i2)));
            if (i2 != 15) {
                i3 = i2 != 80 ? 0 : 1;
            } else {
                i3 = 2;
            }
            if (i3 > 0) {
                l2.a.b(com.aidc.immortal.a.a).d(android.taobao.windvane.jsbridge.api.c.b("health_watcher_low_memory_event"));
                q().execute(new a("onTrimMemory", i0.i(new Pair[]{new Pair("trim_level", String.valueOf(i3)), new Pair("level", String.valueOf(i2)), new Pair("leve_list", arrayList.toString())})));
                if (g) {
                    try {
                        Iterator<Map.Entry<String, q>> it = M.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().onTrimMemory(i2);
                        }
                        obj = Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        th2.printStackTrace();
                    }
                }
            }
        }
    }

    public final Map<String, String> y() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584606267")) {
            return (Map) iSurgeon.surgeon$dispatch("584606267", new Object[]{this});
        }
        try {
            SharedPreferences sharedPreferencesP = a.p();
            String string = sharedPreferencesP == null ? null : sharedPreferencesP.getString("health_watcher_config", null);
            if (string == null) {
                return null;
            }
            obj = Result.constructor-impl((Map) JSON.parseObject(string, new TypeReference<Map<String, ? extends String>>() { // from class: com.aliexpress.android.aeflash.health.HealthWatcher$readSpConfigs$1$1
            }, new Feature[0]));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (Map) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void z(@NotNull q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609823567")) {
            iSurgeon.surgeon$dispatch("-1609823567", new Object[]{this, qVar});
            return;
        }
        try {
            Result.constructor-impl(M.put(qVar.getBizName(), qVar));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
