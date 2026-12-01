package com.alibaba.aliexpress.android.search.core.monitor.analysis;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchMonitorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchMonitorManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/analysis/SearchMonitorManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,477:1\n215#2,2:478\n215#2,2:491\n1864#3,3:480\n24#4,4:483\n24#4,4:487\n*S KotlinDebug\n*F\n+ 1 SearchMonitorManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/analysis/SearchMonitorManager\n*L\n211#1:478,2\n458#1:491,2\n331#1:480,3\n426#1:483,4\n429#1:487,4\n*E\n"})
public final class SearchMonitorManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f7065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f7066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList<Map<String, String>> f7068d;

    public SearchMonitorManager(@NotNull t9.a aVar) {
        i.f(aVar, "searchPerfMonitor");
        System.currentTimeMillis();
        this.f7065a = -1L;
        new HashMap();
        this.f7066b = f.b(new kv1.a<HashMap<String, String>>() { // from class: com.alibaba.aliexpress.android.search.core.monitor.analysis.SearchMonitorManager$mOutParams$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final HashMap<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1809655306") ? (HashMap) iSurgeon.surgeon$dispatch("1809655306", new Object[]{this}) : new HashMap<>();
            }
        });
        this.f7068d = new ArrayList<>();
        new AtomicBoolean(false);
        new AtomicInteger(-1);
        new AtomicInteger(0);
        new AtomicInteger(0);
        new HashMap();
    }

    public final void a(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759363467")) {
            iSurgeon.surgeon$dispatch("-759363467", new Object[]{this, map});
            return;
        }
        ArrayList<Map<String, String>> arrayList = this.f7068d;
        if (arrayList.size() > 20) {
            return;
        }
        arrayList.add(map);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931258783")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-931258783", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369917757")) {
            iSurgeon.surgeon$dispatch("-369917757", new Object[]{this});
        } else {
            if (this.f7067c > 0) {
                return;
            }
            this.f7067c = System.currentTimeMillis();
        }
    }

    public final void d(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453406560")) {
            iSurgeon.surgeon$dispatch("1453406560", new Object[]{this, Long.valueOf(j10)});
        } else if (this.f7065a < j10) {
            this.f7065a = j10;
        }
    }
}
