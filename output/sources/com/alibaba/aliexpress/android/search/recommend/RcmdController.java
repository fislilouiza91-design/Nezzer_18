package com.alibaba.aliexpress.android.search.recommend;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.p004lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.jarvis.JarvisManager;
import com.alibaba.aliexpress.android.search.core.loadmore.viewmore.SearchViewMoreDelegate;
import com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager;
import com.alibaba.aliexpress.android.search.core.tab.RcmdTabBean;
import com.alibaba.aliexpress.android.search.recommend.constant.RcmdResultState;
import com.alibaba.aliexpress.android.search.recommend.core.SortProductHelper;
import com.alibaba.aliexpress.android.search.recommend.net.RcmdRequester;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.module.global.payment.floor.widgets.AHEAePaymentPageRefreshEventHandler;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5$registerRecommendService$3;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5$registerRecommendService$4;
import com.ut.mini.UTPageHitHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.p;
import kotlin.text.w;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/android/search/recommend/RcmdController;", "Lcom/alibaba/aliexpress/android/search/recommend/d;", "Lrb/c;", "Landroidx/lifecycle/i;", "<init>", "()V", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1373:1\n215#2,2:1374\n215#2,2:1376\n215#2,2:1378\n215#2,2:1380\n215#2,2:1382\n215#2,2:1394\n215#2,2:1396\n215#2,2:1448\n23#3,5:1384\n23#3,5:1389\n23#3,5:1398\n23#3,5:1403\n23#3,5:1408\n23#3,5:1413\n23#3,5:1418\n23#3,5:1423\n23#3,5:1428\n23#3,5:1433\n23#3,5:1438\n23#3,5:1443\n1#4:1450\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController\n*L\n571#1:1374,2\n580#1:1376,2\n588#1:1378,2\n597#1:1380,2\n605#1:1382,2\n739#1:1394,2\n765#1:1396,2\n1253#1:1448,2\n617#1:1384,5\n667#1:1389,5\n913#1:1398,5\n926#1:1403,5\n933#1:1408,5\n1051#1:1413,5\n1055#1:1418,5\n1061#1:1423,5\n1075#1:1428,5\n1151#1:1433,5\n1191#1:1438,5\n1249#1:1443,5\n*E\n"})
public final class RcmdController implements com.alibaba.aliexpress.android.search.recommend.d, rb.c, androidx.p004lifecycle.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public KRHomeFragmentV5 f9483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public RecyclerView f9484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public lb.a f9485d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9490i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public Context f9492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpress.android.search.core.loadmore.b f9494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public KRHomeFragmentV5$registerRecommendService$4 f9495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public KRHomeFragmentV5$registerRecommendService$3 f9496o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public b9.b f9498q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final a9.a f9486e = new a9.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final r8.a f9487f = new r8.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kotlin.e f9488g = kotlin.f.b(new kv1.a<HashMap<Integer, nb.a>>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$tabInfoMap$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        @NotNull
        public final HashMap<Integer, nb.a> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1857422300") ? (HashMap) iSurgeon.surgeon$dispatch("-1857422300", new Object[]{this}) : new HashMap<>();
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final kotlin.e f9489h = kotlin.f.b(new kv1.a<Boolean>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$isKrCompliance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final Boolean invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1459174101") ? (Boolean) iSurgeon.surgeon$dispatch("-1459174101", new Object[]{this}) : Boolean.valueOf(ka.c.f57625a.i(this.this$0.f9482a));
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final kotlin.e f9491j = kotlin.f.b(new kv1.a<List<n>>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$listHeader$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        @NotNull
        public final List<n> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "474231928") ? (List) iSurgeon.surgeon$dispatch("474231928", new Object[]{this}) : new ArrayList();
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final kotlin.e f9497p = kotlin.f.b(new kv1.a<bb.d>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$windVaneManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final bb.d invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1008216017")) {
                return (bb.d) iSurgeon.surgeon$dispatch("-1008216017", new Object[]{this});
            }
            this.this$0.v();
            return new bb.d();
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public x0 f9499r = k8.b.a.b(k8.b.f57617a, true, 4);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public RcmdController$format$1 f9500s = new kv1.l<rb.d, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$format$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        @Override // kv1.l
        public /* bridge */ /* synthetic */ kotlin.l invoke(rb.d dVar) {
            invoke2(dVar);
            return kotlin.l.f58020a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull rb.d event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1041134088")) {
                iSurgeon.surgeon$dispatch("-1041134088", new Object[]{this, event});
            } else {
                kotlin.jvm.internal.i.f(event, "event");
                this.this$0.f9486e.c(event);
            }
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f9482a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final l8.b f9501t = new l8.b(this.f9499r, this.f9500s, this.f9482a);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpress.android.search.recommend.e f9502u = new JarvisManager.c() { // from class: com.alibaba.aliexpress.android.search.recommend.e
        @Override // com.alibaba.aliexpress.android.search.core.jarvis.JarvisManager.c
        public final void a() {
            RcmdController.d(this.f9579a);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final kotlin.e f9503v = kotlin.f.b(new kv1.a<kv1.l<? super Boolean, ? extends kotlin.l>>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$refreshData$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Override // kv1.a
        @NotNull
        public final kv1.l<? super Boolean, ? extends kotlin.l> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1488236321")) {
                return (kv1.l) iSurgeon.surgeon$dispatch("-1488236321", new Object[]{this});
            }
            final RcmdController rcmdController = this.this$0;
            return new kv1.l<Boolean, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$refreshData$2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.recommend.RcmdController$refreshData$2$1$a */
                @SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$refreshData$2$1$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n23#2,5:1374\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$refreshData$2$1$1\n*L\n195#1:1374,5\n*E\n"})
                public static final class a implements dt.c {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ RcmdController f9514a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ boolean f9515b;

                    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.recommend.RcmdController$refreshData$2$1$a$a, reason: collision with other inner class name */
                    @SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$refreshData$2$1$1$onReady$2\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n23#2,5:1374\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$refreshData$2$1$1$onReady$2\n*L\n200#1:1374,5\n*E\n"})
                    public static final class C0107a implements dt.b {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ RcmdController f9516a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ boolean f9517b;

                        public C0107a(RcmdController rcmdController, boolean z12) {
                            this.f9516a = rcmdController;
                            this.f9517b = z12;
                        }

                        @Override // dt.b
                        public final void a() {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-441910834")) {
                                iSurgeon.surgeon$dispatch("-441910834", new Object[]{this});
                                return;
                            }
                            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = this.f9516a.v();
                            if (bVarV != null) {
                                bVarV.f55878z = this.f9517b;
                            }
                            tb.a.f69085a.a();
                        }
                    }

                    public a(RcmdController rcmdController, boolean z12) {
                        this.f9514a = rcmdController;
                        this.f9515b = z12;
                    }

                    @Override // dt.c
                    public final void b() {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "356507499")) {
                            iSurgeon.surgeon$dispatch("356507499", new Object[]{this});
                            return;
                        }
                        if (!tb.a.f69085a.a()) {
                            Log.isLoggable("SearchFlowLog", 2);
                        }
                        RcmdController rcmdController = this.f9514a;
                        lb.a aVar = rcmdController.f9485d;
                        if (aVar != null) {
                            aVar.b(new C0107a(rcmdController, this.f9515b));
                        }
                    }
                }

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return kotlin.l.f58020a;
                }

                public final void invoke(boolean z12) {
                    RcmdController rcmdController2;
                    lb.a aVar;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1116767716")) {
                        iSurgeon2.surgeon$dispatch("1116767716", new Object[]{this, Boolean.valueOf(z12)});
                        return;
                    }
                    if (za.b.f75291a.r()) {
                        if (!z12 && (aVar = (rcmdController2 = rcmdController).f9485d) != null) {
                            aVar.i(new a(rcmdController2, z12));
                        }
                        RcmdController rcmdController3 = rcmdController;
                        KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$4 = rcmdController3.f9495n;
                        if (kRHomeFragmentV5$registerRecommendService$4 != null) {
                            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = rcmdController3.v();
                            RcmdResultState rcmdResultStateZ = RcmdController.z(rcmdController3, bVarV != null ? bVarV.d0() : null, 6);
                            nb.a aVar2 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                            kRHomeFragmentV5$registerRecommendService$4.invoke(rcmdResultStateZ, aVar2 != null ? aVar2.a() : null, Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    RcmdController rcmdController4 = rcmdController;
                    KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$5 = rcmdController4.f9495n;
                    if (kRHomeFragmentV5$registerRecommendService$5 != null) {
                        com.alibaba.aliexpress.android.search.recommend.core.b bVarV2 = rcmdController4.v();
                        RcmdResultState rcmdResultStateZ2 = RcmdController.z(rcmdController4, bVarV2 != null ? bVarV2.d0() : null, 6);
                        nb.a aVar3 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                        kRHomeFragmentV5$registerRecommendService$5.invoke(rcmdResultStateZ2, aVar3 != null ? aVar3.a() : null, Boolean.FALSE);
                    }
                    if (z12) {
                        com.alibaba.aliexpress.android.search.core.loadmore.b bVar = rcmdController.f9494m;
                        if (bVar != null) {
                            bVar.h();
                            return;
                        }
                        return;
                    }
                    com.alibaba.aliexpress.android.search.core.loadmore.b bVar2 = rcmdController.f9494m;
                    if (bVar2 != null) {
                        bVar2.f();
                    }
                }
            };
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final c f9504w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final d f9505x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final e f9506y = new e();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final b f9507z = new b();

    @SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$handleEvent$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n215#2,2:1374\n23#3,5:1376\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$handleEvent$2\n*L\n700#1:1374,2\n712#1:1376,5\n*E\n"})
    public static final class a implements u9.b<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public static void d(RcmdController this$0, ia.d dVar) {
            List<w9.a> cells;
            List<List<n>> listA;
            List<List<n>> listA2;
            List<List<n>> listA3;
            List<List<n>> listA4;
            List<n> listB;
            List<n> listB2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1079680685")) {
                iSurgeon.surgeon$dispatch("1079680685", new Object[]{this$0, dVar});
                return;
            }
            kotlin.jvm.internal.i.f(this$0, "this$0");
            try {
                Context context = this$0.f9492k;
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                if (RcmdController.q(this$0, (Activity) context)) {
                    if (dVar != null && dVar.isSuccess() && (cells = dVar.getCells()) != null && !cells.isEmpty()) {
                        dVar.setRecyclerView(this$0.f9484c);
                        if (!this$0.B().containsKey(Integer.valueOf(this$0.f9493l))) {
                            nb.a aVarA = this$0.A(this$0.f9493l);
                            if (aVarA != null && (listA4 = aVarA.a()) != null) {
                                listA4.clear();
                            }
                            for (Map.Entry<String, List<n>> entry : dVar.getModels().entrySet()) {
                                if (aVarA != null && (listA3 = aVarA.a()) != null) {
                                    listA3.add(entry.getValue());
                                }
                            }
                            if (RcmdController.s(this$0)) {
                                if (aVarA != null && (listA2 = aVarA.a()) != null) {
                                    listA2.addAll(r.i(dVar.getCellsAllData()));
                                }
                            } else if (aVarA != null && (listA = aVarA.a()) != null) {
                                List<w9.a> cells2 = dVar.getCells();
                                kotlin.jvm.internal.i.d(cells2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.vm.BaseANCViewModel>");
                                listA.addAll(r.i(p.b(cells2)));
                            }
                        } else if (RcmdController.s(this$0)) {
                            nb.a aVar = this$0.B().get(Integer.valueOf(this$0.f9493l));
                            if (aVar != null && (listB2 = aVar.b()) != null) {
                                listB2.addAll(dVar.getCellsAllData());
                            }
                        } else {
                            nb.a aVar2 = this$0.B().get(Integer.valueOf(this$0.f9493l));
                            if (aVar2 != null && (listB = aVar2.b()) != null) {
                                listB.addAll(dVar.getCells());
                            }
                        }
                        KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$4 = this$0.f9495n;
                        if (kRHomeFragmentV5$registerRecommendService$4 != null) {
                            RcmdResultState rcmdResultStateZ = RcmdController.z(this$0, dVar, 6);
                            nb.a aVar3 = this$0.B().get(Integer.valueOf(this$0.f9493l));
                            kRHomeFragmentV5$registerRecommendService$4.invoke(rcmdResultStateZ, aVar3 != null ? aVar3.a() : null, Boolean.valueOf(dVar.k()));
                            return;
                        }
                        return;
                    }
                    KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$5 = this$0.f9495n;
                    if (kRHomeFragmentV5$registerRecommendService$5 != null) {
                        kRHomeFragmentV5$registerRecommendService$5.invoke(RcmdController.z(this$0, dVar, 2), (Object) null, Boolean.valueOf(dVar != null ? dVar.k() : false));
                    }
                }
            } catch (Exception e12) {
                KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$6 = this$0.f9495n;
                if (kRHomeFragmentV5$registerRecommendService$6 != null) {
                    kRHomeFragmentV5$registerRecommendService$6.invoke(RcmdController.z(this$0, dVar, 2), (Object) null, Boolean.valueOf(dVar != null ? dVar.k() : false));
                }
                if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e12.getMessage();
                }
                HashMap mapG = i0.g(new Pair("scenario", this$0.f9482a));
                mapG.put("message", kotlin.b.b(e12));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", "cacheRender");
                KRHomeFragmentV5 kRHomeFragmentV5 = this$0.f9483b;
                sb.a.C0919a.b(30002, 2, kRHomeFragmentV5 != null ? kRHomeFragmentV5.getPage() : null, String.valueOf(e12.getMessage()), mapG);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z12, @Nullable String str, boolean z13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1553713501")) {
                iSurgeon.surgeon$dispatch("-1553713501", new Object[]{this, jSONObject, Boolean.valueOf(z12), str, Boolean.valueOf(z13)});
            } else {
                u9.b.a.a(this, jSONObject, z12, str, z13);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            final ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1268354331")) {
                iSurgeon.surgeon$dispatch("-1268354331", new Object[]{this, dVar});
                return;
            }
            final RcmdController rcmdController = RcmdController.this;
            Context context = rcmdController.f9492k;
            if (context instanceof Activity) {
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).runOnUiThread(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        RcmdController.a.d(rcmdController, dVar);
                    }
                });
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "48789750")) {
                iSurgeon.surgeon$dispatch("48789750", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    public static final class b extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9509a;

        public b() {
        }

        public final boolean b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1737456910")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1737456910", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
            }
            return i12 == 1 || i12 == 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1441338987")) {
                iSurgeon.surgeon$dispatch("1441338987", new Object[]{this, recyclerView, Integer.valueOf(i12)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i12);
            if (i12 == 1 && NegativeFeedBackManager.b().c()) {
                NegativeFeedBackManager.b().d();
            }
            if (i12 == this.f9509a) {
                return;
            }
            if (b(i12) && b(this.f9509a)) {
                this.f9509a = i12;
                return;
            }
            Context context = recyclerView.getContext();
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                RcmdController rcmdController = RcmdController.this;
                try {
                    if (i12 == 0) {
                        te.g.n().A(context);
                        if ("appJustForYouNew".equals(rcmdController.f9482a)) {
                            xa.d.e(recyclerView.computeVerticalScrollOffset());
                        }
                    } else if (i12 == 1 || i12 == 2) {
                        te.g.n().v(context);
                        if ("appJustForYouNew".equals(rcmdController.f9482a)) {
                            xa.d.f(recyclerView.computeVerticalScrollOffset());
                        }
                    }
                } catch (Throwable th2) {
                    ph.e.h("RcmdModule", th2, new Object[0]);
                }
            }
            this.f9509a = i12;
        }
    }

    @SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$requestCallback$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n215#2,2:1374\n215#2,2:1376\n23#3,5:1378\n23#3,5:1383\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$requestCallback$1\n*L\n374#1:1374,2\n379#1:1376,2\n393#1:1378,5\n408#1:1383,5\n*E\n"})
    public static final class c implements u9.b<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public static void d(RcmdController rcmdController, ia.d dVar) {
            List<List<n>> listA;
            List<List<n>> listA2;
            List<List<n>> listA3;
            List<List<n>> listA4;
            List<List<n>> listA5;
            List<List<n>> listA6;
            lb.a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1482664204")) {
                iSurgeon.surgeon$dispatch("1482664204", new Object[]{rcmdController, dVar});
                return;
            }
            try {
                Context context = rcmdController.f9492k;
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                if (RcmdController.q(rcmdController, (Activity) context)) {
                    rcmdController.w().clear();
                    if (dVar == null || dVar.isSuccess()) {
                        List<w9.a> cells = dVar != null ? dVar.getCells() : null;
                        if (cells != null && !cells.isEmpty()) {
                            if (ka.c.f57625a.i(rcmdController.f9482a) && (aVar = rcmdController.f9485d) != null) {
                                aVar.e(rcmdController.y(null).k());
                            }
                            if (dVar != null) {
                                dVar.setRecyclerView(rcmdController.f9484c);
                            }
                            if (dVar == null) {
                                KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$4 = rcmdController.f9495n;
                                if (kRHomeFragmentV5$registerRecommendService$4 != null) {
                                    kRHomeFragmentV5$registerRecommendService$4.invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null, Boolean.FALSE);
                                }
                                RcmdController.t(rcmdController, dVar);
                                return;
                            }
                            dVar.o(rcmdController.f9493l);
                            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = rcmdController.v();
                            dVar.n(bVarV != null ? Boolean.valueOf(bVarV.f55874v) : null);
                            Iterator<Map.Entry<Integer, nb.a>> it = rcmdController.B().entrySet().iterator();
                            while (it.hasNext()) {
                                it.next().getValue().g();
                            }
                            nb.a aVarA = rcmdController.A(rcmdController.f9493l);
                            if (aVarA != null && (listA6 = aVarA.a()) != null) {
                                listA6.clear();
                            }
                            for (Map.Entry<String, List<n>> entry : dVar.getModels().entrySet()) {
                                rcmdController.w().addAll(entry.getValue());
                                if (aVarA != null && (listA5 = aVarA.a()) != null) {
                                    listA5.add(entry.getValue());
                                }
                            }
                            if (RcmdController.s(rcmdController)) {
                                if (aVarA != null && (listA4 = aVarA.a()) != null) {
                                    listA4.addAll(r.i(dVar.getCellsAllData()));
                                }
                            } else if (aVarA != null && (listA = aVarA.a()) != null) {
                                List<w9.a> cells2 = dVar.getCells();
                                kotlin.jvm.internal.i.d(cells2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.vm.BaseANCViewModel>");
                                listA.addAll(r.i(p.b(cells2)));
                            }
                            KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$5 = rcmdController.f9495n;
                            if (kRHomeFragmentV5$registerRecommendService$5 != null) {
                                kRHomeFragmentV5$registerRecommendService$5.invoke(RcmdController.z(rcmdController, dVar, 6), aVarA != null ? aVarA.a() : null, Boolean.valueOf(dVar.k()));
                            }
                            if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                if (aVarA != null && (listA3 = aVarA.a()) != null) {
                                    listA3.size();
                                }
                                if (aVarA != null && (listA2 = aVarA.a()) != null) {
                                    listA2.size();
                                }
                            }
                            if (!rcmdController.E(null)) {
                                RcmdController.p(rcmdController, dVar);
                            }
                            if (rcmdController.f9498q == null) {
                                lb.a aVar2 = rcmdController.f9485d;
                                if ((aVar2 != null ? aVar2.l() : null) != null) {
                                    lb.a aVar3 = rcmdController.f9485d;
                                    ANCContainerView aNCContainerViewL = aVar3 != null ? aVar3.l() : null;
                                    kotlin.jvm.internal.i.c(aNCContainerViewL);
                                    b9.b bVar = new b9.b(aNCContainerViewL);
                                    rcmdController.f9498q = bVar;
                                    bVar.d();
                                }
                            }
                            AHEngine.e("detail", null);
                            RcmdController.t(rcmdController, dVar);
                            return;
                        }
                    }
                    KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$6 = rcmdController.f9495n;
                    if (kRHomeFragmentV5$registerRecommendService$6 != null) {
                        kRHomeFragmentV5$registerRecommendService$6.invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null, Boolean.valueOf(dVar != null ? dVar.k() : false));
                    }
                    RcmdController.t(rcmdController, dVar);
                }
            } catch (Exception e12) {
                if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e12.getMessage();
                }
                KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$7 = rcmdController.f9495n;
                if (kRHomeFragmentV5$registerRecommendService$7 != null) {
                    kRHomeFragmentV5$registerRecommendService$7.invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null, Boolean.FALSE);
                }
                HashMap mapG = i0.g(new Pair("scenario", rcmdController.f9482a));
                mapG.put("message", kotlin.b.b(e12));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", AHEAePaymentPageRefreshEventHandler.AHE_EVENT_REFRESH);
                KRHomeFragmentV5 kRHomeFragmentV5 = rcmdController.f9483b;
                sb.a.C0919a.b(30002, 2, kRHomeFragmentV5 != null ? kRHomeFragmentV5.getPage() : null, String.valueOf(e12.getMessage()), mapG);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z12, @Nullable String str, boolean z13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1748396412")) {
                iSurgeon.surgeon$dispatch("-1748396412", new Object[]{this, jSONObject, Boolean.valueOf(z12), str, Boolean.valueOf(z13)});
            } else {
                u9.b.a.a(this, jSONObject, z12, str, z13);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-685219804")) {
                iSurgeon.surgeon$dispatch("-685219804", new Object[]{this, dVar});
                return;
            }
            RcmdController rcmdController = RcmdController.this;
            Context context = rcmdController.f9492k;
            if (context instanceof Activity) {
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).runOnUiThread(new i(rcmdController, dVar, 0));
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-336622987")) {
                iSurgeon.surgeon$dispatch("-336622987", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    @SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$requestCallbackV2$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n215#2,2:1374\n215#2,2:1376\n23#3,5:1378\n23#3,5:1383\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$requestCallbackV2$1\n*L\n454#1:1374,2\n459#1:1376,2\n469#1:1378,5\n474#1:1383,5\n*E\n"})
    public static final class d implements u9.c<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // u9.c
        public final void a(@Nullable List list, boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1513003242")) {
                iSurgeon.surgeon$dispatch("-1513003242", new Object[]{this, Boolean.valueOf(z12), list});
            } else {
                u9.c.a.c(this, z12, list);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z12, @Nullable String str, boolean z13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2103793888")) {
                iSurgeon.surgeon$dispatch("-2103793888", new Object[]{this, jSONObject, Boolean.valueOf(z12), str, Boolean.valueOf(z13)});
            } else {
                u9.c.a.a(this, jSONObject, z12, str, z13);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-79020280")) {
                iSurgeon.surgeon$dispatch("-79020280", new Object[]{this, dVar});
            } else {
                u9.c.a.d(this, dVar);
            }
        }

        public final void d(ia.d dVar, u9.c cVar) {
            List<List<n>> listA;
            List<List<n>> listA2;
            List<List<n>> listA3;
            List<List<n>> listA4;
            List<List<n>> listA5;
            List<List<n>> listA6;
            lb.a aVar;
            RcmdController rcmdController = RcmdController.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1321175795")) {
                iSurgeon.surgeon$dispatch("1321175795", new Object[]{this, dVar, cVar});
                return;
            }
            try {
                rcmdController.w().clear();
                if (dVar == null || dVar.isSuccess()) {
                    List<w9.a> cells = dVar != null ? dVar.getCells() : null;
                    if (cells != null && !cells.isEmpty()) {
                        if (ka.c.f57625a.i(rcmdController.f9482a) && (aVar = rcmdController.f9485d) != null) {
                            aVar.e(rcmdController.y(null).k());
                        }
                        if (dVar != null) {
                            dVar.setRecyclerView(rcmdController.f9484c);
                        }
                        if (dVar == null) {
                            cVar.a(null, false);
                            RcmdController.t(rcmdController, dVar);
                            return;
                        }
                        com.alibaba.aliexpress.android.search.recommend.core.b bVarV = rcmdController.v();
                        dVar.n(bVarV != null ? Boolean.valueOf(bVarV.f55874v) : null);
                        Iterator<Map.Entry<Integer, nb.a>> it = rcmdController.B().entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().g();
                        }
                        nb.a aVarA = rcmdController.A(rcmdController.f9493l);
                        if (aVarA != null && (listA6 = aVarA.a()) != null) {
                            listA6.clear();
                        }
                        for (Map.Entry<String, List<n>> entry : dVar.getModels().entrySet()) {
                            rcmdController.w().addAll(entry.getValue());
                            if (aVarA != null && (listA5 = aVarA.a()) != null) {
                                listA5.add(entry.getValue());
                            }
                        }
                        if (RcmdController.s(rcmdController)) {
                            if (aVarA != null && (listA4 = aVarA.a()) != null) {
                                listA4.addAll(r.i(dVar.getCellsAllData()));
                            }
                        } else if (aVarA != null && (listA = aVarA.a()) != null) {
                            List<w9.a> cells2 = dVar.getCells();
                            kotlin.jvm.internal.i.d(cells2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.vm.BaseANCViewModel>");
                            listA.addAll(r.i(p.b(cells2)));
                        }
                        cVar.a(aVarA != null ? aVarA.a() : null, true);
                        if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                            if (aVarA != null && (listA3 = aVarA.a()) != null) {
                                listA3.size();
                            }
                            if (aVarA == null || (listA2 = aVarA.a()) == null) {
                                return;
                            }
                            listA2.size();
                            return;
                        }
                        return;
                    }
                }
                KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$4 = rcmdController.f9495n;
                if (kRHomeFragmentV5$registerRecommendService$4 != null) {
                    kRHomeFragmentV5$registerRecommendService$4.invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null, Boolean.valueOf(dVar != null ? dVar.k() : false));
                }
                RcmdController.t(rcmdController, dVar);
            } catch (Exception e12) {
                if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e12.getMessage();
                }
                cVar.a(null, false);
                HashMap mapG = i0.g(new Pair("scenario", rcmdController.f9482a));
                mapG.put("message", kotlin.b.b(e12));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", AHEAePaymentPageRefreshEventHandler.AHE_EVENT_REFRESH);
                KRHomeFragmentV5 kRHomeFragmentV5 = rcmdController.f9483b;
                sb.a.C0919a.b(30002, 2, kRHomeFragmentV5 != null ? kRHomeFragmentV5.getPage() : null, ah1.d.a(e12, new StringBuilder("requestCallbackV2 : ")), mapG);
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "834035801")) {
                iSurgeon.surgeon$dispatch("834035801", new Object[]{this});
            } else {
                u9.c.a.b(this);
            }
        }
    }

    @SourceDebugExtension({"SMAP\nRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$requestLoadMoreCallback$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1373:1\n23#2,5:1374\n23#2,5:1379\n*S KotlinDebug\n*F\n+ 1 RcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/RcmdController$requestLoadMoreCallback$1\n*L\n520#1:1374,5\n530#1:1379,5\n*E\n"})
    public static final class e implements u9.b<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        public static void d(RcmdController rcmdController, ia.d dVar) {
            List<n> listB;
            CopyOnWriteArrayList<n> cellsAllData;
            List<List<n>> listA;
            List<n> listB2;
            List<n> listB3;
            lb.a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-435740279")) {
                iSurgeon.surgeon$dispatch("-435740279", new Object[]{rcmdController, dVar});
                return;
            }
            try {
                Context context = rcmdController.f9492k;
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                if (RcmdController.q(rcmdController, (Activity) context)) {
                    if (dVar == null || dVar.isSuccess()) {
                        List<w9.a> cells = dVar != null ? dVar.getCells() : null;
                        if (cells != null && !cells.isEmpty()) {
                            if (ka.c.f57625a.i(rcmdController.f9482a) && (aVar = rcmdController.f9485d) != null) {
                                aVar.e(rcmdController.y(null).k());
                            }
                            if (dVar != null) {
                                dVar.setRecyclerView(rcmdController.f9484c);
                            }
                            if (rcmdController.B().containsKey(Integer.valueOf(rcmdController.f9493l))) {
                                if (RcmdController.s(rcmdController)) {
                                    nb.a aVar2 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                                    if (aVar2 != null && (listB3 = aVar2.b()) != null) {
                                        listB3.clear();
                                    }
                                    nb.a aVar3 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                                    if (aVar3 != null && (listB2 = aVar3.b()) != null) {
                                        CopyOnWriteArrayList<n> cellsAllData2 = dVar != null ? dVar.getCellsAllData() : null;
                                        kotlin.jvm.internal.i.c(cellsAllData2);
                                        listB2.addAll(cellsAllData2);
                                    }
                                } else {
                                    nb.a aVar4 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                                    if (aVar4 != null && (listB = aVar4.b()) != null) {
                                        List<w9.a> cells2 = dVar != null ? dVar.getCells() : null;
                                        kotlin.jvm.internal.i.c(cells2);
                                        listB.addAll(cells2);
                                    }
                                }
                                KRHomeFragmentV5$registerRecommendService$3 kRHomeFragmentV5$registerRecommendService$3 = rcmdController.f9496o;
                                if (kRHomeFragmentV5$registerRecommendService$3 != null) {
                                    RcmdResultState rcmdResultStateZ = RcmdController.z(rcmdController, dVar, 6);
                                    nb.a aVar5 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                                    kRHomeFragmentV5$registerRecommendService$3.mo0invoke(rcmdResultStateZ, aVar5 != null ? aVar5.a() : null);
                                }
                                if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                    nb.a aVar6 = rcmdController.B().get(Integer.valueOf(rcmdController.f9493l));
                                    if (aVar6 != null && (listA = aVar6.a()) != null) {
                                        listA.size();
                                    }
                                    if (dVar != null && (cellsAllData = dVar.getCellsAllData()) != null) {
                                        cellsAllData.size();
                                    }
                                }
                            }
                            if (rcmdController.E(null)) {
                                return;
                            }
                            RcmdController.p(rcmdController, dVar);
                            return;
                        }
                    }
                    KRHomeFragmentV5$registerRecommendService$3 kRHomeFragmentV5$registerRecommendService$4 = rcmdController.f9496o;
                    if (kRHomeFragmentV5$registerRecommendService$4 != null) {
                        kRHomeFragmentV5$registerRecommendService$4.mo0invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null);
                    }
                }
            } catch (Exception e12) {
                KRHomeFragmentV5$registerRecommendService$3 kRHomeFragmentV5$registerRecommendService$5 = rcmdController.f9496o;
                if (kRHomeFragmentV5$registerRecommendService$5 != null) {
                    kRHomeFragmentV5$registerRecommendService$5.mo0invoke(RcmdController.z(rcmdController, dVar, 2), (Object) null);
                }
                if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e12.getMessage();
                }
                HashMap mapG = i0.g(new Pair("scenario", rcmdController.f9482a));
                mapG.put("message", kotlin.b.b(e12));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", "loadMore");
                KRHomeFragmentV5 kRHomeFragmentV5 = rcmdController.f9483b;
                sb.a.C0919a.b(30002, 2, kRHomeFragmentV5 != null ? kRHomeFragmentV5.getPage() : null, String.valueOf(e12.getMessage()), mapG);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z12, @Nullable String str, boolean z13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "460314751")) {
                iSurgeon.surgeon$dispatch("460314751", new Object[]{this, jSONObject, Boolean.valueOf(z12), str, Boolean.valueOf(z13)});
            } else {
                u9.b.a.a(this, jSONObject, z12, str, z13);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            int i12 = 0;
            ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "939337865")) {
                iSurgeon.surgeon$dispatch("939337865", new Object[]{this, dVar});
                return;
            }
            RcmdController rcmdController = RcmdController.this;
            Context context = rcmdController.f9492k;
            if (context instanceof Activity) {
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).runOnUiThread(new j(rcmdController, dVar, i12));
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1658811802")) {
                iSurgeon.surgeon$dispatch("1658811802", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    public static void c(RcmdController this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356930540")) {
            iSurgeon.surgeon$dispatch("-356930540", new Object[]{this$0, view});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        nb.a aVarA = this$0.A(this$0.f9493l);
        List<List<n>> listA = aVarA != null ? aVarA.a() : null;
        if (listA == null || listA.isEmpty()) {
            this$0.y(null).r(this$0.f9504w);
        } else {
            this$0.y(null).o(this$0.f9506y);
        }
    }

    public static void d(RcmdController rcmdController) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660082282")) {
            iSurgeon.surgeon$dispatch("-1660082282", new Object[]{rcmdController});
        } else {
            xa.d.a(rcmdController.f9482a, rcmdController, new String[0]);
        }
    }

    public static final void p(RcmdController rcmdController, ia.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447502441")) {
            ((Boolean) iSurgeon.surgeon$dispatch("447502441", new Object[]{rcmdController, dVar})).getClass();
            return;
        }
        if ((dVar != null ? kotlin.jvm.internal.i.a(dVar.e(), Boolean.TRUE) : false) && dVar.hasMore()) {
            nb.a aVarA = rcmdController.A(rcmdController.f9493l);
            List<n> listB = aVarA != null ? aVarA.b() : null;
            if (listB != null) {
                SearchViewMoreDelegate.a aVar = new SearchViewMoreDelegate.a();
                aVar.setViewAdapter(rcmdController.f9501t);
                listB.add(aVar);
                KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$4 = rcmdController.f9495n;
                if (kRHomeFragmentV5$registerRecommendService$4 != null) {
                    kRHomeFragmentV5$registerRecommendService$4.invoke(RcmdResultState.FINISH, aVarA != null ? aVarA.a() : null, Boolean.FALSE);
                }
                lb.a aVar2 = rcmdController.f9485d;
                if (aVar2 != null) {
                    aVar2.o();
                }
                com.alibaba.aliexpress.android.search.core.loadmore.b bVar = rcmdController.f9494m;
                if (bVar != null) {
                    bVar.b(LoadMoreState.STATE_DISABLE, null);
                }
            }
        }
    }

    public static final boolean q(RcmdController rcmdController, Activity activity) {
        rcmdController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919022756")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("919022756", new Object[]{rcmdController, activity})).booleanValue();
        }
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static final boolean s(RcmdController rcmdController) {
        rcmdController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1799671260") ? ((Boolean) iSurgeon.surgeon$dispatch("1799671260", new Object[]{rcmdController})).booleanValue() : ((Boolean) rcmdController.f9489h.getValue()).booleanValue();
    }

    public static final void t(RcmdController rcmdController, ia.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1915630189")) {
            iSurgeon.surgeon$dispatch("1915630189", new Object[]{rcmdController, dVar});
        } else {
            if (dVar == null || !dVar.j()) {
                return;
            }
            rcmdController.y(null).r(rcmdController.f9504w);
        }
    }

    public static RcmdResultState z(RcmdController rcmdController, ia.d dVar, int i12) {
        boolean z12 = (i12 & 2) == 0;
        boolean z13 = (i12 & 4) == 0;
        rcmdController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2066645050")) {
            return (RcmdResultState) iSurgeon.surgeon$dispatch("-2066645050", new Object[]{rcmdController, dVar, Boolean.valueOf(z12), Boolean.valueOf(z13)});
        }
        if (z13) {
            return RcmdResultState.ERROR;
        }
        if (z12) {
            return RcmdResultState.LOADING;
        }
        if (dVar == null) {
            return RcmdResultState.SUCCESS;
        }
        if (dVar.isFailed()) {
            return RcmdResultState.ERROR;
        }
        return !dVar.hasMore() ? RcmdResultState.FINISH : RcmdResultState.SUCCESS;
    }

    public final nb.a A(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970173518")) {
            return (nb.a) iSurgeon.surgeon$dispatch("-1970173518", new Object[]{this, Integer.valueOf(i12)});
        }
        if (B().containsKey(Integer.valueOf(i12))) {
            return B().get(Integer.valueOf(i12));
        }
        nb.a aVar = new nb.a();
        aVar.l(i12);
        B().put(Integer.valueOf(i12), aVar);
        return aVar;
    }

    public final HashMap<Integer, nb.a> B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "517934938") ? (HashMap) iSurgeon.surgeon$dispatch("517934938", new Object[]{this}) : (HashMap) this.f9488g.getValue();
    }

    public final bb.d C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-302447993") ? (bb.d) iSurgeon.surgeon$dispatch("-302447993", new Object[]{this}) : (bb.d) this.f9497p.getValue();
    }

    public final boolean D() {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798363018")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1798363018", new Object[]{this})).booleanValue();
        }
        Iterator<T> it = w().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((n) next) instanceof ua.d));
        n nVar = (n) next;
        if (nVar != null) {
            lb.a aVar = this.f9485d;
            if ((aVar != null ? aVar.c(nVar) : null) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8 A[SYNTHETIC] */
    public final boolean E(Integer num) {
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV;
        ia.d dVarD0;
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV2;
        ia.d dVarD1;
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV3;
        List<n> listB;
        ANCContainerView aNCContainerViewL;
        ANCAdapterHelper adapterHelper;
        ct.b bVarG;
        List<dt.a> listS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606097319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1606097319", new Object[]{this, num})).booleanValue();
        }
        if (!ka.c.f57625a.i(this.f9482a)) {
            return false;
        }
        if (num == null) {
            lb.a aVar = this.f9485d;
            int iA = aVar != null ? aVar.a() : 0;
            lb.a aVar2 = this.f9485d;
            if (iA < (aVar2 != null ? aVar2.f() : 0) && iA >= 0) {
                lb.a aVar3 = this.f9485d;
                dt.a aVar4 = (aVar3 == null || (aNCContainerViewL = aVar3.l()) == null || (adapterHelper = aNCContainerViewL.getAdapterHelper()) == null || (bVarG = adapterHelper.g()) == null || (listS = bVarG.s()) == null) ? null : listS.get(iA);
                nb.a aVar5 = B().get(Integer.valueOf(this.f9493l));
                num = (aVar5 == null || (listB = aVar5.b()) == null) ? 0 : Integer.valueOf(listB.indexOf(aVar4));
                if (num.intValue() >= 0) {
                    int iL = y(null).l() - 6;
                    if ((tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) && (bVarV = v()) != null && (dVarD0 = bVarV.d0()) != null) {
                        dVarD0.hasMore();
                    }
                    bVarV2 = v();
                    if (bVarV2 != null && (dVarD1 = bVarV2.d0()) != null && dVarD1.hasMore() && num.intValue() > iL) {
                        for (Map.Entry<String, String> entry : C().f().entrySet()) {
                            bVarV3 = v();
                            if (bVarV3 != null) {
                                bVarV3.U(entry.getKey(), entry.getValue());
                            }
                        }
                        y(null).o(this.f9506y);
                    }
                }
            }
        } else if (num.intValue() >= 0) {
            int iL2 = y(null).l() - 6;
            if (tb.a.f69085a.a()) {
                dVarD0.hasMore();
            } else {
                dVarD0.hasMore();
            }
            bVarV2 = v();
            if (bVarV2 != null) {
                while (r7.hasNext()) {
                    bVarV3 = v();
                    if (bVarV3 != null) {
                        bVarV3.U(entry.getKey(), entry.getValue());
                    }
                }
                y(null).o(this.f9506y);
            }
        }
        return true;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439647881")) {
            iSurgeon.surgeon$dispatch("1439647881", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry : C().f().entrySet()) {
            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
            if (bVarV != null) {
                bVarV.U(entry.getKey(), entry.getValue());
            }
        }
        y(null).o(this.f9506y);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0264 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x026e A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0273  */
    /* JADX WARN: Code duplicated, block: B:134:0x027a A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0285  */
    /* JADX WARN: Code duplicated, block: B:137:0x0288 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0293  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a2 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b3 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c7 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02da  */
    /* JADX WARN: Code duplicated, block: B:152:0x02db A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x02df A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0307 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x031e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0321 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0323 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0331 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0350  */
    /* JADX WARN: Code duplicated, block: B:176:0x0353 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x035f A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0368  */
    /* JADX WARN: Code duplicated, block: B:181:0x036b A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x037f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0382 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0386 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0392 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0397  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a4 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03c9 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x03cd A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:212:0x03d9 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x03df A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x03ee A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x03ff A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0404  */
    /* JADX WARN: Code duplicated, block: B:226:0x040d A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0411 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0416  */
    /* JADX WARN: Code duplicated, block: B:232:0x041f A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0439 A[Catch: Exception -> 0x025c, LOOP:3: B:238:0x0436->B:240:0x0439, LOOP_END, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0447 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0458 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0467 A[Catch: Exception -> 0x025c, TryCatch #1 {Exception -> 0x025c, blocks: (B:117:0x0240, B:118:0x024a, B:120:0x0250, B:126:0x0260, B:128:0x0264, B:130:0x026e, B:132:0x0274, B:134:0x027a, B:137:0x0288, B:139:0x0294, B:141:0x02a2, B:145:0x02b6, B:149:0x02ca, B:154:0x02fb, B:156:0x0307, B:158:0x0313, B:160:0x0319, B:164:0x0323, B:166:0x032b, B:169:0x033c, B:171:0x0348, B:176:0x0353, B:178:0x035f, B:181:0x036b, B:183:0x0377, B:188:0x0382, B:190:0x0386, B:192:0x0392, B:194:0x0398, B:196:0x03a4, B:198:0x03aa, B:199:0x03ad, B:201:0x03b3, B:203:0x03b9, B:205:0x03c5, B:206:0x03c9, B:208:0x03cd, B:210:0x03d3, B:212:0x03d9, B:214:0x03df, B:216:0x03e3, B:168:0x0331, B:217:0x03ea, B:219:0x03ee, B:221:0x03ff, B:223:0x0405, B:226:0x040d, B:228:0x0411, B:230:0x0417, B:232:0x041f, B:234:0x0425, B:236:0x0429, B:237:0x0430, B:240:0x0439, B:241:0x0443, B:243:0x0447, B:245:0x0458, B:247:0x046f, B:246:0x0467, B:248:0x0474, B:152:0x02db, B:148:0x02c7, B:144:0x02b3, B:153:0x02df), top: B:489:0x0240 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v38 java.lang.Object, still in use, count: 2, list:
          (r6v38 java.lang.Object) from 0x0260: PHI (r6 I:??) = (r6v22 java.lang.Object), (r6v38 java.lang.Object) binds: [B:125:0x025f, B:122:0x025b] A[DONT_GENERATE, DONT_INLINE]
          (r6v38 java.lang.Object) from 0x0255: CHECK_CAST (com.aliexpress.anc.core.container.vm.n) (r6v38 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // rb.c
    public final void b(@org.jetbrains.annotations.NotNull rb.d r20) {
        /*
            Method dump skipped, instruction units count: 2184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.android.search.recommend.RcmdController.b(rb.d):void");
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779306635")) {
            iSurgeon.surgeon$dispatch("1779306635", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry : C().f().entrySet()) {
            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
            if (bVarV != null) {
                bVarV.U(entry.getKey(), entry.getValue());
            }
        }
        this.f9493l = 0;
        y(null).r(this.f9504w);
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void f(@NotNull u9.c<ia.d> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380122917")) {
            iSurgeon.surgeon$dispatch("-1380122917", new Object[]{this, cVar});
            return;
        }
        for (Map.Entry<String, String> entry : C().f().entrySet()) {
            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
            if (bVarV != null) {
                bVarV.U(entry.getKey(), entry.getValue());
            }
        }
        this.f9493l = 0;
        y(null).s(this.f9505x, cVar);
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void g(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371597901")) {
            iSurgeon.surgeon$dispatch("-1371597901", new Object[]{this, str, str2});
            return;
        }
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
        if (bVarV != null) {
            bVarV.U(str, str2);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void h(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1203839901")) {
            iSurgeon.surgeon$dispatch("1203839901", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (!tb.a.f69085a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        RcmdTabBean.INSTANCE.b(z12);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void i() {
        Object objM197constructorimpl;
        List<List<n>> listA;
        List<n> list;
        List<List<n>> listA2;
        List<n> list2;
        List<List<n>> listA3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965266414")) {
            iSurgeon.surgeon$dispatch("-965266414", new Object[]{this});
            return;
        }
        try {
            nb.a aVar = B().get(Integer.valueOf(this.f9493l));
            if (((aVar == null || (listA3 = aVar.a()) == null) ? 0 : listA3.size()) > 0) {
                nb.a aVar2 = B().get(Integer.valueOf(this.f9493l));
                if (((aVar2 == null || (listA2 = aVar2.a()) == null || (list2 = listA2.get(0)) == null) ? 0 : list2.size()) > 0) {
                    lb.a aVar3 = this.f9485d;
                    Integer numN = null;
                    nVar = null;
                    nVar = null;
                    n nVar = null;
                    if (aVar3 != null) {
                        nb.a aVar4 = B().get(Integer.valueOf(this.f9493l));
                        if (aVar4 != null && (listA = aVar4.a()) != null && (list = listA.get(0)) != null) {
                            nVar = list.get(0);
                        }
                        kotlin.jvm.internal.i.c(nVar);
                        numN = aVar3.n(nVar);
                    }
                    if (numN != null && numN.intValue() > 0) {
                        if (!tb.a.f69085a.a()) {
                            Log.isLoggable("SearchFlowLog", 2);
                        }
                        lb.a aVar5 = this.f9485d;
                        if (aVar5 != null) {
                            aVar5.h(numN.intValue());
                        }
                    }
                }
            }
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl != null) {
            if (tb.a.f69085a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                thM200exceptionOrNullimpl.getMessage();
            }
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void j(@NotNull kv1.p<? super RcmdResultState, ? super List<? extends List<? extends n>>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124350313")) {
            iSurgeon.surgeon$dispatch("124350313", new Object[]{this, pVar});
        } else {
            this.f9496o = (KRHomeFragmentV5$registerRecommendService$3) pVar;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    @Nullable
    public final androidx.p004lifecycle.i k(@Nullable Context context, @Nullable KRHomeFragmentV5 kRHomeFragmentV5, @Nullable lb.a aVar) {
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV;
        lb.a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878896164")) {
            return (androidx.p004lifecycle.i) iSurgeon.surgeon$dispatch("-1878896164", new Object[]{this, context, "appJustForYouNew", kRHomeFragmentV5, Boolean.TRUE, aVar});
        }
        if (context == null) {
            return null;
        }
        this.f9490i = true;
        this.f9492k = context;
        this.f9482a = "appJustForYouNew";
        this.f9483b = kRHomeFragmentV5;
        this.f9485d = aVar;
        if (za.a.f75286a.j() && (aVar2 = this.f9485d) != null) {
            aVar2.e(6);
        }
        lb.a aVar3 = this.f9485d;
        this.f9484c = aVar3 != null ? aVar3.k() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1591097232")) {
            iSurgeon2.surgeon$dispatch("1591097232", new Object[]{this});
        } else {
            RecyclerView recyclerView = this.f9484c;
            if (recyclerView != null) {
                b bVar = this.f9507z;
                recyclerView.removeOnScrollListener(bVar);
                RecyclerView recyclerView2 = this.f9484c;
                if (recyclerView2 != null) {
                    recyclerView2.addOnScrollListener(bVar);
                }
            }
            RecyclerView recyclerView3 = this.f9484c;
            r8.a aVar4 = this.f9487f;
            aVar4.d(recyclerView3);
            aVar4.c(this.f9482a);
        }
        lb.a aVar5 = this.f9485d;
        if (aVar5 != null) {
            aVar5.m(new h(this));
        }
        com.alibaba.aliexpress.android.search.core.loadmore.b bVar2 = new com.alibaba.aliexpress.android.search.core.loadmore.b(context, "appJustForYouNew", new f(this, 0), new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.recommend.RcmdController$register$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RcmdController rcmdController;
                KRHomeFragmentV5$registerRecommendService$4 kRHomeFragmentV5$registerRecommendService$4;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1150064778")) {
                    iSurgeon3.surgeon$dispatch("-1150064778", new Object[]{this});
                    return;
                }
                this.this$0.y(null).t(this.this$0.u());
                RcmdController rcmdController2 = this.this$0;
                nb.a aVarA = rcmdController2.A(rcmdController2.f9493l);
                List<List<n>> listA = aVarA != null ? aVarA.a() : null;
                if (listA == null || listA.isEmpty() || (kRHomeFragmentV5$registerRecommendService$4 = (rcmdController = this.this$0).f9495n) == null) {
                    return;
                }
                RcmdResultState rcmdResultStateZ = RcmdController.z(rcmdController, null, 6);
                RcmdController rcmdController3 = this.this$0;
                nb.a aVarA2 = rcmdController3.A(rcmdController3.f9493l);
                kRHomeFragmentV5$registerRecommendService$4.invoke(rcmdResultStateZ, aVarA2 != null ? aVarA2.a() : null, Boolean.FALSE);
            }
        });
        this.f9494m = bVar2;
        lb.a aVar6 = this.f9485d;
        if (aVar6 != null) {
            aVar6.d(bVar2);
        }
        v();
        v();
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV2 = v();
        if (bVarV2 != null) {
            bVarV2.C = C();
        }
        this.f9486e.d(new String[]{SearchEventType.BUS_CARD_REMOVE_INDEX, SearchEventType.RCMD_CLICK_WIND, SearchEventType.SEARCH_TAB_CLICK, SearchEventType.RCMD_AHE_VIEW_SHOW, SearchEventType.RCMD_HOME_TAP_JARVIS, SearchEventType.RCMD_HOME_CLICK_JARVIS, SearchEventType.RCMD_REQUEST_NEXT_PAGE, SearchEventType.RCMD_REQUEST_NEXT_PAGE_FOR_KR, SearchEventType.RCMD_REQUEST_NEXT_PAGE_FOR_KR_TO_NEXT, SearchEventType.BUS_CARD_SAVE_EXPOSURE_ITEM, SearchEventType.BUS_CARD_SAVE_CLICK_ITEM, SearchEventType.SEARCH_DSA_REFRESH_LIST, SearchEventType.SEARCH_LOAD_MORE}, this);
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV3 = v();
        if (bVarV3 != null) {
            bVarV3.j0("appJustForYouNew");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-324277282")) {
            iSurgeon3.surgeon$dispatch("-324277282", new Object[]{this, true});
        } else if (v() != null && (bVarV = v()) != null) {
            bVarV.f55874v = true;
        }
        JarvisManager.a().b(context, this.f9502u);
        return this;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668863914")) {
            iSurgeon.surgeon$dispatch("-668863914", new Object[]{this, Boolean.TRUE});
            return;
        }
        if (!tb.a.f69085a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
        if (bVarV == null) {
            return;
        }
        bVarV.D = true;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void m(@NotNull q<? super RcmdResultState, ? super List<? extends List<? extends n>>, ? super Boolean, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333187402")) {
            iSurgeon.surgeon$dispatch("1333187402", new Object[]{this, qVar});
        } else {
            this.f9495n = (KRHomeFragmentV5$registerRecommendService$4) qVar;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-641930258") ? ((Boolean) iSurgeon.surgeon$dispatch("-641930258", new Object[]{this})).booleanValue() : this.f9490i;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097213881")) {
            iSurgeon.surgeon$dispatch("-2097213881", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry : C().f().entrySet()) {
            com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
            if (bVarV != null) {
                bVarV.U(entry.getKey(), entry.getValue());
            }
        }
        this.f9493l = 0;
        y(null).n(this.f9504w);
    }

    @Override // androidx.p004lifecycle.i
    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028463620")) {
            iSurgeon.surgeon$dispatch("1028463620", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onDestroy(@NotNull x xVar) {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168631522")) {
            iSurgeon.surgeon$dispatch("168631522", new Object[]{this, xVar});
            return;
        }
        this.f9490i = false;
        C().c();
        x0 x0Var = this.f9499r;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.B();
        }
        this.f9499r = null;
        this.f9500s = null;
    }

    @Override // androidx.p004lifecycle.i
    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229584418")) {
            iSurgeon.surgeon$dispatch("-229584418", new Object[]{this, xVar});
            return;
        }
        try {
            if ("appJustForYouNew".equals(this.f9482a) && this.f9502u != null) {
                this.f9502u = null;
                JarvisManager.a().c(this.f9492k);
            }
            if (v() != null && "appJustForYouNew".equals(this.f9482a)) {
                xa.d.b(this.f9482a, this, new String[0]);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.p004lifecycle.i
    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118445685")) {
            iSurgeon.surgeon$dispatch("118445685", new Object[]{this, xVar});
            return;
        }
        try {
            if ("appJustForYouNew".equals(this.f9482a)) {
                xa.d.a(this.f9482a, this, new String[0]);
                String lastCacheKey = UTPageHitHelper.getInstance().getLastCacheKey();
                if (lastCacheKey != null && w.u(lastCacheKey, "ProductDetailActivity", false)) {
                    SortProductHelper sortProductHelper = SortProductHelper.f9527a;
                    if (sortProductHelper.k()) {
                        sortProductHelper.l();
                        com.alibaba.aliexpress.android.search.recommend.core.b bVarV = v();
                        lb.a aVar = this.f9485d;
                        ANCContainerView aNCContainerViewL = aVar != null ? aVar.l() : null;
                        nb.a aVar2 = B().get(Integer.valueOf(this.f9493l));
                        List<n> listB = aVar2 != null ? aVar2.b() : null;
                        List<n> list = p.g(listB) ? listB : null;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        sortProductHelper.n(bVarV, aNCContainerViewL, list, InstrumentAPI.support(iSurgeon2, "1034503559") ? (kv1.l) iSurgeon2.surgeon$dispatch("1034503559", new Object[]{this}) : (kv1.l) this.f9503v.getValue());
                    }
                }
                if (C().e() == null || !C().h()) {
                    return;
                }
                C().l();
                C().d();
            }
        } catch (Exception e12) {
            if (e12.getMessage() == null) {
                SortProductHelper.f9527a.r("main exception");
            } else {
                SortProductHelper.f9527a.r(e12.getMessage());
            }
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576714422")) {
            iSurgeon.surgeon$dispatch("-1576714422", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131792246")) {
            iSurgeon.surgeon$dispatch("-131792246", new Object[]{this, xVar});
        }
    }

    public final List<n> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89076647")) {
            return (List) iSurgeon.surgeon$dispatch("-89076647", new Object[]{this});
        }
        nb.a aVar = B().get(Integer.valueOf(this.f9493l));
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    public final com.alibaba.aliexpress.android.search.recommend.core.b v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-446075586") ? (com.alibaba.aliexpress.android.search.recommend.core.b) iSurgeon.surgeon$dispatch("-446075586", new Object[]{this}) : y(null).e();
    }

    @NotNull
    public final List<n> w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1600584578") ? (List) iSurgeon.surgeon$dispatch("1600584578", new Object[]{this}) : (List) this.f9491j.getValue();
    }

    public final Pair<Integer, Integer> x(RecyclerView.LayoutManager layoutManager) {
        Integer numValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "830493860")) {
            return (Pair) iSurgeon.surgeon$dispatch("830493860", new Object[]{this, layoutManager});
        }
        if (layoutManager == null || !(layoutManager instanceof StaggeredGridLayoutManager)) {
            return null;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
        kotlin.jvm.internal.i.e(iArrFindFirstVisibleItemPositions, "layoutManager.findFirstVisibleItemPositions(null)");
        if (iArrFindFirstVisibleItemPositions.length == 0) {
            numValueOf = null;
        } else {
            int i12 = iArrFindFirstVisibleItemPositions[0];
            int length = iArrFindFirstVisibleItemPositions.length - 1;
            if (1 <= length) {
                int i13 = 1;
                while (true) {
                    int i14 = iArrFindFirstVisibleItemPositions[i13];
                    if (i12 > i14) {
                        i12 = i14;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                }
            }
            numValueOf = Integer.valueOf(i12);
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        View viewFindViewByPosition = iIntValue != -1 ? staggeredGridLayoutManager.findViewByPosition(iIntValue) : null;
        int top = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
        if (!tb.a.f69085a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        return new Pair<>(Integer.valueOf(iIntValue), Integer.valueOf(top));
    }

    public final RcmdRequester y(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683211537")) {
            return (RcmdRequester) iSurgeon.surgeon$dispatch("683211537", new Object[]{this, num});
        }
        nb.a aVarA = A(num != null ? num.intValue() : this.f9493l);
        if ((aVarA != null ? aVarA.e() : null) == null && aVarA != null) {
            aVarA.j(new RcmdRequester(this.f9482a, this.f9483b, this.f9501t, this.f9487f));
        }
        RcmdRequester rcmdRequesterE = aVarA != null ? aVarA.e() : null;
        kotlin.jvm.internal.i.c(rcmdRequesterE);
        return rcmdRequesterE;
    }
}
