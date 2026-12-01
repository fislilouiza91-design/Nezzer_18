package com.alibaba.aliexpress.android.search.recommend;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.alibaba.aliexpress.android.search.recommend.constant.RcmdResultState;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$tabClick$1$8\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n23#2,5:1374\n23#2,5:1379\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$tabClick$1$8\n*L\n1126#1:1374,5\n1132#1:1379,5\n*E\n"})
public final class l implements u9.b<ia.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RcmdController f7489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7490b;

    public l(RcmdController rcmdController, int i10) {
        this.f7489a = rcmdController;
        this.f7490b = i10;
    }

    public static void d(RcmdController rcmdController, ia.d dVar, int i10) {
        List<List<n>> listA;
        CopyOnWriteArrayList<n> cellsAllData;
        List<List<n>> listA2;
        List<List<n>> listA3;
        List<List<n>> listA4;
        List<List<n>> listA5;
        List<List<n>> listA6;
        List<List<n>> listA7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590806406")) {
            iSurgeon.surgeon$dispatch("-1590806406", new Object[]{rcmdController, dVar, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(rcmdController, "this$0");
        try {
            Context context = rcmdController.f7387k;
            kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
            if (RcmdController.q(rcmdController, (Activity) context)) {
                if (dVar == null || !dVar.isFailed()) {
                    List<w9.a> cells = dVar != null ? dVar.getCells() : null;
                    if (cells != null && !cells.isEmpty()) {
                        if (dVar != null) {
                            dVar.setRecyclerView(rcmdController.f7379c);
                        }
                        nb.a aVarA = rcmdController.A(i10);
                        if (aVarA != null && (listA5 = aVarA.a()) != null) {
                            listA5.clear();
                        }
                        if (!rcmdController.w().isEmpty() && aVarA != null && (listA4 = aVarA.a()) != null) {
                            listA4.add(rcmdController.w());
                        }
                        if (RcmdController.s(rcmdController)) {
                            if (aVarA != null && (listA3 = aVarA.a()) != null) {
                                CopyOnWriteArrayList<n> cellsAllData2 = dVar != null ? dVar.getCellsAllData() : null;
                                kotlin.jvm.internal.i.d(cellsAllData2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.vm.BaseANCViewModel>");
                                listA3.addAll(r.i(new List[]{p.b(cellsAllData2)}));
                            }
                        } else if (aVarA != null && (listA = aVarA.a()) != null) {
                            List<w9.a> cells2 = dVar != null ? dVar.getCells() : null;
                            kotlin.jvm.internal.i.d(cells2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.vm.BaseANCViewModel>");
                            listA.addAll(r.i(new List[]{p.b(cells2)}));
                        }
                        if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                            nb.a aVar = rcmdController.B().get(Integer.valueOf(i10));
                            if (aVar != null && (listA2 = aVar.a()) != null) {
                                listA2.size();
                            }
                            if (dVar != null && (cellsAllData = dVar.getCellsAllData()) != null) {
                                cellsAllData.size();
                            }
                        }
                        KRHomeFragmentV5.registerRecommendService.4 r6 = rcmdController.f7390n;
                        if (r6 != null) {
                            RcmdResultState rcmdResultStateZ = RcmdController.z(rcmdController, dVar, 6);
                            nb.a aVar2 = rcmdController.B().get(Integer.valueOf(i10));
                            r6.invoke(rcmdResultStateZ, aVar2 != null ? aVar2.a() : null, Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                }
                if (!za.b.f17439a.l() || rcmdController.w().isEmpty()) {
                    KRHomeFragmentV5.registerRecommendService.4 r10 = rcmdController.f7390n;
                    if (r10 != null) {
                        r10.invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null, Boolean.FALSE);
                        return;
                    }
                    return;
                }
                nb.a aVarA2 = rcmdController.A(i10);
                if (aVarA2 != null && (listA7 = aVarA2.a()) != null) {
                    listA7.clear();
                }
                if (aVarA2 != null && (listA6 = aVarA2.a()) != null) {
                    listA6.add(rcmdController.w());
                }
                KRHomeFragmentV5.registerRecommendService.4 r11 = rcmdController.f7390n;
                if (r11 != null) {
                    r11.invoke(RcmdController.z(rcmdController, dVar, 2), aVarA2 != null ? aVarA2.a() : null, Boolean.FALSE);
                }
            }
        } catch (Exception e10) {
            KRHomeFragmentV5.registerRecommendService.4 r12 = rcmdController.f7390n;
            if (r12 != null) {
                r12.invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null, Boolean.FALSE);
            }
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
            HashMap mapG = i0.g(new Pair[]{new Pair("scenario", rcmdController.f7377a)});
            mapG.put("message", kotlin.b.b(e10));
            mapG.put("renderType", "loadData");
            mapG.put("renderOperate", "tabChange");
            KRHomeFragmentV5 kRHomeFragmentV5 = rcmdController.f7378b;
            sb.a.C0186a.b(30002, 2, kRHomeFragmentV5 != null ? kRHomeFragmentV5.getPage() : null, String.valueOf(e10.getMessage()), mapG);
        }
    }

    @Override // u9.b
    public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053058207")) {
            iSurgeon.surgeon$dispatch("2053058207", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
        } else {
            u9.b.a.a(this, jSONObject, z10, str, z11);
        }
    }

    @Override // u9.b
    public final void c(w9.b bVar) {
        final ia.d dVar = (ia.d) bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1797043817")) {
            iSurgeon.surgeon$dispatch("1797043817", new Object[]{this, dVar});
            return;
        }
        final RcmdController rcmdController = this.f7489a;
        Context context = rcmdController.f7387k;
        if (context instanceof Activity) {
            kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
            final int i10 = this.f7490b;
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.d(rcmdController, dVar, i10);
                }
            });
        }
    }

    @Override // u9.b
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676807034")) {
            iSurgeon.surgeon$dispatch("1676807034", new Object[]{this});
        } else {
            u9.b.a.b(this);
        }
    }
}
