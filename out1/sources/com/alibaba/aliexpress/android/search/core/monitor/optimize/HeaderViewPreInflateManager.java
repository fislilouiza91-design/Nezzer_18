package com.alibaba.aliexpress.android.search.core.monitor.optimize;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.DrawableRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.j;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nHeaderViewPreInflateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderViewPreInflateManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/optimize/HeaderViewPreInflateManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,214:1\n23#2,5:215\n23#2,5:220\n1855#3,2:225\n*S KotlinDebug\n*F\n+ 1 HeaderViewPreInflateManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/optimize/HeaderViewPreInflateManager\n*L\n123#1:215,5\n131#1:220,5\n151#1:225,2\n*E\n"})
public final class HeaderViewPreInflateManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, ViewGroup> f7069a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f7070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f7071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<Integer, Drawable> f7072d;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(2131232896);
        arrayList.add(2131232890);
        arrayList.add(2131232889);
        arrayList.add(2131232895);
        arrayList.add(2131232894);
    }

    public HeaderViewPreInflateManager() {
        new CopyOnWriteArrayList();
        new Handler(Looper.getMainLooper());
        this.f7070b = f.b(new kv1.a<j<ViewGroup>>() { // from class: com.alibaba.aliexpress.android.search.core.monitor.optimize.HeaderViewPreInflateManager$categoryViewQueue$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final j<ViewGroup> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "111643639") ? (j) iSurgeon.surgeon$dispatch("111643639", new Object[]{this}) : new j<>();
            }
        });
        this.f7071c = f.b(new kv1.a<j<ViewGroup>>() { // from class: com.alibaba.aliexpress.android.search.core.monitor.optimize.HeaderViewPreInflateManager$categoryViewV2Queue$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final j<ViewGroup> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "776772755") ? (j) iSurgeon.surgeon$dispatch("776772755", new Object[]{this}) : new j<>();
            }
        });
        this.f7072d = new ConcurrentHashMap<>();
    }

    @Nullable
    public final ViewGroup a(int i10, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528896711")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("528896711", new Object[]{this, context, Integer.valueOf(i10)});
        }
        if (context == null) {
            return null;
        }
        ConcurrentHashMap<String, ViewGroup> concurrentHashMap = this.f7069a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(context.hashCode());
        if (concurrentHashMap.containsKey(sb2.toString())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i10);
            sb3.append(context.hashCode());
            if (concurrentHashMap.get(sb3.toString()) != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(i10);
                sb4.append(context.hashCode());
                return concurrentHashMap.get(sb4.toString());
            }
        }
        return null;
    }

    @Nullable
    public final Drawable b(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1391991082") ? (Drawable) iSurgeon.surgeon$dispatch("1391991082", new Object[]{this, Integer.valueOf(i10)}) : this.f7072d.get(Integer.valueOf(i10));
    }
}
