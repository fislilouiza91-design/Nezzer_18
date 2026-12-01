package com.alibaba.aliexpress.android.search.core.monitor.optimize;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpress.android.search.core.ahe.srp.SrpAHEViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchAHEPreloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchAHEPreloadManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/optimize/SearchAHEPreloadManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,232:1\n23#2,5:233\n23#2,5:238\n24#2,4:243\n*S KotlinDebug\n*F\n+ 1 SearchAHEPreloadManager.kt\ncom/alibaba/aliexpress/android/search/core/monitor/optimize/SearchAHEPreloadManager\n*L\n186#1:233,5\n149#1:238,5\n155#1:243,4\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f7073a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<String, b> f7074b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<Integer, RecyclerView.ViewHolder> f7075c = new ConcurrentHashMap<>();

    static {
        new Handler(Looper.getMainLooper());
    }

    @JvmStatic
    public static final boolean b(@Nullable Context context, @NotNull AHETemplateItem aHETemplateItem, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220777040")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1220777040", new Object[]{context, aHETemplateItem, Integer.valueOf(i10), Boolean.valueOf(z10)})).booleanValue();
        }
        c cVar = f7073a;
        if (!cVar.d(context, z10)) {
            b bVarC = cVar.c(i10, aHETemplateItem.name + i10, false);
            if ((bVarC != null ? bVarC.a() : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final void a(int i10, @NotNull SrpAHEViewHolder srpAHEViewHolder, @Nullable Context context, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738530525")) {
            iSurgeon.surgeon$dispatch("738530525", new Object[]{this, Integer.valueOf(i10), srpAHEViewHolder, context, Boolean.valueOf(z10)});
        } else {
            if (d(context, z10) || i10 >= 6) {
                return;
            }
            f7075c.put(Integer.valueOf(i10), srpAHEViewHolder);
        }
    }

    @Nullable
    public final b c(int i10, @NotNull String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258375052")) {
            return (b) iSurgeon.surgeon$dispatch("-258375052", new Object[]{this, str, Boolean.valueOf(z10), Integer.valueOf(i10)});
        }
        i.f(str, "templateName");
        ConcurrentHashMap<String, b> concurrentHashMap = f7074b;
        b bVar = concurrentHashMap.get(str);
        if (z10) {
            concurrentHashMap.remove(str);
            f7075c.remove(Integer.valueOf(i10));
            tb.a.f16105a.a();
        }
        return bVar;
    }

    public final boolean d(@Nullable Context context, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080732831")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2080732831", new Object[]{this, context, Boolean.valueOf(z10)})).booleanValue();
        }
        return (context instanceof FragmentActivity) && (context instanceof t8.a) && z10;
    }
}
