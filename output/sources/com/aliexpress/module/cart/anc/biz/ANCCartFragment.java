package com.aliexpress.module.cart.anc.biz;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpresshd.home.ui.q0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.d0;
import com.alibaba.global.payment.ui.viewholder2.e0;
import com.alibaba.global.payment.ui.viewholder2.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.u;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import com.aliexpress.android.globalhouyiadapter.service.GlobalHouyiFragmentConfiguration;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ship.TradeShippingMethodOutputParams;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.cart.anc.engine.ANCShopCartAheAdapterDelegate;
import com.aliexpress.module.cart.biz.data.x;
import com.aliexpress.module.cart.biz.data.y;
import com.aliexpress.module.cart.cod.dialog.CODPaymentMethodDialog;
import com.aliexpress.module.cart.engine.CartMainRepoManager;
import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.cart.engine.REFRESH_TYPE;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.cart.engine.data.RenderRequestParam;
import com.aliexpress.module.cart.engine.data.bean.CartReducePriceItem;
import com.aliexpress.module.cart.engine.utils.PdpPreloadManager;
import com.aliexpress.module.cart.manage.CartManageDialog;
import com.aliexpress.module.cart.us.empty.UniEmptyVM;
import com.aliexpress.module.cart.us.header.BagsPopupManager;
import com.aliexpress.module.cart.us.header.UniHeaderVM;
import com.aliexpress.module.cart.widget.BubbleLayout;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.module.placeorder.IPlaceOrderService;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.PageFactoryProxy;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.tao.util.OssImageUrlStrategy;
import com.taobao.tbdeviceevaluator.DeviceHelper;
import com.taobao.zcache.global.ZCacheGlobal;
import dh0.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@GlobalHouyiFragmentConfiguration(fragmentName = "CartFragment")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/module/cart/anc/biz/ANCCartFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lcom/aliexpress/service/eventcenter/a;", "Leg0/d;", "Lcom/aliexpress/module/cart/engine/CartPersistenceService$a;", "Led0/b$a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nANCCartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ANCCartFragment.kt\ncom/aliexpress/module/cart/anc/biz/ANCCartFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1177:1\n288#2,2:1178\n1864#2,3:1180\n288#2,2:1183\n288#2,2:1185\n800#2,11:1188\n766#2:1199\n857#2,2:1200\n1855#2,2:1202\n1#3:1187\n*S KotlinDebug\n*F\n+ 1 ANCCartFragment.kt\ncom/aliexpress/module/cart/anc/biz/ANCCartFragment\n*L\n461#1:1178,2\n605#1:1180,3\n657#1:1183,2\n728#1:1185,2\n389#1:1188,11\n390#1:1199\n390#1:1200,2\n392#1:1202,2\n*E\n"})
public class ANCCartFragment extends AEBasicFragment implements com.aliexpress.service.eventcenter.a, eg0.d, CartPersistenceService.a, ed0.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28536b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ANCCartEngine<ANCCartMainViewModel> f28538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public com.aliexpress.module.cart.widget.h f28539e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28542h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public View f28544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public ANCContainerView f28545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public FrameLayout f28546l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public IPage f28548n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Long f28550p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public CartManageDialog f28551q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public km0.c f28552r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public Long f28554t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f28535a = "CartFragment";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.reactivex.disposables.a f28537c = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Handler f28540f = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f28543i = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final kotlin.e f28547m = kotlin.f.b(new kv1.a<ANCCartFragment$cartBroadcastReceiver$2.AnonymousClass1>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment$cartBroadcastReceiver$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.module.cart.anc.biz.ANCCartFragment$cartBroadcastReceiver$2$1] */
        @Override // kv1.a
        @NotNull
        public final AnonymousClass1 invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2110837486")) {
                return (AnonymousClass1) iSurgeon.surgeon$dispatch("2110837486", new Object[]{this});
            }
            final ANCCartFragment aNCCartFragment = this.this$0;
            return new BroadcastReceiver() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment$cartBroadcastReceiver$2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2122538716")) {
                        iSurgeon2.surgeon$dispatch("-2122538716", new Object[]{this, context, intent});
                        return;
                    }
                    kotlin.jvm.internal.i.f(context, "context");
                    kotlin.jvm.internal.i.f(intent, "intent");
                    String action = intent.getAction();
                    if (kotlin.jvm.internal.i.a(action, "action_refresh_shopcart")) {
                        ANCCartFragment aNCCartFragment2 = aNCCartFragment;
                        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment2.f28538d;
                        if (aNCCartEngine != null) {
                            com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine.s(), REFRESH_TYPE.RENDER, false, null, 12);
                            return;
                        } else {
                            aNCCartFragment2.f28536b = true;
                            return;
                        }
                    }
                    if (kotlin.jvm.internal.i.a(action, "app_switch_tab_broadcast_event")) {
                        aNCCartFragment.f28543i = kotlin.jvm.internal.i.a(intent.getStringExtra("currentSelectTab"), "Cart");
                        ANCCartFragment aNCCartFragment3 = aNCCartFragment;
                        if (aNCCartFragment3.f28543i) {
                            return;
                        }
                        km0.c cVar = aNCCartFragment3.f28552r;
                        if (cVar != null) {
                            cVar.a();
                        }
                        Objects.toString(aNCCartFragment.f28552r);
                    }
                }
            };
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f28549o = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final u f28553s = new u(this, 1);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(@NotNull x performanceDataModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1139674131")) {
                iSurgeon.surgeon$dispatch("1139674131", new Object[]{this, performanceDataModel});
                return;
            }
            kotlin.jvm.internal.i.f(performanceDataModel, "performanceDataModel");
            ANCCartFragment aNCCartFragment = ANCCartFragment.this;
            if (aNCCartFragment.isAlive()) {
                try {
                    Result.m197constructorimpl(aNCCartFragment.f28541g ? ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment).addProperty(NWFullTracePlugin.FullTraceJSParam.TRACE_ID, performanceDataModel.i()) : ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity()).addProperty(NWFullTracePlugin.FullTraceJSParam.TRACE_ID, performanceDataModel.i()));
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                }
            }
        }
    }

    public static void E2(ANCCartFragment aNCCartFragment, JSONObject jSONObject) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855777751")) {
            iSurgeon.surgeon$dispatch("-1855777751", new Object[]{aNCCartFragment, jSONObject});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1761630606")) {
            iSurgeon2.surgeon$dispatch("1761630606", new Object[]{aNCCartFragment, jSONObject});
            return;
        }
        if (jSONObject == null) {
            aNCCartFragment.Y2();
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("reachLimitGroupList");
        if (jSONArray == null || !(!jSONArray.isEmpty())) {
            aNCCartFragment.Y2();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1783151721")) {
            iSurgeon3.surgeon$dispatch("1783151721", new Object[]{aNCCartFragment, jSONObject});
            return;
        }
        try {
            if (!aNCCartFragment.isHidden() && aNCCartFragment.isAlive() && aNCCartFragment.isAdded()) {
                CartManageDialog cartManageDialog = aNCCartFragment.f28551q;
                if (cartManageDialog != null) {
                    cartManageDialog.O2(jSONObject);
                } else {
                    CartManageDialog cartManageDialogA = CartManageDialog.f29396t.a(jSONObject);
                    aNCCartFragment.f28551q = cartManageDialogA;
                    FragmentManager fragmentManager = aNCCartFragment.getFragmentManager();
                    if (fragmentManager != null) {
                        cartManageDialogA.show(fragmentManager, "cartM");
                    }
                    cartManageDialogA.M2(new q(aNCCartFragment));
                    cartManageDialogA.N2(new m(aNCCartFragment));
                }
                objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
                Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
                if (thM200exceptionOrNullimpl != null) {
                    thM200exceptionOrNullimpl.getMessage();
                }
            }
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public static void F2(ANCContainerView aNCContainerView, IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116403213")) {
            iSurgeon.surgeon$dispatch("-1116403213", new Object[]{aNCContainerView, iAncItemModel});
        } else {
            aNCContainerView.scrollToFloor(iAncItemModel, 0, true);
        }
    }

    public static void G2(ANCCartFragment aNCCartFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3157146")) {
            iSurgeon.surgeon$dispatch("-3157146", new Object[]{aNCCartFragment});
            return;
        }
        ANCContainerView aNCContainerView = aNCCartFragment.f28545k;
        if (aNCContainerView != null) {
            ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    public static void H2(ANCCartFragment aNCCartFragment, RenderData renderData) {
        Object next;
        VariationSet variationSetB;
        Variation variation;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031506202")) {
            iSurgeon.surgeon$dispatch("-1031506202", new Object[]{aNCCartFragment, renderData});
            return;
        }
        if (renderData == null || !renderData.f29334e) {
            return;
        }
        try {
            List<lt.d> listC = renderData.b().c();
            if (!(listC instanceof List)) {
                listC = null;
            }
            if (listC == null) {
                listC = EmptyList.INSTANCE;
            }
            aNCCartFragment.d3(aNCCartFragment.f28545k, listC);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        PdpPreloadManager.f29371a.e(renderData.b().c());
        if (renderData.f29332c) {
            vf0.c cVarD = vf0.c.d();
            String valueAsString = (cVarD == null || (variationSetB = cVarD.b("ae_cart", "cart_recommend_cache_load")) == null || (variation = variationSetB.getVariation("enable")) == null) ? null : variation.getValueAsString("0");
            if (valueAsString == null) {
                valueAsString = "0";
            }
            if (valueAsString.equals("0")) {
                Handler handler = aNCCartFragment.f28540f;
                u uVar = aNCCartFragment.f28553s;
                handler.removeCallbacks(uVar);
                handler.postDelayed(uVar, 2000L);
            }
        } else {
            Handler handler2 = aNCCartFragment.f28540f;
            u uVar2 = aNCCartFragment.f28553s;
            handler2.removeCallbacks(uVar2);
            handler2.postDelayed(uVar2, 2000L);
        }
        try {
            Iterator<T> it = renderData.b().c().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((lt.d) next) instanceof UniEmptyVM));
            boolean z12 = next != null;
            if (z12) {
                aNCCartFragment.getWhiteScreenRecorder().g(1, null);
            } else if (renderData.b().c().size() <= 10) {
                aNCCartFragment.getWhiteScreenRecorder().g(2, null);
            }
            aNCCartFragment.getWhiteScreenRecorder().k("floorCount", String.valueOf(renderData.b().c().size()));
            aNCCartFragment.getWhiteScreenRecorder().k("isEmptyCart", z12 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
        }
    }

    public static void I2(ANCCartFragment aNCCartFragment, com.aliexpress.module.cart.anc.engine.e.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170940020")) {
            iSurgeon.surgeon$dispatch("170940020", new Object[]{aNCCartFragment, bVar});
            return;
        }
        if (bVar.b()) {
            aNCCartFragment.scrollviewTop();
        }
        if (bVar.a()) {
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
        if (aNCCartEngine != null) {
            ((ANCCartMainViewModel) aNCCartEngine.s()).A2();
        } else {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
    }

    public static void J2(ANCCartFragment this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656000694")) {
            iSurgeon.surgeon$dispatch("-656000694", new Object[]{this$0});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this$0.f28538d;
        if (aNCCartEngine != null) {
            ((ANCCartMainViewModel) aNCCartEngine.s()).x2();
        } else {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
    }

    public static void K2(ANCCartFragment aNCCartFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270282223")) {
            iSurgeon.surgeon$dispatch("1270282223", new Object[]{aNCCartFragment});
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine.s()).p2().m(null);
        aNCCartFragment.f28551q = null;
    }

    public static void L2(ANCCartFragment aNCCartFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254968417")) {
            iSurgeon.surgeon$dispatch("-1254968417", new Object[]{aNCCartFragment});
            return;
        }
        if (!dh0.u.b(com.aidc.immortal.a.f8351a)) {
            Context context = aNCCartFragment.getContext();
            Context context2 = aNCCartFragment.getContext();
            ToastUtil.b(context, 0, context2 != null ? context2.getString(R.string.network_error) : null);
            ANCContainerView aNCContainerView = aNCCartFragment.f28545k;
            if (aNCContainerView == null) {
                return;
            }
            aNCContainerView.setRefreshing(false);
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ANCCartMainViewModel aNCCartMainViewModel = (ANCCartMainViewModel) aNCCartEngine.s();
        if (aNCCartMainViewModel != null) {
            aNCCartMainViewModel.l0(null);
        }
    }

    public static void M2(final ANCCartFragment aNCCartFragment, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738655683")) {
            iSurgeon.surgeon$dispatch("-738655683", new Object[]{aNCCartFragment, num});
            return;
        }
        int i12 = 8;
        if (num != null && num.intValue() == 2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1400971926")) {
                iSurgeon2.surgeon$dispatch("1400971926", new Object[]{aNCCartFragment});
            } else if (aNCCartFragment.isAlive()) {
                if (aNCCartFragment.f28539e == null) {
                    aNCCartFragment.f28539e = new com.aliexpress.module.cart.widget.h(aNCCartFragment.getContext(), aNCCartFragment.getString(2131889128));
                }
                com.aliexpress.module.cart.widget.h hVar = aNCCartFragment.f28539e;
                if (hVar != null) {
                    hVar.show();
                }
            }
        } else if ((num != null && num.intValue() == 8) || (num != null && num.intValue() == 4)) {
            aNCCartFragment.V2();
            if (!aNCCartFragment.f28542h) {
                System.currentTimeMillis();
            }
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
            if (aNCCartEngine == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            if (aNCCartEngine.c().get("highlightCartId") == null && num != null && 4 == num.intValue()) {
                aNCCartFragment.f28540f.postDelayed(new Runnable() { // from class: com.aliexpress.module.cart.anc.biz.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ANCCartFragment.G2(this.f28829a);
                    }
                }, 100L);
            }
        } else if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 6)) {
            aNCCartFragment.Z2();
            aNCCartFragment.V2();
        } else {
            aNCCartFragment.V2();
        }
        View view = aNCCartFragment.f28544j;
        if (view != null) {
            if (num != null && num.intValue() == 6) {
                i12 = 0;
            }
            view.setVisibility(i12);
        }
        ANCContainerView aNCContainerView = aNCCartFragment.f28545k;
        if (aNCContainerView == null) {
            return;
        }
        aNCContainerView.setRefreshing(num != null && num.intValue() == 7);
    }

    public static void N2(ANCCartFragment aNCCartFragment) {
        IAncItemModel iAncItemModel;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138816423")) {
            iSurgeon.surgeon$dispatch("138816423", new Object[]{aNCCartFragment});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1542915509")) {
            iSurgeon2.surgeon$dispatch("-1542915509", new Object[]{aNCCartFragment});
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
        kotlin.l lVar = null;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        List<IAncItemModel> listD = ((ANCCartMainViewModel) aNCCartEngine.s()).L().d();
        if (listD != null) {
            Iterator<T> it = listD.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((IAncItemModel) next) instanceof hl0.b));
            iAncItemModel = (IAncItemModel) next;
        } else {
            iAncItemModel = null;
        }
        if (iAncItemModel != null) {
            hl0.b bVar = (hl0.b) iAncItemModel;
            if (bVar.f1()) {
                bVar.i1();
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = aNCCartFragment.f28538d;
                if (aNCCartEngine2 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                List<IAncItemModel> listD2 = ((ANCCartMainViewModel) aNCCartEngine2.s()).L().d();
                if (listD2 == null) {
                    listD2 = EmptyList.INSTANCE;
                }
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = aNCCartFragment.f28538d;
                if (aNCCartEngine3 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                List<IAncItemModel> listD3 = ((ANCCartMainViewModel) aNCCartEngine3.s()).H().d();
                if (listD3 == null) {
                    listD3 = EmptyList.INSTANCE;
                }
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine4 = aNCCartFragment.f28538d;
                if (aNCCartEngine4 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                ((ANCCartMainViewModel) aNCCartEngine4.s()).z1(listD2, listD3);
            }
        }
        try {
            IPlaceOrderService iPlaceOrderService = (IPlaceOrderService) com.alibaba.droid.ripper.c.getServiceInstance(IPlaceOrderService.class);
            if (iPlaceOrderService != null) {
                iPlaceOrderService.preFetchAddressData();
                lVar = kotlin.l.f58020a;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public static void O2(ANCCartFragment aNCCartFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480940670")) {
            iSurgeon.surgeon$dispatch("-1480940670", new Object[]{aNCCartFragment, str});
            return;
        }
        try {
            if (aNCCartFragment.f28545k != null) {
                ToastUtil.b(aNCCartFragment.getContext(), 1, str);
            }
            com.aliexpress.service.utils.l.c("errorMsgNotHandled4Checkout", str, new Object[0]);
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("errorMsgNotHandled4Checkout", e12, new Object[0]);
        }
    }

    public static WindowInsetsCompat P2(View v12, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590703235")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("1590703235", new Object[]{v12, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(v12, "v");
        v12.setPadding(0, windowInsetsCompat.f2439a.f(7).f63595b, 0, v12.getPaddingBottom());
        return windowInsetsCompat;
    }

    public static void Q2(ANCCartFragment aNCCartFragment, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425227961")) {
            iSurgeon.surgeon$dispatch("1425227961", new Object[]{aNCCartFragment, map});
            return;
        }
        if (map != null) {
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
            if (aNCCartEngine == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            List<IAncItemModel> listD = ((ANCCartMainViewModel) aNCCartEngine.s()).L().d();
            if (listD == null) {
                listD = EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD) {
                if (obj instanceof com.aliexpress.module.cart.biz.components.uni_productitem.a) {
                    arrayList.add(obj);
                }
            }
            ArrayList<com.aliexpress.module.cart.biz.components.uni_productitem.a> arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (map.containsKey(((com.aliexpress.module.cart.biz.components.uni_productitem.a) obj2).z1())) {
                    arrayList2.add(obj2);
                }
            }
            for (com.aliexpress.module.cart.biz.components.uni_productitem.a aVar : arrayList2) {
                CartReducePriceItem cartReducePriceItem = (CartReducePriceItem) map.get(aVar.z1());
                if (cartReducePriceItem != null) {
                    aVar.q2(cartReducePriceItem);
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1810160534")) {
                iSurgeon2.surgeon$dispatch("1810160534", new Object[]{aNCCartFragment, arrayList2});
                return;
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = aNCCartFragment.f28538d;
            if (aNCCartEngine2 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            List<IAncItemModel> listD2 = ((ANCCartMainViewModel) aNCCartEngine2.s()).L().d();
            if (listD2 == null) {
                listD2 = EmptyList.INSTANCE;
            }
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = aNCCartFragment.f28538d;
            if (aNCCartEngine3 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            ANCCartMainViewModel aNCCartMainViewModel = (ANCCartMainViewModel) aNCCartEngine3.s();
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine4 = aNCCartFragment.f28538d;
            if (aNCCartEngine4 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            List<IAncItemModel> listD3 = ((ANCCartMainViewModel) aNCCartEngine4.s()).H().d();
            if (listD3 == null) {
                listD3 = EmptyList.INSTANCE;
            }
            aNCCartMainViewModel.z1(listD2, listD3);
        }
    }

    public static void R2(ANCCartFragment this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103422944")) {
            iSurgeon.surgeon$dispatch("-1103422944", new Object[]{this$0});
        } else {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.Z2();
        }
    }

    public static void S2(ANCCartFragment aNCCartFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846414132")) {
            iSurgeon.surgeon$dispatch("-1846414132", new Object[]{aNCCartFragment, view});
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = aNCCartFragment.f28538d;
        if (aNCCartEngine != null) {
            com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine.s(), REFRESH_TYPE.RENDER, false, null, 12);
        } else {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [com.aliexpress.module.cart.anc.biz.ANCCartFragment$showInitGuide$1$customView$1] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.aliexpress.module.cart.anc.biz.ANCCartFragment$showInitGuide$1$customView$3] */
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
    public static void T2(final ANCCartFragment aNCCartFragment, RenderData.PageConfig pageConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170708054")) {
            iSurgeon.surgeon$dispatch("-170708054", new Object[]{aNCCartFragment, pageConfig});
            return;
        }
        if (pageConfig != null) {
            JSONObject jSONObject = pageConfig.globalDataToastTip;
            String string = jSONObject != null ? jSONObject.getString("tip") : null;
            JSONObject jSONObject2 = pageConfig.globalDataToastTip;
            String string2 = jSONObject2 != null ? jSONObject2.getString("bizType") : null;
            JSONObject jSONObject3 = pageConfig.globalDataToastTip;
            int intValue = jSONObject3 != null ? jSONObject3.getIntValue("expireHour") : 0;
            FrameLayout frameLayout = aNCCartFragment.f28546l;
            Context context = frameLayout != null ? frameLayout.getContext() : null;
            if (context != null && string != null && (!w.E(string))) {
                sl0.b bVar = sl0.b.f68347a;
                if (!bVar.b(context, intValue, string2)) {
                    ToastUtil.b(aNCCartFragment.getContext(), 1, string);
                    bVar.c(context, string2);
                }
            }
            com.aliexpress.service.utils.l.a(aNCCartFragment.f28535a, "cart page version: " + pageConfig.cartVersion, new Object[0]);
            if (context != null && pageConfig.newFunctionGuidance != null && !BagsPopupManager.f29496a.j(context)) {
                ANCContainerView aNCContainerView = aNCCartFragment.f28545k;
                JSONArray jSONArray = pageConfig.newFunctionGuidance;
                kotlin.jvm.internal.i.c(jSONArray);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "-311480074")) {
                    if (aNCContainerView != null && aNCCartFragment.f28543i && aNCCartFragment.f28552r == null) {
                        km0.c.a aVar = new km0.c.a();
                        Iterator<Object> it = jSONArray.iterator();
                        int i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                km0.c cVarA = aVar.a();
                                aNCCartFragment.f28552r = cVarA;
                                kotlin.jvm.internal.i.c(cVarA);
                                cVarA.c(new p(aNCCartFragment));
                                BagsPopupManager bagsPopupManager = BagsPopupManager.f29496a;
                                Context context2 = aNCContainerView.getContext();
                                kotlin.jvm.internal.i.e(context2, "floorContainer.context");
                                bagsPopupManager.k(context2);
                                break;
                            }
                            Object next = it.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                kotlin.collections.r.l();
                                throw null;
                            }
                            JSONObject jSONObject4 = next instanceof JSONObject ? (JSONObject) next : null;
                            if (jSONObject4 == null) {
                                break;
                            }
                            View viewFindViewById = kotlin.jvm.internal.i.a(jSONObject4.getString("type"), "BUSINESS_CART") ? aNCContainerView.findViewById(2131363890) : null;
                            if (viewFindViewById != null) {
                                Context context3 = viewFindViewById.getContext();
                                FragmentActivity fragmentActivity = context3 instanceof FragmentActivity ? (FragmentActivity) context3 : null;
                                if (fragmentActivity == null) {
                                    break;
                                }
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                BagsPopupManager bagsPopupManager2 = BagsPopupManager.f29496a;
                                Context context4 = viewFindViewById.getContext();
                                kotlin.jvm.internal.i.e(context4, "targetView.context");
                                BubbleLayout bubbleLayoutG = bagsPopupManager2.g(context4, aNCCartFragment, jSONObject4, new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment$showInitGuide$1$customView$1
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
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "1848134837")) {
                                            iSurgeon3.surgeon$dispatch("1848134837", new Object[]{this});
                                            return;
                                        }
                                        km0.c cVar = this.this$0.f28552r;
                                        if (cVar != null) {
                                            cVar.b();
                                        }
                                    }
                                }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment$showInitGuide$1$customView$2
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
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "1977217556")) {
                                            iSurgeon3.surgeon$dispatch("1977217556", new Object[]{this});
                                            return;
                                        }
                                        km0.c cVar = this.this$0.f28552r;
                                        if (cVar != null) {
                                            cVar.a();
                                        }
                                    }
                                }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment$showInitGuide$1$customView$3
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
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "2106300275")) {
                                            iSurgeon3.surgeon$dispatch("2106300275", new Object[]{this});
                                            return;
                                        }
                                        km0.c cVar = this.this$0.f28552r;
                                        if (cVar != null) {
                                            cVar.a();
                                        }
                                    }
                                });
                                if (bubbleLayoutG == null) {
                                    break;
                                }
                                km0.a aVar2 = new km0.a();
                                km0.a.C0686a c0686a = new km0.a.C0686a();
                                new SparseArray();
                                aVar2.f57846a = c0686a;
                                c0686a.f57847a = fragmentActivity2;
                                c0686a.f57849c = new SparseArray<>();
                                c0686a.f57848b = fragmentActivity2.getSupportFragmentManager();
                                aVar.b(i12, aVar2.c(viewFindViewById).b(bubbleLayoutG).d(viewFindViewById, km0.g.d()));
                            }
                            i12 = i13;
                        }
                    }
                } else {
                    iSurgeon2.surgeon$dispatch("-311480074", new Object[]{aNCCartFragment, aNCContainerView, jSONArray});
                }
            }
            String str = pageConfig.hitDeviceOptimization;
            boolean z12 = aNCCartFragment.f28541g;
            v.a aVar3 = v.f51352a;
            if (z12) {
                ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment).addProperty("hitDeviceOptimization", str);
                ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment).addProperty(DeviceHelper.KEY_DEVICE_LEVEL, Integer.valueOf(aVar3.a()));
                IProcedure fragmentProcedure = ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment);
                ol0.i iVar = ol0.i.f64900a;
                fragmentProcedure.addProperty("simpleCart", Boolean.valueOf(iVar.o()));
                ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment).addProperty("aheRender", iVar.d());
                ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment).addProperty("aheABReleaseId", iVar.f());
                ProcedureManagerProxy.PROXY.getFragmentProcedure(aNCCartFragment).addProperty("aheABBucketId", iVar.e());
                return;
            }
            ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity()).addProperty("hitDeviceOptimization", str);
            ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity()).addProperty(DeviceHelper.KEY_DEVICE_LEVEL, Integer.valueOf(aVar3.a()));
            IProcedure activityProcedure = ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity());
            ol0.i iVar2 = ol0.i.f64900a;
            activityProcedure.addProperty("simpleCart", Boolean.valueOf(iVar2.o()));
            ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity()).addProperty("aheRender", iVar2.d());
            ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity()).addProperty("aheABReleaseId", iVar2.f());
            ProcedureManagerProxy.PROXY.getActivityProcedure(aNCCartFragment.getActivity()).addProperty("aheABBucketId", iVar2.e());
        }
    }

    public final DMComponent U2(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623924066")) {
            return (DMComponent) iSurgeon.surgeon$dispatch("1623924066", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("fields", jSONObject);
        return new DMComponent(jSONObject2, "native", new JSONObject(), i0.e());
    }

    public final void V2() {
        com.aliexpress.module.cart.widget.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311383321")) {
            iSurgeon.surgeon$dispatch("1311383321", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1557506981")) {
            iSurgeon2.surgeon$dispatch("-1557506981", new Object[]{this});
            return;
        }
        if (isAlive() && (hVar = this.f28539e) != null && hVar.isShowing()) {
            try {
                com.aliexpress.module.cart.widget.h hVar2 = this.f28539e;
                if (hVar2 != null) {
                    hVar2.dismiss();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void W2(EventBean eventBean, boolean z12) {
        String strB3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547015060")) {
            iSurgeon.surgeon$dispatch("-1547015060", new Object[]{this, eventBean, Boolean.valueOf(z12)});
            return;
        }
        try {
            if (!isResumed() || isHidden() || this.f28538d == null || (strB3 = b3(eventBean)) == null) {
                return;
            }
            kotlin.l lVar = null;
            if (z12) {
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
                if (aNCCartEngine == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                wl0.c cVarH2 = ((ANCCartMainViewModel) aNCCartEngine.s()).h2(strB3);
                if (cVarH2 == null) {
                    return;
                }
                int iA = com.aliexpress.service.utils.a.a(requireContext(), 100.0f);
                ANCContainerView aNCContainerView = this.f28545k;
                if (aNCContainerView != null) {
                    aNCContainerView.scrollToFloor(cVarH2, iA, true);
                    lVar = kotlin.l.f58020a;
                }
            } else {
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
                if (aNCCartEngine2 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                ((ANCCartMainViewModel) aNCCartEngine2.s()).t2(strB3);
                lVar = kotlin.l.f58020a;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final boolean X2() {
        lt.d dVar;
        IDMComponent data;
        JSONObject fields;
        lt.c cVarB;
        List<lt.d> listB;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984265597")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1984265597", new Object[]{this})).booleanValue();
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        JSONObject jSONObject = null;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        RenderData renderDataN = ((ANCCartMainViewModel) aNCCartEngine.s()).m1().n();
        if (renderDataN == null || (cVarB = renderDataN.b()) == null || (listB = cVarB.b()) == null) {
            dVar = null;
        } else {
            Iterator<T> it = listB.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((lt.d) next).getFloorName(), "cart_island"));
            dVar = (lt.d) next;
        }
        if (dVar != null && (data = dVar.getData()) != null && (fields = data.getFields()) != null) {
            jSONObject = fields.getJSONObject("reachLimitNoticeVO");
        }
        return jSONObject != null && jSONObject.getBooleanValue("reachLimitNotice");
    }

    public final void Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140083006")) {
            iSurgeon.surgeon$dispatch("-2140083006", new Object[]{this});
            return;
        }
        try {
            CartManageDialog cartManageDialog = this.f28551q;
            if (cartManageDialog != null) {
                cartManageDialog.dismissAllowingStateLoss();
            } else {
                cartManageDialog = null;
            }
            Result.m197constructorimpl(cartManageDialog);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453861357")) {
            iSurgeon.surgeon$dispatch("-1453861357", new Object[]{this});
            return;
        }
        getWhiteScreenRecorder().k("simpleCartStatus", LoadingAbility.API_HIDE);
        FrameLayout frameLayout = this.f28546l;
        View viewFindViewById = frameLayout != null ? frameLayout.findViewById(2131362631) : null;
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public final void a3(@Nullable Intent intent) {
        IPage.PageLifecycleCallback pageLifecycleCallback;
        IPage.PageLifecycleCallback pageLifecycleCallback2;
        IPage.PageLifecycleCallback pageLifecycleCallback3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936119006")) {
            iSurgeon.surgeon$dispatch("1936119006", new Object[]{this, intent});
            return;
        }
        if (intent == null || (intent.getFlags() & ZCacheGlobal.ZCacheFeatureUseOldAWPServerAPI) == 0) {
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine.s()).e2();
        ke.i.t(getPage(), "Page_Cart_NewIntent", new LinkedHashMap());
        this.f28542h = false;
        c3(1L, true);
        FrameLayout frameLayout = this.f28546l;
        if (frameLayout != null) {
            IPage iPage = this.f28548n;
            if (iPage != null && (pageLifecycleCallback3 = iPage.getPageLifecycleCallback()) != null) {
                pageLifecycleCallback3.onPageDestroy();
            }
            IPage iPageCreatePage = PageFactoryProxy.getInstance().createPage(frameLayout, true);
            this.f28548n = iPageCreatePage;
            if (iPageCreatePage != null && (pageLifecycleCallback2 = iPageCreatePage.getPageLifecycleCallback()) != null) {
                pageLifecycleCallback2.onPageCreate(PageUtils.getSimpleName(getActivity()), PageUtils.getSchemaUrl(getActivity()), new LinkedHashMap());
            }
            IPage iPage2 = this.f28548n;
            if (iPage2 == null || (pageLifecycleCallback = iPage2.getPageLifecycleCallback()) == null) {
                return;
            }
            pageLifecycleCallback.onPageAppear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    public final String b3(EventBean eventBean) {
        Object objM197constructorimpl;
        JSONObject object;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873137360")) {
            return (String) iSurgeon.surgeon$dispatch("-1873137360", new Object[]{this, eventBean});
        }
        try {
            Object obj = eventBean.object;
            if (obj instanceof JSONObject) {
                string = ((JSONObject) obj).getString("cartId");
            } else if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get("cartId");
                if (obj2 instanceof String) {
                    string = (String) obj2;
                } else {
                    string = null;
                }
            } else if (!(obj instanceof String) || (object = JSON.parseObject((String) obj)) == null) {
                string = null;
            } else {
                string = object.getString("cartId");
            }
            if (string == null || w.E(string)) {
                string = null;
            }
            objM197constructorimpl = Result.m197constructorimpl(string);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        return (String) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
    }

    public final void c3(Long l12, boolean z12) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1805967695")) {
            iSurgeon.surgeon$dispatch("1805967695", new Object[]{this, l12, Boolean.valueOf(z12)});
            return;
        }
        if (this.f28542h || l12 == null || this.f28554t == null) {
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        y.a aVarR2 = ((ANCCartMainViewModel) aNCCartEngine.s()).r2();
        aVarR2.g(this.f28541g);
        y yVarA = aVarR2.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fromTab", String.valueOf(yVarA.f()));
        linkedHashMap.put("fromCache", String.valueOf(yVarA.e()));
        String strB = yVarA.b();
        String str = "";
        if (strB == null) {
            strB = "";
        }
        linkedHashMap.put("cacheType", strB);
        Integer numD = yVarA.d();
        if (numD == null || (string = numD.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("floorCount", string);
        Integer numH = yVarA.h();
        if (numH == null || (string2 = numH.toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("productCount", string2);
        Long lG = yVarA.g();
        if (lG == null || (string3 = lG.toString()) == null) {
            string3 = "";
        }
        linkedHashMap.put("parseTime", string3);
        Long lC = yVarA.c();
        if (lC == null || (string4 = lC.toString()) == null) {
            string4 = "";
        }
        linkedHashMap.put("dataSize", string4);
        Long lA = yVarA.a();
        if (lA != null && (string5 = lA.toString()) != null) {
            str = string5;
        }
        linkedHashMap.put("cacheIOTime", str);
        linkedHashMap.put("openTimeInterval", String.valueOf(System.currentTimeMillis() - CartPersistenceService.f29308a.y()));
        linkedHashMap.put(ProcedureStorage.DEFAULT_SAVE_DIR, String.valueOf(this.f28554t));
        linkedHashMap.put("isNewIntent", String.valueOf(z12));
        gd0.e.f53606a.a().k(getPage(), String.valueOf(l12.longValue() == 0 ? 1L : l12.longValue()), yVarA.c(), linkedHashMap);
        this.f28542h = true;
        ANCContainerView aNCContainerView = this.f28545k;
        if (aNCContainerView != null) {
            aNCContainerView.postDelayed(new com.ahe.jscore.sdk.module.timer.b(this, 1), rk0.c.f67491a.b(v.f51352a.a()));
        }
        ANCContainerView aNCContainerView2 = this.f28545k;
        if (aNCContainerView2 != null) {
            aNCContainerView2.postDelayed(new com.aliexpress.component.ahe.event.b(this, i12), rk0.c.f67491a.c());
        }
    }

    public final void d3(ANCContainerView aNCContainerView, List list) {
        Object next;
        JSONObject jSONObject;
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646688038")) {
            iSurgeon.surgeon$dispatch("646688038", new Object[]{this, list, aNCContainerView});
            return;
        }
        if (aNCContainerView == null || list.isEmpty()) {
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        Object obj = aNCCartEngine.c().get("highlightCartId");
        if (obj != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                IAncItemModel iAncItemModel = (IAncItemModel) next;
                lt.d dVar = iAncItemModel instanceof lt.d ? (lt.d) iAncItemModel : null;
                if (dVar == null || (data2 = dVar.getData()) == null || (fields2 = data2.getFields()) == null || (jSONObject = fields2.getJSONObject("productBaseView")) == null) {
                    jSONObject = (dVar == null || (data = dVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getJSONObject("itemView");
                }
            } while (!kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("cartId") : null, obj));
            IAncItemModel iAncItemModel2 = (IAncItemModel) next;
            if (iAncItemModel2 != null) {
                if (iAncItemModel2 instanceof wl0.c) {
                    ((wl0.c) iAncItemModel2).Y0(true);
                }
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
                if (aNCCartEngine2 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                aNCCartEngine2.c().remove("highlightCartId");
                aNCContainerView.postDelayed(new n(aNCContainerView, iAncItemModel2, i12), 500L);
            }
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = this.f28538d;
            if (aNCCartEngine3 != null) {
                aNCCartEngine3.c().put("highlightCartId", null);
            } else {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, ke.e
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848299366")) {
            return (Map) iSurgeon.surgeon$dispatch("848299366", new Object[]{this});
        }
        Map<String, String> map = super.getKvMap();
        try {
            kotlin.jvm.internal.i.e(map, "map");
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
            if (aNCCartEngine == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            map.put("sku_num", aNCCartEngine.l());
            String str = "false";
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
            if (aNCCartEngine2 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            String strQ = aNCCartEngine2.q();
            if (strQ != null && strQ.length() != 0) {
                str = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
            }
            map.put("tab_status", str);
            String strA = CODPaymentMethodDialog.f29237l.a(getContext());
            if (strA != null) {
                map.put("pattern_type", strA);
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
            kotlin.jvm.internal.i.e(map, "map");
            return map;
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // tf0.b, ke.e
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "353444839") ? (String) iSurgeon.surgeon$dispatch("353444839", new Object[]{this}) : "Cart";
    }

    @Override // tf0.b, ke.f
    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1518930001") ? (String) iSurgeon.surgeon$dispatch("1518930001", new Object[]{this}) : "cart";
    }

    @Override // tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115747251")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2115747251", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931255747")) {
            iSurgeon.surgeon$dispatch("931255747", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        ke.i.K("Page_Cart");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "257482916")) {
            iSurgeon2.surgeon$dispatch("257482916", new Object[]{this});
        } else {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("app_switch_tab_broadcast_event");
            intentFilter.addAction("action_refresh_shopcart");
            l2.a aVarB = l2.a.b(com.aidc.immortal.a.f8351a);
            ISurgeon iSurgeon3 = $surgeonFlag;
            aVarB.c(InstrumentAPI.support(iSurgeon3, "547187350") ? (ANCCartFragment$cartBroadcastReceiver$2.AnonymousClass1) iSurgeon3.surgeon$dispatch("547187350", new Object[]{this}) : (ANCCartFragment$cartBroadcastReceiver$2.AnonymousClass1) this.f28547m.getValue(), intentFilter);
        }
        ed0.b.f52121a.g(this, this);
        Bundle arguments = getArguments();
        this.f28541g = arguments != null ? arguments.getBoolean(IShopCartService.ENTER_SHOP_CART_FROM_HOME_TAB, false) : false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.aliexpress.module.cart.anc.biz.ANCCartFragment$onCreateView$2] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.aliexpress.module.cart.anc.biz.ANCCartFragment$buildRootView$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        LinearLayout linearLayout;
        FrameLayout frameLayout;
        RenderRequestParam renderRequestParam;
        String stringExtra;
        Intent intent;
        RecyclerView recyclerView;
        int i12 = 4;
        int i13 = 2;
        int i14 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909377505")) {
            return (View) iSurgeon.surgeon$dispatch("1909377505", new Object[]{this, inflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(inflater, "inflater");
        this.f28549o = System.currentTimeMillis();
        getWhiteScreenRecorder().k("renderStatus", "renderStart");
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1412935046")) {
            frameLayout = (FrameLayout) iSurgeon2.surgeon$dispatch("-1412935046", new Object[]{this, contextRequireContext});
        } else {
            FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
            frameLayout2.setId(2131362625);
            frameLayout2.setBackgroundColor(-1);
            frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ANCContainerView aNCContainerView = new ANCContainerView(contextRequireContext);
            aNCContainerView.setId(2131362618);
            aNCContainerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            aNCContainerView.setEnabled(true);
            frameLayout2.addView(aNCContainerView);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1032410369")) {
                linearLayout = (LinearLayout) iSurgeon3.surgeon$dispatch("-1032410369", new Object[]{this, contextRequireContext});
            } else {
                LinearLayout linearLayout2 = new LinearLayout(contextRequireContext);
                linearLayout2.setId(2131362623);
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                linearLayout2.setBackgroundColor(-1);
                linearLayout2.setGravity(17);
                linearLayout2.setOrientation(0);
                TextView textView = new TextView(contextRequireContext);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int iA = com.aliexpress.service.utils.a.a(contextRequireContext, 20.0f);
                layoutParams.setMargins(iA, iA, iA, iA);
                textView.setLayoutParams(layoutParams);
                textView.setGravity(17);
                textView.setText(R.string.loading_error);
                textView.setTextColor(Color.parseColor("#808080"));
                linearLayout2.addView(textView);
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(8);
            frameLayout2.addView(linearLayout);
            ol0.i iVar = ol0.i.f64900a;
            if (iVar.o() && (!iVar.g() || kotlin.jvm.internal.i.a(iVar.d(), Boolean.FALSE))) {
                getWhiteScreenRecorder().k("simpleCartStatus", "renderStart");
                frameLayout2.addView(rk0.a.f67474a.b(contextRequireContext, this.f28541g, new kv1.a<kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment$buildRootView$1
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
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1579144886")) {
                            iSurgeon4.surgeon$dispatch("1579144886", new Object[]{this});
                        } else {
                            this.this$0.getWhiteScreenRecorder().k("simpleCartStatus", "renderEnd");
                        }
                    }
                }));
                ol0.c.a(this, "ANCSimpleCart", new LinkedHashMap());
            }
            frameLayout = frameLayout2;
        }
        this.f28546l = frameLayout;
        CartPersistenceService cartPersistenceService = CartPersistenceService.f29308a;
        com.aliexpress.module.cart.engine.data.a aVarD = cartPersistenceService.D(this);
        FrameLayout frameLayout3 = this.f28546l;
        kotlin.jvm.internal.i.c(frameLayout3);
        Context context = frameLayout3.getContext();
        kotlin.jvm.internal.i.e(context, "rootView!!.context");
        com.aliexpress.module.cart.biz.data.c cVar = new com.aliexpress.module.cart.biz.data.c(context, null);
        cVar.B(new RenderRequestParam());
        cVar.w();
        FrameLayout frameLayout4 = this.f28546l;
        kotlin.jvm.internal.i.c(frameLayout4);
        Context context2 = frameLayout4.getContext();
        kotlin.jvm.internal.i.e(context2, "rootView!!.context");
        CartMainRepoManager cartMainRepoManager = new CartMainRepoManager(aVarD, cVar, context2, new a());
        FrameLayout frameLayout5 = this.f28546l;
        this.f28544j = frameLayout5 != null ? frameLayout5.findViewById(2131362623) : null;
        FrameLayout frameLayout6 = this.f28546l;
        ANCContainerView aNCContainerView2 = frameLayout6 != null ? (ANCContainerView) frameLayout6.findViewById(2131362618) : null;
        this.f28545k = aNCContainerView2;
        RecyclerView recyclerView2 = aNCContainerView2 != null ? aNCContainerView2.getRecyclerView() : null;
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(null);
        }
        ANCContainerView aNCContainerView3 = this.f28545k;
        if (aNCContainerView3 != null && (recyclerView = aNCContainerView3.getRecyclerView()) != null) {
            recyclerView.setItemViewCacheSize(12);
        }
        ANCContainerView aNCContainerView4 = this.f28545k;
        if (aNCContainerView4 != null) {
            aNCContainerView4.setOnRefreshListener(new com.alibaba.aliexpresshd.push.p(this, i14));
        }
        FragmentActivity activity = getActivity();
        kotlin.jvm.internal.i.d(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = new ANCCartEngine<>((AppCompatActivity) activity, this.f28537c, cartMainRepoManager, this, ANCCartMainViewModel.class, false);
        this.f28538d = aNCCartEngine;
        Map<String, Object> mapC = aNCCartEngine.c();
        FragmentActivity activity2 = getActivity();
        mapC.put("highlightCartId", (activity2 == null || (intent = activity2.getIntent()) == null) ? null : intent.getStringExtra("highlightCartId"));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
        if (aNCCartEngine2 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        aNCCartEngine2.c().put("isFromHomeTab", Boolean.valueOf(this.f28541g));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = this.f28538d;
        if (aNCCartEngine3 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine3.s()).C2(new kv1.a<Boolean>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartFragment.onCreateView.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() {
                boolean z12 = false;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1604715121")) {
                    return (Boolean) iSurgeon4.surgeon$dispatch("-1604715121", new Object[]{this});
                }
                if (ANCCartFragment.this.isResumed() && !ANCCartFragment.this.isHidden()) {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            }
        });
        FragmentActivity activity3 = getActivity();
        Intent intent2 = activity3 != null ? activity3.getIntent() : null;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2076842570")) {
            renderRequestParam = (RenderRequestParam) iSurgeon4.surgeon$dispatch("-2076842570", new Object[]{this, intent2});
        } else {
            RenderRequestParam renderRequestParam2 = new RenderRequestParam();
            if (intent2 != null && (stringExtra = intent2.getStringExtra("promotionIds")) != null) {
                renderRequestParam2.promotionIds = stringExtra;
            }
            renderRequestParam = renderRequestParam2;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine4 = this.f28538d;
        if (aNCCartEngine4 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        aNCCartEngine4.w(Boolean.valueOf(this.f28541g));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine5 = this.f28538d;
        if (aNCCartEngine5 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ANCContainerView aNCContainerView5 = this.f28545k;
        kotlin.jvm.internal.i.c(aNCContainerView5);
        aNCCartEngine5.t(aNCContainerView5);
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine6 = this.f28538d;
        if (aNCCartEngine6 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine6.s()).I().f(getViewLifecycleOwner(), new d0(this, i12));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine7 = this.f28538d;
        if (aNCCartEngine7 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine7.s()).f1().f(getViewLifecycleOwner(), new e0(this, i14));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine8 = this.f28538d;
        if (aNCCartEngine8 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine8.s()).H0().f(getViewLifecycleOwner(), new f0(this, i14));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine9 = this.f28538d;
        if (aNCCartEngine9 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine9.s()).c1().f(getViewLifecycleOwner(), new com.aliexpress.anc.core.container.h(this, i13));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine10 = this.f28538d;
        if (aNCCartEngine10 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine10.s()).k2().f(getViewLifecycleOwner(), new com.aliexpress.anc.core.container.i(this, i13));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine11 = this.f28538d;
        if (aNCCartEngine11 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine11.s()).q2().f(getViewLifecycleOwner(), new com.alibaba.global.verifysdk.card.d(this, i13));
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine12 = this.f28538d;
        if (aNCCartEngine12 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ((ANCCartMainViewModel) aNCCartEngine12.s()).p2().f(getViewLifecycleOwner(), new com.alibaba.global.verifysdk.card.e(this, i13));
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "461252923")) {
            iSurgeon5.surgeon$dispatch("461252923", new Object[]{this, renderRequestParam});
        } else {
            EventCenter.b().e(this, EventType.build(CartEventConstants.ShopCart.CART_EVENT, 3001));
            EventCenter.b().e(this, EventType.build(CartEventConstants.ShopCart.CART_EVENT, CartEventConstants.ShopCart.CART_FILTER_REFRESH_EVENT_ID));
            EventCenter.b().e(this, EventType.build("UpdateShippingMethodEvent", 100));
            EventCenter.b().e(this, EventType.build("CartBaseComponent_visible", 45667778));
            EventCenter.b().e(this, EventType.build("add_on_card_click_event", 2));
            EventCenter.b().e(this, EventType.build("AEPerkAppear", 0));
            EventCenter.b().e(this, EventType.build("AEPerkClick", 0));
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine13 = this.f28538d;
        if (aNCCartEngine13 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        aNCCartEngine13.u(renderRequestParam);
        ol0.i iVar2 = ol0.i.f64900a;
        if (!iVar2.o()) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "953653822")) {
                iSurgeon6.surgeon$dispatch("953653822", new Object[]{this});
            } else {
                ArrayList arrayList = new ArrayList();
                UniHeaderVM uniHeaderVM = new UniHeaderVM(U2(new JSONObject()));
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine14 = this.f28538d;
                if (aNCCartEngine14 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                if (((ANCCartMainViewModel) aNCCartEngine14.s()).m1().n() == null) {
                    arrayList.add(new gl0.a(U2(new JSONObject())));
                    arrayList.add(new gl0.a(U2(new JSONObject())));
                    arrayList.add(new gl0.a(U2(new JSONObject())));
                    arrayList.add(new gl0.a(U2(new JSONObject())));
                } else {
                    i12 = 1;
                }
                List listB = kotlin.collections.q.b(uniHeaderVM);
                EmptyList emptyList = EmptyList.INSTANCE;
                RenderData renderData = new RenderData(new lt.c(listB, arrayList, emptyList, emptyList), null);
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine15 = this.f28538d;
                if (aNCCartEngine15 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                ((ANCCartMainViewModel) aNCCartEngine15.s()).A1(renderData, i12);
            }
        }
        IAppConfig iAppConfigA = y51.c.b().a();
        if (iAppConfigA != null && iAppConfigA.isDebug()) {
            ToastUtil.b(getContext(), 0, "Cart ANC");
        }
        if (iVar2.g() && Boolean.TRUE.equals(iVar2.d())) {
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine16 = this.f28538d;
            if (aNCCartEngine16 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            ((ANCCartMainViewModel) aNCCartEngine16.s()).y1(rk0.a.f67474a.c(cartPersistenceService.z()));
        }
        return this.f28546l;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IPage.PageLifecycleCallback pageLifecycleCallback;
        ANCContainerView aNCContainerView;
        ANCAdapterHelper adapterHelper;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1400771038")) {
            iSurgeon.surgeon$dispatch("1400771038", new Object[]{this});
            return;
        }
        super.onDestroyView();
        EventCenter.b().f(this);
        this.f28540f.removeCallbacksAndMessages(null);
        l2.a aVarB = l2.a.b(com.aidc.immortal.a.f8351a);
        ISurgeon iSurgeon2 = $surgeonFlag;
        aVarB.e(InstrumentAPI.support(iSurgeon2, "547187350") ? (ANCCartFragment$cartBroadcastReceiver$2.AnonymousClass1) iSurgeon2.surgeon$dispatch("547187350", new Object[]{this}) : (ANCCartFragment$cartBroadcastReceiver$2.AnonymousClass1) this.f28547m.getValue());
        ed0.b.f52121a.i(this);
        com.aliexpress.module.cart.engine.l.f29357a.a();
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ANCShopCartAheAdapterDelegate aNCShopCartAheAdapterDelegateK = aNCCartEngine.k();
        if (aNCShopCartAheAdapterDelegateK != null && (aNCContainerView = this.f28545k) != null && (adapterHelper = aNCContainerView.getAdapterHelper()) != null) {
            adapterHelper.w(aNCShopCartAheAdapterDelegateK);
        }
        IPage iPage = this.f28548n;
        if (iPage != null && (pageLifecycleCallback = iPage.getPageLifecycleCallback()) != null) {
            pageLifecycleCallback.onPageDestroy();
        }
        this.f28548n = null;
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean event) {
        JSONObject jSONObjectA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350564277")) {
            iSurgeon.surgeon$dispatch("-350564277", new Object[]{this, event});
            return;
        }
        if (event == null) {
            return;
        }
        String eventName = event.getEventName();
        if (kotlin.jvm.internal.i.a(eventName, "CartBaseComponent_visible")) {
            if (event.getEventId() == 45667778) {
                Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.f28549o);
                this.f28550p = lValueOf;
                c3(lValueOf, false);
                getWhiteScreenRecorder().k("renderStatus", "renderEnd");
                return;
            }
            return;
        }
        JSONObject jSONObject = null;
        if (kotlin.jvm.internal.i.a(eventName, "UpdateShippingMethodEvent")) {
            if (event.getEventId() == 100) {
                Object object = event.getObject();
                kotlin.jvm.internal.i.e(object, "event.getObject()");
                if (object instanceof TradeShippingMethodOutputParams) {
                    ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
                    if (aNCCartEngine != null) {
                        ((ANCCartMainViewModel) aNCCartEngine.s()).i0(new kl0.b((TradeShippingMethodOutputParams) object));
                        return;
                    } else {
                        kotlin.jvm.internal.i.o("mCartEngine");
                        throw null;
                    }
                }
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, CartEventConstants.ShopCart.CART_EVENT)) {
            int eventId = event.getEventId();
            if (eventId != 3001) {
                if (eventId != 3004) {
                    return;
                }
                Object object2 = event.getObject();
                JSONObject jSONObject2 = object2 instanceof JSONObject ? (JSONObject) object2 : null;
                Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.getIntValue("pageId")) : null;
                int iHashCode = hashCode();
                if (numValueOf != null && numValueOf.intValue() == iHashCode) {
                    return;
                }
                String string = jSONObject2 != null ? jSONObject2.getString("fromRepoType") : null;
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
                if (aNCCartEngine2 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                com.aliexpress.module.cart.engine.data.c cVarS = aNCCartEngine2.p().s();
                cVarS.a();
                this.f28536b = !kotlin.jvm.internal.i.a(string, cVarS.a());
                return;
            }
            Object obj = event.object;
            JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
            REFRESH_TYPE refresh_type = REFRESH_TYPE.NONE;
            if (jSONObject3 != null && jSONObject3.getBooleanValue("needToSwitchMainRepo")) {
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = this.f28538d;
                if (aNCCartEngine3 == null) {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
                ((ANCCartMainViewModel) aNCCartEngine3.s()).e2();
                refresh_type = REFRESH_TYPE.LOADING;
            }
            if (jSONObject3 != null) {
                jSONObject3.getBooleanValue("needToSwitchMainRepo");
            }
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine4 = this.f28538d;
            if (aNCCartEngine4 != null) {
                com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine4.s(), refresh_type, true, null, 12);
                return;
            } else {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
        }
        if (kotlin.jvm.internal.i.a(eventName, "AEPerkAppear")) {
            W2(event, false);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "AEPerkClick")) {
            W2(event, true);
            return;
        }
        if (!kotlin.jvm.internal.i.a(eventName, "add_on_card_click_event") || event.getEventId() != 2 || !kotlin.jvm.internal.i.a(kb0.a.c().f(), getActivity())) {
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine5 = this.f28538d;
        if (aNCCartEngine5 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        ek0.a aVarJ = aNCCartEngine5.j();
        try {
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine6 = this.f28538d;
            if (aNCCartEngine6 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            String str = (String) ((ANCCartMainViewModel) aNCCartEngine6.s()).j1().c().get("filter_type");
            Object obj2 = event.object;
            ek0.a.C0513a c0513a = obj2 instanceof ek0.a.C0513a ? (ek0.a.C0513a) obj2 : null;
            if (c0513a != null && (jSONObjectA = c0513a.a()) != null) {
                jSONObjectA.put("spmc", (Object) "addon_cart_bundle");
                jSONObjectA.put("filter_type", (Object) str);
                jSONObject = jSONObjectA;
            }
            Result.m197constructorimpl(jSONObject);
            aVarJ.c(event);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // tf0.b, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z12) {
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163032865")) {
            iSurgeon.surgeon$dispatch("1163032865", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        super.onHiddenChanged(z12);
        if (!z12 && (aNCCartEngine = this.f28538d) != null) {
            ((ANCCartMainViewModel) aNCCartEngine.s()).i2();
        }
        if (!z12 && this.f28541g && com.aliexpress.module.cart.biz.data.b.f29120a.g().getAndSet(false)) {
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
            if (aNCCartEngine2 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            if (((ANCCartMainViewModel) aNCCartEngine2.s()).I().d() != null) {
                ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = this.f28538d;
                if (aNCCartEngine3 != null) {
                    com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine3.s(), REFRESH_TYPE.PTR, false, null, 12);
                } else {
                    kotlin.jvm.internal.i.o("mCartEngine");
                    throw null;
                }
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onPause() {
        IPage.PageLifecycleCallback pageLifecycleCallback;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164719175")) {
            iSurgeon.surgeon$dispatch("1164719175", new Object[]{this});
            return;
        }
        super.onPause();
        gd0.e.f53606a.a().i(getPage());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1278343759")) {
            iSurgeon2.surgeon$dispatch("1278343759", new Object[]{this});
        } else {
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build(CartEventConstants.ShopCart.CART_EVENT, CartEventConstants.ShopCart.CART_FILTER_REFRESH_EVENT_ID);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pageId", (Object) Integer.valueOf(hashCode()));
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
            if (aNCCartEngine == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            jSONObject.put("fromRepoType", (Object) aNCCartEngine.p().s().a());
            kotlin.l lVar = kotlin.l.f58020a;
            eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject));
        }
        IPage iPage = this.f28548n;
        if (iPage == null || (pageLifecycleCallback = iPage.getPageLifecycleCallback()) == null) {
            return;
        }
        pageLifecycleCallback.onPageDisappear();
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900624736")) {
            iSurgeon.surgeon$dispatch("-900624736", new Object[]{this});
            return;
        }
        super.onResume();
        gd0.e.f53606a.a().j(getPage());
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        if (aNCCartEngine != null) {
            ((ANCCartMainViewModel) aNCCartEngine.s()).i2();
        }
        if (X2()) {
            this.f28536b = false;
            return;
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine2 = this.f28538d;
        if (aNCCartEngine2 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        RenderData renderDataD = ((ANCCartMainViewModel) aNCCartEngine2.s()).q2().d();
        String str = renderDataD != null ? renderDataD.f29333d : null;
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine3 = this.f28538d;
        if (aNCCartEngine3 == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        if (((ANCCartMainViewModel) aNCCartEngine3.s()).I().d() == null || kotlin.jvm.internal.i.a(str, "simple")) {
            return;
        }
        if (this.f28536b) {
            REFRESH_TYPE refresh_type = isHidden() ? REFRESH_TYPE.NONE : REFRESH_TYPE.LOADING;
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine4 = this.f28538d;
            if (aNCCartEngine4 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine4.s(), refresh_type, false, null, 12);
        } else {
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine5 = this.f28538d;
            if (aNCCartEngine5 == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine5.s(), REFRESH_TYPE.NONE, true, null, 12);
        }
        this.f28536b = false;
    }

    @Override // tf0.b, u51.c, androidx.fragment.app.Fragment
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        int i12 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028595164")) {
            iSurgeon.surgeon$dispatch("2028595164", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2060959501")) {
            iSurgeon2.surgeon$dispatch("2060959501", new Object[]{this});
        } else {
            oi.d.g(getActivity());
            if (ol0.a.f64891a.e()) {
                FrameLayout frameLayout = this.f28546l;
                if (frameLayout != null) {
                    q0 q0Var = new q0();
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                    ViewCompat.i.u(frameLayout, q0Var);
                }
            } else {
                int iB = oi.d.b(getActivity());
                FrameLayout frameLayout2 = this.f28546l;
                if (frameLayout2 != null) {
                    frameLayout2.setPadding(0, iB, 0, 0);
                }
            }
        }
        ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
        if (aNCCartEngine == null) {
            kotlin.jvm.internal.i.o("mCartEngine");
            throw null;
        }
        View viewFindViewById = view.findViewById(2131362618);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.cart_floor_container)");
        aNCCartEngine.v((ANCContainerView) viewFindViewById);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1490618664")) {
            iSurgeon3.surgeon$dispatch("1490618664", new Object[]{this});
            return;
        }
        View view2 = this.f28544j;
        if (view2 != null) {
            view2.setOnClickListener(new ap0.a(this, i12));
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, com.alibaba.aliexpress.masonry.track.visibility.c
    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110759092")) {
            iSurgeon.surgeon$dispatch("-2110759092", new Object[]{this, aVar});
            return;
        }
        super.onVisible(aVar);
        if (X2()) {
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
            if (aNCCartEngine != null) {
                ((ANCCartMainViewModel) aNCCartEngine.s()).D2("ISLAND_ASYNC_LIMIT_NOTICE", EmptyList.INSTANCE);
            } else {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
        }
    }

    @Override // eg0.d
    public final /* synthetic */ void refreshView(Map map) {
    }

    @Override // ed0.b.a
    public final void s2(long j12, long j13, long j14, long j15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "732756315")) {
            iSurgeon.surgeon$dispatch("732756315", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14), Long.valueOf(j15)});
            return;
        }
        this.f28554t = Long.valueOf(j15 - j12);
        Long l12 = this.f28550p;
        if (l12 != null) {
            c3(l12, false);
        }
        getWhiteScreenRecorder().e();
    }

    @Override // eg0.d
    public final void scrollviewTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274424741")) {
            iSurgeon.surgeon$dispatch("-274424741", new Object[]{this});
            return;
        }
        try {
            ANCContainerView aNCContainerView = this.f28545k;
            if (aNCContainerView != null) {
                ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
            }
            ANCCartEngine<ANCCartMainViewModel> aNCCartEngine = this.f28538d;
            if (aNCCartEngine == null) {
                kotlin.jvm.internal.i.o("mCartEngine");
                throw null;
            }
            aNCCartEngine.o().p();
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // tf0.b, ke.e
    public final boolean skipViewPagerTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359501220")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("359501220", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384144000")) {
            return (String) iSurgeon.surgeon$dispatch("-384144000", new Object[]{this});
        }
        return getClass().getName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + Integer.toHexString(hashCode());
    }

    @Override // com.aliexpress.module.cart.engine.CartPersistenceService.a
    @NotNull
    public final Map<String, String> y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "415536311") ? (Map) iSurgeon.surgeon$dispatch("415536311", new Object[]{this}) : i0.k(new Pair("siteType", "default"));
    }
}
