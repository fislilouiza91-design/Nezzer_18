package com.aliexpress.android.aesearch.srp.module.performance;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.e0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import c10.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.srp.config.SrpSwitcher;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.framework.base.AEBasicFragment;
import j00.d;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PerformanceOptimizationModule extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "__performance__";
    public c d;

    @Nullable
    public SearchPageViewModel e;

    @Nullable
    public b f;

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-249349168") ? (String) iSurgeon.surgeon$dispatch("-249349168", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$onCreate$1$1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$onCreate$1$isActivityDestroyed$1] */
    @Override // j00.c
    public final void f(@NotNull d dVar) {
        Object obj;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537858340")) {
            iSurgeon.surgeon$dispatch("-537858340", new Object[]{this, dVar});
            return;
        }
        try {
            final b bVar = (b) new z0(dVar.c(), new b.a()).a(b.class);
            this.f = bVar;
            k(new d10.a(new p<Integer, l<? super a, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$onCreate$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke(((Number) obj2).intValue(), (l<? super a, kotlin.l>) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(int i, @NotNull l<? super a, kotlin.l> lVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "829423036")) {
                        iSurgeon2.surgeon$dispatch("829423036", new Object[]{this, Integer.valueOf(i), lVar});
                    } else {
                        i.f(lVar, "onResult");
                        bVar.O0(i, lVar);
                    }
                }
            }), "event_pre_render_handler_ready");
            final WeakReference weakReference = new WeakReference(dVar.c().getActivity());
            ?? r7 = new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$onCreate$1$isActivityDestroyed$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m536invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1353262414")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("1353262414", new Object[]{this});
                    }
                    FragmentActivity fragmentActivity = weakReference.get();
                    return Boolean.valueOf(fragmentActivity != null ? fragmentActivity.isFinishing() : true);
                }
            };
            ANCContainerView aNCContainerView = (ANCContainerView) dVar.d().findViewById(2131362220);
            WeakReference weakReference2 = (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) ? null : new WeakReference(recyclerView);
            SrpSwitcher srpSwitcher = SrpSwitcher.a;
            boolean zB = srpSwitcher.b("enable_ahe_pre_render", true);
            if (zB && srpSwitcher.b("enable_banner_ahe_pre_render", false)) {
                k(null, "event_banner_preload_trigger");
            }
            ListBuilder listBuilderA = q.a();
            listBuilderA.add(new c10.d());
            if (zB) {
                listBuilderA.add(new c10.b(dVar.a(), new e10.a(), bVar, r7, weakReference2));
            }
            this.d = (c) new z0(dVar.c(), new c.a(listBuilderA.build())).a(c.class);
            this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "602971029")) {
                iSurgeon2.surgeon$dispatch("602971029", new Object[]{this});
            } else {
                o("event_first_render_complete", new l<kotlin.l, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$subscribeFirstRenderComplete$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((kotlin.l) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@Nullable kotlin.l lVar) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "734683983")) {
                            iSurgeon3.surgeon$dispatch("734683983", new Object[]{this, lVar});
                            return;
                        }
                        b bVar2 = this.this$0.f;
                        if (bVar2 != null) {
                            bVar2.N0();
                        }
                    }
                });
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Result.exceptionOrNull-impl(obj);
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800618939")) {
            iSurgeon.surgeon$dispatch("-1800618939", new Object[]{this});
            return;
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.P0();
        }
        b bVar = this.f;
        if (bVar != null) {
            bVar.N0();
        }
        this.e = null;
        this.f = null;
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        Object obj;
        AEBasicFragment aEBasicFragmentC;
        Context contextRequireContext;
        e0<k> e0VarO1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488534289")) {
            iSurgeon.surgeon$dispatch("1488534289", new Object[]{this, bVar});
            return;
        }
        try {
            if (this.d == null) {
                return;
            }
            SearchPageViewModel searchPageViewModel = this.e;
            k kVar = (searchPageViewModel == null || (e0VarO1 = searchPageViewModel.o1()) == null) ? null : (k) e0VarO1.d();
            k.c cVar = kVar instanceof k.c ? (k.c) kVar : null;
            if (cVar != null && cVar.h()) {
                d dVarC = c();
                Context applicationContext = (dVarC == null || (aEBasicFragmentC = dVarC.c()) == null || (contextRequireContext = aEBasicFragmentC.requireContext()) == null) ? null : contextRequireContext.getApplicationContext();
                if (applicationContext == null) {
                    return;
                }
                e eVar = new e(applicationContext, cVar.b(), cVar.g(), cVar.h());
                c cVar2 = this.d;
                if (cVar2 == null) {
                    i.o("viewModel");
                    throw null;
                }
                cVar2.S0(eVar);
                obj = Result.constructor-impl(kotlin.l.a);
                Result.exceptionOrNull-impl(obj);
            }
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
    }
}
