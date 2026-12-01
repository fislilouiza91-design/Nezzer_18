package com.aliexpress.app.optimize.startup.abtest;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.p;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.GlobalExperimentsFromApi;
import com.aliexpress.service.utils.u;
import d61.e;
import d61.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nGABTaskBroadcastReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GABTaskBroadcastReceiver.kt\ncom/aliexpress/app/optimize/startup/abtest/GABTaskBroadcastReceiver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,161:1\n1869#2:162\n1870#2:165\n216#3,2:163\n*S KotlinDebug\n*F\n+ 1 GABTaskBroadcastReceiver.kt\ncom/aliexpress/app/optimize/startup/abtest/GABTaskBroadcastReceiver\n*L\n101#1:162\n101#1:165\n102#1:163,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static l a(f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601531983")) {
            return (l) iSurgeon.surgeon$dispatch("-1601531983", new Object[]{eVar});
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = com.aidc.immortal.a.a.getSharedPreferences("ae_global_exps", 0).getString("ae_global_exps_api", null);
            if (string == null) {
                return l.a;
            }
            List<GlobalExperimentsFromApi.AbResult> list = ((GlobalExperimentsFromApi) JSON.parseObject(string, GlobalExperimentsFromApi.class)).abResult;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Map<String, String> map = ((GlobalExperimentsFromApi.AbResult) it.next()).variation;
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            if (linkedHashMap.containsKey("enable_ahe_launch_opt")) {
                StartupAB.G().p("enable_ahe_launch_opt", (String) linkedHashMap.get("enable_ahe_launch_opt"));
            }
            if (linkedHashMap.containsKey("enable_search_sp_optimize")) {
                StartupAB.G().p("enable_search_sp_optimize", (String) linkedHashMap.get("enable_search_sp_optimize"));
            }
            if (linkedHashMap.containsKey("enable_home_multi_tab_optimize_2")) {
                StartupAB.G().p("enable_home_multi_tab_optimize_2", (String) linkedHashMap.get("enable_home_multi_tab_optimize_2"));
            }
            if (linkedHashMap.containsKey("enable_terminate_async_bind_tab")) {
                StartupAB.G().p("enable_terminate_async_bind_tab", (String) linkedHashMap.get("enable_terminate_async_bind_tab"));
            }
            if (linkedHashMap.containsKey("enable_load_image_async_opt")) {
                StartupAB.G().p("enable_load_image_async_opt", (String) linkedHashMap.get("enable_load_image_async_opt"));
            }
            if (linkedHashMap.containsKey("enable_load_skeleton_opt")) {
                StartupAB.G().p("enable_load_skeleton_opt", (String) linkedHashMap.get("enable_load_skeleton_opt"));
            }
            if (linkedHashMap.containsKey("enable_unify_state_adapter")) {
                StartupAB.G().p("enable_unify_state_adapter", (String) linkedHashMap.get("enable_unify_state_adapter"));
            }
            if (linkedHashMap.containsKey("enable_navigation_async")) {
                StartupAB.G().p("enable_navigation_async", (String) linkedHashMap.get("enable_navigation_async"));
            }
            if (linkedHashMap.containsKey("enable_pre_init_home_fragment")) {
                StartupAB.G().p("enable_pre_init_home_fragment", (String) linkedHashMap.get("enable_pre_init_home_fragment"));
            }
            if (linkedHashMap.containsKey("isNewHome2026")) {
                StartupAB.G().p("isNewHome2026", String.valueOf(i.a(linkedHashMap.get("isNewHome2026"), "1")));
            }
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                th.printStackTrace();
            }
            return l.a;
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public static final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344374944")) {
            iSurgeon.surgeon$dispatch("344374944", new Object[]{a});
        } else {
            e.b().b(new com.aliexpress.android.placeorder.ui.c());
        }
    }

    @JvmStatic
    public static final void c(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78978098")) {
            iSurgeon.surgeon$dispatch("-78978098", new Object[]{application});
            return;
        }
        i.f(application, "context");
        if (u.a(application)) {
            l2.a.b(application).c(new BroadcastReceiver() { // from class: com.aliexpress.app.optimize.startup.abtest.GABTaskBroadcastReceiver$registerReceiver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context ex2, Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1946188712")) {
                        iSurgeon2.surgeon$dispatch("-1946188712", new Object[]{this, ex2, intent});
                    } else {
                        a.b();
                    }
                }
            }, p.a("global_experiments_store_broadcast_event"));
        }
    }
}
