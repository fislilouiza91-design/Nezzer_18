package com.aliexpress.android.health.manager;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HealthManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static int b;
    public static int e;
    public static float g;
    public static float i;
    public static float j;
    public static boolean k;
    public static boolean r;
    public static boolean s;

    @NotNull
    public static final HealthManager a = new HealthManager();

    @NotNull
    public static DiskPressureEvent c = DiskPressureEvent.Normal;

    @NotNull
    public static MemoryPressureEvent d = MemoryPressureEvent.Normal;
    public static int f = 100;
    public static long h = Long.MAX_VALUE;
    public static int l = 1843200;
    public static int m = 921600;
    public static long n = 1048576;
    public static int o = 20;
    public static int p = 60;
    public static int q = 50;
    public static int t = 7;
    public static int u = 30;
    public static int v = 5;
    public static int w = 60;
    public static int x = 7;
    public static int y = 40;
    public static int z = 5;
    public static int A = 70;

    @NotNull
    public static final ConcurrentHashMap<String, com.aliexpress.android.health.manager.b> B = new ConcurrentHashMap<>(3);

    @NotNull
    public static final ConcurrentHashMap<String, com.aliexpress.android.health.manager.a> C = new ConcurrentHashMap<>(3);

    @NotNull
    public static final e D = f.b(new kv1.a<String>() { // from class: com.aliexpress.android.health.manager.HealthManager$cpu$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1576763730")) {
                return (String) iSurgeon.surgeon$dispatch("1576763730", new Object[]{this});
            }
            String[] strArr = Build.SUPPORTED_ABIS;
            i.e(strArr, "SUPPORTED_ABIS");
            return (String) o.p(0, strArr);
        }
    });

    @NotNull
    public static final ArrayList E = new ArrayList();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/health/manager/HealthManager$DiskPressureEvent;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "Normal", "Warning", "Critical", "health-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum DiskPressureEvent {
        Normal,
        Warning,
        Critical
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/health/manager/HealthManager$MemoryPressureEvent;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "Normal", "Warning", "Critical", "health-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum MemoryPressureEvent {
        Normal,
        Warning,
        Critical
    }

    public interface a {
        void a();

        void b();

        void c();
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[MemoryPressureEvent.values().length];
            iArr[MemoryPressureEvent.Warning.ordinal()] = 1;
            iArr[MemoryPressureEvent.Critical.ordinal()] = 2;
            a = iArr;
            int[] iArr2 = new int[DiskPressureEvent.values().length];
            iArr2[DiskPressureEvent.Warning.ordinal()] = 1;
            iArr2[DiskPressureEvent.Critical.ordinal()] = 2;
            b = iArr2;
        }
    }

    public static final class c<T> implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1613080914") ? ((Integer) iSurgeon.surgeon$dispatch("-1613080914", new Object[]{this, t, t2})).intValue() : fv1.a.a(Integer.valueOf(((com.aliexpress.android.health.manager.a) t2).getPriority()), Integer.valueOf(((com.aliexpress.android.health.manager.a) t).getPriority()));
        }
    }

    public static final class d<T> implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-389849338") ? ((Integer) iSurgeon.surgeon$dispatch("-389849338", new Object[]{this, t, t2})).intValue() : fv1.a.a(Integer.valueOf(((com.aliexpress.android.health.manager.b) t2).getPriority()), Integer.valueOf(((com.aliexpress.android.health.manager.b) t).getPriority()));
        }
    }

    public final void a(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094598840")) {
            iSurgeon.surgeon$dispatch("1094598840", new Object[]{this, map});
            return;
        }
        i.f(map, "configs");
        String str = map.get("perfLevelEnable");
        Boolean boolValueOf = str == null ? null : Boolean.valueOf(Boolean.parseBoolean(str));
        k = boolValueOf == null ? k : boolValueOf.booleanValue();
        String str2 = map.get("plMemoryLimit");
        Integer numValueOf = str2 == null ? null : Integer.valueOf(Integer.parseInt(str2));
        l = numValueOf == null ? l : numValueOf.intValue();
        String str3 = map.get("plMemoryLimit32");
        Integer numValueOf2 = str3 == null ? null : Integer.valueOf(Integer.parseInt(str3));
        m = numValueOf2 == null ? m : numValueOf2.intValue();
        String str4 = map.get("plDiskLimit");
        Long lValueOf = str4 == null ? null : Long.valueOf(Long.parseLong(str4));
        n = lValueOf == null ? n : lValueOf.longValue();
        String str5 = map.get("plBatteryLimit");
        Integer numValueOf3 = str5 == null ? null : Integer.valueOf(Integer.parseInt(str5));
        o = numValueOf3 == null ? o : numValueOf3.intValue();
        String str6 = map.get("plCpuTemperatureLimit");
        Integer numValueOf4 = str6 == null ? null : Integer.valueOf(Integer.parseInt(str6));
        p = numValueOf4 == null ? p : numValueOf4.intValue();
        String str7 = map.get("plBtTemperatureLimit");
        Integer numValueOf5 = str7 == null ? null : Integer.valueOf(Integer.parseInt(str7));
        q = numValueOf5 == null ? q : numValueOf5.intValue();
        String str8 = map.get("plAutoMemoryClearEnable");
        Boolean boolValueOf2 = str8 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str8));
        r = boolValueOf2 == null ? r : boolValueOf2.booleanValue();
        String str9 = map.get("plAutoDiskClearEnable");
        Boolean boolValueOf3 = str9 == null ? null : Boolean.valueOf(Boolean.parseBoolean(str9));
        s = boolValueOf3 == null ? s : boolValueOf3.booleanValue();
        String str10 = map.get("plMemoryWarningPriority");
        Integer numValueOf6 = str10 == null ? null : Integer.valueOf(Integer.parseInt(str10));
        t = numValueOf6 == null ? t : numValueOf6.intValue();
        String str11 = map.get("plMemoryWarningTrimPercent");
        Integer numValueOf7 = str11 == null ? null : Integer.valueOf(Integer.parseInt(str11));
        u = numValueOf7 == null ? u : numValueOf7.intValue();
        String str12 = map.get("plMemoryCriticalPriority");
        Integer numValueOf8 = str12 == null ? null : Integer.valueOf(Integer.parseInt(str12));
        v = numValueOf8 == null ? v : numValueOf8.intValue();
        String str13 = map.get("plMemoryCriticalTrimPercent");
        Integer numValueOf9 = str13 == null ? null : Integer.valueOf(Integer.parseInt(str13));
        w = numValueOf9 == null ? w : numValueOf9.intValue();
        String str14 = map.get("plDiskWarningPriority");
        Integer numValueOf10 = str14 == null ? null : Integer.valueOf(Integer.parseInt(str14));
        x = numValueOf10 == null ? x : numValueOf10.intValue();
        String str15 = map.get("plDiskWarningTrimPercent");
        Integer numValueOf11 = str15 == null ? null : Integer.valueOf(Integer.parseInt(str15));
        y = numValueOf11 == null ? y : numValueOf11.intValue();
        String str16 = map.get("plDiskCriticalPriority");
        Integer numValueOf12 = str16 == null ? null : Integer.valueOf(Integer.parseInt(str16));
        z = numValueOf12 == null ? z : numValueOf12.intValue();
        String str17 = map.get("plDiskCriticalTrimPercent");
        Integer numValueOf13 = str17 != null ? Integer.valueOf(Integer.parseInt(str17)) : null;
        A = numValueOf13 == null ? A : numValueOf13.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    public final void b() {
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463646365")) {
            iSurgeon.surgeon$dispatch("-1463646365", new Object[]{this});
            return;
        }
        if (k) {
            MemoryPressureEvent memoryPressureEvent = MemoryPressureEvent.Normal;
            DiskPressureEvent diskPressureEvent = DiskPressureEvent.Normal;
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "392422330");
            e eVar = D;
            if (i.a(zSupport ? (String) iSurgeon2.surgeon$dispatch("392422330", new Object[]{this}) : (String) eVar.getValue(), "armeabi-v7a")) {
                if (e > m) {
                    memoryPressureEvent = MemoryPressureEvent.Critical;
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            } else if (e > l) {
                memoryPressureEvent = MemoryPressureEvent.Critical;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (f < o || g > q) {
                i2 = 1;
            }
            if (h < n) {
                diskPressureEvent = DiskPressureEvent.Critical;
                i2 = 1;
            }
            if (i > p || j >= 4.0f) {
                i2 = 1;
            }
            int i3 = b;
            ArrayList arrayList = E;
            if (i2 != i3) {
                b = i2;
                ISurgeon iSurgeon3 = $surgeonFlag;
                String str = InstrumentAPI.support(iSurgeon3, "392422330") ? (String) iSurgeon3.surgeon$dispatch("392422330", new Object[]{this}) : (String) eVar.getValue();
                if (str == null) {
                    str = "unknown";
                }
                l(i0.k(new Pair[]{new Pair("cpu_abi", str), new Pair("perfLevel", String.valueOf(b)), new Pair("memory_pressure", d.name()), new Pair("disk_pressure", c.name())}), "PerfHealth_Level");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-464385195")) {
                    iSurgeon4.surgeon$dispatch("-464385195", new Object[]{this});
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        a aVar = (a) ((WeakReference) it.next()).get();
                        if (aVar == null) {
                            it.remove();
                        } else {
                            aVar.c();
                        }
                    }
                }
            }
            DiskPressureEvent diskPressureEvent2 = c;
            HealthManager healthManager = a;
            if (diskPressureEvent != diskPressureEvent2) {
                c = diskPressureEvent;
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1498512092")) {
                    iSurgeon5.surgeon$dispatch("-1498512092", new Object[]{this, diskPressureEvent});
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        a aVar2 = (a) ((WeakReference) it2.next()).get();
                        if (aVar2 != null) {
                            aVar2.b();
                        }
                    }
                }
                if (c != DiskPressureEvent.Normal) {
                    DiskPressureEvent diskPressureEvent3 = c;
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1617038673")) {
                        iSurgeon6.surgeon$dispatch("1617038673", new Object[]{this, diskPressureEvent3});
                    } else if (s) {
                        try {
                            int i4 = b.b[diskPressureEvent3.ordinal()];
                            if (i4 == 1) {
                                healthManager.c(x, y);
                            } else if (i4 == 2) {
                                healthManager.c(z, A);
                            }
                            Result.constructor-impl(l.a);
                        } catch (Throwable th) {
                            Result.constructor-impl(g.a(th));
                        }
                    }
                }
            }
            if (memoryPressureEvent != d) {
                d = memoryPressureEvent;
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "244507684")) {
                    iSurgeon7.surgeon$dispatch("244507684", new Object[]{this, memoryPressureEvent});
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        a aVar3 = (a) ((WeakReference) it3.next()).get();
                        if (aVar3 != null) {
                            aVar3.a();
                        }
                    }
                }
                if (d != MemoryPressureEvent.Normal) {
                    MemoryPressureEvent memoryPressureEvent2 = d;
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "-814818863")) {
                        iSurgeon8.surgeon$dispatch("-814818863", new Object[]{this, memoryPressureEvent2});
                        return;
                    }
                    if (r) {
                        try {
                            int i5 = b.a[memoryPressureEvent2.ordinal()];
                            if (i5 == 1) {
                                healthManager.d(t, u);
                            } else if (i5 == 2) {
                                healthManager.d(v, w);
                            }
                            Result.constructor-impl(l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(g.a(th2));
                        }
                    }
                }
            }
        }
    }

    public final void c(int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079012741")) {
            iSurgeon.surgeon$dispatch("2079012741", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        ConcurrentHashMap<String, com.aliexpress.android.health.manager.a> concurrentHashMap = C;
        try {
            Collection<com.aliexpress.android.health.manager.a> collectionValues = concurrentHashMap.values();
            i.e(collectionValues, "appDiskCaches.values");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((com.aliexpress.android.health.manager.a) obj).getPriority() >= i2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = y.e0(arrayList, new c()).iterator();
            while (it.hasNext()) {
                ((com.aliexpress.android.health.manager.a) it.next()).a();
            }
            a.l(i0.k(new Pair[]{new Pair("min_priority", String.valueOf(i2)), new Pair("trim_percent", String.valueOf(i3)), new Pair("cache_count", String.valueOf(concurrentHashMap.size()))}), "PerfHealth_DiskClean");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void d(int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000034025")) {
            iSurgeon.surgeon$dispatch("2000034025", new Object[]{this, Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        ConcurrentHashMap<String, com.aliexpress.android.health.manager.b> concurrentHashMap = B;
        try {
            Collection<com.aliexpress.android.health.manager.b> collectionValues = concurrentHashMap.values();
            i.e(collectionValues, "appMemoryCaches.values");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((com.aliexpress.android.health.manager.b) obj).getPriority() >= i2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = y.e0(arrayList, new d()).iterator();
            while (it.hasNext()) {
                ((com.aliexpress.android.health.manager.b) it.next()).a();
            }
            a.l(i0.k(new Pair[]{new Pair("min_priority", String.valueOf(i2)), new Pair("trim_percent", String.valueOf(i3)), new Pair("cache_count", String.valueOf(concurrentHashMap.size()))}), "PerfHealth_MemoryClean");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237332358")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1237332358", new Object[]{this})).intValue();
        }
        if (k) {
            return b;
        }
        return 0;
    }

    public final boolean f(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124336866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-124336866", new Object[]{this, Float.valueOf(f2)})).booleanValue();
        }
        return f2 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
    }

    public final void g(float f2, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-474332548")) {
            iSurgeon.surgeon$dispatch("-474332548", new Object[]{this, Integer.valueOf(i2), Float.valueOf(f2)});
        } else if (f(f2)) {
            f = i2;
            g = f2;
            b();
        }
    }

    public final void h(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110532356")) {
            iSurgeon.surgeon$dispatch("-2110532356", new Object[]{this, Float.valueOf(f2)});
        } else if (f(f2)) {
            i = f2;
            b();
        }
    }

    public final void i(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612466910")) {
            iSurgeon.surgeon$dispatch("612466910", new Object[]{this, Long.valueOf(j2)});
        } else {
            h = j2;
            b();
        }
    }

    public final void j(float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338975951")) {
            iSurgeon.surgeon$dispatch("1338975951", new Object[]{this, Float.valueOf(f2)});
        } else {
            j = f2;
            b();
        }
    }

    public final void k(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302502340")) {
            iSurgeon.surgeon$dispatch("302502340", new Object[]{this, Integer.valueOf(i2)});
        } else {
            e = i2;
            b();
        }
    }

    public final void l(LinkedHashMap linkedHashMap, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204735148")) {
            iSurgeon.surgeon$dispatch("-204735148", new Object[]{this, str, linkedHashMap});
            return;
        }
        try {
            ke.i.u(str, linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
