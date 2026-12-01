package com.alibaba.global.verifysdk;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.v0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.base.InitData;
import com.alibaba.global.verifysdk.base.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.r;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.l;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nVerifyEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerifyEntryViewModel.kt\ncom/alibaba/global/verifysdk/VerifyEntryViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,78:1\n215#2,2:79\n*S KotlinDebug\n*F\n+ 1 VerifyEntryViewModel.kt\ncom/alibaba/global/verifysdk/VerifyEntryViewModel\n*L\n36#1:79,2\n*E\n"})
public final class c extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0250e0<Integer> f12537b = new C0250e0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0250e0<InitData> f12538c = new C0250e0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f12539d = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<e.a> f12540e = new C0250e0<>();

    public c(@NotNull com.alibaba.global.verifysdk.base.d dVar) {
        this.f12536a = dVar;
    }

    public static InitData N0(VerifyEntryViewModel$refresh$2 verifyEntryViewModel$refresh$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113617055")) {
            return (InitData) iSurgeon.surgeon$dispatch("-1113617055", new Object[]{verifyEntryViewModel$refresh$2, obj});
        }
        i.f(verifyEntryViewModel$refresh$2, "$tmp0");
        return (InitData) verifyEntryViewModel$refresh$2.invoke(obj);
    }

    public static void O0(VerifyEntryViewModel$refresh$3 verifyEntryViewModel$refresh$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669913724")) {
            iSurgeon.surgeon$dispatch("-669913724", new Object[]{verifyEntryViewModel$refresh$3, obj});
        } else {
            verifyEntryViewModel$refresh$3.invoke(obj);
        }
    }

    public static void P0(VerifyEntryViewModel$refresh$4 verifyEntryViewModel$refresh$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231904221")) {
            iSurgeon.surgeon$dispatch("-231904221", new Object[]{verifyEntryViewModel$refresh$4, obj});
        } else {
            verifyEntryViewModel$refresh$4.invoke(obj);
        }
    }

    @NotNull
    public final C0250e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-906229952") ? (C0250e0) iSurgeon.surgeon$dispatch("-906229952", new Object[]{this}) : this.f12537b;
    }

    @NotNull
    public final C0250e0<e.a> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833939921") ? (C0250e0) iSurgeon.surgeon$dispatch("-833939921", new Object[]{this}) : this.f12540e;
    }

    @NotNull
    public final C0250e0<InitData> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "635484738") ? (C0250e0) iSurgeon.surgeon$dispatch("635484738", new Object[]{this}) : this.f12538c;
    }

    public final void U0(@NotNull String str, @Nullable HashMap map) {
        int i10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597923180")) {
            iSurgeon.surgeon$dispatch("597923180", new Object[]{this, str, map});
            return;
        }
        this.f12537b.m(2);
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("bizSegment", "AE_PAY"), new Pair("identityScene", str)});
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMapK.put(entry.getKey(), entry.getValue());
            }
        }
        l<JSONObject> lVarB = this.f12536a.b(linkedHashMapK);
        final VerifyEntryViewModel$refresh$2 verifyEntryViewModel$refresh$2 = VerifyEntryViewModel$refresh$2.INSTANCE;
        h hVar = new h() { // from class: com.alibaba.global.verifysdk.b
            public final Object apply(Object obj) {
                return c.N0(verifyEntryViewModel$refresh$2, obj);
            }
        };
        lVarB.getClass();
        r rVar = new r(lVarB, hVar);
        uu1.r rVar2 = wu1.a.a;
        ar1.e.b(rVar2);
        this.f12539d.b(rVar.g(rVar2).i(new bh.a(new kv1.l<InitData, kotlin.l>() { // from class: com.alibaba.global.verifysdk.VerifyEntryViewModel$refresh$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InitData) obj);
                return kotlin.l.a;
            }

            public final void invoke(InitData initData) {
                JSONObject pageData;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "534955826")) {
                    iSurgeon2.surgeon$dispatch("534955826", new Object[]{this, initData});
                    return;
                }
                InitData.RenderData pageRenderData = initData.getPageRenderData();
                if (pageRenderData != null && 3 == pageRenderData.getStatus()) {
                    this.this$0.T0().m(initData);
                    this.this$0.H0().m(0);
                } else {
                    c cVar = this.this$0;
                    InitData.RenderData pageRenderData2 = initData.getPageRenderData();
                    cVar.V0((pageRenderData2 == null || (pageData = pageRenderData2.getPageData()) == null) ? null : pageData.getString(AHESnapshotModel.KEY_ERROR_MSG), null);
                }
            }
        }, i10), new bh.b(new kv1.l<Throwable, kotlin.l>() { // from class: com.alibaba.global.verifysdk.VerifyEntryViewModel$refresh$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }

            public final void invoke(Throwable th2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-8193580")) {
                    iSurgeon2.surgeon$dispatch("-8193580", new Object[]{this, th2});
                } else {
                    this.this$0.V0(th2.getMessage(), th2);
                }
            }
        }, i10), Functions.c));
    }

    public final void V0(@Nullable String str, @Nullable Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454806210")) {
            iSurgeon.surgeon$dispatch("1454806210", new Object[]{this, "ERROR_TYPE_SHOW", str, th2});
        } else {
            this.f12537b.m(3);
            this.f12540e.m(new e.a("ERROR_TYPE_SHOW", str, null, th2));
        }
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344457091")) {
            iSurgeon.surgeon$dispatch("-344457091", new Object[]{this});
        } else {
            super.onCleared();
            this.f12539d.d();
        }
    }
}
