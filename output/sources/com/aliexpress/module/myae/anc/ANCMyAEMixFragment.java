package com.aliexpress.module.myae.anc;

import aa0.u0;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p004lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.android.aesearch.service.recommend.ICommonRecommendModuleService;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.searchframework.util.LogUtil;
import com.aliexpress.module.myae.MyAEBaseFragment;
import com.aliexpress.module.myae.adapter.ahe.AHEAEPageIndicatorWidgetNode;
import com.aliexpress.module.myae.adapter.ahe.AHEAddOnRichTextWidgetNode;
import com.aliexpress.module.myae.adapter.ahe.MyAEImageWidgetNode;
import com.aliexpress.module.myae.anc.holder.ANCOnePixelFloor;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupHelper;
import com.aliexpress.module.myae.model.DefaultGopData;
import com.aliexpress.module.myae.model.ReminderManager;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/module/myae/anc/ANCMyAEMixFragment;", "Lcom/aliexpress/module/myae/MyAEBaseFragment;", "", "<init>", "()V", "module-account_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nANCMyAEMixFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ANCMyAEMixFragment.kt\ncom/aliexpress/module/myae/anc/ANCMyAEMixFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ANCAdapterHelper.kt\ncom/aliexpress/anc/core/container/ANCAdapterHelper\n+ 6 MultiTypeAdapter.kt\ncom/aliexpress/anc/adapter/MultiTypeAdapter\n*L\n1#1,664:1\n1#2:665\n3819#3:666\n4337#3,2:667\n3819#3:669\n4337#3,2:670\n1855#4,2:672\n288#4,2:679\n1855#4,2:681\n288#4,2:683\n288#4,2:685\n72#5,2:674\n74#5:678\n170#6,2:676\n*S KotlinDebug\n*F\n+ 1 ANCMyAEMixFragment.kt\ncom/aliexpress/module/myae/anc/ANCMyAEMixFragment\n*L\n318#1:666\n318#1:667,2\n319#1:669\n319#1:670,2\n323#1:672,2\n556#1:679,2\n570#1:681,2\n478#1:683,2\n490#1:685,2\n437#1:674,2\n437#1:678\n437#1:676,2\n*E\n"})
public final class ANCMyAEMixFragment extends MyAEBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f32431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ANCContainerView f32432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewGroup f32433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup f32434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public e0 f32435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public at0.d f32436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ANCMyAEMainViewModel f32437i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x0 f32441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ANCMyaeAHEAdapterDelegate f32442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.aliexpress.component.ahe.ext.a f32443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public q f32444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f32445q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f32446r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final CommonRecommendService f32449u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final j0 f32450v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final k0 f32451w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public lz.a f32452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public n f32453y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final a f32454z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f32430b = "MyAEMixFragment";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f32438j = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.module.myae.a f32439k = new com.aliexpress.module.myae.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final ANCElitePopupHelper f32440l = new ANCElitePopupHelper(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f32447s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final kotlin.e f32448t = kotlin.f.b(new kv1.a<com.aliexpress.module.myae.anc.a>() { // from class: com.aliexpress.module.myae.anc.ANCMyAEMixFragment$fallbackHeaderModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @Nullable
        public final a invoke() {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-561717492")) {
                return (a) iSurgeon.surgeon$dispatch("-561717492", new Object[]{this});
            }
            try {
                objM197constructorimpl = Result.m197constructorimpl(new a(new DMComponent(JSON.parseObject(DefaultGopData.DEFAULT_HEADER), ANCMyAEMainViewModel.F.a(), null, null)));
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            return (a) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    });

    public static final class a implements ws0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // ws0.a
        public final void a(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-995045074")) {
                iSurgeon.surgeon$dispatch("-995045074", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strA = androidx.appcompat.view.menu.c.a(i12, "floor_");
            ANCMyAEMixFragment aNCMyAEMixFragment = ANCMyAEMixFragment.this;
            if (!aNCMyAEMixFragment.f32439k.b(strA)) {
                aNCMyAEMixFragment.f32439k.a("PageInteraction", Long.valueOf(System.currentTimeMillis()));
            }
            aNCMyAEMixFragment.f32439k.a(strA, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public ANCMyAEMixFragment() {
        CommonRecommendService commonRecommendService = new CommonRecommendService();
        this.f32449u = commonRecommendService;
        j0 j0Var = new j0();
        this.f32450v = j0Var;
        this.f32451w = new k0(commonRecommendService, new ANCMyAEMixFragment$myAeSource$1(j0Var));
        this.f32454z = new a();
    }

    public static void H2(ANCMyAEMixFragment$initModel$6 aNCMyAEMixFragment$initModel$6, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525116423")) {
            iSurgeon.surgeon$dispatch("-525116423", new Object[]{aNCMyAEMixFragment$initModel$6, obj});
        } else {
            aNCMyAEMixFragment$initModel$6.invoke(obj);
        }
    }

    public static void I2(ANCMyAEMixFragment aNCMyAEMixFragment, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043528751")) {
            iSurgeon.surgeon$dispatch("-1043528751", new Object[]{aNCMyAEMixFragment, eventBean});
        } else {
            aNCMyAEMixFragment.X2();
        }
    }

    public static void J2(ANCMyAEMixFragment$initModel$5 aNCMyAEMixFragment$initModel$5, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963125926")) {
            iSurgeon.surgeon$dispatch("-963125926", new Object[]{aNCMyAEMixFragment$initModel$5, obj});
        } else {
            aNCMyAEMixFragment$initModel$5.invoke(obj);
        }
    }

    public static void K2(ANCMyAEMixFragment aNCMyAEMixFragment, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450383698")) {
            iSurgeon.surgeon$dispatch("450383698", new Object[]{aNCMyAEMixFragment, eventBean});
        } else {
            aNCMyAEMixFragment.X2();
        }
    }

    public static void L2(ANCMyAEMixFragment aNCMyAEMixFragment, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1944296147")) {
            iSurgeon.surgeon$dispatch("1944296147", new Object[]{aNCMyAEMixFragment, eventBean});
        } else {
            aNCMyAEMixFragment.X2();
        }
    }

    public static void M2(ANCMyAEMixFragment aNCMyAEMixFragment, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757526096")) {
            iSurgeon.surgeon$dispatch("1757526096", new Object[]{aNCMyAEMixFragment, eventBean});
        } else {
            aNCMyAEMixFragment.X2();
        }
    }

    public static void N2(ANCMyAEMixFragment aNCMyAEMixFragment, List floorList) {
        Object next;
        Object next2;
        IDMComponent data;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191062385")) {
            iSurgeon.surgeon$dispatch("-1191062385", new Object[]{aNCMyAEMixFragment, floorList});
            return;
        }
        com.aliexpress.module.myae.a aVar = aNCMyAEMixFragment.f32439k;
        if (!aVar.b("RenderStart")) {
            aVar.a("RenderStart", Long.valueOf(System.currentTimeMillis()));
        }
        if (aVar.b("PageInteraction")) {
            aVar.d();
        }
        kotlin.jvm.internal.i.e(floorList, "floorList");
        List<IAncItemModel> list = floorList;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.i.a(((IAncItemModel) next).getFloorName(), e0.I.a()));
        IAncItemModel iAncItemModel = (IAncItemModel) next;
        if (iAncItemModel == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            iAncItemModel = InstrumentAPI.support(iSurgeon2, "-1305329740") ? (com.aliexpress.module.myae.anc.a) iSurgeon2.surgeon$dispatch("-1305329740", new Object[]{aNCMyAEMixFragment}) : (com.aliexpress.module.myae.anc.a) aNCMyAEMixFragment.f32448t.getValue();
        }
        if (iAncItemModel != null) {
            ANCContainerView aNCContainerView = aNCMyAEMixFragment.f32432d;
            if (aNCContainerView == null) {
                kotlin.jvm.internal.i.o("mANCContainer");
                throw null;
            }
            aNCContainerView.setPadding(0, 0, 0, 0);
            e0 e0Var = aNCMyAEMixFragment.f32435g;
            if (e0Var != null) {
                e0Var.o(iAncItemModel);
            }
        } else {
            e0 e0Var2 = aNCMyAEMixFragment.f32435g;
            if (e0Var2 != null) {
                e0Var2.k();
            }
            ANCContainerView aNCContainerView2 = aNCMyAEMixFragment.f32432d;
            if (aNCContainerView2 == null) {
                kotlin.jvm.internal.i.o("mANCContainer");
                throw null;
            }
            aNCContainerView2.setPadding(0, oi.d.b(aNCMyAEMixFragment.getActivity()), 0, 0);
        }
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!kotlin.jvm.internal.i.a(((IAncItemModel) next2).getFloorName(), "MyAE_Native__top_sticky__"));
        IAncItemModel iAncItemModel2 = (IAncItemModel) next2;
        if (iAncItemModel2 == null) {
            at0.d dVar = aNCMyAEMixFragment.f32436h;
            if (dVar != null) {
                dVar.c();
            }
        } else if (aNCMyAEMixFragment.f32447s && ar1.e.f5139c) {
            aNCMyAEMixFragment.post(new aa0.g0(aNCMyAEMixFragment, iAncItemModel2, 3));
        } else {
            at0.d dVar2 = aNCMyAEMixFragment.f32436h;
            if (dVar2 != null) {
                ANCMyAEMainViewModel aNCMyAEMainViewModel = aNCMyAEMixFragment.f32437i;
                if (aNCMyAEMainViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                dVar2.g(iAncItemModel2, aNCMyAEMainViewModel.x1().d());
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2039147233")) {
            iSurgeon3.surgeon$dispatch("2039147233", new Object[]{aNCMyAEMixFragment, floorList});
        } else if (aNCMyAEMixFragment.f32447s) {
            for (IAncItemModel iAncItemModel3 : list) {
                lt.d dVar3 = iAncItemModel3 instanceof lt.d ? (lt.d) iAncItemModel3 : null;
                if (dVar3 != null && (data = dVar3.getData()) != null && (fields = data.getFields()) != null) {
                    fields.put("firstScreen", (Object) MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                }
            }
            ANCMyAEMainViewModel aNCMyAEMainViewModel2 = aNCMyAEMixFragment.f32437i;
            if (aNCMyAEMainViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            DataSourceCallbackManager dataSourceCallbackManagerN1 = aNCMyAEMainViewModel2.n1();
            if (dataSourceCallbackManagerN1 != null) {
                dataSourceCallbackManagerN1.e(new l(dataSourceCallbackManagerN1, floorList));
            }
        }
        aNCMyAEMixFragment.f32447s = false;
    }

    public static void O2(ANCMyAEMixFragment$initModel$2 aNCMyAEMixFragment$initModel$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703784352")) {
            iSurgeon.surgeon$dispatch("703784352", new Object[]{aNCMyAEMixFragment$initModel$2, obj});
        } else {
            aNCMyAEMixFragment$initModel$2.invoke(obj);
        }
    }

    public static void P2(ANCMyAEMixFragment aNCMyAEMixFragment, IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635137908")) {
            iSurgeon.surgeon$dispatch("1635137908", new Object[]{aNCMyAEMixFragment, iAncItemModel});
            return;
        }
        at0.d dVar = aNCMyAEMixFragment.f32436h;
        if (dVar != null) {
            kotlin.jvm.internal.i.c(iAncItemModel);
            ANCMyAEMainViewModel aNCMyAEMainViewModel = aNCMyAEMixFragment.f32437i;
            if (aNCMyAEMainViewModel != null) {
                dVar.g(iAncItemModel, aNCMyAEMainViewModel.x1().d());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void Q2(ANCMyAEMixFragment aNCMyAEMixFragment, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856758700")) {
            iSurgeon.surgeon$dispatch("-856758700", new Object[]{aNCMyAEMixFragment, eventBean});
            return;
        }
        aNCMyAEMixFragment.X2();
        e0 e0Var = aNCMyAEMixFragment.f32435g;
        if (e0Var != null) {
            e0Var.n();
        }
    }

    public static final void R2(ANCMyAEMixFragment aNCMyAEMixFragment) {
        IAncItemModel iAncItemModel;
        IDMComponent data;
        JSONObject fields;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931953953")) {
            iSurgeon.surgeon$dispatch("-1931953953", new Object[]{aNCMyAEMixFragment});
            return;
        }
        if (aNCMyAEMixFragment.isAlive() && !aNCMyAEMixFragment.A) {
            ANCMyAEMainViewModel aNCMyAEMainViewModel = aNCMyAEMixFragment.f32437i;
            String string = null;
            if (aNCMyAEMainViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            List<IAncItemModel> listD = aNCMyAEMainViewModel.o1().d();
            if (listD != null) {
                Iterator<T> it = listD.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.i.a(((IAncItemModel) next).getFloorName(), e0.I.a()));
                iAncItemModel = (IAncItemModel) next;
            } else {
                iAncItemModel = null;
            }
            if (iAncItemModel != null) {
                com.aliexpress.module.myae.anc.a aVar = iAncItemModel instanceof com.aliexpress.module.myae.anc.a ? (com.aliexpress.module.myae.anc.a) iAncItemModel : null;
                if (aVar != null && (data = aVar.getData()) != null && (fields = data.getFields()) != null) {
                    string = fields.getString("positionSign");
                }
                if (string == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    Nav.d(aNCMyAEMixFragment.requireContext()).z("aecmd://app/poplist/updaterequest?bizCode=myAE&positionSign=".concat(string));
                }
            }
            aNCMyAEMixFragment.A = true;
        }
    }

    public static final void S2(ANCMyAEMixFragment aNCMyAEMixFragment, boolean z12) {
        aNCMyAEMixFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521210246")) {
            iSurgeon.surgeon$dispatch("-1521210246", new Object[]{aNCMyAEMixFragment, Boolean.valueOf(z12)});
        } else if (aNCMyAEMixFragment.d3()) {
            aNCMyAEMixFragment.f32450v.n();
        } else {
            aNCMyAEMixFragment.f32449u.b(z12);
        }
    }

    public static final void W2(ANCMyAEMixFragment this$0, MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412957671")) {
            iSurgeon.surgeon$dispatch("-1412957671", new Object[]{this$0, mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        if (this$0.isAdded()) {
            return;
        }
        try {
            this$0.f32445q = true;
            FragmentManager supportFragmentManager = mainActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.g(mainActivity.getResources().getIdentifier("fragment_container", "id", wa0.b.a()), this$0, String.valueOf(mainActivity.getResources().getIdentifier("navigation_my_ae", "id", wa0.b.a())), 1);
            bVar.h(this$0);
            bVar.o(true);
        } catch (Exception e12) {
            LogUtil.e(this$0.f32430b, e12.toString());
        }
    }

    @Override // com.aliexpress.module.myae.MyAEBaseFragment
    public final void F2(@NotNull MainActivity mainActivity) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877099618")) {
            iSurgeon.surgeon$dispatch("877099618", new Object[]{this, mainActivity});
        } else {
            new Handler().postDelayed(new g(this, mainActivity, i12), com.aliexpress.module.myae.b.f32562a.b());
        }
    }

    @Nullable
    public final ViewGroup T2(@NotNull com.aliexpress.android.aesearch.common.floor.product.d model) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310534186")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("-310534186", new Object[]{this, model});
        }
        kotlin.jvm.internal.i.f(model, "model");
        ANCContainerView aNCContainerView = this.f32432d;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        int dataPositionByModel = aNCContainerView.getDataPositionByModel(model);
        ANCContainerView aNCContainerView2 = this.f32432d;
        if (aNCContainerView2 == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        RecyclerView recyclerView = aNCContainerView2.getRecyclerView();
        if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(dataPositionByModel)) != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
            if (!view.isShown()) {
                view = null;
            }
            if (view instanceof ViewGroup) {
                return (ViewGroup) view;
            }
        }
        return null;
    }

    public final void U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259285370")) {
            iSurgeon.surgeon$dispatch("1259285370", new Object[]{this});
            return;
        }
        j0 j0Var = this.f32450v;
        j0Var.i(this);
        if (this.f32452x == null) {
            ICommonRecommendModuleService iCommonRecommendModuleService = (ICommonRecommendModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ICommonRecommendModuleService.class);
            lz.a aVarCreateBridge = iCommonRecommendModuleService != null ? iCommonRecommendModuleService.createBridge(this, new lz.b("appMyAeRecommend"), j0Var) : null;
            this.f32452x = aVarCreateBridge;
            if (aVarCreateBridge != null) {
                j0Var.h(aVarCreateBridge);
            }
            if (this.f32452x != null && av0.b.a()) {
                ToastUtil.b(requireContext(), 0, "MyAE 使用新推荐");
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1202484329")) {
            iSurgeon2.surgeon$dispatch("1202484329", new Object[]{this});
            return;
        }
        if (this.f32453y != null) {
            return;
        }
        this.f32453y = new n(this);
        ANCContainerView aNCContainerView = this.f32432d;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            n nVar = this.f32453y;
            kotlin.jvm.internal.i.c(nVar);
            recyclerView.addOnScrollListener(nVar);
        }
    }

    public final void V2(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759700746")) {
            iSurgeon.surgeon$dispatch("-759700746", new Object[]{this, str, jSONObject});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("imageData", jSONObject.toJSONString());
        Nav.d(activity).C(bundle).z(str);
    }

    public final void X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072167916")) {
            iSurgeon.surgeon$dispatch("-2072167916", new Object[]{this});
            return;
        }
        ANCMyAEMainViewModel aNCMyAEMainViewModel = this.f32437i;
        if (aNCMyAEMainViewModel != null) {
            aNCMyAEMainViewModel.l0(null);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void Y2(@NotNull Class<? extends IAncItemModel> modelClass, @NotNull st.a<?> delegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397996071")) {
            iSurgeon.surgeon$dispatch("-397996071", new Object[]{this, modelClass, delegate});
            return;
        }
        kotlin.jvm.internal.i.f(modelClass, "modelClass");
        kotlin.jvm.internal.i.f(delegate, "delegate");
        ANCContainerView aNCContainerView = this.f32432d;
        if (aNCContainerView != null) {
            aNCContainerView.getAdapterHelper().o(modelClass, delegate);
        } else {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
    }

    public final void Z2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913264377")) {
            iSurgeon.surgeon$dispatch("-1913264377", new Object[]{this, str});
            return;
        }
        com.alibaba.arch.h hVar = com.alibaba.arch.h.f11431d;
        com.alibaba.arch.h hVarA = com.alibaba.arch.h.a.a(str, new RuntimeException(str));
        k0 k0Var = this.f32451w;
        k0Var.L(hVarA);
        k0Var.A(true);
    }

    public final void a3(@NotNull List<? extends List<? extends IAncItemModel>> sections) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248023912")) {
            iSurgeon.surgeon$dispatch("1248023912", new Object[]{this, sections});
            return;
        }
        kotlin.jvm.internal.i.f(sections, "sections");
        this.f32451w.I(sections);
        ANCContainerView aNCContainerView = this.f32432d;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        aNCContainerView.resetExposure();
        ANCContainerView aNCContainerView2 = this.f32432d;
        if (aNCContainerView2 != null) {
            aNCContainerView2.post(new u0(this, 6));
        } else {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
    }

    public final void b3(@NotNull lz.d state) {
        com.alibaba.arch.h hVarA;
        boolean z12 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890801182")) {
            iSurgeon.surgeon$dispatch("-890801182", new Object[]{this, state});
            return;
        }
        kotlin.jvm.internal.i.f(state, "state");
        if (state.e()) {
            hVarA = com.alibaba.arch.h.f11432e;
        } else if (state.b() != null) {
            com.alibaba.arch.h hVar = com.alibaba.arch.h.f11431d;
            hVarA = com.alibaba.arch.h.a.a(state.b(), new RuntimeException(state.b()));
        } else {
            hVarA = com.alibaba.arch.h.f11431d;
        }
        k0 k0Var = this.f32451w;
        k0Var.L(hVarA);
        if (!state.c() && state.b() == null) {
            z12 = false;
        }
        k0Var.A(z12);
    }

    public final void c3() {
        Integer numValueOf;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623996541")) {
            iSurgeon.surgeon$dispatch("-1623996541", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.f32432d;
        Integer num = null;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
        if (staggeredGridLayoutManager == null) {
            return;
        }
        int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
        kotlin.jvm.internal.i.e(iArrFindFirstVisibleItemPositions, "layoutManager.findFirstVisibleItemPositions(null)");
        ArrayList arrayList = new ArrayList();
        for (int i13 : iArrFindFirstVisibleItemPositions) {
            if (i13 >= 0) {
                arrayList.add(Integer.valueOf(i13));
            }
        }
        Integer num2 = (Integer) kotlin.collections.y.S(arrayList);
        if (num2 != null) {
            int iIntValue = num2.intValue();
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            kotlin.jvm.internal.i.e(iArrFindLastVisibleItemPositions, "layoutManager.findLastVisibleItemPositions(null)");
            ArrayList arrayList2 = new ArrayList();
            for (int i14 : iArrFindLastVisibleItemPositions) {
                if (i14 >= 0) {
                    arrayList2.add(Integer.valueOf(i14));
                }
            }
            Integer num3 = (Integer) kotlin.collections.y.R(arrayList2);
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                List<List<IAncItemModel>> listG = this.f32451w.G();
                if (listG != null) {
                    Integer numValueOf2 = null;
                    numValueOf = null;
                    for (IAncItemModel iAncItemModel : kotlin.collections.s.n(listG)) {
                        if (iAncItemModel instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                            ANCContainerView aNCContainerView2 = this.f32432d;
                            if (aNCContainerView2 == null) {
                                kotlin.jvm.internal.i.o("mANCContainer");
                                throw null;
                            }
                            int dataPositionByModel = aNCContainerView2.getDataPositionByModel(iAncItemModel);
                            if (dataPositionByModel >= iIntValue && numValueOf2 == null) {
                                numValueOf2 = Integer.valueOf(i12);
                            }
                            if (dataPositionByModel <= iIntValue2) {
                                numValueOf = Integer.valueOf(i12);
                            }
                            i12++;
                        }
                    }
                    num = numValueOf2;
                } else {
                    numValueOf = null;
                }
                if (num == null || numValueOf == null || numValueOf.intValue() < num.intValue()) {
                    return;
                }
                this.f32450v.m(num.intValue(), numValueOf.intValue());
            }
        }
    }

    public final boolean d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1435307744") ? ((Boolean) iSurgeon.surgeon$dispatch("-1435307744", new Object[]{this})).booleanValue() : ys0.a.b();
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918615316")) {
            iSurgeon.surgeon$dispatch("1918615316", new Object[]{this, bundle});
            return;
        }
        System.currentTimeMillis();
        super.onCreate(bundle);
        this.f32439k.a("PageAppearAction", Long.valueOf(System.currentTimeMillis()));
        ReminderManager.INSTANCE.load();
        this.f32446r = System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0400  */
    /* JADX WARN: Code duplicated, block: B:132:0x0406  */
    /* JADX WARN: Code duplicated, block: B:134:0x040a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0418  */
    /* JADX WARN: Code duplicated, block: B:138:0x0421  */
    /* JADX WARN: Code duplicated, block: B:139:0x0425  */
    /* JADX WARN: Code duplicated, block: B:141:0x042a  */
    /* JADX WARN: Code duplicated, block: B:143:0x042f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0434  */
    /* JADX WARN: Code duplicated, block: B:149:0x0446  */
    /* JADX WARN: Code duplicated, block: B:150:0x044e  */
    /* JADX WARN: Code duplicated, block: B:153:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:155:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:157:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:160:0x04e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v93, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v94 */
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        RecyclerView.ItemAnimator itemAnimator;
        char c12;
        FragmentActivity activity;
        ISurgeon iSurgeon;
        ?? r1;
        ANCContainerView aNCContainerView;
        at0.d dVar;
        ViewGroup viewGroup2;
        x0 x0Var;
        AHEngine aHEngineH;
        ANCContainerView aNCContainerView2;
        ANCContainerView aNCContainerView3;
        int i12 = 2;
        int i13 = 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1861655536")) {
            return (View) iSurgeon2.surgeon$dispatch("1861655536", new Object[]{this, inflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(inflater, "inflater");
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        com.aliexpress.module.myae.a aVar = this.f32439k;
        aVar.a("PageInitStart", lValueOf);
        if (this.f32431c == null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "735413119")) {
                iSurgeon3.surgeon$dispatch("735413119", new Object[]{this});
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1531982670")) {
                    iSurgeon4.surgeon$dispatch("1531982670", new Object[]{this});
                } else {
                    FragmentActivity activity2 = getActivity();
                    ub0.c.a(activity2 != null ? activity2.getApplication() : null, true, true);
                }
                x0 x0Var2 = new x0(com.lazada.msg.ui.component.translationpanel.i.a("myae", true));
                this.f32441m = x0Var2;
                String strB = x0Var2.b();
                kotlin.jvm.internal.i.e(strB, "aheEngineRouter.bizType");
                this.f32443o = new com.aliexpress.component.ahe.ext.a(new com.aliexpress.component.ahe.ext.b.a(strB).b().c(true).e().d().a());
                ar1.e.f5139c = ys0.a.d();
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1036480074")) {
                iSurgeon5.surgeon$dispatch("-1036480074", new Object[]{this});
                itemAnimator = null;
            } else {
                ANCMyAEMainViewModel aNCMyAEMainViewModel = new ANCMyAEMainViewModel(this.f32451w, this, new ANCMyAEMixFragment$initModel$1(this));
                this.f32437i = aNCMyAEMainViewModel;
                com.aliexpress.component.ahe.ext.a aVar2 = this.f32443o;
                if (aVar2 == null) {
                    kotlin.jvm.internal.i.o("aheFloorExtEngine");
                    throw null;
                }
                aNCMyAEMainViewModel.E1(this.f32438j, aVar2);
                ANCMyAEMainViewModel aNCMyAEMainViewModel2 = this.f32437i;
                if (aNCMyAEMainViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                itemAnimator = null;
                aNCMyAEMainViewModel2.x1().f(getViewLifecycleOwner(), new com.aliexpress.android.placeorder.ui.a(new kv1.l<List<? extends AHETemplateItem>, kotlin.l>() { // from class: com.aliexpress.module.myae.anc.ANCMyAEMixFragment$initModel$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(List<? extends AHETemplateItem> list) {
                        invoke2(list);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<? extends AHETemplateItem> list) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "513618001")) {
                            iSurgeon6.surgeon$dispatch("513618001", new Object[]{this, list});
                            return;
                        }
                        if (list != null) {
                            ANCMyAEMixFragment aNCMyAEMixFragment = this.this$0;
                            ANCMyaeAHEAdapterDelegate aNCMyaeAHEAdapterDelegate = aNCMyAEMixFragment.f32442n;
                            if (aNCMyaeAHEAdapterDelegate == null) {
                                kotlin.jvm.internal.i.o("aheAdapterDelegate");
                                throw null;
                            }
                            aNCMyaeAHEAdapterDelegate.x(list);
                            aNCMyAEMixFragment.f32439k.a("isAHE", Boolean.TRUE);
                        }
                    }
                }, i13));
                ANCMyAEMainViewModel aNCMyAEMainViewModel3 = this.f32437i;
                if (aNCMyAEMainViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aNCMyAEMainViewModel3.o1().f(getViewLifecycleOwner(), new com.aliexpress.adc.ui.impl.page.a(this, i12));
                ANCMyAEMainViewModel aNCMyAEMainViewModel4 = this.f32437i;
                if (aNCMyAEMainViewModel4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aNCMyAEMainViewModel4.B1().f(getViewLifecycleOwner(), new m(this));
                aVar.a("LoadDataStart", Long.valueOf(System.currentTimeMillis()));
                if (ys0.a.d()) {
                    ANCMyAEMainViewModel aNCMyAEMainViewModel5 = this.f32437i;
                    if (aNCMyAEMainViewModel5 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    x0 x0Var3 = this.f32441m;
                    if (x0Var3 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    aNCMyAEMainViewModel5.F1(getContext(), x0Var3);
                }
                ANCMyAEMainViewModel aNCMyAEMainViewModel6 = this.f32437i;
                if (aNCMyAEMainViewModel6 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aNCMyAEMainViewModel6.A1().f(getViewLifecycleOwner(), new com.aliexpress.android.placeorder.ui.b(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.module.myae.anc.ANCMyAEMixFragment$initModel$5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                        invoke2(bool);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Boolean it) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "1571834032")) {
                            iSurgeon6.surgeon$dispatch("1571834032", new Object[]{this, it});
                            return;
                        }
                        kotlin.jvm.internal.i.e(it, "it");
                        if (it.booleanValue()) {
                            ANCContainerView aNCContainerView4 = this.this$0.f32432d;
                            if (aNCContainerView4 != null) {
                                aNCContainerView4.setPendingAnchorPosition(0, 0);
                            } else {
                                kotlin.jvm.internal.i.o("mANCContainer");
                                throw null;
                            }
                        }
                    }
                }, i13));
                ANCMyAEMainViewModel aNCMyAEMainViewModel7 = this.f32437i;
                if (aNCMyAEMainViewModel7 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aNCMyAEMainViewModel7.y1().f(getViewLifecycleOwner(), new com.aliexpress.adc.ui.impl.page.c(new kv1.l<com.aliexpress.module.myae.floors.elitepopup.e, kotlin.l>() { // from class: com.aliexpress.module.myae.anc.ANCMyAEMixFragment$initModel$6
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ kotlin.l invoke(com.aliexpress.module.myae.floors.elitepopup.e eVar) {
                        invoke2(eVar);
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable com.aliexpress.module.myae.floors.elitepopup.e eVar) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "1638178601")) {
                            iSurgeon6.surgeon$dispatch("1638178601", new Object[]{this, eVar});
                        } else {
                            this.this$0.f32440l.c(eVar);
                        }
                    }
                }, i13));
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1481367365")) {
                iSurgeon6.surgeon$dispatch("-1481367365", new Object[]{this, inflater, viewGroup});
                r1 = itemAnimator;
            } else {
                View viewInflate = inflater.inflate(2131560187, viewGroup, false);
                kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…ge_anc, container, false)");
                this.f32431c = viewInflate;
                View viewFindViewById = viewInflate.findViewById(2131362218);
                kotlin.jvm.internal.i.e(viewFindViewById, "mRootView.findViewById(R.id.anc_container)");
                ANCContainerView aNCContainerView4 = (ANCContainerView) viewFindViewById;
                this.f32432d = aNCContainerView4;
                RecyclerView recyclerView = aNCContainerView4.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.setItemAnimator(itemAnimator);
                }
                ANCContainerView aNCContainerView5 = this.f32432d;
                if (aNCContainerView5 == null) {
                    kotlin.jvm.internal.i.o("mANCContainer");
                    throw null;
                }
                FragmentActivity activity3 = getActivity();
                kotlin.jvm.internal.i.d(activity3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                Lifecycle lifecycle = ((AppCompatActivity) activity3).getLifecycle();
                kotlin.jvm.internal.i.e(lifecycle, "activity as AppCompatActivity).lifecycle");
                aNCContainerView5.bindObserver(lifecycle);
                ANCContainerView aNCContainerView6 = this.f32432d;
                if (aNCContainerView6 == null) {
                    kotlin.jvm.internal.i.o("mANCContainer");
                    throw null;
                }
                aNCContainerView6.setEnabled(true);
                if (d3()) {
                    ANCContainerView aNCContainerView7 = this.f32432d;
                    if (aNCContainerView7 == null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    aNCContainerView7.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
                }
                View view = this.f32431c;
                if (view == null) {
                    kotlin.jvm.internal.i.o("mRootView");
                    throw null;
                }
                View viewFindViewById2 = view.findViewById(2131365205);
                kotlin.jvm.internal.i.e(viewFindViewById2, "mRootView.findViewById(R.id.new_header)");
                this.f32433e = (ViewGroup) viewFindViewById2;
                View view2 = this.f32431c;
                if (view2 == null) {
                    kotlin.jvm.internal.i.o("mRootView");
                    throw null;
                }
                View viewFindViewById3 = view2.findViewById(2131365151);
                kotlin.jvm.internal.i.e(viewFindViewById3, "mRootView.findViewById(R…yae_top_sticky_container)");
                this.f32434f = (ViewGroup) viewFindViewById3;
                FragmentActivity activity4 = getActivity();
                if (activity4 != null) {
                    ANCContainerView aNCContainerView8 = this.f32432d;
                    if (aNCContainerView8 == null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    aNCContainerView8.clearOffsetListener();
                    ViewGroup viewGroup3 = this.f32433e;
                    if (viewGroup3 == null) {
                        kotlin.jvm.internal.i.o("newHeaderView");
                        throw null;
                    }
                    e0 e0Var = new e0(activity4, viewGroup3, new ANCMyAEMixFragment$initView$1$1(this), this);
                    this.f32435g = e0Var;
                    View view3 = this.f32431c;
                    if (view3 == null) {
                        kotlin.jvm.internal.i.o("mRootView");
                        throw null;
                    }
                    View viewFindViewById4 = view3.findViewById(2131366902);
                    kotlin.jvm.internal.i.e(viewFindViewById4, "mRootView.findViewById(R.id.top_bg)");
                    e0Var.u((RemoteImageView) viewFindViewById4);
                    ANCContainerView aNCContainerView9 = this.f32432d;
                    if (aNCContainerView9 == null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    e0 e0Var2 = this.f32435g;
                    kotlin.jvm.internal.i.c(e0Var2);
                    aNCContainerView9.addOffsetListener(e0Var2);
                    e0 e0Var3 = this.f32435g;
                    kotlin.jvm.internal.i.c(e0Var3);
                    e0Var3.q();
                }
                aVar.a("EngineInitStart", Long.valueOf(System.currentTimeMillis()));
                aVar.a("RenderViewInitStart", Long.valueOf(System.currentTimeMillis()));
                ANCContainerView aNCContainerView10 = this.f32432d;
                if (aNCContainerView10 == null) {
                    kotlin.jvm.internal.i.o("mANCContainer");
                    throw null;
                }
                ANCMyAEMainViewModel aNCMyAEMainViewModel8 = this.f32437i;
                if (aNCMyAEMainViewModel8 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aNCContainerView10.setViewModel(aNCMyAEMainViewModel8);
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "765529530")) {
                    iSurgeon7.surgeon$dispatch("765529530", new Object[]{this});
                } else {
                    x0 x0Var4 = this.f32441m;
                    if (x0Var4 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    x0Var4.q(6256647637976761615L, new MyAEImageWidgetNode.Builder());
                    x0 x0Var5 = this.f32441m;
                    if (x0Var5 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    long jA = ANCAHETapBadgeEventHandler.INSTANCE.a();
                    ANCMyAEMainViewModel aNCMyAEMainViewModel9 = this.f32437i;
                    if (aNCMyAEMainViewModel9 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    x0Var5.n(jA, new ANCAHETapBadgeEventHandler(aNCMyAEMainViewModel9));
                    x0 x0Var6 = this.f32441m;
                    if (x0Var6 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    x0Var6.n(-2861973107341748822L, new AHEHomeBatchCollectionEventHandler());
                    x0 x0Var7 = this.f32441m;
                    if (x0Var7 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    x0Var7.n(-8378537961011337331L, new AHEMyAEExpandCouponEventHandler());
                    x0 x0Var8 = this.f32441m;
                    if (x0Var8 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    x0Var8.q(6089962812297733630L, new AHEAddOnRichTextWidgetNode.Builder());
                    x0 x0Var9 = this.f32441m;
                    if (x0Var9 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    x0Var9.q(-114821142905378641L, new AHEAEPageIndicatorWidgetNode.Builder());
                    x0 x0Var10 = this.f32441m;
                    if (x0Var10 == null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    ANCMyaeAHEAdapterDelegate aNCMyaeAHEAdapterDelegate = new ANCMyaeAHEAdapterDelegate(x0Var10);
                    com.aliexpress.component.ahe.event.a aVar3 = new com.aliexpress.component.ahe.event.a();
                    aVar3.f(E2());
                    LayoutInflater.Factory activity5 = getActivity();
                    kotlin.jvm.internal.i.d(activity5, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.SpmPageTrack");
                    aVar3.e((ke.f) activity5);
                    aNCMyaeAHEAdapterDelegate.F(aVar3);
                    aNCMyaeAHEAdapterDelegate.f16206h = true;
                    this.f32442n = aNCMyaeAHEAdapterDelegate;
                    aNCMyaeAHEAdapterDelegate.H(this.f32454z);
                    ANCContainerView aNCContainerView11 = this.f32432d;
                    if (aNCContainerView11 == null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    ANCAdapterHelper adapterHelper = aNCContainerView11.getAdapterHelper();
                    ANCMyaeAHEAdapterDelegate aNCMyaeAHEAdapterDelegate2 = this.f32442n;
                    if (aNCMyaeAHEAdapterDelegate2 == null) {
                        kotlin.jvm.internal.i.o("aheAdapterDelegate");
                        throw null;
                    }
                    aNCMyaeAHEAdapterDelegate2.setLifecycleOwner(adapterHelper.h());
                    adapterHelper.g().E().k(IAncItemModel.class, aNCMyaeAHEAdapterDelegate2);
                }
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "470466887")) {
                    iSurgeon8.surgeon$dispatch("470466887", new Object[]{this});
                } else {
                    ANCContainerView aNCContainerView12 = this.f32432d;
                    if (aNCContainerView12 == null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    ANCAdapterHelper adapterHelper2 = aNCContainerView12.getAdapterHelper();
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "911196451")) {
                        iSurgeon9.surgeon$dispatch("911196451", new Object[]{this, adapterHelper2});
                    } else {
                        IAncItemModel.Companion companion = IAncItemModel.INSTANCE;
                        ANCMyAEMainViewModel.a aVar4 = ANCMyAEMainViewModel.F;
                        c12 = 0;
                        adapterHelper2.n(new ANCOnePixelFloor(this, this.f32435g), companion.viewTypeId(aVar4.a(), e0.I.a(), ""));
                        String strViewTypeId = companion.viewTypeId(aVar4.a(), "myae_waterfall_list_ahe", "");
                        x0 x0Var11 = this.f32441m;
                        if (x0Var11 == null) {
                            kotlin.jvm.internal.i.o("aheEngineRouter");
                            throw null;
                        }
                        ANCMyAEMixFragment$registerFloors$1 aNCMyAEMixFragment$registerFloors$1 = new ANCMyAEMixFragment$registerFloors$1(this);
                        Activity hostActivity = getHostActivity();
                        kotlin.jvm.internal.i.e(hostActivity, "this.hostActivity");
                        adapterHelper2.n(new com.aliexpress.module.myae.floors.ahewaterfall.b(this, x0Var11, aNCMyAEMixFragment$registerFloors$1, hostActivity), strViewTypeId);
                    }
                    activity = getActivity();
                    if (activity != null) {
                        viewGroup2 = this.f32434f;
                        if (viewGroup2 != null) {
                            kotlin.jvm.internal.i.o("topStickyView");
                            throw null;
                        }
                        x0Var = this.f32441m;
                        if (x0Var != null) {
                            kotlin.jvm.internal.i.o("aheEngineRouter");
                            throw null;
                        }
                        aHEngineH = x0Var.h();
                        kotlin.jvm.internal.i.e(aHEngineH, "aheEngineRouter.engine");
                        aNCContainerView2 = this.f32432d;
                        if (aNCContainerView2 != null) {
                            kotlin.jvm.internal.i.o("mANCContainer");
                            throw null;
                        }
                        dVar = new at0.d(activity, viewGroup2, aHEngineH, aNCContainerView2);
                        this.f32436h = dVar;
                        aNCContainerView3 = this.f32432d;
                        if (aNCContainerView3 != null) {
                            kotlin.jvm.internal.i.o("mANCContainer");
                            throw null;
                        }
                        aNCContainerView3.addOffsetListener(dVar);
                    }
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1926568946")) {
                        Object[] objArr = new Object[1];
                        objArr[c12] = this;
                        iSurgeon.surgeon$dispatch("-1926568946", objArr);
                    } else {
                        EventCenter eventCenterB = EventCenter.b();
                        com.aliexpress.service.eventcenter.a aVar5 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.f
                            @Override // com.aliexpress.service.eventcenter.a
                            public final void onEventHandler(EventBean eventBean) {
                                ANCMyAEMixFragment.M2(this.f32505a, eventBean);
                            }
                        };
                        EventType[] eventTypeArr = new EventType[1];
                        eventTypeArr[c12] = EventType.build("AccountEvent", 100);
                        eventCenterB.e(aVar5, eventTypeArr);
                        EventCenter eventCenterB2 = EventCenter.b();
                        com.aliexpress.service.eventcenter.a aVar6 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.h
                            @Override // com.aliexpress.service.eventcenter.a
                            public final void onEventHandler(EventBean eventBean) {
                                ANCMyAEMixFragment.I2(this.f32510a, eventBean);
                            }
                        };
                        EventType[] eventTypeArr2 = new EventType[1];
                        eventTypeArr2[c12] = EventType.build("AccountEvent", 102);
                        eventCenterB2.e(aVar6, eventTypeArr2);
                        EventCenter eventCenterB3 = EventCenter.b();
                        com.aliexpress.service.eventcenter.a aVar7 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.i
                            @Override // com.aliexpress.service.eventcenter.a
                            public final void onEventHandler(EventBean eventBean) {
                                ANCMyAEMixFragment.K2(this.f32520a, eventBean);
                            }
                        };
                        EventType[] eventTypeArr3 = new EventType[1];
                        eventTypeArr3[c12] = EventType.build("coupon_event", 1);
                        eventCenterB3.e(aVar7, eventTypeArr3);
                        EventCenter eventCenterB4 = EventCenter.b();
                        com.aliexpress.service.eventcenter.a aVar8 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.j
                            @Override // com.aliexpress.service.eventcenter.a
                            public final void onEventHandler(EventBean eventBean) {
                                ANCMyAEMixFragment.L2(this.f32527a, eventBean);
                            }
                        };
                        EventType[] eventTypeArr4 = new EventType[1];
                        eventTypeArr4[c12] = EventType.build("myae_coupon_event", 2);
                        eventCenterB4.e(aVar8, eventTypeArr4);
                        EventCenter eventCenterB5 = EventCenter.b();
                        com.aliexpress.service.eventcenter.a aVar9 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.k
                            @Override // com.aliexpress.service.eventcenter.a
                            public final void onEventHandler(EventBean eventBean) {
                                ANCMyAEMixFragment.Q2(this.f32535a, eventBean);
                            }
                        };
                        EventType[] eventTypeArr5 = new EventType[1];
                        eventTypeArr5[c12] = EventType.build("shipToEvent", 100);
                        eventCenterB5.e(aVar9, eventTypeArr5);
                    }
                    if (ys0.a.c()) {
                        if (d3()) {
                            U2();
                        } else {
                            aNCContainerView = this.f32432d;
                            if (aNCContainerView != null) {
                                kotlin.jvm.internal.i.o("mANCContainer");
                                throw null;
                            }
                            this.f32449u.r("appMyAeRecommend", aNCContainerView, getLifecycle(), this.f32451w, this);
                        }
                    }
                    r1 = 0;
                }
                c12 = 0;
                activity = getActivity();
                if (activity != null) {
                    viewGroup2 = this.f32434f;
                    if (viewGroup2 != null) {
                        kotlin.jvm.internal.i.o("topStickyView");
                        throw null;
                    }
                    x0Var = this.f32441m;
                    if (x0Var != null) {
                        kotlin.jvm.internal.i.o("aheEngineRouter");
                        throw null;
                    }
                    aHEngineH = x0Var.h();
                    kotlin.jvm.internal.i.e(aHEngineH, "aheEngineRouter.engine");
                    aNCContainerView2 = this.f32432d;
                    if (aNCContainerView2 != null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    dVar = new at0.d(activity, viewGroup2, aHEngineH, aNCContainerView2);
                    this.f32436h = dVar;
                    aNCContainerView3 = this.f32432d;
                    if (aNCContainerView3 != null) {
                        kotlin.jvm.internal.i.o("mANCContainer");
                        throw null;
                    }
                    aNCContainerView3.addOffsetListener(dVar);
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1926568946")) {
                    Object[] objArr2 = new Object[1];
                    objArr2[c12] = this;
                    iSurgeon.surgeon$dispatch("-1926568946", objArr2);
                } else {
                    EventCenter eventCenterB6 = EventCenter.b();
                    com.aliexpress.service.eventcenter.a aVar10 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.f
                        @Override // com.aliexpress.service.eventcenter.a
                        public final void onEventHandler(EventBean eventBean) {
                            ANCMyAEMixFragment.M2(this.f32505a, eventBean);
                        }
                    };
                    EventType[] eventTypeArr6 = new EventType[1];
                    eventTypeArr6[c12] = EventType.build("AccountEvent", 100);
                    eventCenterB6.e(aVar10, eventTypeArr6);
                    EventCenter eventCenterB7 = EventCenter.b();
                    com.aliexpress.service.eventcenter.a aVar11 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.h
                        @Override // com.aliexpress.service.eventcenter.a
                        public final void onEventHandler(EventBean eventBean) {
                            ANCMyAEMixFragment.I2(this.f32510a, eventBean);
                        }
                    };
                    EventType[] eventTypeArr7 = new EventType[1];
                    eventTypeArr7[c12] = EventType.build("AccountEvent", 102);
                    eventCenterB7.e(aVar11, eventTypeArr7);
                    EventCenter eventCenterB8 = EventCenter.b();
                    com.aliexpress.service.eventcenter.a aVar12 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.i
                        @Override // com.aliexpress.service.eventcenter.a
                        public final void onEventHandler(EventBean eventBean) {
                            ANCMyAEMixFragment.K2(this.f32520a, eventBean);
                        }
                    };
                    EventType[] eventTypeArr8 = new EventType[1];
                    eventTypeArr8[c12] = EventType.build("coupon_event", 1);
                    eventCenterB8.e(aVar12, eventTypeArr8);
                    EventCenter eventCenterB9 = EventCenter.b();
                    com.aliexpress.service.eventcenter.a aVar13 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.j
                        @Override // com.aliexpress.service.eventcenter.a
                        public final void onEventHandler(EventBean eventBean) {
                            ANCMyAEMixFragment.L2(this.f32527a, eventBean);
                        }
                    };
                    EventType[] eventTypeArr9 = new EventType[1];
                    eventTypeArr9[c12] = EventType.build("myae_coupon_event", 2);
                    eventCenterB9.e(aVar13, eventTypeArr9);
                    EventCenter eventCenterB10 = EventCenter.b();
                    com.aliexpress.service.eventcenter.a aVar14 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.module.myae.anc.k
                        @Override // com.aliexpress.service.eventcenter.a
                        public final void onEventHandler(EventBean eventBean) {
                            ANCMyAEMixFragment.Q2(this.f32535a, eventBean);
                        }
                    };
                    EventType[] eventTypeArr10 = new EventType[1];
                    eventTypeArr10[c12] = EventType.build("shipToEvent", 100);
                    eventCenterB10.e(aVar14, eventTypeArr10);
                }
                if (ys0.a.c()) {
                    if (d3()) {
                        U2();
                    } else {
                        aNCContainerView = this.f32432d;
                        if (aNCContainerView != null) {
                            kotlin.jvm.internal.i.o("mANCContainer");
                            throw null;
                        }
                        this.f32449u.r("appMyAeRecommend", aNCContainerView, getLifecycle(), this.f32451w, this);
                    }
                }
                r1 = 0;
            }
            ANCMyAEMainViewModel aNCMyAEMainViewModel10 = this.f32437i;
            if (aNCMyAEMainViewModel10 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw r1;
            }
            aNCMyAEMainViewModel10.G1(true, !this.f32445q);
        } else if (d3()) {
            U2();
        }
        if (!aVar.b("LoadDataStart")) {
            aVar.a("LoadDataStart", Long.valueOf(System.currentTimeMillis()));
        }
        ANCMyAEMainViewModel aNCMyAEMainViewModel11 = this.f32437i;
        if (aNCMyAEMainViewModel11 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        q qVar = new q(aNCMyAEMainViewModel11);
        this.f32444p = qVar;
        Intent intent = requireActivity().getIntent();
        kotlin.jvm.internal.i.e(intent, "requireActivity().intent");
        qVar.d(intent);
        q qVar2 = this.f32444p;
        if (qVar2 != null) {
            qVar2.b(this);
        }
        View view4 = this.f32431c;
        if (view4 != null) {
            return view4;
        }
        kotlin.jvm.internal.i.o("mRootView");
        throw null;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116359508")) {
            iSurgeon.surgeon$dispatch("2116359508", new Object[]{this});
            return;
        }
        super.onDestroy();
        this.f32452x = null;
        ANCMyAEMainViewModel aNCMyAEMainViewModel = this.f32437i;
        if (aNCMyAEMainViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aNCMyAEMainViewModel.H1();
        this.f32440l.d();
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3068689")) {
            iSurgeon.surgeon$dispatch("-3068689", new Object[]{this});
            return;
        }
        this.f32450v.j();
        n nVar = this.f32453y;
        if (nVar != null) {
            ANCContainerView aNCContainerView = this.f32432d;
            if (aNCContainerView == null) {
                kotlin.jvm.internal.i.o("mANCContainer");
                throw null;
            }
            RecyclerView recyclerView = aNCContainerView.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(nVar);
            }
        }
        this.f32453y = null;
        super.onDestroyView();
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, com.alibaba.aliexpress.masonry.track.visibility.c
    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927603234")) {
            iSurgeon.surgeon$dispatch("1927603234", new Object[]{this, aVar});
            return;
        }
        super.onInVisible(aVar);
        gd0.a aVarA = gd0.e.f53606a.a();
        String page = getPage();
        if (page == null) {
            page = "MyAE";
        }
        aVarA.i(page);
        ANCContainerView aNCContainerView = this.f32432d;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        aNCContainerView.onPause();
        this.f32440l.a();
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273937169")) {
            iSurgeon.surgeon$dispatch("-273937169", new Object[]{this});
        } else {
            super.onResume();
            ke.i.d("DidEnterMyAEPage", null);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020213574")) {
            iSurgeon.surgeon$dispatch("-1020213574", new Object[]{this});
        } else {
            super.onStop();
            this.f32439k.c();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, com.alibaba.aliexpress.masonry.track.visibility.c
    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32366179")) {
            iSurgeon.surgeon$dispatch("-32366179", new Object[]{this, aVar});
            return;
        }
        super.onVisible(aVar);
        gd0.a aVarA = gd0.e.f53606a.a();
        String page = getPage();
        if (page == null) {
            page = "MyAE";
        }
        aVarA.j(page);
        ANCContainerView aNCContainerView = this.f32432d;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("mANCContainer");
            throw null;
        }
        aNCContainerView.onResume();
        this.f32440l.b();
        if (this.f32445q) {
            this.f32446r = System.currentTimeMillis();
            ANCMyAEMainViewModel aNCMyAEMainViewModel = this.f32437i;
            if (aNCMyAEMainViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aNCMyAEMainViewModel.G1(false, true);
            this.f32445q = false;
        }
    }

    @Override // com.aliexpress.module.myae.MyAEBaseFragment, eg0.d
    public final void scrollviewTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678264468")) {
            iSurgeon.surgeon$dispatch("-1678264468", new Object[]{this});
            return;
        }
        try {
            ANCContainerView aNCContainerView = this.f32432d;
            if (aNCContainerView != null) {
                if (aNCContainerView != null) {
                    ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
                } else {
                    kotlin.jvm.internal.i.o("mANCContainer");
                    throw null;
                }
            }
        } catch (Exception e12) {
            LogUtil.e(this.f32430b, e12.toString());
        }
    }
}
