package com.alibaba.aliexpress.android.search.image.presenter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.credentials.d1;
import androidx.p002lifecycle.w;
import androidx.p002lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.CommonAHEModsBean;
import com.alibaba.aliexpress.android.search.core.ahe.viewmodel.CommonAHEDelegate;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackContainer;
import com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackScene;
import com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidViewDelegate;
import com.alibaba.aliexpress.android.search.image.similar.ImageSearchSimilarBeanV3;
import com.alibaba.aliexpress.android.search.image.similar.ImageSearchSimilarDelegate;
import com.alibaba.aliexpress.android.search.image.sortbar.ImageSortBarDelegate;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreDelegate;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.solution.AncAppBarLayout;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuTextItemView;
import com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.cart.biz.components.uni_productitem.PriceReductionDialog;
import com.aliexpress.module.imagesearchv2.view.ImageSearchFrameLayout;
import com.aliexpress.module.qrcode.guide.QRGuideDialogFragment;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletValueFragment;
import com.taobao.message.common.inter.service.listener.DataInfo;
import dh0.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\t\nJ\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter;", "Lrb/c;", "Landroidx/lifecycle/w;", "Lcom/aliexpress/service/eventcenter/a;", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "InnerLifeCycleCallback", "PageState", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSearchV3Presenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchV3Presenter.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter\n+ 2 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1017:1\n13#2:1018\n13#2:1019\n13#2:1020\n13#2:1021\n13#2:1022\n13#2:1023\n13#2:1024\n13#2:1025\n1#3:1026\n24#4,4:1027\n24#4,4:1031\n24#4,4:1035\n24#4,4:1041\n24#4,4:1045\n24#4,4:1049\n24#4,4:1053\n24#4,4:1057\n24#4,4:1061\n24#4,4:1071\n215#5,2:1039\n215#5,2:1065\n215#5,2:1067\n215#5,2:1069\n*S KotlinDebug\n*F\n+ 1 ImageSearchV3Presenter.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter\n*L\n161#1:1018\n162#1:1019\n163#1:1020\n164#1:1021\n165#1:1022\n167#1:1023\n168#1:1024\n285#1:1025\n392#1:1027,4\n406#1:1031,4\n426#1:1035,4\n435#1:1041,4\n459#1:1045,4\n516#1:1049,4\n539#1:1053,4\n543#1:1057,4\n549#1:1061,4\n908#1:1071,4\n431#1:1039,2\n778#1:1065,2\n789#1:1067,2\n812#1:1069,2\n*E\n"})
public final class ImageSearchV3Presenter implements rb.c, w, com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public x0 A;

    @NotNull
    public final l8.b B;

    @NotNull
    public final eb.d C;

    @Nullable
    public com.alibaba.aliexpress.android.search.image.similar.a D;

    @Nullable
    public JSONObject E;
    public boolean F;

    @Nullable
    public i G;

    @Nullable
    public ImageSearchV3Presenter$registerAEPopBroadcast$1$1 H;
    public boolean I;

    @NotNull
    public final a J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f7209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f7210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ANCContainerView f7211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AncAppBarLayout f7212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f7213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f7214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f7215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public FrameLayout f7216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public FeedbackContainer f7217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public FrameLayout f7218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpress.android.search.core.loadmore.b f7219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final db.b f7220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public ImageSearchV3Presenter$format$1 f7221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public c f7222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final d f7223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpress.android.search.image.presenter.a f7224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final InnerLifeCycleCallback f7225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final HashSet<String> f7226r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public String f7227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f7228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7229u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public ea.a f7230v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f7231w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public String f7232x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f7233y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final Handler f7234z;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter$InnerLifeCycleCallback;", "Landroidx/lifecycle/i;", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class InnerLifeCycleCallback implements androidx.p002lifecycle.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public InnerLifeCycleCallback() {
        }

        @Override // androidx.p002lifecycle.i
        public final void onCreate(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-537513898")) {
                iSurgeon.surgeon$dispatch("-537513898", new Object[]{this, xVar});
            }
        }

        @Override // androidx.p002lifecycle.i
        public final void onDestroy(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1132031280")) {
                iSurgeon.surgeon$dispatch("-1132031280", new Object[]{this, xVar});
            } else {
                ImageSearchV3Presenter.this.u();
            }
        }

        @Override // androidx.p002lifecycle.i
        public final void onPause(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1659562828")) {
                iSurgeon.surgeon$dispatch("1659562828", new Object[]{this, xVar});
            } else {
                ImageSearchV3Presenter.this.v();
            }
        }

        @Override // androidx.p002lifecycle.i
        public final void onResume(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1447531833")) {
                iSurgeon.surgeon$dispatch("-1447531833", new Object[]{this, xVar});
            } else {
                ImageSearchV3Presenter.this.w();
            }
        }

        @Override // androidx.p002lifecycle.i
        public final void onStart(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "312432824")) {
                iSurgeon.surgeon$dispatch("312432824", new Object[]{this, xVar});
            }
        }

        @Override // androidx.p002lifecycle.i
        public final void onStop(@NotNull x xVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "206242652")) {
                iSurgeon.surgeon$dispatch("206242652", new Object[]{this, xVar});
            } else {
                ImageSearchV3Presenter.this.x();
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter$PageState;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "LOADING", "ERROR", "DONE", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum PageState {
        LOADING,
        ERROR,
        DONE
    }

    @SourceDebugExtension({"SMAP\nImageSearchV3Presenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchV3Presenter.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter$callback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,1017:1\n1747#2,3:1018\n1747#2,3:1021\n1855#2,2:1024\n800#2,11:1026\n1855#2,2:1037\n24#3,4:1039\n24#3,4:1043\n24#3,4:1047\n24#3,4:1051\n24#3,4:1055\n*S KotlinDebug\n*F\n+ 1 ImageSearchV3Presenter.kt\ncom/alibaba/aliexpress/android/search/image/presenter/ImageSearchV3Presenter$callback$1\n*L\n594#1:1018,3\n595#1:1021,3\n601#1:1024,2\n614#1:1026,11\n614#1:1037,2\n625#1:1039,4\n633#1:1043,4\n641#1:1047,4\n646#1:1051,4\n651#1:1055,4\n*E\n"})
    public static final class a implements u9.b<cb.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [gb.a, java.lang.Object] */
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
        public static void d(a aVar, cb.a aVar2, ImageSearchV3Presenter imageSearchV3Presenter) {
            Object obj;
            boolean z10;
            boolean z11;
            cb.a aVarT;
            ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3C;
            cb.a aVarT2;
            b bVarE;
            cb.a aVarT3;
            List<w9.a> cells;
            JSONObject data;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-227020497")) {
                iSurgeon.surgeon$dispatch("-227020497", new Object[]{aVar, aVar2, imageSearchV3Presenter});
                return;
            }
            kotlin.jvm.internal.i.f(aVar, "this$0");
            kotlin.jvm.internal.i.f(imageSearchV3Presenter, "this$1");
            eb.d dVar = imageSearchV3Presenter.C;
            cb.a aVar3 = null;
            try {
                if (aVar2 != null) {
                    if (aVar2.v()) {
                        if (aVar2.isFailed() || aVar2.getCellsCount() == 0) {
                            imageSearchV3Presenter.E(PageState.ERROR);
                        } else {
                            imageSearchV3Presenter.E(PageState.DONE);
                        }
                    }
                    aVar2.setAheEngine(imageSearchV3Presenter.A);
                    ANCContainerView aNCContainerView = imageSearchV3Presenter.f7211c;
                    if (aNCContainerView == null) {
                        kotlin.jvm.internal.i.o("ancContainer");
                        throw null;
                    }
                    aVar2.setRecyclerView(aNCContainerView.getRecyclerView());
                    ArrayList arrayList = new ArrayList();
                    b bVarE2 = dVar.e();
                    cb.a aVarT4 = bVarE2 != null ? bVarE2.T() : null;
                    w9.a aVarF = aVarT4 != null ? aVarT4.f() : null;
                    fb.b bVarK = aVarT4 != null ? aVarT4.k() : null;
                    List<w9.a> listM = aVarT4 != null ? aVarT4.m() : null;
                    if (listM == null) {
                        listM = EmptyList.INSTANCE;
                    }
                    List<w9.a> listD = aVarT4 != null ? aVarT4.d() : null;
                    if (listD == null) {
                        listD = EmptyList.INSTANCE;
                    }
                    List<w9.a> list = listM;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((w9.a) it.next()) == aVarF) {
                                    z10 = true;
                                    break;
                                }
                            } else {
                                z10 = false;
                                break;
                            }
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                    List<w9.a> list2 = listM;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((w9.a) it2.next()) == bVarK) {
                                    z11 = true;
                                    break;
                                }
                            } else {
                                z11 = false;
                                break;
                            }
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                    w9.a aVar4 = (!z10 && (z11 || aVarF == null)) ? bVarK : aVarF;
                    for (w9.a aVar5 : listM) {
                        if (aVar5 != aVarF && aVar5 != bVarK && !arrayList.contains(aVar5)) {
                            arrayList.add(aVar5);
                        }
                    }
                    if (aVar4 != null && !arrayList.contains(aVar4)) {
                        arrayList.add(aVar4);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listM) {
                        if (obj2 instanceof com.alibaba.aliexpress.android.search.core.header.ahe.d) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((com.alibaba.aliexpress.android.search.core.header.ahe.d) it3.next()).S0(false);
                    }
                    if (bVarK != null) {
                        bVarK.S0(false);
                    }
                    w9.a aVar6 = (w9.a) y.I(arrayList);
                    if (aVar6 instanceof com.alibaba.aliexpress.android.search.core.header.ahe.d) {
                        ((com.alibaba.aliexpress.android.search.core.header.ahe.d) aVar6).S0(true);
                    } else if (aVar6 instanceof fb.b) {
                        ((fb.b) aVar6).S0(true);
                    }
                    List listB = y.B(listD);
                    w9.a aVarA = aVar2.a();
                    if (aVarA == null && (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2))) {
                        aVar2.v();
                    }
                    if (aVarA != null) {
                        BaseSearchBean bean = aVarA.getBean();
                        CommonAHEModsBean commonAHEModsBean = bean instanceof CommonAHEModsBean ? (CommonAHEModsBean) bean : null;
                        if (commonAHEModsBean != null && (data = commonAHEModsBean.getData()) != null) {
                            data.getString("atmosphereType");
                        }
                        BaseSearchBean bean2 = aVarA.getBean();
                        if (imageSearchV3Presenter.p(bean2 instanceof CommonAHEModsBean ? (CommonAHEModsBean) bean2 : null)) {
                            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                                aVar2.v();
                            }
                            if (aVar2.v() && (bVarE = dVar.e()) != null && (aVarT3 = bVarE.T()) != null && (cells = aVarT3.getCells()) != null) {
                                cells.add(0, aVarA);
                            }
                        } else {
                            BaseSearchBean bean3 = aVarA.getBean();
                            if (imageSearchV3Presenter.q(bean3 instanceof CommonAHEModsBean ? (CommonAHEModsBean) bean3 : null)) {
                                if (aVar2.v()) {
                                    if (!tb.a.f16105a.a()) {
                                        Log.isLoggable("SearchFlowLog", 2);
                                    }
                                    ImageSearchV3Presenter.d(imageSearchV3Presenter, arrayList, listB, aVarA);
                                } else if (!tb.a.f16105a.a()) {
                                    Log.isLoggable("SearchFlowLog", 2);
                                }
                            } else if (!tb.a.f16105a.a()) {
                                Log.isLoggable("SearchFlowLog", 2);
                            }
                        }
                    }
                    if (aVar2.v()) {
                        ANCContainerView aNCContainerView2 = imageSearchV3Presenter.f7211c;
                        if (aNCContainerView2 == null) {
                            kotlin.jvm.internal.i.o("ancContainer");
                            throw null;
                        }
                        aNCContainerView2.setPendingAnchorPosition(0, 0);
                    }
                    b bVarE3 = dVar.e();
                    List<w9.a> cells2 = (bVarE3 == null || (aVarT2 = bVarE3.T()) == null) ? null : aVarT2.getCells();
                    kotlin.jvm.internal.i.d(cells2, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.anc.core.container.pojo.IAncItemModel>");
                    c cVar = imageSearchV3Presenter.f7222n;
                    if (cVar != null) {
                        cVar.e(ImageSearchV3Presenter.e(imageSearchV3Presenter, listB, cells2), arrayList);
                    }
                    ImageSearchV3Presenter.f(imageSearchV3Presenter, aVar2);
                    if (imageSearchV3Presenter.f7228t == -1) {
                        imageSearchV3Presenter.f7228t = System.currentTimeMillis();
                    }
                    b bVarE4 = dVar.e();
                    if (bVarE4 != null && (aVarT = bVarE4.T()) != null && (imageSearchSimilarBeanV3C = aVarT.c()) != null) {
                        com.alibaba.aliexpress.android.search.image.similar.a aVar7 = new com.alibaba.aliexpress.android.search.image.similar.a();
                        aVar7.O0(imageSearchSimilarBeanV3C);
                        AncAppBarLayout ancAppBarLayout = imageSearchV3Presenter.f7212d;
                        if (ancAppBarLayout == null) {
                            kotlin.jvm.internal.i.o("appBar");
                            throw null;
                        }
                        AncAppBarLayout.setData$default(ancAppBarLayout, (List) null, r.i(new com.alibaba.aliexpress.android.search.image.similar.a[]{aVar7}), (dt.a) null, 4, (Object) null);
                        imageSearchV3Presenter.D = aVar7;
                    }
                    if (!aVar2.isSuccess()) {
                        com.alibaba.aliexpress.android.search.core.loadmore.b bVar = imageSearchV3Presenter.f7219k;
                        if (bVar != null) {
                            bVar.b(LoadMoreState.STATE_FAILURE, null);
                        }
                    } else if (!aVar2.hasMore()) {
                        com.alibaba.aliexpress.android.search.core.loadmore.b bVar2 = imageSearchV3Presenter.f7219k;
                        if (bVar2 != null) {
                            bVar2.b(LoadMoreState.STATE_NO_MORE, null);
                        }
                    } else if (aVar2.getCellsCount() == 0) {
                        com.alibaba.aliexpress.android.search.core.loadmore.b bVar3 = imageSearchV3Presenter.f7219k;
                        if (bVar3 != null) {
                            bVar3.b(LoadMoreState.STATE_FAILURE, null);
                        }
                    } else {
                        com.alibaba.aliexpress.android.search.core.loadmore.b bVar4 = imageSearchV3Presenter.f7219k;
                        if (bVar4 != null) {
                            bVar4.b(LoadMoreState.STATE_COMPLETE, null);
                        }
                    }
                    com.alibaba.aliexpress.android.search.image.presenter.a aVarN = imageSearchV3Presenter.n();
                    if (aVarN != null) {
                        aVarN.a(aVar2);
                    }
                    aVar3 = aVar2;
                } else {
                    imageSearchV3Presenter.E(PageState.ERROR);
                    com.alibaba.aliexpress.android.search.core.loadmore.b bVar5 = imageSearchV3Presenter.f7219k;
                    if (bVar5 != null) {
                        bVar5.b(LoadMoreState.STATE_FAILURE, null);
                        aVar3 = kotlin.l.a;
                    }
                }
                obj = Result.constructor-impl(aVar3);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                th3.printStackTrace();
                HashMap mapG = i0.g(new Pair[]{new Pair("scenario", "imageSearch")});
                mapG.put("message", kotlin.b.b(th3));
                mapG.put("renderType", "loadData");
                mapG.put("renderOperate", (aVar2 == null || !aVar2.v()) ? "loadMore" : "refresh");
                sb.a.C0186a.b(30002, 2, imageSearchV3Presenter.f7210b.getPageTracker().getPage(), String.valueOf(th3.getMessage()), mapG);
            }
        }

        @Override // u9.b
        public final void b(@Nullable JSONObject jSONObject, boolean z10, @Nullable String str, boolean z11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "358178418")) {
                iSurgeon.surgeon$dispatch("358178418", new Object[]{this, jSONObject, Boolean.valueOf(z10), str, Boolean.valueOf(z11)});
            } else {
                u9.b.a.a(this, jSONObject, z10, str, z11);
            }
        }

        @Override // u9.b
        public final void c(w9.b bVar) {
            final int i10 = 0;
            final cb.a aVar = (cb.a) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "6771758")) {
                iSurgeon.surgeon$dispatch("6771758", new Object[]{this, aVar});
                return;
            }
            u9.b.a.c(this, aVar);
            final ImageSearchV3Presenter imageSearchV3Presenter = ImageSearchV3Presenter.this;
            imageSearchV3Presenter.f7234z.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.image.presenter.j
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            ImageSearchV3Presenter.a.d((ImageSearchV3Presenter.a) this, (cb.a) aVar, (ImageSearchV3Presenter) imageSearchV3Presenter);
                            break;
                        default:
                            lm1.g.f((lm1.g) this, aVar, (DataInfo) imageSearchV3Presenter);
                            break;
                    }
                }
            });
        }

        @Override // u9.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1558662713")) {
                iSurgeon.surgeon$dispatch("-1558662713", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$registerAEPopBroadcast$1$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$format$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$searchSource$1] */
    public ImageSearchV3Presenter(@NotNull Context context, @NotNull gb.a aVar) {
        Object obj;
        this.f7209a = context;
        this.f7210b = aVar;
        db.b bVar = new db.b();
        this.f7220l = bVar;
        this.f7221m = new kv1.l<rb.d, kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$format$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((rb.d) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull rb.d dVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1954722051")) {
                    iSurgeon.surgeon$dispatch("1954722051", new Object[]{this, dVar});
                } else {
                    kotlin.jvm.internal.i.f(dVar, "event");
                    this.this$0.f7220l.a(dVar);
                }
            }
        };
        this.f7223o = new d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$searchSource$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m136invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m136invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1268942461")) {
                    iSurgeon.surgeon$dispatch("-1268942461", new Object[]{this});
                } else {
                    ImageSearchV3Presenter imageSearchV3Presenter = this.this$0;
                    imageSearchV3Presenter.C.n(imageSearchV3Presenter.J);
                }
            }
        });
        InnerLifeCycleCallback innerLifeCycleCallback = new InnerLifeCycleCallback();
        this.f7225q = innerLifeCycleCallback;
        this.f7226r = new HashSet<>();
        this.f7227s = CodeInputView.EMPTY_TEXT;
        this.f7228t = -1L;
        this.f7233y = 1;
        this.f7234z = new Handler(Looper.getMainLooper());
        this.A = k8.b.a.b(k8.b.f14397a, false, 4);
        l8.b bVar2 = new l8.b(this.A, this.f7221m, aVar.getPageTracker().getPage());
        this.B = bVar2;
        this.C = new eb.d(aVar.getPageTracker(), bVar2);
        aVar.getLifeCycle().a(innerLifeCycleCallback);
        bVar.c(new String[]{SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_SORT, SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_RAPID, SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_NORMAL, SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_JSON, SearchEventType.BUS_IMAGE_SEARCH_BEFORE_REQUEST, SearchEventType.BUS_IMAGE_SEARCH_AFTER_REQUEST, SearchEventType.SEARCH_DSA_REFRESH_LIST}, this);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2851230")) {
            iSurgeon.surgeon$dispatch("-2851230", new Object[]{this});
        } else {
            try {
                EventCenter eventCenterB = EventCenter.b();
                EventType.ThreadMode threadMode = EventType.ThreadMode.MainThread;
                eventCenterB.e(this, new EventType[]{EventType.build("AEPopBroadcast", 0, threadMode), EventType.build("AEPopBroadcast", 0, threadMode)});
                if (this.H == null) {
                    this.H = new BroadcastReceiver() { // from class: com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$registerAEPopBroadcast$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // android.content.BroadcastReceiver
                        public void onReceive(@Nullable Context context2, @Nullable Intent intent) {
                            Bundle extras;
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1552891609")) {
                                iSurgeon2.surgeon$dispatch("1552891609", new Object[]{this, context2, intent});
                            } else {
                                this.$this_runCatching.o((intent == null || (extras = intent.getExtras()) == null) ? null : extras.get("param"));
                            }
                        }
                    };
                    l2.a aVarB = l2.a.b(context);
                    ImageSearchV3Presenter$registerAEPopBroadcast$1$1 imageSearchV3Presenter$registerAEPopBroadcast$1$1 = this.H;
                    kotlin.jvm.internal.i.c(imageSearchV3Presenter$registerAEPopBroadcast$1$1);
                    aVarB.c(imageSearchV3Presenter$registerAEPopBroadcast$1$1, new IntentFilter("AEPopBroadcast"));
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null && (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2))) {
                th3.getMessage();
            }
        }
        this.J = new a();
    }

    public static void a(ImageSearchV3Presenter imageSearchV3Presenter, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913227145")) {
            iSurgeon.surgeon$dispatch("913227145", new Object[]{imageSearchV3Presenter, view});
            return;
        }
        kotlin.jvm.internal.i.f(imageSearchV3Presenter, "this$0");
        imageSearchV3Presenter.E(PageState.LOADING);
        imageSearchV3Presenter.C.c(imageSearchV3Presenter.J, true, true, (12 & 8) == 0);
    }

    public static void c(ImageSearchV3Presenter imageSearchV3Presenter, View view) {
        cb.a aVarT;
        List<w9.a> cells;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838198134")) {
            iSurgeon.surgeon$dispatch("1838198134", new Object[]{imageSearchV3Presenter, view});
            return;
        }
        kotlin.jvm.internal.i.f(imageSearchV3Presenter, "this$0");
        eb.d dVar = imageSearchV3Presenter.C;
        b bVarE = dVar.e();
        if (bVarE != null && (aVarT = bVarE.T()) != null && (cells = aVarT.getCells()) != null) {
            size = cells.size();
        }
        if (size > 0) {
            dVar.n(imageSearchV3Presenter.J);
        } else {
            imageSearchV3Presenter.m();
        }
    }

    public static final void d(ImageSearchV3Presenter imageSearchV3Presenter, ArrayList arrayList, List list, w9.a aVar) {
        imageSearchV3Presenter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345816017")) {
            iSurgeon.surgeon$dispatch("345816017", new Object[]{imageSearchV3Presenter, aVar, arrayList, list});
            return;
        }
        IGlobalHouyiFacadeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
        if (serviceInstance == null) {
            tb.a.f16105a.a();
        } else {
            serviceInstance.getRebateCodeActivity(new h(imageSearchV3Presenter, arrayList, list, aVar));
        }
    }

    public static final List e(ImageSearchV3Presenter imageSearchV3Presenter, List list, List list2) {
        imageSearchV3Presenter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850337885")) {
            return (List) iSurgeon.surgeon$dispatch("1850337885", new Object[]{imageSearchV3Presenter, list, list2});
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        return arrayList;
    }

    public static final void f(ImageSearchV3Presenter imageSearchV3Presenter, cb.a aVar) {
        cb.a aVarT;
        imageSearchV3Presenter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464343765")) {
            iSurgeon.surgeon$dispatch("1464343765", new Object[]{imageSearchV3Presenter, aVar});
            return;
        }
        if (aVar.v()) {
            imageSearchV3Presenter.A();
        }
        if (imageSearchV3Presenter.F) {
            return;
        }
        JSONObject jSONObjectI = aVar.i();
        if (jSONObjectI == null) {
            b bVarE = imageSearchV3Presenter.C.e();
            jSONObjectI = (bVarE == null || (aVarT = bVarE.T()) == null) ? null : aVarT.i();
        }
        JSONArray jSONArray = jSONObjectI != null ? jSONObjectI.getJSONArray("activities") : null;
        if (jSONArray != null && !jSONArray.isEmpty()) {
            imageSearchV3Presenter.E = jSONObjectI;
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                jSONArray.size();
            }
        }
        ANCContainerView aNCContainerView = imageSearchV3Presenter.f7211c;
        if (aNCContainerView != null) {
            imageSearchV3Presenter.F(aNCContainerView.getRecyclerView());
        } else {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
    }

    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74084018")) {
            iSurgeon.surgeon$dispatch("74084018", new Object[]{this, Boolean.TRUE});
        } else {
            this.E = null;
            this.F = false;
        }
    }

    public final void B(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-268915424")) {
            iSurgeon.surgeon$dispatch("-268915424", new Object[]{this, str});
        } else {
            this.f7232x = str;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [gb.a, java.lang.Object] */
    public final void C(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62570518")) {
            iSurgeon.surgeon$dispatch("62570518", new Object[]{this, str});
            return;
        }
        if (str == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("a1z65.");
        ?? r1 = this.f7210b;
        sb2.append(r1.getPageTracker().getSPM_B());
        sb2.append(".region.0");
        ke.i.E(r1.getPageTracker().getPage(), "Image_Region_Move", sb2.toString(), d1.c("region", str));
        b bVarE = this.C.e();
        if (bVarE != null) {
            bVarE.Q("image_region", str);
        }
        m();
    }

    public final void D(@Nullable com.alibaba.aliexpress.android.search.image.presenter.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011664290")) {
            iSurgeon.surgeon$dispatch("-1011664290", new Object[]{this, aVar});
        } else {
            this.f7224p = aVar;
        }
    }

    public final void E(PageState pageState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150545472")) {
            iSurgeon.surgeon$dispatch("-1150545472", new Object[]{this, pageState});
            return;
        }
        if (pageState == PageState.LOADING) {
            View view = this.f7213e;
            if (view == null) {
                kotlin.jvm.internal.i.o("errorView");
                throw null;
            }
            view.setVisibility(8);
            View view2 = this.f7214f;
            if (view2 == null) {
                kotlin.jvm.internal.i.o("loadingView");
                throw null;
            }
            view2.setVisibility(0);
            ANCContainerView aNCContainerView = this.f7211c;
            if (aNCContainerView == null) {
                kotlin.jvm.internal.i.o("ancContainer");
                throw null;
            }
            aNCContainerView.setVisibility(8);
            AncAppBarLayout ancAppBarLayout = this.f7212d;
            if (ancAppBarLayout != null) {
                ancAppBarLayout.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("appBar");
                throw null;
            }
        }
        if (pageState == PageState.ERROR) {
            View view3 = this.f7213e;
            if (view3 == null) {
                kotlin.jvm.internal.i.o("errorView");
                throw null;
            }
            view3.setVisibility(0);
            View view4 = this.f7214f;
            if (view4 == null) {
                kotlin.jvm.internal.i.o("loadingView");
                throw null;
            }
            view4.setVisibility(8);
            ANCContainerView aNCContainerView2 = this.f7211c;
            if (aNCContainerView2 == null) {
                kotlin.jvm.internal.i.o("ancContainer");
                throw null;
            }
            aNCContainerView2.setVisibility(8);
            AncAppBarLayout ancAppBarLayout2 = this.f7212d;
            if (ancAppBarLayout2 != null) {
                ancAppBarLayout2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("appBar");
                throw null;
            }
        }
        View view5 = this.f7215g;
        if (view5 == null) {
            kotlin.jvm.internal.i.o("root");
            throw null;
        }
        view5.setBackground(null);
        View view6 = this.f7213e;
        if (view6 == null) {
            kotlin.jvm.internal.i.o("errorView");
            throw null;
        }
        view6.setVisibility(8);
        View view7 = this.f7214f;
        if (view7 == null) {
            kotlin.jvm.internal.i.o("loadingView");
            throw null;
        }
        view7.setVisibility(8);
        ANCContainerView aNCContainerView3 = this.f7211c;
        if (aNCContainerView3 == null) {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
        aNCContainerView3.setVisibility(0);
        AncAppBarLayout ancAppBarLayout3 = this.f7212d;
        if (ancAppBarLayout3 != null) {
            ancAppBarLayout3.setVisibility(0);
        } else {
            kotlin.jvm.internal.i.o("appBar");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    public final void F(RecyclerView recyclerView) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        int iIntValue;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651406906")) {
            iSurgeon.surgeon$dispatch("651406906", new Object[]{this, recyclerView});
            return;
        }
        if (this.I || this.F || (jSONObject = this.E) == null || (jSONArray = jSONObject.getJSONArray("activities")) == null || jSONArray.isEmpty() || recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1525860929")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1525860929", new Object[]{this, layoutManager})).intValue();
        } else if (layoutManager instanceof LinearLayoutManager) {
            iIntValue = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null);
            kotlin.jvm.internal.i.e(iArrFindLastVisibleItemPositions, "layoutManager.findLastVisibleItemPositions(null)");
            Integer numV = o.v(iArrFindLastVisibleItemPositions);
            if (numV != null) {
                iIntValue = numV.intValue();
            } else {
                iIntValue = -1;
            }
        } else {
            iIntValue = -1;
        }
        if (iIntValue < 14) {
            return;
        }
        IGlobalHouyiFacadeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
        if (serviceInstance == null) {
            tb.a.f16105a.a();
            return;
        }
        this.F = true;
        if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
            jSONArray.size();
        }
        try {
            serviceInstance.processIncrementActivitiesAndTriggerImmediatelyForSearch(jSONObject, (ISearchService.IAddonViewListener) null);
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

    public final void G() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449680617")) {
            iSurgeon.surgeon$dispatch("449680617", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().f(this);
            ImageSearchV3Presenter$registerAEPopBroadcast$1$1 imageSearchV3Presenter$registerAEPopBroadcast$1$1 = this.H;
            if (imageSearchV3Presenter$registerAEPopBroadcast$1$1 != null) {
                l2.a.b(this.f7209a).e(imageSearchV3Presenter$registerAEPopBroadcast$1$1);
            }
            this.H = null;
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r14v12, types: [gb.a, java.lang.Object] */
    @Override // rb.c
    public final void b(@NotNull rb.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595365933")) {
            iSurgeon.surgeon$dispatch("-1595365933", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "event");
        String strB = dVar.b();
        int iHashCode = strB.hashCode();
        kotlin.l lVar = null;
        eb.d dVar2 = this.C;
        switch (iHashCode) {
            case -2074023614:
                if (strB.equals(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_JSON)) {
                    Object objC = dVar.c();
                    lVar = objC instanceof JSONObject ? (JSONObject) objC : null;
                    if (lVar != null) {
                        s(lVar);
                        return;
                    }
                    return;
                }
                return;
            case -2073759240:
                if (strB.equals(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_SORT)) {
                    Object objC2 = dVar.c();
                    lVar = objC2 instanceof db.c ? (db.c) objC2 : null;
                    if (lVar != null) {
                        dVar2.l(lVar, this.J);
                        return;
                    }
                    return;
                }
                return;
            case -160953663:
                if (strB.equals(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_NORMAL)) {
                    m();
                    return;
                }
                return;
            case -76593576:
                if (strB.equals(SearchEventType.BUS_IMAGE_SEARCH_AFTER_REQUEST)) {
                    try {
                        if (!this.f7229u) {
                            if (this.f7230v != null) {
                                i();
                            } else {
                                b bVarE = dVar2.e();
                                this.f7230v = bVarE != null ? bVarE.m() : null;
                            }
                        }
                        Object objC3 = dVar.c();
                        cb.a aVar = objC3 instanceof cb.a ? (cb.a) objC3 : null;
                        if (aVar != null) {
                            HashMap map = new HashMap();
                            if (kotlin.jvm.internal.i.a(this.f7227s, CodeInputView.EMPTY_TEXT) && aVar.b().getJSONObject("utLogMap") != null) {
                                String string = aVar.b().getJSONObject("utLogMap").toString();
                                kotlin.jvm.internal.i.e(string, "result.extInfo.getJSONOb…ct(\"utLogMap\").toString()");
                                this.f7227s = string;
                            }
                            if (!kotlin.jvm.internal.i.a(this.f7227s, CodeInputView.EMPTY_TEXT)) {
                                map.put("utLogMap", this.f7227s);
                            }
                            boolean zF = com.aliexpress.service.utils.x.f(aVar.n());
                            HashSet<String> hashSet = this.f7226r;
                            if (zF) {
                                hashSet.add(aVar.n());
                            }
                            if (!hashSet.isEmpty()) {
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                map.put("streamId_list", InstrumentAPI.support(iSurgeon2, "-1035637052") ? (String) iSurgeon2.surgeon$dispatch("-1035637052", new Object[]{this, hashSet}) : y.N(hashSet, "@", (String) null, (String) null, (kv1.l) null, 62));
                            }
                            ke.i.B(this.f7210b.getPageTracker(), false, map);
                            lVar = kotlin.l.a;
                        }
                        Result.constructor-impl(lVar);
                        return;
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                        return;
                    }
                }
                return;
            case 136630242:
                if (strB.equals(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_RAPID) && dVar.d().length == 3) {
                    Object obj = dVar.d()[0];
                    String string2 = obj != null ? obj.toString() : null;
                    Object obj2 = dVar.d()[1];
                    String string3 = obj2 != null ? obj2.toString() : null;
                    Object obj3 = dVar.d()[2];
                    Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    Object objC4 = dVar.c();
                    this.C.k(string2, string3, zBooleanValue, objC4 instanceof JSONObject ? (JSONObject) objC4 : null, this.J);
                    return;
                }
                return;
            case 703990819:
                if (strB.equals(SearchEventType.BUS_IMAGE_SEARCH_BEFORE_REQUEST)) {
                    Object objC5 = dVar.c();
                    db.a aVar2 = objC5 instanceof db.a ? (db.a) objC5 : null;
                    if (aVar2 == null || !aVar2.a()) {
                        return;
                    }
                    A();
                    com.alibaba.aliexpress.android.search.core.loadmore.b bVar = this.f7219k;
                    if (bVar != null) {
                        bVar.b(LoadMoreState.STATE_LOADING, null);
                    }
                    c cVar = this.f7222n;
                    if (cVar != null) {
                        cVar.e(EmptyList.INSTANCE, (List) this.f7223o.v().d());
                        return;
                    }
                    return;
                }
                return;
            case 900832934:
                if (strB.equals(SearchEventType.SEARCH_DSA_REFRESH_LIST)) {
                    this.B.h();
                    com.alibaba.aliexpress.android.search.image.similar.a aVar3 = this.D;
                    if (aVar3 != null) {
                        AncAppBarLayout ancAppBarLayout = this.f7212d;
                        if (ancAppBarLayout == null) {
                            kotlin.jvm.internal.i.o("appBar");
                            throw null;
                        }
                        ancAppBarLayout.getAdapterHelper().f(aVar3);
                    }
                    if ((dVar.c() instanceof Boolean) && kotlin.jvm.internal.i.a(dVar.c(), Boolean.TRUE)) {
                        v8.a.f16655a.a();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void g(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026146945")) {
            iSurgeon.surgeon$dispatch("-2026146945", new Object[]{this, map});
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            b bVarE = this.C.e();
            if (bVarE != null) {
                bVarE.Q((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public final void h(@NotNull ImageSearchFrameLayout imageSearchFrameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813654194")) {
            iSurgeon.surgeon$dispatch("-1813654194", new Object[]{this, imageSearchFrameLayout});
        } else {
            imageSearchFrameLayout.addView(j(), -1, -1);
        }
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [gb.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14, types: [gb.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [gb.a, java.lang.Object] */
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37043525")) {
            iSurgeon.surgeon$dispatch("-37043525", new Object[]{this});
            return;
        }
        try {
            if (!this.f7229u) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strG = tg0.e.q().g();
                kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
                linkedHashMap.put("shipto", strG);
                long j10 = this.f7228t;
                long j11 = j10 - this.f7231w;
                linkedHashMap.put("totalCost", String.valueOf(j11));
                if (this.f7230v == null) {
                    linkedHashMap.put("renderStatus", "loadingBack");
                } else if (j10 == -1) {
                    linkedHashMap.put("renderStatus", AHERecyclerLayout.LOAD_MORE_FAIL_STRING);
                } else {
                    linkedHashMap.put("renderStatus", "success");
                }
                String str = this.f7232x;
                if (str != null) {
                    linkedHashMap.put("fromPage", str);
                }
                ea.a aVar = this.f7230v;
                if (aVar != null) {
                    linkedHashMap.put("networkCost", String.valueOf(aVar.f13092d));
                    linkedHashMap.put("parseTime", String.valueOf(aVar.f13093e));
                    linkedHashMap.put("netWorkAllTime", String.valueOf(aVar.f13091c));
                }
                linkedHashMap.put("netWorkState", String.valueOf(this.f7233y));
                linkedHashMap.put("deviceLevel", String.valueOf(DeviceEvaluateManager.a.b()));
                String spm_b = this.f7210b.getPageTracker().getSPM_B();
                kotlin.jvm.internal.i.e(spm_b, "page.getPageTracker().spM_B");
                linkedHashMap.put(AHESnapshotModel.KEY_BIZ_TYPE, spm_b);
                String strA = u.a(com.aidc.immortal.a.f6247a);
                kotlin.jvm.internal.i.e(strA, "getNetworkType(ApplicationContext.getContext())");
                linkedHashMap.put("netWork", strA);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("TTI", Double.valueOf(j11));
                ke.i.k(this.f7210b.getPageTracker().getPage(), linkedHashMap, linkedHashMap2);
                HashMap map = new HashMap();
                ea.a aVar2 = this.f7230v;
                map.put("uiRenderTime", String.valueOf(j11 - (aVar2 != null ? aVar2.f13091c : 0L)));
                String str2 = this.f7232x;
                if (str2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("fromPage", (Object) str2);
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.i.e(string, "JSONObject().apply {\n   …             }.toString()");
                    map.put("bizData", string);
                }
                gd0.a.a.a(gd0.e.a.a(), this.f7210b.getPageTracker().getPage(), map, 4);
                ke.i.u("PageRenderStatistics", linkedHashMap);
                this.f7229u = true;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [gb.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$createView$2$4$1] */
    @NotNull
    public final View j() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177172922")) {
            return (View) iSurgeon.surgeon$dispatch("177172922", new Object[]{this});
        }
        Context context = this.f7209a;
        View viewInflate = LayoutInflater.from(context).inflate(2131559555, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "content");
        View viewFindViewById = viewInflate.findViewById(2131362781);
        if (viewFindViewById == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        this.f7215g = viewFindViewById;
        ANCContainerView aNCContainerViewFindViewById = viewInflate.findViewById(2131362218);
        if (aNCContainerViewFindViewById == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.anc.core.container.ANCContainerView");
        }
        this.f7211c = aNCContainerViewFindViewById;
        AncAppBarLayout ancAppBarLayoutFindViewById = viewInflate.findViewById(2131362239);
        if (ancAppBarLayoutFindViewById == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.anc.core.container.solution.AncAppBarLayout");
        }
        this.f7212d = ancAppBarLayoutFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131363270);
        if (viewFindViewById2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        this.f7213e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(2131364921);
        if (viewFindViewById3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.View");
        }
        this.f7214f = viewFindViewById3;
        View view = this.f7215g;
        if (view == null) {
            kotlin.jvm.internal.i.o("root");
            throw null;
        }
        view.setBackgroundResource(2131232740);
        View viewFindViewById4 = viewInflate.findViewById(2131365474);
        if (viewFindViewById4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        this.f7216h = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(2131363372);
        if (viewFindViewById5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        this.f7218j = (FrameLayout) viewFindViewById5;
        this.I = false;
        ANCContainerView aNCContainerView = this.f7211c;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
        aNCContainerView.addOffsetListener(new l(this));
        if (za.a.f17434a.j()) {
            ANCContainerView aNCContainerView2 = this.f7211c;
            if (aNCContainerView2 == null) {
                kotlin.jvm.internal.i.o("ancContainer");
                throw null;
            }
            aNCContainerView2.setPreloadNumber(6);
        }
        AncAppBarLayout ancAppBarLayout = this.f7212d;
        if (ancAppBarLayout == null) {
            kotlin.jvm.internal.i.o("appBar");
            throw null;
        }
        ANCContainerView aNCContainerView3 = this.f7211c;
        if (aNCContainerView3 == null) {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
        c cVar = new c(ancAppBarLayout, aNCContainerView3, this.f7223o);
        ?? r10 = this.f7210b;
        com.alibaba.aliexpress.android.search.core.loadmore.b bVar = new com.alibaba.aliexpress.android.search.core.loadmore.b(context, r10.getPageTracker().getPage(), new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.image.presenter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i10) {
                    case 0:
                        ImageSearchV3Presenter.c((ImageSearchV3Presenter) this, view2);
                        break;
                    case 1:
                        com.aliexpress.android.aesearch.srp.module.buildin.e.b((com.aliexpress.android.aesearch.srp.module.buildin.e) this, view2);
                        break;
                    case 2:
                        SkuTextItemView.a((SkuTextItemView) this, view2);
                        break;
                    case 3:
                        AISkuQuantityModifyView.a((AISkuQuantityModifyView) this);
                        break;
                    case 4:
                        OrderListToolbarManager.b((OrderListToolbarManager) this, view2);
                        break;
                    case 5:
                        SkyLoginOrRegisterFragment.O2((SkyLoginOrRegisterFragment) this, view2);
                        break;
                    case 6:
                        OpenWalletValueFragment.n3((OpenWalletValueFragment) this, view2);
                        break;
                    case 7:
                        HalfScreenAddressCountrySelectActivity.n((HalfScreenAddressCountrySelectActivity) this);
                        break;
                    case 8:
                        PriceReductionDialog.G2((PriceReductionDialog) this, view2);
                        break;
                    default:
                        QRGuideDialogFragment.G2((QRGuideDialogFragment) this, view2);
                        break;
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$createView$2$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m134invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1394124746")) {
                    iSurgeon2.surgeon$dispatch("-1394124746", new Object[]{this});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m134invoke();
                return kotlin.l.a;
            }
        });
        bVar.b(LoadMoreState.STATE_NO_MORE, null);
        this.f7219k = bVar;
        cVar.g(bVar);
        cVar.f(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
        cVar.a(r10.getLifeCycle());
        RecyclerView recyclerViewB = cVar.b();
        if (recyclerViewB != null) {
            recyclerViewB.setBackgroundColor(-1);
        }
        cVar.d(t8.b.class, new ib.a(context));
        cVar.d(s8.b.class, new s8.a(context));
        cVar.d(o8.b.class, new o8.a(context));
        cVar.d(u8.b.class, new u8.a(context));
        cVar.d(com.alibaba.aliexpress.android.search.core.header.ahe.d.class, new com.alibaba.aliexpress.android.search.core.header.ahe.b());
        cVar.d(w8.b.class, new CommonAHEDelegate());
        ImageSearchViewMoreDelegate imageSearchViewMoreDelegate = new ImageSearchViewMoreDelegate();
        imageSearchViewMoreDelegate.t(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.image.presenter.ImageSearchV3Presenter$createView$2$4$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m135invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m135invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-980225465")) {
                    iSurgeon2.surgeon$dispatch("-980225465", new Object[]{this});
                } else {
                    ImageSearchV3Presenter imageSearchV3Presenter = this.this$0;
                    imageSearchV3Presenter.C.m(imageSearchV3Presenter.J);
                }
            }
        });
        kotlin.l lVar = kotlin.l.a;
        cVar.d(hb.a.class, imageSearchViewMoreDelegate);
        cVar.d(fb.b.class, new ImageSortBarDelegate(r10.getPageTracker().getPage(), r10.getPageTracker().getSPM_B()));
        l8.b bVar2 = this.B;
        cVar.d(com.alibaba.aliexpress.android.search.image.rapid.d.class, new ImageSearchRapidViewDelegate(bVar2));
        cVar.c(new ImageSearchSimilarDelegate(r10.getPageTracker(), this.C.e(), bVar2));
        this.f7222n = cVar;
        RecyclerView.ItemDecoration itemDecorationB = new tt.i(context).i(8.0f).d().f().e(true).b();
        ANCContainerView aNCContainerView4 = this.f7211c;
        if (aNCContainerView4 == null) {
            kotlin.jvm.internal.i.o("ancContainer");
            throw null;
        }
        RecyclerView recyclerView = aNCContainerView4.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addItemDecoration(itemDecorationB);
        }
        AncAppBarLayout ancAppBarLayout2 = this.f7212d;
        if (ancAppBarLayout2 == null) {
            kotlin.jvm.internal.i.o("appBar");
            throw null;
        }
        ancAppBarLayout2.setIsEnterAlways(false);
        E(PageState.LOADING);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-406591002")) {
            iSurgeon2.surgeon$dispatch("-406591002", new Object[]{this});
        } else {
            View view2 = this.f7213e;
            if (view2 == null) {
                kotlin.jvm.internal.i.o("errorView");
                throw null;
            }
            View viewFindViewById6 = view2.findViewById(2131362539);
            if (viewFindViewById6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            viewFindViewById6.setOnClickListener(new f(this, 0));
        }
        this.f7231w = System.currentTimeMillis();
        FrameLayout frameLayout = this.f7218j;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1303972578")) {
            iSurgeon3.surgeon$dispatch("-1303972578", new Object[]{this, frameLayout});
            return viewInflate;
        }
        FeedbackContainer feedbackContainer = new FeedbackContainer(context, null, kotlin.jvm.internal.i.a(r10.getPageTracker().getPage(), "ImageSearchSimilar") ? FeedbackScene.ImageCardSearch : FeedbackScene.ImageSearch, this.f7216h, null, null, 32, null);
        feedbackContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f7217i = feedbackContainer;
        if (frameLayout != null) {
            frameLayout.addView(feedbackContainer);
        }
        try {
            ANCContainerView aNCContainerView5 = this.f7211c;
            if (aNCContainerView5 == null) {
                kotlin.jvm.internal.i.o("ancContainer");
                throw null;
            }
            RecyclerView recyclerView2 = aNCContainerView5.getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.addOnScrollListener(new k(this));
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1141987708")) {
                iSurgeon4.surgeon$dispatch("-1141987708", new Object[]{this});
            } else {
                ANCContainerView aNCContainerView6 = this.f7211c;
                if (aNCContainerView6 == null) {
                    kotlin.jvm.internal.i.o("ancContainer");
                    throw null;
                }
                RecyclerView recyclerView3 = aNCContainerView6.getRecyclerView();
                if (recyclerView3 != null && this.G == null) {
                    i iVar = new i(this);
                    this.G = iVar;
                    recyclerView3.addOnScrollListener(iVar);
                }
            }
            return viewInflate;
        } catch (Exception unused) {
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1717754455")) {
            iSurgeon.surgeon$dispatch("1717754455", new Object[]{this});
            return;
        }
        l();
        A();
        G();
        FrameLayout frameLayout = this.f7216h;
        if (frameLayout == null || frameLayout.getChildCount() != 1) {
            return;
        }
        FrameLayout frameLayout2 = this.f7216h;
        if ((frameLayout2 != null ? frameLayout2.getChildAt(0) : null) instanceof PopLayerBaseView) {
            FrameLayout frameLayout3 = this.f7216h;
            View childAt = frameLayout3 != null ? frameLayout3.getChildAt(0) : null;
            PopLayerBaseView popLayerBaseView = childAt instanceof PopLayerBaseView ? (PopLayerBaseView) childAt : null;
            if (popLayerBaseView != null) {
                popLayerBaseView.destroyView();
            }
        }
    }

    public final void l() {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190062126")) {
            iSurgeon.surgeon$dispatch("-1190062126", new Object[]{this});
            return;
        }
        i iVar = this.G;
        if (iVar == null) {
            return;
        }
        ANCContainerView aNCContainerView = this.f7211c;
        if (aNCContainerView != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
            recyclerView.removeOnScrollListener(iVar);
        }
        this.G = null;
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593805857")) {
            iSurgeon.surgeon$dispatch("-593805857", new Object[]{this});
        } else {
            this.C.c(this.J, true, true, (12 & 8) == 0);
        }
    }

    @Nullable
    public final com.alibaba.aliexpress.android.search.image.presenter.a n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-950294802") ? (com.alibaba.aliexpress.android.search.image.presenter.a) iSurgeon.surgeon$dispatch("-950294802", new Object[]{this}) : this.f7224p;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void o(Object obj) {
        Object obj2;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154886212")) {
            iSurgeon.surgeon$dispatch("-1154886212", new Object[]{this, obj});
        }
        String str = null;
        try {
            obj2 = Result.constructor-impl(obj instanceof JSONObject ? (JSONObject) obj : obj instanceof String ? JSON.parseObject((String) obj) : null);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject jSONObject = (JSONObject) obj2;
        if (jSONObject == null || this.I || (string = jSONObject.getString("eventId")) == null) {
            return;
        }
        int iHashCode = string.hashCode();
        db.b bVar = this.f7220l;
        switch (iHashCode) {
            case 1507423:
                if (string.equals("1000")) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2117121535")) {
                        iSurgeon2.surgeon$dispatch("2117121535", new Object[]{this, jSONObject});
                    } else {
                        Iterator<Map.Entry<String, Object>> it = jSONObject.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry<String, Object> next = it.next();
                                String key = next.getKey();
                                Object value = next.getValue();
                                if (!kotlin.jvm.internal.i.a(key, "eventId")) {
                                    string2 = value != null ? value.toString() : null;
                                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(string2)) {
                                        str = key;
                                    }
                                }
                            } else {
                                string2 = null;
                            }
                        }
                        if (str != null && string2 != null) {
                            if (!tb.a.f16105a.a()) {
                                Log.isLoggable("SearchFlowLog", 2);
                            }
                            bVar.a(new rb.d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_RAPID, null, null, new Object[]{str, string2, Boolean.FALSE}, 6));
                        }
                    }
                }
                break;
            case 1507424:
                if (string.equals("1001")) {
                    if (!tb.a.f16105a.a()) {
                        Log.isLoggable("SearchFlowLog", 2);
                    }
                    bVar.a(new rb.d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_NORMAL, null, null, new Object[0], 6));
                    break;
                }
                break;
            case 1507425:
                if (string.equals("1002")) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = jSONObject.getJSONObject("param");
                    kotlin.jvm.internal.i.e(jSONObject3, "data.getJSONObject(AE_POP_BROADCAST_PARAM_KEY)");
                    for (Map.Entry<String, Object> entry : jSONObject3.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                    if (!tb.a.f16105a.a()) {
                        Log.isLoggable("SearchFlowLog", 2);
                    }
                    bVar.a(new rb.d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_JSON, jSONObject2, null, new Object[0], 4));
                    break;
                }
                break;
        }
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553415832")) {
            iSurgeon.surgeon$dispatch("553415832", new Object[]{this, event});
        } else {
            o(event != null ? event.object : null);
        }
    }

    public final boolean p(@Nullable CommonAHEModsBean commonAHEModsBean) {
        JSONObject data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341765609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1341765609", new Object[]{this, commonAHEModsBean})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((commonAHEModsBean == null || (data = commonAHEModsBean.getData()) == null) ? null : data.getString("atmosphereType"), "coinsTask");
    }

    public final boolean q(@Nullable CommonAHEModsBean commonAHEModsBean) {
        JSONObject data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336755649")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1336755649", new Object[]{this, commonAHEModsBean})).booleanValue();
        }
        return kotlin.jvm.internal.i.a((commonAHEModsBean == null || (data = commonAHEModsBean.getData()) == null) ? null : data.getString("atmosphereType"), "newUserCoupon");
    }

    public final void s(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852117372")) {
            iSurgeon.surgeon$dispatch("-852117372", new Object[]{this, jSONObject});
            return;
        }
        b bVarE = this.C.e();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            try {
                String string = entry.getValue().toString();
                if (bVarE != null) {
                    String key = entry.getKey();
                    kotlin.jvm.internal.i.e(key, "entry.key");
                    bVarE.Q(key, string);
                }
            } catch (Exception unused) {
            }
        }
        m();
    }

    public final void t(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271121171")) {
            iSurgeon.surgeon$dispatch("-1271121171", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [gb.a, java.lang.Object] */
    public final void u() {
        AHEngine aHEngineH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927047018")) {
            iSurgeon.surgeon$dispatch("-927047018", new Object[]{this});
            return;
        }
        this.I = true;
        l();
        A();
        G();
        this.f7220l.e(new String[]{SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_SORT, SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_RAPID, SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_NORMAL, SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_JSON, SearchEventType.BUS_IMAGE_SEARCH_BEFORE_REQUEST, SearchEventType.BUS_IMAGE_SEARCH_AFTER_REQUEST, SearchEventType.SEARCH_DSA_REFRESH_LIST}, this);
        this.f7210b.getLifeCycle().c(this.f7225q);
        FeedbackContainer feedbackContainer = this.f7217i;
        if (feedbackContainer != null) {
            feedbackContainer.destroy();
        }
        x0 x0Var = this.A;
        if (x0Var != null && (aHEngineH = x0Var.h()) != null) {
            aHEngineH.B();
        }
        this.A = null;
        this.f7221m = null;
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6350298")) {
            iSurgeon.surgeon$dispatch("6350298", new Object[]{this});
        }
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844645741")) {
            iSurgeon.surgeon$dispatch("1844645741", new Object[]{this});
        } else {
            this.f7226r.clear();
        }
    }

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538412728")) {
            iSurgeon.surgeon$dispatch("1538412728", new Object[]{this});
        } else {
            i();
        }
    }

    public final void y(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295982706")) {
            iSurgeon.surgeon$dispatch("295982706", new Object[]{this, jSONObject});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1953403853")) {
            iSurgeon2.surgeon$dispatch("-1953403853", new Object[]{this, jSONObject});
            return;
        }
        eb.d dVar = this.C;
        b bVarE = dVar.e();
        if (bVarE == null || (jSONObject2 = jSONObject.getJSONObject("searchParams")) == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof String) {
                String key = entry.getKey();
                kotlin.jvm.internal.i.e(key, "entity.key");
                bVarE.Q(key, (String) value);
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("result");
        if (jSONObject3 != null) {
            dVar.b(this.J, jSONObject3);
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("result");
        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("pageInfo") : null;
        if (jSONObject5 != null) {
            String string = jSONObject5.getString("fileId");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            kotlin.jvm.internal.i.e(string, "fileId");
            bVarE.Q(ProductTag.TAG_IMAGE, string);
        }
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130479173")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-130479173", new Object[]{this})).booleanValue();
        }
        ANCContainerView aNCContainerView = this.f7211c;
        if (aNCContainerView != null) {
            RecyclerView recyclerView = aNCContainerView.getRecyclerView();
            return (recyclerView == null || recyclerView.canScrollVertically(-1)) ? false : true;
        }
        kotlin.jvm.internal.i.o("ancContainer");
        throw null;
    }
}
