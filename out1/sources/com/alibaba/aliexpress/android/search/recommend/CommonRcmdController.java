package com.alibaba.aliexpress.android.search.recommend;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.p002lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.pop.feedback.NegativeFeedBackManager;
import com.alibaba.aliexpress.android.search.core.tab.RcmdTabBean;
import com.alibaba.aliexpress.android.search.recommend.constant.RcmdResultState;
import com.alibaba.aliexpress.android.search.recommend.core.SortProductHelper;
import com.alibaba.aliexpress.android.search.recommend.net.RcmdRequester;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.android.aesearch.recommend.module.jarvis.repo.RemoteJarvisDataSource;
import com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.module.addon.anc.biz.ui.AddOnPopupActivity;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.taobao.android.job.core.DAGTaskChain;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/android/search/recommend/CommonRcmdController;", "Lcom/alibaba/aliexpress/android/search/recommend/d;", "Lrb/c;", "Landroidx/lifecycle/i;", "<init>", "()V", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/CommonRcmdController\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,805:1\n215#2,2:806\n215#2,2:808\n215#2,2:810\n215#2,2:812\n215#2,2:819\n23#3,5:814\n23#3,5:821\n23#3,5:826\n23#3,5:831\n23#3,5:836\n23#3,5:841\n*S KotlinDebug\n*F\n+ 1 CommonRcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/CommonRcmdController\n*L\n413#1:806,2\n422#1:808,2\n430#1:810,2\n438#1:812,2\n481#1:819,2\n458#1:814,5\n533#1:821,5\n607#1:826,5\n622#1:831,5\n629#1:836,5\n726#1:841,5\n*E\n"})
public final class CommonRcmdController implements d, rb.c, androidx.p002lifecycle.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Object f7357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public RecyclerView f7358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ANCContainerView f7359d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Context f7364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpress.android.search.core.loadmore.b f7365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public Lambda f7366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public Lambda f7367l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public b9.b f7369n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final a9.a f7360e = new a9.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final r8.a f7361f = new r8.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final kotlin.e f7362g = kotlin.f.b(new kv1.a<HashMap<Integer, nb.a>>() { // from class: com.alibaba.aliexpress.android.search.recommend.CommonRcmdController$tabInfoMap$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HashMap<Integer, nb.a> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1599223761") ? (HashMap) iSurgeon.surgeon$dispatch("-1599223761", new Object[]{this}) : new HashMap<>();
        }
    });

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final kotlin.e f7368m = kotlin.f.b(new kv1.a<bb.d>() { // from class: com.alibaba.aliexpress.android.search.recommend.CommonRcmdController$windVaneManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final bb.d m140invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1695076796")) {
                return (bb.d) iSurgeon.surgeon$dispatch("-1695076796", new Object[]{this});
            }
            this.this$0.v();
            return new bb.d();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f7356a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final l8.b f7370o = new l8.b(k8.b.a.b(k8.b.f14397a, true, 4), new kv1.l<rb.d, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.recommend.CommonRcmdController$format$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((rb.d) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull rb.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "528167683")) {
                iSurgeon.surgeon$dispatch("528167683", new Object[]{this, dVar});
            } else {
                kotlin.jvm.internal.i.f(dVar, "event");
                this.this$0.f7360e.c(dVar);
            }
        }
    }, this.f7356a);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f7371p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final c f7372q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final a f7373r = new a();

    public static final class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7374a;

        public final boolean b(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "303697021")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("303697021", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
            }
            return i10 == 1 || i10 == 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-187121920")) {
                iSurgeon.surgeon$dispatch("-187121920", new Object[]{this, recyclerView, Integer.valueOf(i10)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 1 && NegativeFeedBackManager.b().c()) {
                NegativeFeedBackManager.b().d();
            }
            if (i10 == this.f7374a) {
                return;
            }
            if (b(i10) && b(this.f7374a)) {
                this.f7374a = i10;
                return;
            }
            Context context = recyclerView.getContext();
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                try {
                    if (i10 == 0) {
                        te.g.n().A(context);
                    } else if (i10 == 1 || i10 == 2) {
                        te.g.n().v(context);
                    }
                } catch (Throwable th2) {
                    ph.e.h("RcmdModule", th2, new Object[0]);
                }
            }
            this.f7374a = i10;
        }
    }

    @SourceDebugExtension({"SMAP\nCommonRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/CommonRcmdController$requestCallback$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,805:1\n215#2,2:806\n215#2,2:808\n215#2,2:810\n215#2,2:812\n23#3,5:814\n23#3,5:819\n*S KotlinDebug\n*F\n+ 1 CommonRcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/CommonRcmdController$requestCallback$1\n*L\n251#1:806,2\n265#1:808,2\n279#1:810,2\n284#1:812,2\n293#1:814,5\n305#1:819,5\n*E\n"})
    public static final class b implements u9.b<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, ke.e] */
        public static void d(CommonRcmdController commonRcmdController, ia.d dVar) {
            List<List<n>> listA;
            List<List<n>> listA2;
            ANCContainerView aNCContainerView;
            List<List<n>> listA3;
            List<List<n>> listA4;
            List<List<n>> listA5;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "301610858")) {
                iSurgeon.surgeon$dispatch("301610858", new Object[]{commonRcmdController, dVar});
                return;
            }
            try {
                Context context = commonRcmdController.f7364i;
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                if (CommonRcmdController.d(commonRcmdController, (Activity) context)) {
                    if (dVar == null || dVar.isSuccess()) {
                        List<w9.a> cells = dVar != null ? dVar.getCells() : null;
                        if (cells != null && !cells.isEmpty()) {
                            if (dVar != null) {
                                dVar.setRecyclerView(commonRcmdController.f7358c);
                            }
                            if (dVar == null) {
                                Iterator<Map.Entry<Integer, nb.a>> it = commonRcmdController.A().entrySet().iterator();
                                while (it.hasNext()) {
                                    it.next().getValue().g();
                                }
                                Lambda lambda = commonRcmdController.f7366k;
                                if (lambda != null) {
                                    lambda.invoke(CommonRcmdController.y(commonRcmdController, dVar, 2), (Object) null, Boolean.FALSE);
                                }
                                CommonRcmdController.p(commonRcmdController, dVar);
                                return;
                            }
                            ia.c cVarV = commonRcmdController.v();
                            dVar.n(cVarV != null ? Boolean.valueOf(cVarV.f14015v) : null);
                            Iterator<Map.Entry<Integer, nb.a>> it2 = commonRcmdController.A().entrySet().iterator();
                            while (it2.hasNext()) {
                                it2.next().getValue().g();
                            }
                            nb.a aVarZ = commonRcmdController.z(0);
                            if (aVarZ != null && (listA5 = aVarZ.a()) != null) {
                                listA5.clear();
                            }
                            Map<String, List<n>> models = dVar.getModels();
                            if (models != null) {
                                for (Map.Entry<String, List<n>> entry : models.entrySet()) {
                                    if (aVarZ != null && (listA4 = aVarZ.a()) != null) {
                                        listA4.addAll(q.b(entry.getValue()));
                                    }
                                }
                            }
                            if (aVarZ != null && (listA3 = aVarZ.a()) != null) {
                                List<w9.a> cells2 = dVar.getCells();
                                kotlin.jvm.internal.i.d(cells2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.vm.BaseANCViewModel>");
                                listA3.addAll(r.i(new List[]{p.b(cells2)}));
                            }
                            Lambda lambda2 = commonRcmdController.f7366k;
                            if (lambda2 != null) {
                                lambda2.invoke(CommonRcmdController.y(commonRcmdController, dVar, 6), aVarZ != null ? aVarZ.a() : null, Boolean.FALSE);
                            }
                            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                if (aVarZ != null && (listA2 = aVarZ.a()) != null) {
                                    listA2.size();
                                }
                                if (aVarZ != null && (listA = aVarZ.a()) != null) {
                                    listA.size();
                                }
                            }
                            if (commonRcmdController.f7369n == null && (aNCContainerView = commonRcmdController.f7359d) != null) {
                                b9.b bVar = new b9.b(aNCContainerView);
                                commonRcmdController.f7369n = bVar;
                                bVar.d();
                            }
                            AHEngine.e("detail", null);
                            CommonRcmdController.p(commonRcmdController, dVar);
                            return;
                        }
                    }
                    Iterator<Map.Entry<Integer, nb.a>> it3 = commonRcmdController.A().entrySet().iterator();
                    while (it3.hasNext()) {
                        it3.next().getValue().g();
                    }
                    Lambda lambda3 = commonRcmdController.f7366k;
                    if (lambda3 != null) {
                        lambda3.invoke(CommonRcmdController.y(commonRcmdController, dVar, 2), (Object) null, Boolean.FALSE);
                    }
                    CommonRcmdController.p(commonRcmdController, dVar);
                }
            } catch (Exception e10) {
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e10.getMessage();
                }
                Lambda lambda4 = commonRcmdController.f7366k;
                if (lambda4 != null) {
                    lambda4.invoke(CommonRcmdController.y(commonRcmdController, dVar, 2), (Object) null, Boolean.FALSE);
                }
                HashMap mapG = i0.g(new Pair[]{new Pair("scenario", commonRcmdController.f7356a)});
                mapG.put("message", kotlin.b.b(e10));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", "refresh");
                ?? r6 = commonRcmdController.f7357b;
                sb.a.C0186a.b(30002, 2, r6 != 0 ? r6.getPage() : null, String.valueOf(e10.getMessage()), mapG);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1182915377")) {
                iSurgeon.surgeon$dispatch("-1182915377", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            } else {
                u9.b.a.a(this, jSONObject, z10, str, z11);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            final int i10 = 0;
            final ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1372080583")) {
                iSurgeon.surgeon$dispatch("-1372080583", new Object[]{this, dVar});
                return;
            }
            final CommonRcmdController commonRcmdController = CommonRcmdController.this;
            Context context = commonRcmdController.f7364i;
            if (context instanceof Activity) {
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).runOnUiThread(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                CommonRcmdController.b.d((CommonRcmdController) commonRcmdController, (ia.d) dVar);
                                break;
                            case 1:
                                pr0.a.e((pr0.a) commonRcmdController, (DAGTaskChain) dVar);
                                break;
                            default:
                                RemoteJarvisDataSource.d((JarvisRequestUseCase.executeRequest.1) commonRcmdController, (GdmServerStatusException) dVar);
                                break;
                        }
                    }
                });
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1284691786")) {
                iSurgeon.surgeon$dispatch("1284691786", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    @SourceDebugExtension({"SMAP\nCommonRcmdController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/CommonRcmdController$requestLoadMoreCallback$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,805:1\n23#2,5:806\n23#2,5:811\n*S KotlinDebug\n*F\n+ 1 CommonRcmdController.kt\ncom/alibaba/aliexpress/android/search/recommend/CommonRcmdController$requestLoadMoreCallback$1\n*L\n361#1:806,5\n370#1:811,5\n*E\n"})
    public static final class c implements u9.b<ia.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, ke.e] */
        public static void d(CommonRcmdController commonRcmdController, ia.d dVar) {
            CopyOnWriteArrayList<n> cellsAllData;
            List<List<n>> listA;
            List<n> listB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-690413335")) {
                iSurgeon.surgeon$dispatch("-690413335", new Object[]{commonRcmdController, dVar});
                return;
            }
            try {
                Context context = commonRcmdController.f7364i;
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                if (CommonRcmdController.d(commonRcmdController, (Activity) context)) {
                    if (dVar == null || dVar.isSuccess()) {
                        List<w9.a> cells = dVar != null ? dVar.getCells() : null;
                        if (cells != null && !cells.isEmpty()) {
                            if (dVar != null) {
                                dVar.setRecyclerView(commonRcmdController.f7358c);
                            }
                            if (commonRcmdController.A().containsKey(0)) {
                                nb.a aVar = commonRcmdController.A().get(0);
                                if (aVar != null && (listB = aVar.b()) != null) {
                                    List<w9.a> cells2 = dVar != null ? dVar.getCells() : null;
                                    kotlin.jvm.internal.i.c(cells2);
                                    listB.addAll(cells2);
                                }
                                Lambda lambda = commonRcmdController.f7367l;
                                if (lambda != null) {
                                    RcmdResultState rcmdResultStateY = CommonRcmdController.y(commonRcmdController, dVar, 6);
                                    nb.a aVar2 = commonRcmdController.A().get(0);
                                    lambda.invoke(rcmdResultStateY, aVar2 != null ? aVar2.a() : null);
                                }
                                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                    nb.a aVar3 = commonRcmdController.A().get(0);
                                    if (aVar3 != null && (listA = aVar3.a()) != null) {
                                        listA.size();
                                    }
                                    if (dVar == null || (cellsAllData = dVar.getCellsAllData()) == null) {
                                        return;
                                    }
                                    cellsAllData.size();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    Lambda lambda2 = commonRcmdController.f7367l;
                    if (lambda2 != null) {
                        lambda2.invoke(CommonRcmdController.y(commonRcmdController, dVar, 2), (Object) null);
                    }
                }
            } catch (Exception e10) {
                Lambda lambda3 = commonRcmdController.f7367l;
                if (lambda3 != null) {
                    lambda3.invoke(CommonRcmdController.y(commonRcmdController, dVar, 2), (Object) null);
                }
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e10.getMessage();
                }
                HashMap mapG = i0.g(new Pair[]{new Pair("scenario", commonRcmdController.f7356a)});
                mapG.put("message", kotlin.b.b(e10));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", "loadMore");
                ?? r10 = commonRcmdController.f7357b;
                sb.a.C0186a.b(30002, 2, r10 != 0 ? r10.getPage() : null, String.valueOf(e10.getMessage()), mapG);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1362957366")) {
                iSurgeon.surgeon$dispatch("-1362957366", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            } else {
                u9.b.a.a(this, jSONObject, z10, str, z11);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            final int i10 = 0;
            final ia.d dVar = (ia.d) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225549410")) {
                iSurgeon.surgeon$dispatch("-1225549410", new Object[]{this, dVar});
                return;
            }
            final CommonRcmdController commonRcmdController = CommonRcmdController.this;
            Context context = commonRcmdController.f7364i;
            if (context instanceof Activity) {
                kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).runOnUiThread(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                CommonRcmdController.c.d((CommonRcmdController) commonRcmdController, (ia.d) dVar);
                                break;
                            case 1:
                                AIProductDetailFragment.R2((AIProductDetailFragment) commonRcmdController, (JSONObject) dVar);
                                break;
                            case 2:
                                pr0.a.c((pr0.a) commonRcmdController, (DAGTaskChain) dVar);
                                break;
                            default:
                                RemoteJarvisDataSource.e((JarvisRequestUseCase.executeRequest.1) commonRcmdController, (GdmBaseException) dVar);
                                break;
                        }
                    }
                });
            }
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "510074223")) {
                iSurgeon.surgeon$dispatch("510074223", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    public static void c(CommonRcmdController commonRcmdController, View view) {
        List<List<n>> listA;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561103475")) {
            iSurgeon.surgeon$dispatch("561103475", new Object[]{commonRcmdController, view});
            return;
        }
        kotlin.jvm.internal.i.f(commonRcmdController, "this$0");
        nb.a aVarZ = commonRcmdController.z(0);
        if (aVarZ != null && (listA = aVarZ.a()) != null) {
            size = listA.size();
        }
        if (size > 0) {
            x(commonRcmdController).o(commonRcmdController.f7372q);
        } else {
            x(commonRcmdController).r(commonRcmdController.f7371p);
        }
    }

    public static final boolean d(CommonRcmdController commonRcmdController, Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788804409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("788804409", new Object[]{commonRcmdController, activity})).booleanValue();
        }
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static final void p(CommonRcmdController commonRcmdController, ia.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134968834")) {
            iSurgeon.surgeon$dispatch("1134968834", new Object[]{commonRcmdController, dVar});
        } else {
            if (dVar == null || !dVar.j()) {
                return;
            }
            x(commonRcmdController).r(commonRcmdController.f7371p);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, ke.f] */
    public static RcmdRequester x(CommonRcmdController commonRcmdController) {
        commonRcmdController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244681252")) {
            return (RcmdRequester) iSurgeon.surgeon$dispatch("-244681252", new Object[]{commonRcmdController, null});
        }
        nb.a aVarZ = commonRcmdController.z(0);
        if ((aVarZ != null ? aVarZ.e() : null) == null && aVarZ != null) {
            aVarZ.j(new RcmdRequester(commonRcmdController.f7356a, commonRcmdController.f7357b, commonRcmdController.f7370o, commonRcmdController.f7361f));
        }
        RcmdRequester rcmdRequesterE = aVarZ != null ? aVarZ.e() : null;
        kotlin.jvm.internal.i.c(rcmdRequesterE);
        return rcmdRequesterE;
    }

    public static RcmdResultState y(CommonRcmdController commonRcmdController, ia.d dVar, int i10) {
        boolean z10 = (i10 & 4) == 0;
        commonRcmdController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893588561")) {
            return (RcmdResultState) iSurgeon.surgeon$dispatch("893588561", new Object[]{commonRcmdController, dVar, false, Boolean.valueOf(z10)});
        }
        if (z10) {
            return RcmdResultState.ERROR;
        }
        if (dVar == null) {
            return RcmdResultState.SUCCESS;
        }
        if (dVar.isFailed()) {
            return RcmdResultState.ERROR;
        }
        return !dVar.hasMore() ? RcmdResultState.FINISH : RcmdResultState.SUCCESS;
    }

    public final HashMap<Integer, nb.a> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-941391963") ? (HashMap) iSurgeon.surgeon$dispatch("-941391963", new Object[]{this}) : (HashMap) this.f7362g.getValue();
    }

    public final bb.d B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1081330780") ? (bb.d) iSurgeon.surgeon$dispatch("1081330780", new Object[]{this}) : (bb.d) this.f7368m.getValue();
    }

    @Nullable
    public final androidx.p002lifecycle.i C(@Nullable Context context, @Nullable String str, @Nullable ke.f fVar, @Nullable ANCContainerView aNCContainerView) {
        ia.c cVarV;
        ANCContainerView aNCContainerView2;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926331889")) {
            return (androidx.p002lifecycle.i) iSurgeon.surgeon$dispatch("926331889", new Object[]{this, context, str, fVar, Boolean.TRUE, aNCContainerView, null});
        }
        if (context == null) {
            return null;
        }
        this.f7363h = true;
        this.f7364i = context;
        this.f7356a = str;
        this.f7357b = fVar;
        this.f7359d = aNCContainerView;
        if (za.a.f17434a.j() && (aNCContainerView2 = this.f7359d) != null) {
            aNCContainerView2.setPreloadNumber(6);
        }
        this.f7358c = aNCContainerView != null ? aNCContainerView.getRecyclerView() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "127310501")) {
            iSurgeon2.surgeon$dispatch("127310501", new Object[]{this});
        } else {
            RecyclerView recyclerView = this.f7358c;
            if (recyclerView != null) {
                a aVar = this.f7373r;
                recyclerView.removeOnScrollListener(aVar);
                RecyclerView recyclerView2 = this.f7358c;
                if (recyclerView2 != null) {
                    recyclerView2.addOnScrollListener(aVar);
                }
            }
            RecyclerView recyclerView3 = this.f7358c;
            r8.a aVar2 = this.f7361f;
            aVar2.d(recyclerView3);
            aVar2.c(this.f7356a);
        }
        com.alibaba.aliexpress.android.search.core.loadmore.b bVar = new com.alibaba.aliexpress.android.search.core.loadmore.b(context, str, new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.recommend.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        CommonRcmdController.c((CommonRcmdController) this, view);
                        break;
                    case 1:
                        FeedbackButtonView.f((FeedbackButtonView) this, view);
                        break;
                    case 2:
                        AISkuSKUBottomBarView.l((AISkuSKUBottomBarView) this, view);
                        break;
                    case 3:
                        AddOnPopupActivity.n((AddOnPopupActivity) this, view);
                        break;
                    default:
                        SkyLoginOrRegisterFragment.R2((SkyLoginOrRegisterFragment) this, view);
                        break;
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.recommend.CommonRcmdController$register$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m138invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m138invoke() {
                CommonRcmdController commonRcmdController;
                Lambda lambda;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "588104098")) {
                    iSurgeon3.surgeon$dispatch("588104098", new Object[]{this});
                    return;
                }
                CommonRcmdController.x(this.this$0).t(this.this$0.u());
                CommonRcmdController commonRcmdController2 = this.this$0;
                commonRcmdController2.getClass();
                nb.a aVarZ = commonRcmdController2.z(0);
                List<List<n>> listA = aVarZ != null ? aVarZ.a() : null;
                if (listA == null || listA.isEmpty() || (lambda = (commonRcmdController = this.this$0).f7366k) == null) {
                    return;
                }
                RcmdResultState rcmdResultStateY = CommonRcmdController.y(commonRcmdController, null, 6);
                CommonRcmdController commonRcmdController3 = this.this$0;
                commonRcmdController3.getClass();
                nb.a aVarZ2 = commonRcmdController3.z(0);
                lambda.invoke(rcmdResultStateY, aVarZ2 != null ? aVarZ2.a() : null, Boolean.FALSE);
            }
        });
        this.f7365j = bVar;
        ANCContainerView aNCContainerView3 = this.f7359d;
        if (aNCContainerView3 != null) {
            aNCContainerView3.setLoadMoreProvider(bVar);
        }
        v();
        ia.c cVarV2 = v();
        if (cVarV2 != null) {
            cVarV2.C = B();
        }
        this.f7360e.d(new String[]{SearchEventType.BUS_CARD_REMOVE_INDEX, SearchEventType.RCMD_REQUEST_NEXT_PAGE, SearchEventType.RCMD_CLICK_WIND, SearchEventType.SEARCH_DSA_REFRESH_LIST}, this);
        ia.c cVarV3 = v();
        if (cVarV3 != null) {
            cVarV3.j0(str);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-938085655")) {
            iSurgeon3.surgeon$dispatch("-938085655", new Object[]{this, true});
            return this;
        }
        if (v() != null && (cVarV = v()) != null) {
            cVarV.f14015v = true;
        }
        return this;
    }

    public final void D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301837156")) {
            iSurgeon.surgeon$dispatch("301837156", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.f7359d;
        if (aNCContainerView != null) {
            ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, (Object) null);
        }
    }

    public final void E(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-513117928")) {
            iSurgeon.surgeon$dispatch("-513117928", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, AHESnapshotModel.KEY_BIZ_TYPE);
        this.f7356a = str;
        ia.c cVarV = v();
        if (cVarV == null) {
            return;
        }
        cVarV.j0(str);
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329950562")) {
            iSurgeon.surgeon$dispatch("-1329950562", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry : B().f().entrySet()) {
            ia.c cVarV = v();
            if (cVarV != null) {
                cVarV.U(entry.getKey(), entry.getValue());
            }
        }
        x(this).o(this.f7372q);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // rb.c
    public final void b(@NotNull rb.d dVar) {
        List<n> listB;
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275916755")) {
            iSurgeon.surgeon$dispatch("275916755", new Object[]{this, dVar});
        }
        kotlin.jvm.internal.i.f(dVar, "event");
        String strB = dVar.b();
        switch (strB.hashCode()) {
            case -288107023:
                if (strB.equals(SearchEventType.BUS_CARD_REMOVE_INDEX) && (dVar.c() instanceof n) && A().containsKey(0)) {
                    nb.a aVar = A().get(0);
                    if (aVar != null && (listB = aVar.b()) != null) {
                        List<n> list = listB;
                        Object objC = dVar.c();
                        p.a(list).remove(objC instanceof n ? (n) objC : null);
                    }
                    Lambda lambda = this.f7366k;
                    if (lambda != null) {
                        RcmdResultState rcmdResultStateY = y(this, null, 6);
                        nb.a aVar2 = A().get(0);
                        lambda.invoke(rcmdResultStateY, aVar2 != null ? aVar2.a() : null, Boolean.FALSE);
                    }
                }
                break;
            case -29764234:
                if (strB.equals(SearchEventType.RCMD_CLICK_WIND) && dVar.d().length >= 6) {
                    try {
                        Object obj = dVar.d()[0];
                        bb.b bVar = obj instanceof bb.b ? (bb.b) obj : null;
                        Object obj2 = dVar.d()[1];
                        AHEListBean aHEListBean = obj2 instanceof AHEListBean ? (AHEListBean) obj2 : null;
                        Object obj3 = dVar.d()[2];
                        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
                        Object obj4 = dVar.d()[3];
                        String str = obj4 instanceof String ? (String) obj4 : null;
                        Object obj5 = dVar.d()[4];
                        Map<String, String> map2 = obj5 instanceof Map ? (Map) obj5 : null;
                        Object obj6 = dVar.d()[5];
                        JSONObject jSONObject = obj6 instanceof JSONObject ? (JSONObject) obj6 : null;
                        String string = jSONObject != null ? jSONObject.toString() : null;
                        Object objC2 = dVar.c();
                        bb.d.a aVar3 = objC2 instanceof bb.d.a ? (bb.d.a) objC2 : null;
                        if (za.b.f17439a.m() && aHEListBean != null && bb.e.f4536a.a(str) && !B().g(aHEListBean)) {
                            if (aVar3 != null) {
                                B().k(aVar3);
                            }
                            B().b(aHEListBean, num != null ? num.intValue() : 0, bVar);
                            ia.c cVarV = v();
                            Map<String, String> mapE0 = cVarV != null ? cVarV.e0() : null;
                            if (mapE0 == null) {
                                map = map2;
                            } else {
                                if (map2 != null) {
                                    mapE0.putAll(map2);
                                }
                                map = mapE0;
                            }
                            bb.d dVarB = B();
                            if (str == null) {
                                str = CodeInputView.EMPTY_TEXT;
                            }
                            List<n> listU = u();
                            String itemId = aHEListBean.getItemId();
                            String str2 = itemId == null ? CodeInputView.EMPTY_TEXT : itemId;
                            ia.c cVarV2 = v();
                            dVarB.j(aHEListBean, str, listU, str2, map, string, cVarV2 != null ? cVarV2.a0() : null);
                            break;
                        }
                    } catch (Exception e10) {
                        if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                            e10.getMessage();
                            return;
                        }
                        return;
                    }
                }
                break;
            case 900832934:
                if (strB.equals(SearchEventType.SEARCH_DSA_REFRESH_LIST)) {
                    this.f7370o.h();
                    break;
                }
                break;
            case 1940005300:
                if (strB.equals(SearchEventType.RCMD_REQUEST_NEXT_PAGE)) {
                    for (Map.Entry<String, String> entry : B().f().entrySet()) {
                        ia.c cVarV3 = v();
                        if (cVarV3 != null) {
                            cVarV3.U(entry.getKey(), entry.getValue());
                        }
                    }
                    x(this).o(this.f7372q);
                    break;
                }
                break;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967059414")) {
            iSurgeon.surgeon$dispatch("1967059414", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry : B().f().entrySet()) {
            ia.c cVarV = v();
            if (cVarV != null) {
                cVarV.U(entry.getKey(), entry.getValue());
            }
        }
        x(this).r(this.f7371p);
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void f(@NotNull u9.c<ia.d> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814641882")) {
            iSurgeon.surgeon$dispatch("-814641882", new Object[]{this, cVar});
        } else {
            d.a.a(this, cVar);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void g(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844992834")) {
            iSurgeon.surgeon$dispatch("-1844992834", new Object[]{this, str, str2});
            return;
        }
        ia.c cVarV = v();
        if (cVarV != null) {
            cVarV.U(str, str2);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void h(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581619352")) {
            iSurgeon.surgeon$dispatch("-1581619352", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        RcmdTabBean.INSTANCE.b(z10);
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void i() {
        Object obj;
        List<List<n>> listA;
        List<n> list;
        List<List<n>> listA2;
        List<n> list2;
        List<List<n>> listA3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901985181")) {
            iSurgeon.surgeon$dispatch("901985181", new Object[]{this});
            return;
        }
        try {
            nb.a aVar = A().get(0);
            if (((aVar == null || (listA3 = aVar.a()) == null) ? 0 : listA3.size()) > 0) {
                nb.a aVar2 = A().get(0);
                if (((aVar2 == null || (listA2 = aVar2.a()) == null || (list2 = listA2.get(0)) == null) ? 0 : list2.size()) > 0) {
                    ANCContainerView aNCContainerView = this.f7359d;
                    n nVarValueOf = null;
                    if (aNCContainerView != null) {
                        nb.a aVar3 = A().get(0);
                        if (aVar3 != null && (listA = aVar3.a()) != null && (list = listA.get(0)) != null) {
                            nVarValueOf = list.get(0);
                        }
                        kotlin.jvm.internal.i.c(nVarValueOf);
                        nVarValueOf = Integer.valueOf(aNCContainerView.getDataPositionByModel(nVarValueOf));
                    }
                    if (nVarValueOf != null && nVarValueOf.intValue() > 0) {
                        if (!tb.a.f16105a.a()) {
                            Log.isLoggable("SearchFlowLog", 2);
                        }
                        ANCContainerView aNCContainerView2 = this.f7359d;
                        if (aNCContainerView2 != null) {
                            ANCContainerView.scrollToPosition$default(aNCContainerView2, nVarValueOf.intValue(), 0, false, 6, (Object) null);
                        }
                    }
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                th3.getMessage();
            }
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void j(@NotNull kv1.p<? super RcmdResultState, ? super List<? extends List<? extends n>>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566192588")) {
            iSurgeon.surgeon$dispatch("-1566192588", new Object[]{this, pVar});
        } else {
            this.f7367l = (Lambda) pVar;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    @Nullable
    public final androidx.p002lifecycle.i k(@Nullable Context context, @Nullable KRHomeFragmentV5 kRHomeFragmentV5, @Nullable lb.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629596185")) {
            return (androidx.p002lifecycle.i) iSurgeon.surgeon$dispatch("-629596185", new Object[]{this, context, "appJustForYouNew", kRHomeFragmentV5, Boolean.TRUE, aVar});
        }
        return null;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777655979")) {
            iSurgeon.surgeon$dispatch("777655979", new Object[]{this, Boolean.TRUE});
            return;
        }
        if (!tb.a.f16105a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        ia.c cVarV = v();
        if (cVarV == null) {
            return;
        }
        cVarV.D = true;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void m(@NotNull kv1.q<? super RcmdResultState, ? super List<? extends List<? extends n>>, ? super Boolean, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170275103")) {
            iSurgeon.surgeon$dispatch("170275103", new Object[]{this, qVar});
        } else {
            this.f7366k = (Lambda) qVar;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912968381") ? ((Boolean) iSurgeon.surgeon$dispatch("-912968381", new Object[]{this})).booleanValue() : this.f7363h;
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.d
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733966684")) {
            iSurgeon.surgeon$dispatch("733966684", new Object[]{this});
            return;
        }
        for (Map.Entry<String, String> entry : B().f().entrySet()) {
            ia.c cVarV = v();
            if (cVarV != null) {
                cVarV.U(entry.getKey(), entry.getValue());
            }
        }
        x(this).n(this.f7371p);
    }

    @Override // androidx.p002lifecycle.i
    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282640945")) {
            iSurgeon.surgeon$dispatch("-1282640945", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538834039")) {
            iSurgeon.surgeon$dispatch("1538834039", new Object[]{this, xVar});
        } else {
            this.f7363h = false;
            B().c();
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "942789811")) {
            iSurgeon.surgeon$dispatch("942789811", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102308416")) {
            iSurgeon.surgeon$dispatch("2102308416", new Object[]{this, xVar});
            return;
        }
        try {
            if (bb.e.f4536a.a(this.f7356a)) {
                xa.d.a(this.f7356a, this, new String[0]);
                if (B().e() == null || !B().h()) {
                    return;
                }
                B().l();
                B().d();
            }
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                SortProductHelper.f7422a.r("main exception");
            } else {
                SortProductHelper.f7422a.r(e10.getMessage());
            }
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404340193")) {
            iSurgeon.surgeon$dispatch("-404340193", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648163051")) {
            iSurgeon.surgeon$dispatch("-648163051", new Object[]{this, xVar});
        }
    }

    public final void q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260889266")) {
            iSurgeon.surgeon$dispatch("260889266", new Object[]{this, "originalUrl", str});
            return;
        }
        ia.c cVarV = v();
        if (cVarV != null) {
            cVarV.T("originalUrl", str);
        }
    }

    public final void s(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1602293408")) {
            iSurgeon.surgeon$dispatch("-1602293408", new Object[]{this, str, str2});
            return;
        }
        ia.c cVarV = v();
        if (cVarV != null) {
            cVarV.U(str, str2);
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545989545")) {
            iSurgeon.surgeon$dispatch("-545989545", new Object[]{this});
            return;
        }
        String[] strArr = {SearchEventType.BUS_CARD_REMOVE_INDEX, SearchEventType.RCMD_REQUEST_NEXT_PAGE, SearchEventType.RCMD_CLICK_WIND, SearchEventType.SEARCH_DSA_REFRESH_LIST};
        a9.a aVar = this.f7360e;
        aVar.f(strArr, this);
        aVar.a();
    }

    public final List<n> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1237814226")) {
            return (List) iSurgeon.surgeon$dispatch("-1237814226", new Object[]{this});
        }
        nb.a aVar = A().get(0);
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    public final ia.c v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "784141330") ? (ia.c) iSurgeon.surgeon$dispatch("784141330", new Object[]{this}) : x(this).e();
    }

    @Nullable
    public final com.alibaba.aliexpress.android.search.core.loadmore.b w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "546729363") ? (com.alibaba.aliexpress.android.search.core.loadmore.b) iSurgeon.surgeon$dispatch("546729363", new Object[]{this}) : this.f7365j;
    }

    public final nb.a z(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626168573")) {
            return (nb.a) iSurgeon.surgeon$dispatch("626168573", new Object[]{this, Integer.valueOf(i10)});
        }
        if (A().containsKey(Integer.valueOf(i10))) {
            return A().get(Integer.valueOf(i10));
        }
        nb.a aVar = new nb.a();
        aVar.l(i10);
        A().put(Integer.valueOf(i10), aVar);
        return aVar;
    }
}
