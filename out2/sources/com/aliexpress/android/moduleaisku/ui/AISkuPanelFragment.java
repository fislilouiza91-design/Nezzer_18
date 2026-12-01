package com.aliexpress.android.moduleaisku.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.ANCLifeDelegate;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.data.model.AISkuBackPdpSkuData;
import com.aliexpress.android.moduleaisku.data.p000repo.AISkuRepoImpl;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import com.aliexpress.android.moduleaisku.ui.view.AISkuBezierAnimatorColorCircleView;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCircularProgressBar;
import com.aliexpress.android.moduleaisku.ui.view.AISkuEdgeFrameLayout;
import com.aliexpress.android.moduleaisku.ui.view.AISkuMinMaxWidthLinearLayout;
import com.aliexpress.android.moduleaisku.ui.view.AISkuRollingTextView;
import com.aliexpress.android.moduleaisku.ui.view.ahe.AISkuAHEAEDetailFlexboxLayoutWidgetNode;
import com.aliexpress.android.moduleaisku.ui.view.ahe.AISkuAHEDetailMarketCountDownViewWidgetNode;
import com.aliexpress.android.moduleaisku.ui.view.ahe.AISkuAHEDetailRichTextWidgetNode;
import com.aliexpress.android.moduleaisku.ui.view.ahe.AISkuAHEDetailStitchingTextViewWidgetNode;
import com.aliexpress.android.moduleaisku.ui.view.ahe.AISkuAHERuRatingBarWidgetNode;
import com.aliexpress.android.moduleaisku.usecase.AISkuSelectHelper;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHEDataParserGetTextLengthFromHtmlText;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHEDetailOpenUrlEventHandler;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHEEvaluateGoSkuEventHandler;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHEGetAENewReviewHeightDataParser;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHESKULadderPriceClickEventHandler;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHESkuBuyTogetherEventHandler;
import com.aliexpress.android.moduleaisku.util.event.ahe.AISkuAHEToPopSimpleTextPageEventHandler;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.component.ultron.event.AHEEventDispatcher;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.feedback.buyershow.BuyerShowAlbumFragment;
import com.aliexpress.module.feedback.region.us.NewFeedbackFragment;
import com.aliexpress.module.feedback_remote_service.FeedbackRemoteServiceFinder;
import com.aliexpress.module.global.payment.front.ui.PaymentInlineFloorView;
import com.aliexpress.module.product.service.pojo.CalculateFreightResult;
import com.aliexpress.module.settings.service.ISettingService;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.taobao.tao.log.TLog;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuPanelFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuPanelFragment extends AEBasicFragment implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a W = new a();

    @NotNull
    public static final LinkedHashMap X = new LinkedHashMap();
    public g B;

    @Nullable
    public IAncItemModel C;

    @Nullable
    public IAncItemModel D;

    @Nullable
    public IAncItemModel E;

    @Nullable
    public View F;

    @Nullable
    public com.aliexpress.android.moduleaisku.ui.view.j G;

    @Nullable
    public ri.a I;
    public com.aliexpress.android.moduleaisku.util.w K;

    @Nullable
    public DetailLayoutStateTracker L;
    public boolean M;

    @Nullable
    public h70.b P;

    @NotNull
    public final com.ahe.android.hybridengine.x0 T;

    @NotNull
    public final AISkuAHEAdapterDelegate V;
    public boolean a;
    public long b;
    public AISkuPanelViewModel c;
    public i70.g d;

    @Nullable
    public i70.c.a e;
    public boolean f;
    public ANCContainerView g;
    public View h;
    public ContentLoadingProgressBar i;
    public View j;
    public AISkuEdgeFrameLayout k;
    public FrameLayout l;
    public TextView m;
    public TextView n;
    public AISkuMinMaxWidthLinearLayout o;
    public RemoteImageView p;
    public TextView q;
    public AISkuEdgeFrameLayout r;
    public FrameLayout s;
    public AISkuCircularProgressBar t;
    public RemoteImageView u;
    public AISkuRollingTextView v;
    public AISkuMinMaxWidthLinearLayout w;
    public RemoteImageView x;
    public TextView y;
    public View z;

    @NotNull
    public final AISkuPanelFragment$finishBroadcastReceiver$1 A = new BroadcastReceiver() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$finishBroadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-545633097")) {
                iSurgeon.surgeon$dispatch("-545633097", new Object[]{this, context, intent});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, "intent");
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    };

    @NotNull
    public final Handler H = new Handler(Looper.getMainLooper());

    @NotNull
    public final com.alibaba.aliexpress.android.search.core.pop.feedback.g J = new com.alibaba.aliexpress.android.search.core.pop.feedback.g(this, 2);

    @NotNull
    public final AISkuPanelFragment$vehicleChangeReceiver$1 N = new BroadcastReceiver() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$vehicleChangeReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-790143127")) {
                iSurgeon.surgeon$dispatch("-790143127", new Object[]{this, context, intent});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, "intent");
            j70.a aVar = j70.a.a;
            if (aVar.a(intent.getAction())) {
                String strD = aVar.d(intent.getStringExtra("defaultVehicleId"), intent.getStringExtra("id"));
                AISkuPanelViewModel aISkuPanelViewModel = this.this$0.c;
                if (aISkuPanelViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel.L3(strD);
                String stringExtra = intent.getStringExtra("AEGarageReqKey");
                if (stringExtra != null) {
                    if (stringExtra.length() <= 0) {
                        stringExtra = null;
                    }
                    if (stringExtra != null) {
                        AISkuPanelViewModel aISkuPanelViewModel2 = this.this$0.c;
                        if (aISkuPanelViewModel2 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        aISkuPanelViewModel2.U3(stringExtra);
                    }
                }
                AISkuPanelViewModel aISkuPanelViewModel3 = this.this$0.c;
                if (aISkuPanelViewModel3 != null) {
                    AISkuPanelViewModel.t1(aISkuPanelViewModel3, null, 3);
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
        }
    };

    @NotNull
    public final AISkuPanelFragment$customizeChangeReceiver$1 O = new BroadcastReceiver() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$customizeChangeReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1295189518")) {
                iSurgeon.surgeon$dispatch("-1295189518", new Object[]{this, context, intent});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, "intent");
            if ("kAEProductCustomizationUpdate".equals(intent.getAction())) {
                AISkuPanelViewModel aISkuPanelViewModel = this.this$0.c;
                if (aISkuPanelViewModel != null) {
                    AISkuPanelViewModel.t1(aISkuPanelViewModel, null, 3);
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
        }
    };

    @NotNull
    public final kotlin.e Q = kotlin.f.b(new kv1.a<k70.c>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$aheScrollToIndexHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        public final k70.c invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "637087080")) {
                return (k70.c) iSurgeon.surgeon$dispatch("637087080", new Object[]{this});
            }
            final AISkuPanelFragment aISkuPanelFragment = this.this$0;
            kv1.a<Integer> aVar = new kv1.a<Integer>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$aheScrollToIndexHandler$2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Integer m788invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-133740264")) {
                        return (Integer) iSurgeon2.surgeon$dispatch("-133740264", new Object[]{this});
                    }
                    AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
                    if (aISkuPanelViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject = (JSONObject) aISkuPanelViewModel.o2().d();
                    if (jSONObject != null) {
                        return jSONObject.getInteger("collectCardOffset");
                    }
                    return null;
                }
            };
            final AISkuPanelFragment aISkuPanelFragment2 = this.this$0;
            return new k70.c(aVar, new kv1.l<Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$aheScrollToIndexHandler$2.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return kotlin.l.a;
                }

                public final void invoke(int i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2026113907")) {
                        iSurgeon2.surgeon$dispatch("2026113907", new Object[]{this, Integer.valueOf(i)});
                        return;
                    }
                    AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment2.c;
                    if (aISkuPanelViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject = (JSONObject) aISkuPanelViewModel.o2().d();
                    if (jSONObject != null) {
                        jSONObject.put("collectCardOffset", Integer.valueOf(i));
                    }
                }
            });
        }
    });

    @NotNull
    public final vm.b R = new vm.b("AEDefaultCartDataDidUpdate", new h2(this, 0));

    @NotNull
    public final c S = new c();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, List<SelectedShippingInfo>> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "842362365") ? (Map) iSurgeon.surgeon$dispatch("842362365", new Object[]{this}) : AISkuPanelFragment.X;
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Lambda a;

        public b(kv1.a<kotlin.l> aVar) {
            this.a = (Lambda) aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "272423355")) {
                iSurgeon.surgeon$dispatch("272423355", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
                this.a.invoke();
            }
        }
    }

    public static final class c implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:30:0x006e A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:8:0x0028, B:10:0x002f, B:14:0x0035, B:16:0x0042, B:24:0x005b, B:30:0x006e, B:32:0x0072, B:33:0x0076, B:34:0x0079, B:27:0x0064, B:35:0x007a, B:38:0x0083, B:40:0x0087, B:41:0x008b, B:42:0x008e, B:43:0x008f), top: B:51:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:8:0x0028, B:10:0x002f, B:14:0x0035, B:16:0x0042, B:24:0x005b, B:30:0x006e, B:32:0x0072, B:33:0x0076, B:34:0x0079, B:27:0x0064, B:35:0x007a, B:38:0x0083, B:40:0x0087, B:41:0x008b, B:42:0x008e, B:43:0x008f), top: B:51:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0076 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:8:0x0028, B:10:0x002f, B:14:0x0035, B:16:0x0042, B:24:0x005b, B:30:0x006e, B:32:0x0072, B:33:0x0076, B:34:0x0079, B:27:0x0064, B:35:0x007a, B:38:0x0083, B:40:0x0087, B:41:0x008b, B:42:0x008e, B:43:0x008f), top: B:51:0x0028 }] */
        @NotNull
        public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
            Object obj;
            AISkuPanelViewModel aISkuPanelViewModel;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1462782543")) {
                return (z0.c) iSurgeon.surgeon$dispatch("-1462782543", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i == 3005) {
                try {
                    Object obj2 = objArr[0];
                    String string = JSON.parseObject(obj2 instanceof String ? (String) obj2 : null).getString("event");
                    if (string != null) {
                        int iHashCode = string.hashCode();
                        AISkuPanelFragment aISkuPanelFragment = AISkuPanelFragment.this;
                        if (iHashCode != -1834365208) {
                            if (iHashCode != -486702532) {
                                if (iHashCode == -328744521 && string.equals("GlassesProductCustomizationUpdate")) {
                                    aISkuPanelViewModel = aISkuPanelFragment.c;
                                    if (aISkuPanelViewModel != null) {
                                        kotlin.jvm.internal.i.o("viewModel");
                                        throw null;
                                    }
                                    AISkuPanelViewModel.t1(aISkuPanelViewModel, null, 3);
                                }
                            } else if (string.equals("kAEProductCustomizationUpdate")) {
                                aISkuPanelViewModel = aISkuPanelFragment.c;
                                if (aISkuPanelViewModel != null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                AISkuPanelViewModel.t1(aISkuPanelViewModel, null, 3);
                            }
                        } else if (string.equals("CoinChannelBackToPDP")) {
                            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
                            if (aISkuPanelViewModel2 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            AISkuPanelViewModel.t1(aISkuPanelViewModel2, null, 3);
                        }
                    }
                    obj = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    th2.getMessage();
                }
            }
            return new z0.c(false);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$finishBroadcastReceiver$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$vehicleChangeReceiver$1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$customizeChangeReceiver$1] */
    public AISkuPanelFragment() {
        com.ahe.android.hybridengine.x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-497171384")) {
            x0Var = (com.ahe.android.hybridengine.x0) iSurgeon.surgeon$dispatch("-497171384", new Object[]{this});
        } else {
            com.ahe.android.hybridengine.x0 x0Var2 = new com.ahe.android.hybridengine.x0(com.lazada.msg.ui.component.translationpanel.i.a("detail", true));
            x0Var2.q(2414721069469356428L, new AISkuAHEDetailRichTextWidgetNode.Builder());
            x0Var2.q(3874461104183013388L, new AISkuAHEDetailMarketCountDownViewWidgetNode.Builder());
            x0Var2.q(8196525659735021380L, new AISkuAHEAEDetailFlexboxLayoutWidgetNode.Builder());
            x0Var2.n(AHEEventDispatcher.Companion.a(), new AISkuAHEEventHandler());
            x0Var2.q(AISkuAHEDetailStitchingTextViewWidgetNode.DXDETAILSTITCHINGTEXTVIEW_DETAILSTITCHINGTEXTVIEW, new AISkuAHEDetailStitchingTextViewWidgetNode.Builder());
            x0Var2.n(-7097622261779691963L, new AISkuAHEDetailOpenUrlEventHandler());
            x0Var2.n(7314591836234541457L, new AISkuAHEToPopSimpleTextPageEventHandler(true));
            x0Var2.n(5460732575838410169L, new AISkuAHEEvaluateGoSkuEventHandler());
            x0Var2.n(AISkuAHESKULadderPriceClickEventHandler.AHE_EVENT_SKU_LADDERPRICECLICK, new AISkuAHESKULadderPriceClickEventHandler());
            x0Var2.m(609876646668066543L, new AISkuAHEGetAENewReviewHeightDataParser());
            x0Var2.m(3699233786119044654L, new AISkuAHEDataParserGetTextLengthFromHtmlText());
            x0Var2.n(AISkuAHESkuBuyTogetherEventHandler.AHE_EVENT_SKUBUYTOGETHER, new AISkuAHESkuBuyTogetherEventHandler());
            x0Var2.q(4567828913854676044L, new AISkuAHERuRatingBarWidgetNode.Builder());
            x0Var = x0Var2;
        }
        this.T = x0Var;
        this.V = new AISkuAHEAdapterDelegate(x0Var);
    }

    public static void E2(AISkuPanelFragment aISkuPanelFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306845432")) {
            iSurgeon.surgeon$dispatch("1306845432", new Object[]{aISkuPanelFragment});
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
        if (aISkuPanelViewModel != null) {
            aISkuPanelViewModel.C3(null);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void F2(AISkuPanelFragment aISkuPanelFragment, String str) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188306204")) {
            iSurgeon.surgeon$dispatch("-188306204", new Object[]{aISkuPanelFragment, str});
            return;
        }
        if (str == null) {
            return;
        }
        y51.c cVarB = y51.c.b();
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null) {
            iAppConfigA.isDebug();
        }
        Nav.d(aISkuPanelFragment.getContext()).z(str);
    }

    public static void G2(AISkuPanelFragment aISkuPanelFragment, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210308621")) {
            iSurgeon.surgeon$dispatch("-1210308621", new Object[]{aISkuPanelFragment, jSONObject});
            return;
        }
        if (jSONObject != null) {
            try {
                com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
                AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
                if (aISkuPanelViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (tVar.g((JSONObject) aISkuPanelViewModel.o2().d())) {
                    aISkuPanelFragment.y3(jSONObject);
                } else {
                    AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
                    if (aISkuPanelViewModel2 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (tVar.e((JSONObject) aISkuPanelViewModel2.o2().d())) {
                        aISkuPanelFragment.x3(jSONObject);
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static void H2(AISkuPanelFragment aISkuPanelFragment, com.aliexpress.android.aeflash.utils.f fVar, Ref.BooleanRef booleanRef, GalaxySKUInfo galaxySKUInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938090818")) {
            iSurgeon.surgeon$dispatch("-938090818", new Object[]{aISkuPanelFragment, fVar, booleanRef, galaxySKUInfo});
            return;
        }
        Handler handler = aISkuPanelFragment.H;
        handler.removeCallbacks(fVar);
        handler.postDelayed(fVar, 1000L);
        if (booleanRef.element) {
            aISkuPanelFragment.f = true;
        } else {
            booleanRef.element = true;
        }
    }

    public static void I2(AISkuPanelFragment aISkuPanelFragment, com.alibaba.arch.i iVar) {
        String string;
        JSONObject jSONObject;
        com.alibaba.arch.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418815072")) {
            iSurgeon.surgeon$dispatch("-418815072", new Object[]{aISkuPanelFragment, iVar});
            return;
        }
        if (iVar != null && iVar.a == com.alibaba.arch.h.e) {
            aISkuPanelFragment.u3();
            return;
        }
        aISkuPanelFragment.p3();
        String string2 = null;
        if (iVar != null && iVar.a == com.alibaba.arch.h.d) {
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel.H3();
            EventCenter.b().d(EventBean.build(EventType.build("remind_me_set", 102), (Object) null));
        }
        if (iVar == null || (hVar = iVar.a) == null || !hVar.a()) {
            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject jSONObject2 = (JSONObject) aISkuPanelViewModel2.o2().d();
            if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("remindMeInfo")) != null) {
                string2 = jSONObject.getString("toast_text");
            }
            string = (string2 == null || string2.length() <= 0) ? aISkuPanelFragment.getResources().getString(2131886213) : string2;
        } else {
            string = aISkuPanelFragment.getResources().getString(2131886212);
        }
        ToastUtil.b(aISkuPanelFragment.getContext(), 0, string);
    }

    public static void J2(AISkuPanelFragment aISkuPanelFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775799490")) {
            iSurgeon.surgeon$dispatch("1775799490", new Object[]{aISkuPanelFragment, view});
            return;
        }
        View view2 = aISkuPanelFragment.j;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("errorView");
            throw null;
        }
        view2.setVisibility(8);
        i70.c.a aVar = aISkuPanelFragment.e;
        if (aVar != null) {
            aISkuPanelFragment.u3();
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel != null) {
                aISkuPanelViewModel.D3(aVar.G(), aVar.V(), aVar.Q(), aVar.z());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void K2(AISkuPanelFragment aISkuPanelFragment, com.alibaba.arch.i iVar) {
        AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend;
        FragmentActivity activity;
        Intent intent;
        Boolean allowArouseLayer;
        FragmentActivity activity2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021750589")) {
            iSurgeon.surgeon$dispatch("-1021750589", new Object[]{aISkuPanelFragment, iVar});
            return;
        }
        if (iVar == null) {
            return;
        }
        com.alibaba.arch.h hVar = iVar.a;
        if (hVar.a()) {
            ToastUtil.b(aISkuPanelFragment.getContext(), 0, hVar.b);
            return;
        }
        if (!hVar.equals(com.alibaba.arch.h.d) || (aISkuAddToShopcartResultPdpExtend = (AISkuAddToShopcartResultPdpExtend) iVar.b) == null) {
            return;
        }
        if (((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).isSuccess || !TextUtils.isEmpty(((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).cartId)) {
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) aISkuPanelViewModel.B2().d();
            boolean zBooleanValue = (selectedShippingInfo == null || (allowArouseLayer = selectedShippingInfo.getAllowArouseLayer()) == null) ? false : allowArouseLayer.booleanValue();
            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            SelectedShippingInfo selectedShippingInfo2 = (SelectedShippingInfo) aISkuPanelViewModel2.B2().d();
            String promotionId = selectedShippingInfo2 != null ? selectedShippingInfo2.getPromotionId() : null;
            com.aliexpress.android.moduleaisku.util.a aVar = com.aliexpress.android.moduleaisku.util.a.a;
            FragmentActivity activity3 = aISkuPanelFragment.getActivity();
            i70.c.a aVar2 = aISkuPanelFragment.e;
            String strO = aVar2 != null ? aVar2.o() : null;
            AISkuPanelViewModel aISkuPanelViewModel3 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aVar.a(activity3, aISkuAddToShopcartResultPdpExtend, strO, zBooleanValue, promotionId, (JSONObject) aISkuPanelViewModel3.o2().d(), new l2(aISkuPanelFragment, aISkuAddToShopcartResultPdpExtend));
            gd0.a.C0119a.a(gd0.e.a.a(), "SKU", null, 6);
            if (com.aliexpress.android.moduleaisku.util.g.a.a()) {
                AISkuPanelViewModel aISkuPanelViewModel4 = aISkuPanelFragment.c;
                if (aISkuPanelViewModel4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                JSONObject jSONObject = (JSONObject) aISkuPanelViewModel4.o2().d();
                if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("customScene") : null, "choiceTab")) {
                    EventCenter eventCenterB = EventCenter.b();
                    StringBuilder sb = new StringBuilder("finishProductDetailActivity");
                    i70.c.a aVar3 = aISkuPanelFragment.e;
                    sb.append(aVar3 != null ? aVar3.G() : null);
                    eventCenterB.d(EventBean.build(EventType.build(sb.toString(), SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL), (Object) null));
                }
            }
            AISkuPanelViewModel aISkuPanelViewModel5 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuPanelViewModel5.o3() && (activity = aISkuPanelFragment.getActivity()) != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1068684182")) {
                    intent = (Intent) iSurgeon2.surgeon$dispatch("-1068684182", new Object[]{aISkuPanelFragment});
                } else {
                    intent = new Intent();
                    AISkuPanelViewModel aISkuPanelViewModel6 = aISkuPanelFragment.c;
                    if (aISkuPanelViewModel6 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    CalculateFreightResult.FreightItem freightItem = (CalculateFreightResult.FreightItem) aISkuPanelViewModel6.R2().d();
                    if (freightItem != null) {
                        intent.putExtra("logisticService", freightItem.serviceName);
                    }
                }
                activity.setResult(-1, intent);
                activity.finish();
            }
        }
        AISkuPanelViewModel aISkuPanelViewModel7 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel7 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuPanelViewModel7.o3() || (activity2 = aISkuPanelFragment.getActivity()) == null) {
            return;
        }
        activity2.finish();
    }

    public static void L2(AISkuPanelFragment aISkuPanelFragment, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539407225")) {
            iSurgeon.surgeon$dispatch("539407225", new Object[]{aISkuPanelFragment, bool});
            return;
        }
        try {
            if (aISkuPanelFragment.isAlive() && com.aliexpress.android.moduleaisku.util.g.a.b()) {
                if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
                    if (aISkuPanelFragment.I == null) {
                        aISkuPanelFragment.I = new ri.a(aISkuPanelFragment.getActivity(), (String) null);
                    }
                    ri.a aVar = aISkuPanelFragment.I;
                    if (aVar != null) {
                        aVar.show();
                    }
                    Handler handler = aISkuPanelFragment.H;
                    com.alibaba.aliexpress.android.search.core.pop.feedback.g gVar = aISkuPanelFragment.J;
                    handler.removeCallbacks(gVar);
                    handler.postDelayed(gVar, 5000L);
                } else {
                    ri.a aVar2 = aISkuPanelFragment.I;
                    if (aVar2 != null && aVar2.isShowing()) {
                        ri.a aVar3 = aISkuPanelFragment.I;
                        kotlin.jvm.internal.i.c(aVar3);
                        aVar3.dismiss();
                    }
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void M2(AISkuPanelFragment aISkuPanelFragment, com.alibaba.arch.h hVar) {
        String strU;
        String string;
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1264081357")) {
            iSurgeon.surgeon$dispatch("1264081357", new Object[]{aISkuPanelFragment, hVar});
            return;
        }
        kotlin.l lVar = null;
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
            View view = aISkuPanelFragment.j;
            if (view == null) {
                kotlin.jvm.internal.i.o("errorView");
                throw null;
            }
            view.setVisibility(8);
            aISkuPanelFragment.u3();
            return;
        }
        if (hVar != null && hVar.a()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "41048261")) {
                iSurgeon2.surgeon$dispatch("41048261", new Object[]{aISkuPanelFragment});
                return;
            }
            aISkuPanelFragment.p3();
            View view2 = aISkuPanelFragment.j;
            if (view2 == null) {
                kotlin.jvm.internal.i.o("errorView");
                throw null;
            }
            view2.setVisibility(0);
            try {
                View view3 = aISkuPanelFragment.j;
                if (view3 == null) {
                    kotlin.jvm.internal.i.o("errorView");
                    throw null;
                }
                View viewFindViewById = view3.findViewById(2131362191);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new com.alibaba.global.payment.ui.widgets.q(aISkuPanelFragment, 3));
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        aISkuPanelFragment.p3();
        View view4 = aISkuPanelFragment.j;
        if (view4 == null) {
            kotlin.jvm.internal.i.o("errorView");
            throw null;
        }
        view4.setVisibility(8);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-487457660")) {
            iSurgeon3.surgeon$dispatch("-487457660", new Object[]{aISkuPanelFragment});
        } else {
            try {
                Pair pair = new Pair("newSKU", "true");
                AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
                if (aISkuPanelViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                String str = (String) aISkuPanelViewModel.F2().d();
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair[]{pair, new Pair("productId", str)});
                AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
                if (aISkuPanelViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                JSONObject jSONObject = (JSONObject) aISkuPanelViewModel2.o2().d();
                if (jSONObject != null && (string = jSONObject.getString("buriedData")) != null) {
                    linkedHashMapK.put("buriedData", string);
                }
                i70.c.a aVar = aISkuPanelFragment.e;
                if (aVar != null && (strU = aVar.U()) != null) {
                    linkedHashMapK.put("trackParams", strU);
                }
                linkedHashMapK.putAll(aISkuPanelFragment.getKvMap());
                ke.i.B(aISkuPanelFragment, true, linkedHashMapK);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2126642134")) {
            iSurgeon4.surgeon$dispatch("-2126642134", new Object[]{aISkuPanelFragment});
        } else {
            AISkuPanelViewModel aISkuPanelViewModel3 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject jSONObject2 = (JSONObject) aISkuPanelViewModel3.o2().d();
            boolean zA = jSONObject2 != null ? kotlin.jvm.internal.i.a(jSONObject2.getBoolean("showDSAPopup"), Boolean.TRUE) : false;
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("popupExtension") : null;
            if (!zA || jSONObject3 == null) {
                View view5 = aISkuPanelFragment.z;
                if (view5 == null) {
                    kotlin.jvm.internal.i.o("viewMaskForDsa");
                    throw null;
                }
                view5.setVisibility(8);
            } else {
                View view6 = aISkuPanelFragment.z;
                if (view6 == null) {
                    kotlin.jvm.internal.i.o("viewMaskForDsa");
                    throw null;
                }
                view6.setVisibility(0);
                FragmentActivity activity = aISkuPanelFragment.getActivity();
                if (activity != null && (applicationContext = activity.getApplicationContext()) != null) {
                    l2.a.b(applicationContext).c(aISkuPanelFragment.A, new IntentFilter("ON_USER_CLICK_CLOSE_BTN_INTENT_KEY"));
                }
                TLog.logd("AISkuPanelFragment", "popupExtension", jSONObject3.toString());
                com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class).showUniversalSafetyFilter(jSONObject3, new j2(aISkuPanelFragment));
            }
        }
        aISkuPanelFragment.s3();
    }

    public static void N2(AISkuPanelFragment aISkuPanelFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090004933")) {
            iSurgeon.surgeon$dispatch("1090004933", new Object[]{aISkuPanelFragment});
            return;
        }
        try {
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel.l3().m(Boolean.TRUE);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void O2(AISkuPanelFragment aISkuPanelFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920630156")) {
            iSurgeon.surgeon$dispatch("-920630156", new Object[]{aISkuPanelFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelFragment, "this$0");
        com.aliexpress.android.moduleaisku.util.w wVar = aISkuPanelFragment.K;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("skuTracker");
            throw null;
        }
        com.aliexpress.android.moduleaisku.util.w.c(wVar, "Float_Cart_Click", "float_cart", "gotocart", null, 120);
        if (aISkuPanelFragment.getActivity() != null) {
            Nav.d(aISkuPanelFragment.getActivity()).z("https://m.aliexpress.com/shopcart/detail.htm");
        }
    }

    public static void P2(AISkuPanelFragment aISkuPanelFragment, com.alibaba.arch.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806809003")) {
            iSurgeon.surgeon$dispatch("806809003", new Object[]{aISkuPanelFragment, hVar});
        } else {
            if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
                return;
            }
            if (hVar == null || !hVar.a()) {
                aISkuPanelFragment.s3();
            }
        }
    }

    public static void Q2(AISkuPanelFragment aISkuPanelFragment) {
        ri.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146477204")) {
            iSurgeon.surgeon$dispatch("-1146477204", new Object[]{aISkuPanelFragment});
            return;
        }
        ri.a aVar2 = aISkuPanelFragment.I;
        if (aVar2 == null || !aVar2.isShowing() || (aVar = aISkuPanelFragment.I) == null) {
            return;
        }
        aVar.dismiss();
    }

    public static void R2(AISkuPanelFragment aISkuPanelFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954196262")) {
            iSurgeon.surgeon$dispatch("954196262", new Object[]{aISkuPanelFragment, str});
        } else {
            ToastUtil.b(aISkuPanelFragment.getContext(), 0, str);
        }
    }

    public static void S2(AISkuPanelFragment aISkuPanelFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199312328")) {
            iSurgeon.surgeon$dispatch("-199312328", new Object[]{aISkuPanelFragment, view});
            return;
        }
        FragmentActivity activity = aISkuPanelFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static void T2(AISkuPanelFragment aISkuPanelFragment, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281303548")) {
            iSurgeon.surgeon$dispatch("281303548", new Object[]{aISkuPanelFragment, jSONObject});
            return;
        }
        if (jSONObject != null) {
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel != null) {
                aISkuPanelViewModel.R3(jSONObject);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void U2(AISkuPanelFragment aISkuPanelFragment, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632688766")) {
            iSurgeon.surgeon$dispatch("1632688766", new Object[]{aISkuPanelFragment, jSONObject});
            return;
        }
        if (jSONObject != null) {
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel != null) {
                aISkuPanelViewModel.r3(jSONObject);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void V2(AISkuPanelFragment aISkuPanelFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393044167")) {
            iSurgeon.surgeon$dispatch("-393044167", new Object[]{aISkuPanelFragment});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelFragment, "this$0");
        AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout = aISkuPanelFragment.o;
        if (aISkuMinMaxWidthLinearLayout != null) {
            aISkuMinMaxWidthLinearLayout.setVisibility(0);
        } else {
            kotlin.jvm.internal.i.o("llCartTag");
            throw null;
        }
    }

    public static void W2(AISkuPanelFragment aISkuPanelFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949318309")) {
            iSurgeon.surgeon$dispatch("1949318309", new Object[]{aISkuPanelFragment, iVar});
            return;
        }
        if (kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.d)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-259074380")) {
                iSurgeon2.surgeon$dispatch("-259074380", new Object[]{aISkuPanelFragment});
            } else {
                b.b.b("AECouponDidAcquire", 2184, EventCenter.b());
            }
        }
    }

    public static void X2(AISkuPanelFragment aISkuPanelFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759557437")) {
            iSurgeon.surgeon$dispatch("-759557437", new Object[]{aISkuPanelFragment, str});
        } else {
            if (str == null) {
                return;
            }
            Nav.d(aISkuPanelFragment.getContext()).z(str);
        }
    }

    public static void Y2(AISkuPanelFragment aISkuPanelFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391711117")) {
            iSurgeon.surgeon$dispatch("-391711117", new Object[]{aISkuPanelFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelFragment, "this$0");
        com.aliexpress.android.moduleaisku.util.w wVar = aISkuPanelFragment.K;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("skuTracker");
            throw null;
        }
        com.aliexpress.android.moduleaisku.util.w.c(wVar, "Float_Cart_Click", "float_cart", "gotocart", null, 120);
        if (aISkuPanelFragment.getActivity() != null) {
            Nav.d(aISkuPanelFragment.getActivity()).z("https://m.aliexpress.com/shopcart/detail.htm");
        }
    }

    public static void Z2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156810409")) {
            iSurgeon.surgeon$dispatch("-1156810409", new Object[]{str});
        }
    }

    public static void a3(AISkuPanelFragment aISkuPanelFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399237694")) {
            iSurgeon.surgeon$dispatch("1399237694", new Object[]{aISkuPanelFragment, list});
        } else {
            if (list == null || !com.aliexpress.android.moduleaisku.util.z.a.m1()) {
                return;
            }
            aISkuPanelFragment.V.x(list);
        }
    }

    public static EventStatus b3(AISkuPanelFragment aISkuPanelFragment, xm.a aVar) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433127407")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("433127407", new Object[]{aISkuPanelFragment, aVar});
        }
        AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuPanelViewModel.a3().m(Boolean.FALSE);
        Object objA = aVar != null ? aVar.a() : null;
        JSONObject jSONObject = objA instanceof JSONObject ? (JSONObject) objA : null;
        String string = jSONObject != null ? jSONObject.getString("eventId") : null;
        boolean booleanValue = jSONObject != null ? jSONObject.getBooleanValue("result") : false;
        List listM = string != null ? kotlin.text.w.M(string, new String[]{"_"}, 0, 6) : null;
        String str = listM != null ? (String) kotlin.collections.y.J(0, listM) : null;
        String str2 = listM != null ? (String) kotlin.collections.y.J(1, listM) : null;
        boolean z2 = kotlin.jvm.internal.i.a(str, "add") && !booleanValue;
        if (kotlin.jvm.internal.i.a(str, "async")) {
            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!kotlin.jvm.internal.i.a(str2, String.valueOf(aISkuPanelViewModel2.I1()))) {
                z = true;
            }
        }
        if (!z2 && !z) {
            AISkuPanelViewModel aISkuPanelViewModel3 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel3.C3(string);
        }
        AISkuPanelViewModel aISkuPanelViewModel4 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        androidx.lifecycle.d0<Boolean> d0VarK2 = aISkuPanelViewModel4.K2();
        AISkuPanelViewModel aISkuPanelViewModel5 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel5 != null) {
            d0VarK2.m(Boolean.valueOf(!kotlin.jvm.internal.i.a(aISkuPanelViewModel5.K2().d(), Boolean.TRUE)));
            return EventStatus.SUCCESS;
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    public static void c3(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324113342")) {
            iSurgeon.surgeon$dispatch("-324113342", new Object[]{jSONObject});
        }
    }

    public static void d3(AISkuPanelFragment aISkuPanelFragment, GalaxySKUPrice galaxySKUPrice) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913782370")) {
            iSurgeon.surgeon$dispatch("913782370", new Object[]{aISkuPanelFragment, galaxySKUPrice});
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String str = (String) aISkuPanelViewModel.F2().d();
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (kotlin.jvm.internal.i.a(aISkuPanelViewModel2.D2().n(), "2198")) {
            return;
        }
        EventCenter.b().d(EventBean.build(EventType.build("updateSKUNewFormat".concat(str), 103), galaxySKUPrice));
    }

    public static void e3(Ref.LongRef longRef, AISkuPanelFragment aISkuPanelFragment, n70.a aVar, Pair pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203232094")) {
            iSurgeon.surgeon$dispatch("-203232094", new Object[]{longRef, aISkuPanelFragment, aVar, pair});
            return;
        }
        if (pair == null) {
            return;
        }
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        long jLongValue = ((Number) pair.component2()).longValue();
        if (jLongValue <= longRef.element) {
            return;
        }
        longRef.element = jLongValue;
        boolean z = aISkuPanelFragment.f;
        aISkuPanelFragment.f = false;
        if (z && zBooleanValue) {
            aVar.a();
        }
    }

    public static void f3(AISkuPanelFragment aISkuPanelFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813733910")) {
            iSurgeon.surgeon$dispatch("1813733910", new Object[]{aISkuPanelFragment, list});
            return;
        }
        DetailLayoutStateTracker detailLayoutStateTracker = aISkuPanelFragment.L;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.n(list);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAncItemModel iAncItemModel = (IAncItemModel) it.next();
            if (kotlin.text.w.u(iAncItemModel.getFloorName(), "galaxy_main_title", false)) {
                aISkuPanelFragment.D = iAncItemModel;
            } else if (kotlin.text.w.u(iAncItemModel.getFloorName(), "galaxy_sku_sku_info", false)) {
                aISkuPanelFragment.E = iAncItemModel;
            }
        }
    }

    public static void g3(AISkuPanelFragment aISkuPanelFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394217079")) {
            iSurgeon.surgeon$dispatch("1394217079", new Object[]{aISkuPanelFragment, list});
            return;
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAncItemModel iAncItemModel = (IAncItemModel) it.next();
            if (kotlin.text.w.u(iAncItemModel.getFloorName(), "galaxy_main_header_pic", false)) {
                aISkuPanelFragment.C = iAncItemModel;
                return;
            }
        }
    }

    public static void h3(AISkuPanelFragment aISkuPanelFragment, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88947339")) {
            iSurgeon.surgeon$dispatch("88947339", new Object[]{aISkuPanelFragment, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuPanelFragment, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView = aISkuPanelFragment.y;
        if (textView == null) {
            kotlin.jvm.internal.i.o("tvFreeTextChoice3");
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(iIntValue);
        sb.append('%');
        textView.setText(sb.toString());
    }

    public static void i3(AISkuPanelFragment aISkuPanelFragment, Boolean bool) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730252177")) {
            iSurgeon.surgeon$dispatch("730252177", new Object[]{aISkuPanelFragment, bool});
            return;
        }
        kotlin.jvm.internal.i.e(bool, "doAnim");
        if (bool.booleanValue()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1852767143")) {
                iSurgeon2.surgeon$dispatch("1852767143", new Object[]{aISkuPanelFragment});
                return;
            }
            if (aISkuPanelFragment.getActivity() == null) {
                return;
            }
            FragmentActivity activity = aISkuPanelFragment.getActivity();
            kotlin.jvm.internal.i.c(activity);
            AISkuBezierAnimatorColorCircleView aISkuBezierAnimatorColorCircleView = new AISkuBezierAnimatorColorCircleView(activity, null, 0, 6, null);
            Point point = new Point();
            point.x = aISkuPanelFragment.getActivity().getResources().getDisplayMetrics().widthPixels / 2;
            point.y = aISkuPanelFragment.getActivity().getResources().getDisplayMetrics().heightPixels - com.aliexpress.service.utils.a.a(aISkuPanelFragment.getActivity(), 25.0f);
            Point point2 = new Point();
            int[] iArr = new int[2];
            com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            View decorView = null;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (tVar.g((JSONObject) aISkuPanelViewModel.o2().d())) {
                FrameLayout frameLayout = aISkuPanelFragment.s;
                if (frameLayout == null) {
                    kotlin.jvm.internal.i.o("flFloatCartChoice3");
                    throw null;
                }
                frameLayout.getLocationOnScreen(iArr);
            } else {
                AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
                if (aISkuPanelViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (tVar.e((JSONObject) aISkuPanelViewModel2.o2().d())) {
                    FrameLayout frameLayout2 = aISkuPanelFragment.l;
                    if (frameLayout2 == null) {
                        kotlin.jvm.internal.i.o("flFloatCart");
                        throw null;
                    }
                    frameLayout2.getLocationOnScreen(iArr);
                }
            }
            point2.x = com.aliexpress.service.utils.a.a(aISkuPanelFragment.getActivity(), 25.0f) + iArr[0];
            point2.y = iArr[1];
            aISkuBezierAnimatorColorCircleView.setStartPosition(point);
            aISkuBezierAnimatorColorCircleView.setEndPosition(point2);
            AISkuCircularProgressBar aISkuCircularProgressBar = aISkuPanelFragment.t;
            if (aISkuCircularProgressBar == null) {
                kotlin.jvm.internal.i.o("circularProgressBar");
                throw null;
            }
            int i = aISkuCircularProgressBar.getProgressGradientColors()[0];
            AISkuPanelViewModel aISkuPanelViewModel3 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuBezierAnimatorColorCircleView.setGradientColors(aISkuPanelViewModel3.G1(), Integer.valueOf(i));
            FragmentActivity activity2 = aISkuPanelFragment.getActivity();
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            kotlin.jvm.internal.i.d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).addView(aISkuBezierAnimatorColorCircleView, new ViewGroup.LayoutParams(com.aliexpress.service.utils.a.a(aISkuPanelFragment.getActivity(), 8.0f), com.aliexpress.service.utils.a.a(aISkuPanelFragment.getActivity(), 8.0f)));
            aISkuBezierAnimatorColorCircleView.startBeizerAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    public static final FindSimilarRouteParams j3(AISkuPanelFragment aISkuPanelFragment) {
        String imgPath;
        String str;
        GalaxySKUPropertyValue galaxySKUPropertyValue;
        int i = 0;
        aISkuPanelFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439509875")) {
            return (FindSimilarRouteParams) iSurgeon.surgeon$dispatch("-1439509875", new Object[]{aISkuPanelFragment});
        }
        AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) aISkuPanelViewModel.g2().d();
        if (galaxySKUPropertyValueArr != null) {
            int length = galaxySKUPropertyValueArr.length;
            while (true) {
                if (i < length) {
                    galaxySKUPropertyValue = galaxySKUPropertyValueArr[i];
                    if (galaxySKUPropertyValue != null && galaxySKUPropertyValue.hasImage()) {
                        break;
                    }
                    i++;
                } else {
                    galaxySKUPropertyValue = null;
                    break;
                }
            }
            if (galaxySKUPropertyValue != null) {
                imgPath = galaxySKUPropertyValue.getImgPath();
            } else {
                imgPath = null;
            }
        } else {
            imgPath = null;
        }
        t70.c cVar = t70.c.a;
        AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONObject jSONObject = (JSONObject) aISkuPanelViewModel2.o2().d();
        AISkuPanelViewModel aISkuPanelViewModel3 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        FindSimilarRouteParams findSimilarRouteParamsB = cVar.b(jSONObject, aISkuPanelViewModel3.D2().R(), imgPath);
        String skuId = findSimilarRouteParamsB.getSkuId();
        if (skuId != null) {
            str = skuId;
        } else {
            AISkuPanelViewModel aISkuPanelViewModel4 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) aISkuPanelViewModel4.Q2().d();
            if (galaxySKUInfo != null) {
                skuId = t.b(galaxySKUInfo);
                str = skuId;
            } else {
                str = null;
            }
        }
        Integer skuStock = findSimilarRouteParamsB.getSkuStock();
        if (skuStock == null) {
            AISkuPanelViewModel aISkuPanelViewModel5 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            skuStock = (Integer) aISkuPanelViewModel5.T2().d();
        }
        return FindSimilarRouteParams.copy$default(findSimilarRouteParamsB, str, skuStock, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, null);
    }

    public static final k70.c k3(AISkuPanelFragment aISkuPanelFragment) {
        aISkuPanelFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-768446848") ? (k70.c) iSurgeon.surgeon$dispatch("-768446848", new Object[]{aISkuPanelFragment}) : (k70.c) aISkuPanelFragment.Q.getValue();
    }

    public static final void l3(AISkuPanelFragment aISkuPanelFragment, JSONObject jSONObject) {
        FrameLayout frameLayout;
        co0.a aVarB;
        Fragment buyerShowAlbumFragment;
        AppCompatActivity appCompatActivity;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        aISkuPanelFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22752324")) {
            iSurgeon.surgeon$dispatch("22752324", new Object[]{aISkuPanelFragment, jSONObject});
            return;
        }
        AppCompatActivity context = aISkuPanelFragment.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (frameLayout = (FrameLayout) activity.findViewById(2131363475)) == null) {
            return;
        }
        frameLayout.setVisibility(0);
        FeedbackRemoteServiceFinder.InstallState installStateE = FeedbackRemoteServiceFinder.d.e(aISkuPanelFragment.getActivity());
        if (installStateE == FeedbackRemoteServiceFinder.InstallState.SWITCH_DOWNGRADE) {
            BuyerShowAlbumFragment buyerShowAlbumFragment2 = new BuyerShowAlbumFragment();
            Bundle bundle = new Bundle();
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            bundle.putString("productId", (String) aISkuPanelViewModel.F2().d());
            bundle.putString("sellerAdminSeq", jSONObject.getString("sellerAdminSeq"));
            bundle.putString("pageFrom", "detail");
            buyerShowAlbumFragment2.setArguments(bundle);
            appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity == null || (supportFragmentManager2 = appCompatActivity.getSupportFragmentManager()) == null) {
                return;
            }
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager2);
            bVar.j(2131363475, buyerShowAlbumFragment2, "BuyerShowFragment");
            bVar.o(false);
            return;
        }
        if (installStateE != FeedbackRemoteServiceFinder.InstallState.INSTALLED || (aVarB = FeedbackRemoteServiceFinder.b()) == null || (buyerShowAlbumFragment = aVarB.getBuyerShowAlbumFragment((Map) null)) == null) {
            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel2 != null) {
                FeedbackRemoteServiceFinder.d((String) aISkuPanelViewModel2.F2().d());
                return;
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
        Bundle bundle2 = new Bundle();
        AISkuPanelViewModel aISkuPanelViewModel3 = aISkuPanelFragment.c;
        if (aISkuPanelViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        bundle2.putString("productId", (String) aISkuPanelViewModel3.F2().d());
        bundle2.putString("sellerAdminSeq", jSONObject.getString("sellerAdminSeq"));
        bundle2.putString("pageFrom", "detail");
        buyerShowAlbumFragment.setArguments(bundle2);
        appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
            return;
        }
        androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
        bVar2.j(2131363475, buyerShowAlbumFragment, "BuyerShowFragment");
        bVar2.o(false);
    }

    public static final void m3(AISkuPanelFragment aISkuPanelFragment, JSONObject jSONObject) {
        FrameLayout frameLayout;
        co0.a aVarB;
        Fragment newFeedbackFragment;
        FragmentManager supportFragmentManager;
        String string;
        FragmentManager supportFragmentManager2;
        String string2;
        aISkuPanelFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933337502")) {
            iSurgeon.surgeon$dispatch("1933337502", new Object[]{aISkuPanelFragment, jSONObject});
            return;
        }
        AppCompatActivity context = aISkuPanelFragment.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (frameLayout = (FrameLayout) activity.findViewById(2131363523)) == null) {
            return;
        }
        frameLayout.setVisibility(0);
        FeedbackRemoteServiceFinder.InstallState installStateE = FeedbackRemoteServiceFinder.d.e(aISkuPanelFragment.getActivity());
        if (installStateE == FeedbackRemoteServiceFinder.InstallState.SWITCH_DOWNGRADE) {
            NewFeedbackFragment newFeedbackFragment2 = new NewFeedbackFragment();
            Bundle bundle = new Bundle();
            Object obj = jSONObject.get("productId");
            bundle.putString("productId", obj != null ? obj.toString() : null);
            Object obj2 = jSONObject.get("filterType");
            bundle.putString("feedbackFilter", obj2 != null ? obj2.toString() : null);
            AEBasicActivity context2 = aISkuPanelFragment.getContext();
            AEBasicActivity aEBasicActivity = context2 instanceof AEBasicActivity ? context2 : null;
            bundle.putString("pageFrom", aEBasicActivity != null ? aEBasicActivity.fromPage : null);
            Object obj3 = jSONObject.get("sellerAdminSeq");
            bundle.putString("sellerAdminSeq", obj3 != null ? obj3.toString() : null);
            Object obj4 = jSONObject.get("isCloth");
            bundle.putBoolean("isClothesReview", (obj4 == null || (string2 = obj4.toString()) == null) ? false : Boolean.parseBoolean(string2));
            String string3 = jSONObject.getString("filterId");
            if (string3 != null) {
                bundle.putString("filterId", string3);
            }
            String string4 = jSONObject.getString("filterType");
            if (string4 != null) {
                bundle.putString("filterType", string4);
            }
            String string5 = jSONObject.getString("hitReviewGalleryExp");
            if (string5 != null) {
                bundle.putString("hitReviewGalleryExp", string5);
            }
            Boolean bool = jSONObject.getBoolean("useNewGalleryStyle");
            if (bool != null) {
                bundle.putBoolean("useNewGalleryStyle", bool.booleanValue());
            }
            newFeedbackFragment2.setArguments(bundle);
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity == null || (supportFragmentManager2 = appCompatActivity.getSupportFragmentManager()) == null) {
                return;
            }
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager2);
            bVar.j(2131363523, newFeedbackFragment2, "FeedbackFragment");
            bVar.o(false);
            return;
        }
        if (installStateE != FeedbackRemoteServiceFinder.InstallState.INSTALLED || (aVarB = FeedbackRemoteServiceFinder.b()) == null || (newFeedbackFragment = aVarB.getNewFeedbackFragment((Map) null)) == null) {
            AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
            if (aISkuPanelViewModel != null) {
                FeedbackRemoteServiceFinder.d((String) aISkuPanelViewModel.F2().d());
                return;
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
        Bundle bundle2 = new Bundle();
        Object obj5 = jSONObject.get("productId");
        bundle2.putString("productId", obj5 != null ? obj5.toString() : null);
        Object obj6 = jSONObject.get("filterType");
        bundle2.putString("feedbackFilter", obj6 != null ? obj6.toString() : null);
        AEBasicActivity context3 = aISkuPanelFragment.getContext();
        AEBasicActivity aEBasicActivity2 = context3 instanceof AEBasicActivity ? context3 : null;
        bundle2.putString("pageFrom", aEBasicActivity2 != null ? aEBasicActivity2.fromPage : null);
        Object obj7 = jSONObject.get("sellerAdminSeq");
        bundle2.putString("sellerAdminSeq", obj7 != null ? obj7.toString() : null);
        Object obj8 = jSONObject.get("isCloth");
        bundle2.putBoolean("isClothesReview", (obj8 == null || (string = obj8.toString()) == null) ? false : Boolean.parseBoolean(string));
        String string6 = jSONObject.getString("filterId");
        if (string6 != null) {
            bundle2.putString("filterId", string6);
        }
        String string7 = jSONObject.getString("filterType");
        if (string7 != null) {
            bundle2.putString("filterType", string7);
        }
        String string8 = jSONObject.getString("hitReviewGalleryExp");
        if (string8 != null) {
            bundle2.putString("hitReviewGalleryExp", string8);
        }
        Boolean bool2 = jSONObject.getBoolean("useNewGalleryStyle");
        if (bool2 != null) {
            bundle2.putBoolean("useNewGalleryStyle", bool2.booleanValue());
        }
        newFeedbackFragment.setArguments(bundle2);
        AppCompatActivity appCompatActivity2 = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity2 == null || (supportFragmentManager = appCompatActivity2.getSupportFragmentManager()) == null) {
            return;
        }
        androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
        bVar2.j(2131363523, newFeedbackFragment, "FeedbackFragment");
        bVar2.o(false);
    }

    public static final void n3(AISkuPanelFragment aISkuPanelFragment, String str, String str2, Double d) {
        aISkuPanelFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745197386")) {
            iSurgeon.surgeon$dispatch("745197386", new Object[]{aISkuPanelFragment, str, str2, d});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bundle bundleA = androidx.recyclerview.widget.c.a(DialogData.ActionBtn.ACTION_URL, str);
        if (str2 != null) {
            bundleA.putString("_title", str2);
        }
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (d.doubleValue() > 0.0d && d.doubleValue() <= 1.0d) {
                bundleA.putDouble("heightFactor", dDoubleValue);
            }
        }
        bundleA.putBoolean("showH5Overlay", true);
        Nav.d(aISkuPanelFragment.getActivity()).C(bundleA).z("https://m.aliexpress.com/app/tips_overlay.htm");
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171425032")) {
            return (Map) iSurgeon.surgeon$dispatch("-171425032", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        linkedHashMap.putAll(oVar.c(this.e, false));
        AISkuPanelViewModel aISkuPanelViewModel = this.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        for (Map.Entry<String, String> entry : oVar.e(aISkuPanelViewModel, true).entrySet()) {
            if (entry.getValue() != null) {
                String key = entry.getKey();
                String value = entry.getValue();
                kotlin.jvm.internal.i.c(value);
                linkedHashMap.put(key, value);
            }
        }
        Map kvMap = super.getKvMap();
        if (kvMap != null) {
            linkedHashMap.putAll(kvMap);
        }
        return linkedHashMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-349158151") ? (String) iSurgeon.surgeon$dispatch("-349158151", new Object[]{this}) : "SKUSelecting";
    }

    @Nullable
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1213073791") ? (String) iSurgeon.surgeon$dispatch("1213073791", new Object[]{this}) : "skuselecting";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83713915")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("83713915", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    public final void o3(JSONObject jSONObject, JSONObject jSONObject2, kv1.a<kotlin.l> aVar, int i) {
        TextView textView;
        TextView textView2;
        AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout;
        Drawable background;
        GradientDrawable gradientDrawable;
        AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054653437")) {
            iSurgeon.surgeon$dispatch("-1054653437", new Object[]{this, jSONObject, jSONObject2, aVar, Integer.valueOf(i)});
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("cartIcon") : null;
        String string2 = jSONObject != null ? jSONObject.getString("cartText") : null;
        String string3 = jSONObject != null ? jSONObject.getString("cartTextBgColor") : null;
        if (string3 == null) {
            string3 = "#FFC50A";
        }
        if (TextUtils.isEmpty(string2)) {
            TextView textView3 = this.y;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                throw null;
            }
            if (TextUtils.isEmpty(textView3.getText()) || i == 0) {
                TextView textView4 = this.y;
                if (textView4 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                textView4.setVisibility(8);
                TextView textView5 = this.y;
                if (textView5 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                textView5.setText((CharSequence) null);
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout3 = this.w;
                if (aISkuMinMaxWidthLinearLayout3 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                aISkuMinMaxWidthLinearLayout3.setVisibility(4);
                RemoteImageView remoteImageView = this.x;
                if (remoteImageView == null) {
                    kotlin.jvm.internal.i.o("icFreeCarChoice3");
                    throw null;
                }
                remoteImageView.setVisibility(8);
            }
            aVar.invoke();
            return;
        }
        if (kotlin.jvm.internal.i.a(jSONObject2.get("actionType"), "async") || kotlin.jvm.internal.i.a(jSONObject2.get("actionType"), "add")) {
            if (string2 != null) {
                TextView textView6 = this.y;
                if (textView6 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                if (string2.equals(textView6.getText())) {
                    textView = this.y;
                    if (textView != null) {
                        kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                        throw null;
                    }
                    textView.setVisibility(0);
                    textView2 = this.y;
                    if (textView2 != null) {
                        kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                        throw null;
                    }
                    textView2.setText(Html.fromHtml(string2));
                    aISkuMinMaxWidthLinearLayout = this.w;
                    if (aISkuMinMaxWidthLinearLayout != null) {
                        kotlin.jvm.internal.i.o("llCartTagChoice3");
                        throw null;
                    }
                    background = aISkuMinMaxWidthLinearLayout.getBackground();
                    if (background instanceof GradientDrawable) {
                        gradientDrawable = (GradientDrawable) background;
                    } else {
                        gradientDrawable = null;
                    }
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(Color.parseColor(string3));
                    }
                    aISkuMinMaxWidthLinearLayout2 = this.w;
                    if (aISkuMinMaxWidthLinearLayout2 != null) {
                        kotlin.jvm.internal.i.o("llCartTagChoice3");
                        throw null;
                    }
                    aISkuMinMaxWidthLinearLayout2.setVisibility(0);
                    aVar.invoke();
                }
            }
            TextView textView7 = this.y;
            if (textView7 == null) {
                kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                throw null;
            }
            CharSequence text = textView7.getText();
            if (text == null || text.length() != 0) {
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout4 = this.w;
                if (aISkuMinMaxWidthLinearLayout4 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                Drawable background2 = aISkuMinMaxWidthLinearLayout4.getBackground();
                GradientDrawable gradientDrawable2 = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
                if (gradientDrawable2 != null) {
                    gradientDrawable2.setColor(Color.parseColor(string3));
                }
                TextView textView8 = this.y;
                if (textView8 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                textView8.setVisibility(0);
                TextView textView9 = this.y;
                if (textView9 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                textView9.setText(Html.fromHtml(string2));
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout5 = this.w;
                if (aISkuMinMaxWidthLinearLayout5 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                aISkuMinMaxWidthLinearLayout5.setVisibility(0);
                com.aliexpress.android.moduleaisku.ui.view.k kVar = new com.aliexpress.android.moduleaisku.ui.view.k();
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout6 = this.w;
                if (aISkuMinMaxWidthLinearLayout6 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                aISkuMinMaxWidthLinearLayout6.startAnimation(kVar);
                aVar.invoke();
            } else {
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout7 = this.w;
                if (aISkuMinMaxWidthLinearLayout7 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                Drawable background3 = aISkuMinMaxWidthLinearLayout7.getBackground();
                GradientDrawable gradientDrawable3 = background3 instanceof GradientDrawable ? (GradientDrawable) background3 : null;
                if (gradientDrawable3 != null) {
                    gradientDrawable3.setColor(Color.parseColor(string3));
                }
                TextView textView10 = this.y;
                if (textView10 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                textView10.setVisibility(0);
                TextView textView11 = this.y;
                if (textView11 == null) {
                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                    throw null;
                }
                textView11.setText(Html.fromHtml(string2));
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout8 = this.w;
                if (aISkuMinMaxWidthLinearLayout8 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                aISkuMinMaxWidthLinearLayout8.setVisibility(0);
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout9 = this.w;
                if (aISkuMinMaxWidthLinearLayout9 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(aISkuMinMaxWidthLinearLayout9, "scaleX", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout10 = this.w;
                if (aISkuMinMaxWidthLinearLayout10 == null) {
                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                    throw null;
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(aISkuMinMaxWidthLinearLayout10, "scaleY", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat2.setDuration(1000L);
                objectAnimatorOfFloat.start();
                objectAnimatorOfFloat2.start();
                objectAnimatorOfFloat.addListener(new b(aVar));
            }
        } else {
            textView = this.y;
            if (textView != null) {
                kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                throw null;
            }
            textView.setVisibility(0);
            textView2 = this.y;
            if (textView2 != null) {
                kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                throw null;
            }
            textView2.setText(Html.fromHtml(string2));
            aISkuMinMaxWidthLinearLayout = this.w;
            if (aISkuMinMaxWidthLinearLayout != null) {
                kotlin.jvm.internal.i.o("llCartTagChoice3");
                throw null;
            }
            background = aISkuMinMaxWidthLinearLayout.getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
            } else {
                gradientDrawable = null;
            }
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor(string3));
            }
            aISkuMinMaxWidthLinearLayout2 = this.w;
            if (aISkuMinMaxWidthLinearLayout2 != null) {
                kotlin.jvm.internal.i.o("llCartTagChoice3");
                throw null;
            }
            aISkuMinMaxWidthLinearLayout2.setVisibility(0);
            aVar.invoke();
        }
        if (TextUtils.isEmpty(string)) {
            RemoteImageView remoteImageView2 = this.x;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("icFreeCarChoice3");
                throw null;
            }
        }
        RemoteImageView remoteImageView3 = this.x;
        if (remoteImageView3 == null) {
            kotlin.jvm.internal.i.o("icFreeCarChoice3");
            throw null;
        }
        remoteImageView3.setVisibility(0);
        RemoteImageView remoteImageView4 = this.x;
        if (remoteImageView4 != null) {
            remoteImageView4.load(string);
        } else {
            kotlin.jvm.internal.i.o("icFreeCarChoice3");
            throw null;
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938785935")) {
            iSurgeon.surgeon$dispatch("-938785935", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        this.b = System.currentTimeMillis();
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) {
            return;
        }
        Toast.makeText(requireContext(), "aiSku", 0).show();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206040205")) {
            return (View) iSurgeon.surgeon$dispatch("-206040205", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131558752, viewGroup, false);
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068375281")) {
            iSurgeon.surgeon$dispatch("2068375281", new Object[]{this});
            return;
        }
        EventCenter.b().f(this);
        vm.e.a().g(this.R);
        super.onDestroy();
    }

    public final void onDestroyView() {
        Context applicationContext;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028188172")) {
            iSurgeon.surgeon$dispatch("1028188172", new Object[]{this});
            return;
        }
        DetailLayoutStateTracker detailLayoutStateTracker = this.L;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.l();
        }
        this.L = null;
        super.onDestroyView();
        h70.b bVar = this.P;
        if (bVar != null) {
            bVar.a();
        }
        X.clear();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l2.a.b(activity).e(this.N);
            l2.a.b(activity).e(this.O);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "501476004")) {
                iSurgeon2.surgeon$dispatch("501476004", new Object[]{this});
            } else {
                z0.d.c().f(this.S);
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (applicationContext = activity2.getApplicationContext()) == null) {
            return;
        }
        try {
            l2.a.b(applicationContext).e(this.A);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.box-impl(obj);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v18 java.lang.Object, still in use, count: 2, list:
          (r3v18 java.lang.Object) from 0x04da: PHI (r3 I:??) = (r3v15 java.lang.Object), (r3v18 java.lang.Object) binds: [B:316:0x04d9, B:315:0x04d8] A[DONT_GENERATE, DONT_INLINE]
          (r3v18 java.lang.Object) from 0x04c8: CHECK_CAST (com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue) (r3v18 java.lang.Object)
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
    public void onEventHandler(@org.jetbrains.annotations.NotNull com.aliexpress.service.eventcenter.EventBean r18) {
        /*
            Method dump skipped, instruction units count: 1558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment.onEventHandler(com.aliexpress.service.eventcenter.EventBean):void");
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125726987")) {
            iSurgeon.surgeon$dispatch("-1125726987", new Object[]{this});
            return;
        }
        super.onPause();
        this.a = false;
        DetailLayoutStateTracker detailLayoutStateTracker = this.L;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.p();
        }
        gd0.e eVar = gd0.e.a;
        eVar.a().g("SKU");
        eVar.a().g("SKU");
        eVar.a().i("SKU");
        i70.g gVar = this.d;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("source");
            throw null;
        }
        long jR = gVar.R();
        if (1 > jR || jR >= 5000) {
            return;
        }
        i70.g gVar2 = this.d;
        if (gVar2 == null) {
            kotlin.jvm.internal.i.o("source");
            throw null;
        }
        if (gVar2.N()) {
            return;
        }
        i70.g gVar3 = this.d;
        if (gVar3 == null) {
            kotlin.jvm.internal.i.o("source");
            throw null;
        }
        long jR2 = gVar3.R();
        i70.g gVar4 = this.d;
        if (gVar4 != null) {
            i70.k.b("SKU", "LoadPage", jR2, null, (String) gVar4.O().d(), null, 40);
        } else {
            kotlin.jvm.internal.i.o("source");
            throw null;
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109988274")) {
            iSurgeon.surgeon$dispatch("1109988274", new Object[]{this});
            return;
        }
        super.onResume();
        this.a = true;
        DetailLayoutStateTracker detailLayoutStateTracker = this.L;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.q();
        }
        AISkuPanelViewModel aISkuPanelViewModel = this.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuPanelViewModel.C3(null);
        gd0.e eVar = gd0.e.a;
        eVar.a().j("SKU");
        eVar.a().j("SKU");
        eVar.a().j("SKU");
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$1] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$2] */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Object obj;
        String strG;
        int i = 2;
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475302518")) {
            iSurgeon.surgeon$dispatch("-1475302518", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        y51.c.b().a().isDebug();
        Object objFindViewById = view.findViewById(2131363590);
        kotlin.jvm.internal.i.e(objFindViewById, "view.findViewById(R.id.floor_container)");
        this.g = (ANCContainerView) objFindViewById;
        ContentLoadingProgressBar contentLoadingProgressBarFindViewById = view.findViewById(2131365555);
        kotlin.jvm.internal.i.e(contentLoadingProgressBarFindViewById, "view.findViewById(R.id.progress_bar)");
        this.i = contentLoadingProgressBarFindViewById;
        View viewFindViewById = view.findViewById(2131364674);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.ll_fail)");
        this.j = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364161);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.iv_close)");
        this.h = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131368389);
        kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.view_mask_for_dsa)");
        this.z = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131363482);
        kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.fl_cart_container)");
        this.k = (AISkuEdgeFrameLayout) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(2131363504);
        kotlin.jvm.internal.i.e(viewFindViewById5, "view.findViewById(R.id.fl_float_cart)");
        this.l = (FrameLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(2131363835);
        kotlin.jvm.internal.i.e(viewFindViewById6, "view.findViewById(R.id.ic_cart_icon)");
        this.m = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(2131367154);
        kotlin.jvm.internal.i.e(viewFindViewById7, "view.findViewById(R.id.tv_cart_num)");
        this.n = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(2131364622);
        kotlin.jvm.internal.i.e(viewFindViewById8, "view.findViewById(R.id.ll_cart_tag)");
        this.o = (AISkuMinMaxWidthLinearLayout) viewFindViewById8;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363841);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById, "view.findViewById(R.id.ic_free_car)");
        this.p = remoteImageViewFindViewById;
        View viewFindViewById9 = view.findViewById(2131367420);
        kotlin.jvm.internal.i.e(viewFindViewById9, "view.findViewById(R.id.tv_free_text)");
        this.q = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(2131363483);
        kotlin.jvm.internal.i.e(viewFindViewById10, "view.findViewById(R.id.fl_cart_container_choice3)");
        this.r = (AISkuEdgeFrameLayout) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(2131363505);
        kotlin.jvm.internal.i.e(viewFindViewById11, "view.findViewById(R.id.fl_float_cart_choice3)");
        this.s = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(2131362777);
        kotlin.jvm.internal.i.e(viewFindViewById12, "view.findViewById(R.id.circular_progress_bar)");
        this.t = (AISkuCircularProgressBar) viewFindViewById12;
        RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131363836);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById2, "view.findViewById(R.id.ic_cart_icon_choice3)");
        this.u = remoteImageViewFindViewById2;
        Object objFindViewById2 = view.findViewById(2131367153);
        kotlin.jvm.internal.i.e(objFindViewById2, "view.findViewById(R.id.tv_cart_item_num)");
        this.v = (AISkuRollingTextView) objFindViewById2;
        View viewFindViewById13 = view.findViewById(2131364623);
        kotlin.jvm.internal.i.e(viewFindViewById13, "view.findViewById(R.id.ll_cart_tag_choice3)");
        this.w = (AISkuMinMaxWidthLinearLayout) viewFindViewById13;
        RemoteImageView remoteImageViewFindViewById3 = view.findViewById(2131363842);
        kotlin.jvm.internal.i.e(remoteImageViewFindViewById3, "view.findViewById(R.id.ic_free_car_choice3)");
        this.x = remoteImageViewFindViewById3;
        View viewFindViewById14 = view.findViewById(2131367421);
        kotlin.jvm.internal.i.e(viewFindViewById14, "view.findViewById(R.id.tv_free_text_choice3)");
        this.y = (TextView) viewFindViewById14;
        Bundle arguments = getArguments();
        Bundle bundle2 = arguments != null ? arguments.getBundle("detailArgs") : null;
        try {
            this.e = bundle2 != null ? i70.c.a.a(bundle2) : i70.c.a.a(getArguments());
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            TLog.loge("module_sku", "AISkuPanelFragment", th2.toString());
        }
        i70.c.a aVar = this.e;
        if (aVar == null || (strG = aVar.G()) == null || kotlin.text.w.E(strG)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        ANCContainerView aNCContainerView = this.g;
        if (aNCContainerView == null) {
            kotlin.jvm.internal.i.o("floorContainer");
            throw null;
        }
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        i70.c.a aVar2 = this.e;
        kotlin.jvm.internal.i.c(aVar2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "692168603")) {
            iSurgeon2.surgeon$dispatch("692168603", new Object[]{this, aVar2});
        } else {
            AISkuRepoImpl aISkuRepoImpl = new AISkuRepoImpl();
            i70.g gVar = new i70.g(aISkuRepoImpl, aVar2, getContext(), this.b, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m789invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m789invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "934928629")) {
                        iSurgeon3.surgeon$dispatch("934928629", new Object[]{this});
                    } else {
                        AISkuPanelFragment.k3(this.this$0).e();
                    }
                }
            }, new kv1.a<AISkuPanelViewModel>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final AISkuPanelViewModel m790invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "480710844")) {
                        return (AISkuPanelViewModel) iSurgeon3.surgeon$dispatch("480710844", new Object[]{this});
                    }
                    AISkuPanelViewModel aISkuPanelViewModel = this.this$0.c;
                    if (aISkuPanelViewModel != null) {
                        return aISkuPanelViewModel;
                    }
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            });
            this.d = gVar;
            this.c = new AISkuPanelViewModel(aVar2, aISkuRepoImpl, gVar);
            ANCContainerView aNCContainerView2 = this.g;
            if (aNCContainerView2 == null) {
                kotlin.jvm.internal.i.o("floorContainer");
                throw null;
            }
            Lifecycle lifecycle = getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
            aNCContainerView2.bindObserver(lifecycle);
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            if (zVar.m1()) {
                ANCContainerView aNCContainerView3 = this.g;
                if (aNCContainerView3 == null) {
                    kotlin.jvm.internal.i.o("floorContainer");
                    throw null;
                }
                ANCAdapterHelper adapterHelper = aNCContainerView3.getAdapterHelper();
                ANCLifeDelegate aNCLifeDelegateH = adapterHelper.h();
                AISkuAHEAdapterDelegate aISkuAHEAdapterDelegate = this.V;
                aISkuAHEAdapterDelegate.setLifecycleOwner(aNCLifeDelegateH);
                adapterHelper.g().E().k(IAncItemModel.class, aISkuAHEAdapterDelegate);
            }
            AISkuPanelViewModel aISkuPanelViewModel = this.c;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            com.aliexpress.android.moduleaisku.util.w wVar = new com.aliexpress.android.moduleaisku.util.w(aISkuPanelViewModel, 1);
            this.K = wVar;
            j jVar = new j(this.T, wVar);
            i70.g gVar2 = this.d;
            if (gVar2 == null) {
                kotlin.jvm.internal.i.o("source");
                throw null;
            }
            ANCContainerView aNCContainerView4 = this.g;
            if (aNCContainerView4 == null) {
                kotlin.jvm.internal.i.o("floorContainer");
                throw null;
            }
            jVar.b(gVar2, aNCContainerView4.getAdapterHelper());
            i70.g gVar3 = this.d;
            if (gVar3 == null) {
                kotlin.jvm.internal.i.o("source");
                throw null;
            }
            g gVar4 = new g(new androidx.lifecycle.e0(gVar3));
            this.B = gVar4;
            ANCContainerView aNCContainerView5 = this.g;
            if (aNCContainerView5 == null) {
                kotlin.jvm.internal.i.o("floorContainer");
                throw null;
            }
            aNCContainerView5.setViewModel(gVar4);
            if (zVar.w()) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                kotlin.jvm.internal.i.e(fragmentActivityRequireActivity, "requireActivity()");
                ANCContainerView aNCContainerView6 = this.g;
                if (aNCContainerView6 == null) {
                    kotlin.jvm.internal.i.o("floorContainer");
                    throw null;
                }
                this.L = new DetailLayoutStateTracker(fragmentActivityRequireActivity, aNCContainerView6, "Page_SKUSelecting", DetailLayoutStateTracker.AnonymousClass1.INSTANCE);
                AISkuPanelViewModel aISkuPanelViewModel2 = this.c;
                if (aISkuPanelViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel2.u2().f(getViewLifecycleOwner(), new com.alibaba.arch.lifecycle.c(new kv1.l<kotlin.l, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((kotlin.l) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull kotlin.l lVar) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-219004356")) {
                            iSurgeon3.surgeon$dispatch("-219004356", new Object[]{this, lVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(lVar, "it");
                        DetailLayoutStateTracker detailLayoutStateTracker = this.this$0.L;
                        if (detailLayoutStateTracker != null) {
                            detailLayoutStateTracker.o();
                        }
                    }
                }));
                AISkuPanelViewModel aISkuPanelViewModel3 = this.c;
                if (aISkuPanelViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel3.R1().f(getViewLifecycleOwner(), new com.alibaba.arch.lifecycle.c(new kv1.l<Set<? extends String>, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$createViewModel$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Set<String>) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull Set<String> set) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1331706003")) {
                            iSurgeon3.surgeon$dispatch("-1331706003", new Object[]{this, set});
                            return;
                        }
                        kotlin.jvm.internal.i.f(set, "it");
                        DetailLayoutStateTracker detailLayoutStateTracker = this.this$0.L;
                        if (detailLayoutStateTracker != null) {
                            detailLayoutStateTracker.j(set);
                        }
                    }
                }));
            }
            ANCContainerView aNCContainerView7 = this.g;
            if (aNCContainerView7 == null) {
                kotlin.jvm.internal.i.o("floorContainer");
                throw null;
            }
            aNCContainerView7.setEnabled(false);
            AISkuPanelViewModel aISkuPanelViewModel4 = this.c;
            if (aISkuPanelViewModel4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel4.Q1().f(getViewLifecycleOwner(), new com.aliexpress.android.moduleaidetail.ui.j0(this, 1));
            AISkuPanelViewModel aISkuPanelViewModel5 = this.c;
            if (aISkuPanelViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel5.D3(aVar2.G(), aVar2.V(), aVar2.Q(), aVar2.z());
            AISkuPanelViewModel aISkuPanelViewModel6 = this.c;
            if (aISkuPanelViewModel6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel6.F2().m(aVar2.G());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1085572718")) {
                iSurgeon3.surgeon$dispatch("-1085572718", new Object[]{this});
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1765821658")) {
                    iSurgeon4.surgeon$dispatch("-1765821658", new Object[]{this});
                } else {
                    k2 k2Var = new k2(this);
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
                    final n70.a aVar3 = new n70.a(childFragmentManager, new kv1.a<FindSimilarRouteParams>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$initFindSimilarPopupCoordinator$coordinator$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                        public final FindSimilarRouteParams m791invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon5, "1480657399") ? (FindSimilarRouteParams) iSurgeon5.surgeon$dispatch("1480657399", new Object[]{this}) : AISkuPanelFragment.j3(this.this$0);
                        }
                    }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$initFindSimilarPopupCoordinator$coordinator$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Nullable
                        public final String invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-514462794")) {
                                return (String) iSurgeon5.surgeon$dispatch("-514462794", new Object[]{this});
                            }
                            t70.b bVar = t70.b.a;
                            AISkuPanelViewModel aISkuPanelViewModel7 = this.this$0.c;
                            if (aISkuPanelViewModel7 != null) {
                                return bVar.b((JSONObject) aISkuPanelViewModel7.o2().d());
                            }
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$initFindSimilarPopupCoordinator$coordinator$3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @Nullable
                        public final String invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "178638903")) {
                                return (String) iSurgeon5.surgeon$dispatch("178638903", new Object[]{this});
                            }
                            t70.b bVar = t70.b.a;
                            AISkuPanelViewModel aISkuPanelViewModel7 = this.this$0.c;
                            if (aISkuPanelViewModel7 != null) {
                                return bVar.a((JSONObject) aISkuPanelViewModel7.o2().d());
                            }
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }, k2Var, new kv1.a<Boolean>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$initFindSimilarPopupCoordinator$coordinator$4
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @NotNull
                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                        public final Boolean m794invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "1465209957")) {
                                return (Boolean) iSurgeon5.surgeon$dispatch("1465209957", new Object[]{this});
                            }
                            t70.f fVar = t70.f.a;
                            AISkuPanelViewModel aISkuPanelViewModel7 = this.this$0.c;
                            if (aISkuPanelViewModel7 != null) {
                                return Boolean.valueOf(fVar.a((JSONObject) aISkuPanelViewModel7.o2().d()));
                            }
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    });
                    final Ref.LongRef longRef = new Ref.LongRef();
                    AISkuPanelViewModel aISkuPanelViewModel7 = this.c;
                    if (aISkuPanelViewModel7 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aISkuPanelViewModel7.h3().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.g2
                        public final void onChanged(Object obj2) {
                            AISkuPanelFragment.e3(longRef, this, aVar3, (Pair) obj2);
                        }
                    });
                }
                final com.aliexpress.android.aeflash.utils.f fVar = new com.aliexpress.android.aeflash.utils.f(this, 3);
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                AISkuPanelViewModel aISkuPanelViewModel8 = this.c;
                if (aISkuPanelViewModel8 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel8.Q2().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.w1
                    public final void onChanged(Object obj2) {
                        AISkuPanelFragment.H2(this.a, fVar, booleanRef, (GalaxySKUInfo) obj2);
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel9 = this.c;
                if (aISkuPanelViewModel9 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel9.C2().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.x1
                    public final void onChanged(Object obj2) {
                        AISkuPanelFragment.d3(this.a, (GalaxySKUPrice) obj2);
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel10 = this.c;
                if (aISkuPanelViewModel10 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel10.c3().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.y1
                    public final void onChanged(Object obj2) {
                        switch (i2) {
                            case 0:
                                AISkuPanelFragment.T2((AISkuPanelFragment) this, (JSONObject) obj2);
                                break;
                            default:
                                PaymentInlineFloorView.a((PaymentInlineFloorView) this, (kotlin.l) obj2);
                                break;
                        }
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel11 = this.c;
                if (aISkuPanelViewModel11 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel11.M1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.z1
                    public final void onChanged(Object obj2) {
                        switch (i2) {
                            case 0:
                                AISkuPanelFragment.U2((AISkuPanelFragment) this, (JSONObject) obj2);
                                break;
                            default:
                                OpenSetPasswordFragment.r3(this, (Integer) obj2);
                                break;
                        }
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel12 = this.c;
                if (aISkuPanelViewModel12 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel12.k3().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.a2
                    public final void onChanged(Object obj2) {
                        switch (i2) {
                            case 0:
                                AISkuPanelFragment.R2((AISkuPanelFragment) this, (String) obj2);
                                break;
                            case 1:
                                com.aliexpress.module.home.homev3.view.manager.c.b((com.aliexpress.module.home.homev3.view.manager.c) this, (com.aliexpress.module.home.homev3.dx.d) obj2);
                                break;
                            default:
                                OpenSetPasswordFragment.p3((OpenSetPasswordFragment) this, (OpenWalletData) obj2);
                                break;
                        }
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel13 = this.c;
                if (aISkuPanelViewModel13 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel13.L2().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.b2
                    public final void onChanged(Object obj2) {
                        switch (i2) {
                            case 0:
                                AISkuPanelFragment.I2((AISkuPanelFragment) this, (com.alibaba.arch.i) obj2);
                                break;
                            case 1:
                                com.aliexpress.module.home.homev3.view.manager.i.k((com.aliexpress.module.home.homev3.view.manager.i) this, (com.aliexpress.module.home.homev3.dx.i) obj2);
                                break;
                            default:
                                OpenSetPasswordFragment.n3((OpenSetPasswordFragment) this, (SimpleViewModel.a) obj2);
                                break;
                        }
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel14 = this.c;
                if (aISkuPanelViewModel14 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel14.Y1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.c2
                    public final void onChanged(Object obj2) {
                        switch (i2) {
                            case 0:
                                AISkuPanelFragment.F2((AISkuPanelFragment) this, (String) obj2);
                                break;
                            default:
                                com.aliexpress.module.home.homev3.view.manager.i.j((com.aliexpress.module.home.homev3.view.manager.i) this, obj2);
                                break;
                        }
                    }
                });
                AISkuPanelViewModel aISkuPanelViewModel15 = this.c;
                if (aISkuPanelViewModel15 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel15.J1().f(getViewLifecycleOwner(), new d2(this, 0));
                AISkuPanelViewModel aISkuPanelViewModel16 = this.c;
                if (aISkuPanelViewModel16 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel16.U2().f(getViewLifecycleOwner(), new e2());
                AISkuPanelViewModel aISkuPanelViewModel17 = this.c;
                if (aISkuPanelViewModel17 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel17.V2().f(getViewLifecycleOwner(), new t1());
                AISkuPanelViewModel aISkuPanelViewModel18 = this.c;
                if (aISkuPanelViewModel18 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel18.S1().f(getViewLifecycleOwner(), new com.aliexpress.android.moduleaidetail.ui.headerimage.l(this, 1));
                AISkuPanelViewModel aISkuPanelViewModel19 = this.c;
                if (aISkuPanelViewModel19 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel19.a3().f(getViewLifecycleOwner(), new com.aliexpress.android.moduleaidetail.ui.headerimage.m(this, 1));
                AISkuPanelViewModel aISkuPanelViewModel20 = this.c;
                if (aISkuPanelViewModel20 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel20.d2().f(getViewLifecycleOwner(), new com.aliexpress.android.moduleaidetail.ui.headerimage.n(this, 1));
                AISkuPanelViewModel aISkuPanelViewModel21 = this.c;
                if (aISkuPanelViewModel21 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel21.k2().f(getViewLifecycleOwner(), new com.aliexpress.android.moduleaidetail.ui.headerimage.o(this, 1));
                AISkuPanelViewModel aISkuPanelViewModel22 = this.c;
                if (aISkuPanelViewModel22 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel22.L1().f(getViewLifecycleOwner(), new u1(this, 0));
                AISkuPanelViewModel aISkuPanelViewModel23 = this.c;
                if (aISkuPanelViewModel23 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuPanelViewModel23.H1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.v1
                    public final void onChanged(Object obj2) {
                        switch (i2) {
                            case 0:
                                AISkuPanelFragment.K2((AISkuPanelFragment) this, (com.alibaba.arch.i) obj2);
                                break;
                            case 1:
                                ANCCartEngine.f((ANCCartEngine) this, (Boolean) obj2);
                                break;
                            default:
                                OpenSetAddressFragment.s3((OpenSetAddressFragment.initObserver.4) this, obj2);
                                break;
                        }
                    }
                });
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-45764479")) {
                iSurgeon5.surgeon$dispatch("-45764479", new Object[]{this});
            } else {
                g gVar5 = this.B;
                if (gVar5 == null) {
                    kotlin.jvm.internal.i.o("ancViewModel");
                    throw null;
                }
                gVar5.n().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.r1
                    public final void onChanged(Object obj2) {
                        AISkuPanelFragment.g3(this.a, (List) obj2);
                    }
                });
                g gVar6 = this.B;
                if (gVar6 == null) {
                    kotlin.jvm.internal.i.o("ancViewModel");
                    throw null;
                }
                gVar6.o1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.s1
                    public final void onChanged(Object obj2) {
                        AISkuPanelFragment.f3(this.a, (List) obj2);
                    }
                });
                SwipeRefreshLayout swipeRefreshLayout = this.g;
                if (swipeRefreshLayout == null) {
                    kotlin.jvm.internal.i.o("floorContainer");
                    throw null;
                }
                ViewTreeObserver viewTreeObserver = swipeRefreshLayout.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnGlobalLayoutListener(new p2(this));
                }
                ANCContainerView aNCContainerView8 = this.g;
                if (aNCContainerView8 == null) {
                    kotlin.jvm.internal.i.o("floorContainer");
                    throw null;
                }
                aNCContainerView8.addStartDragListener(new q2(this));
            }
        }
        View view2 = this.h;
        if (view2 == null) {
            kotlin.jvm.internal.i.o("ivCloseIcon");
            throw null;
        }
        view2.setContentDescription("close,button");
        View view3 = this.h;
        if (view3 == null) {
            kotlin.jvm.internal.i.o("ivCloseIcon");
            throw null;
        }
        view3.setOnClickListener(new com.aliexpress.android.aeaicart.ui.dialog.n(this, 2));
        AISkuPanelViewModel aISkuPanelViewModel24 = this.c;
        if (aISkuPanelViewModel24 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuPanelViewModel24.A2().f(getViewLifecycleOwner(), new com.aliexpress.android.moduleaidetail.ui.e0(this, i));
        AISkuPanelViewModel aISkuPanelViewModel25 = this.c;
        if (aISkuPanelViewModel25 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuPanelViewModel25.a().f(getViewLifecycleOwner(), new com.alibaba.arch.lifecycle.c(new kv1.l<com.aliexpress.android.moduleaisku.viewmodel.f2, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment.onViewCreated.5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((com.aliexpress.android.moduleaisku.viewmodel.f2) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull com.aliexpress.android.moduleaisku.viewmodel.f2 f2Var) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1145186432")) {
                    iSurgeon6.surgeon$dispatch("-1145186432", new Object[]{this, f2Var});
                    return;
                }
                kotlin.jvm.internal.i.f(f2Var, "it");
                i70.g gVar7 = AISkuPanelFragment.this.d;
                if (gVar7 != null) {
                    gVar7.V(f2Var);
                } else {
                    kotlin.jvm.internal.i.o("source");
                    throw null;
                }
            }
        }));
        r3();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-910995617")) {
            iSurgeon6.surgeon$dispatch("-910995617", new Object[]{this});
        } else {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("SelectMyVehicle");
            intentFilter.addAction("myvehiclesNotification");
            l2.a.b(com.aidc.immortal.a.a).c(this.N, intentFilter);
            l2.a aVarB = l2.a.b(com.aidc.immortal.a.a);
            IntentFilter intentFilterA = androidx.appcompat.app.p.a("kAEProductCustomizationUpdate");
            kotlin.l lVar = kotlin.l.a;
            aVarB.c(this.O, intentFilterA);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1991905475")) {
            iSurgeon7.surgeon$dispatch("-1991905475", new Object[]{this});
        } else {
            z0.d.c().a(this.S);
        }
        AISkuPanelViewModel aISkuPanelViewModel26 = this.c;
        if (aISkuPanelViewModel26 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        androidx.lifecycle.e0<String> e0VarN2 = aISkuPanelViewModel26.n2();
        i70.c.a aVar4 = this.e;
        e0VarN2.m(aVar4 != null ? aVar4.x() : null);
        AISkuPanelViewModel aISkuPanelViewModel27 = this.c;
        if (aISkuPanelViewModel27 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        aISkuPanelViewModel27.S3(defaultTracker != null ? defaultTracker.getPageSpmPre(getActivity()) : null);
        AISkuPanelViewModel aISkuPanelViewModel28 = this.c;
        if (aISkuPanelViewModel28 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        UTTracker defaultTracker2 = UTAnalytics.getInstance().getDefaultTracker();
        aISkuPanelViewModel28.T3(defaultTracker2 != null ? defaultTracker2.getPageSpmUrl(getActivity()) : null);
    }

    public final void p3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920371630")) {
            iSurgeon.surgeon$dispatch("-1920371630", new Object[]{this});
            return;
        }
        ContentLoadingProgressBar contentLoadingProgressBar = this.i;
        if (contentLoadingProgressBar == null) {
            kotlin.jvm.internal.i.o("loadingView");
            throw null;
        }
        contentLoadingProgressBar.setVisibility(8);
        ContentLoadingProgressBar contentLoadingProgressBar2 = this.i;
        if (contentLoadingProgressBar2 != null) {
            contentLoadingProgressBar2.hide();
        } else {
            kotlin.jvm.internal.i.o("loadingView");
            throw null;
        }
    }

    public final void q3() {
        GalaxySKUPrice galaxySKUPrice;
        Object next;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309462211")) {
            iSurgeon.surgeon$dispatch("-1309462211", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-497823414")) {
            iSurgeon2.surgeon$dispatch("-497823414", new Object[]{this});
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel = this.c;
        if (aISkuPanelViewModel == null || kotlin.jvm.internal.i.a(aISkuPanelViewModel.D2().n(), "2198")) {
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel2 = this.c;
        if (aISkuPanelViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Integer num = (Integer) aISkuPanelViewModel2.H2().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        AISkuPanelViewModel aISkuPanelViewModel3 = this.c;
        if (aISkuPanelViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String str = (String) aISkuPanelViewModel3.F2().d();
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        AISkuPanelViewModel aISkuPanelViewModel4 = this.c;
        if (aISkuPanelViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuPanelViewModel4.X2() != null) {
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build("update_service_info_for_pdp".concat(str), 2355);
            AISkuPanelViewModel aISkuPanelViewModel5 = this.c;
            if (aISkuPanelViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            eventCenterB.d(EventBean.build(eventTypeBuild, aISkuPanelViewModel5.X2()));
        }
        try {
            AISkuPanelViewModel aISkuPanelViewModel6 = this.c;
            if (aISkuPanelViewModel6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            String countryCode = aISkuPanelViewModel6.getCountryCode();
            if (countryCode != null) {
                EventCenter.b().d(EventBean.build(EventType.build("update_country_info_for_pdp", 39221), countryCode));
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
            t70.e eVar = t70.e.a;
            AISkuPanelViewModel aISkuPanelViewModel7 = this.c;
            if (aISkuPanelViewModel7 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            eVar.b(str, kotlin.jvm.internal.i.a(aISkuPanelViewModel7.m2().d(), Boolean.TRUE));
            EventCenter eventCenterB2 = EventCenter.b();
            EventType eventTypeBuild2 = EventType.build("updateSKUPropValueIds".concat(str), 104);
            AISkuPanelViewModel aISkuPanelViewModel8 = this.c;
            if (aISkuPanelViewModel8 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            eventCenterB2.d(EventBean.build(eventTypeBuild2, aISkuPanelViewModel8.h2()));
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            AISkuPanelViewModel aISkuPanelViewModel9 = this.c;
            if (aISkuPanelViewModel9 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (zVar.s1((JSONObject) aISkuPanelViewModel9.o2().d())) {
                try {
                    AISkuPanelViewModel aISkuPanelViewModel10 = this.c;
                    if (aISkuPanelViewModel10 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    GalaxySKUPropertyValue[] galaxySKUPropertyValueArrQ2 = aISkuPanelViewModel10.q2();
                    if (galaxySKUPropertyValueArrQ2 != null) {
                        AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                        if (aISkuSelectHelper.h(galaxySKUPropertyValueArrQ2)) {
                            AISkuPanelViewModel aISkuPanelViewModel11 = this.c;
                            if (aISkuPanelViewModel11 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            if (aISkuPanelViewModel11.b3().d() != null) {
                                AISkuPanelViewModel aISkuPanelViewModel12 = this.c;
                                if (aISkuPanelViewModel12 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                Boolean bool = (Boolean) aISkuPanelViewModel12.p3().d();
                                AISkuPanelViewModel aISkuPanelViewModel13 = this.c;
                                if (aISkuPanelViewModel13 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                Object objD = aISkuPanelViewModel13.b3().d();
                                kotlin.jvm.internal.i.c(objD);
                                GalaxySKUInfo galaxySKUInfoD = aISkuSelectHelper.d(galaxySKUPropertyValueArrQ2, (List) objD, bool);
                                AISkuPanelViewModel aISkuPanelViewModel14 = this.c;
                                if (aISkuPanelViewModel14 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                aISkuPanelViewModel14.O3(galaxySKUInfoD);
                                AISkuPanelViewModel aISkuPanelViewModel15 = this.c;
                                if (aISkuPanelViewModel15 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                aISkuPanelViewModel15.N3(galaxySKUInfoD != null ? Long.valueOf(galaxySKUInfoD.getSkuId()).toString() : null);
                                AISkuPanelViewModel aISkuPanelViewModel16 = this.c;
                                if (aISkuPanelViewModel16 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                String strR2 = aISkuPanelViewModel16.r2();
                                if (strR2 != null) {
                                    AISkuPanelViewModel aISkuPanelViewModel17 = this.c;
                                    if (aISkuPanelViewModel17 == null) {
                                        kotlin.jvm.internal.i.o("viewModel");
                                        throw null;
                                    }
                                    List list = (List) aISkuPanelViewModel17.d3().d();
                                    if (list != null) {
                                        Iterator it = list.iterator();
                                        do {
                                            if (!it.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it.next();
                                        } while (!kotlin.jvm.internal.i.a(String.valueOf(((GalaxySKUPrice) next).skuId), strR2));
                                        galaxySKUPrice = (GalaxySKUPrice) next;
                                    } else {
                                        galaxySKUPrice = null;
                                    }
                                    EventCenter.b().d(EventBean.build(EventType.build("update_sku_for_back_pdp" + str, 2356), new AISkuBackPdpSkuData(galaxySKUPrice, (GalaxySKUPropertyValue[]) galaxySKUPropertyValueArrQ2.clone())));
                                }
                            }
                        }
                    }
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("quantity", String.valueOf(iIntValue));
            AISkuPanelViewModel aISkuPanelViewModel18 = this.c;
            if (aISkuPanelViewModel18 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) aISkuPanelViewModel18.Q2().d();
            linkedHashMap.put("skuId", galaxySKUInfo != null ? Long.valueOf(galaxySKUInfo.getSkuId()) : null);
            EventCenter.b().d(EventBean.build(EventType.build("quantityChange".concat(str), 105), linkedHashMap));
            AISkuPanelViewModel aISkuPanelViewModel19 = this.c;
            if (aISkuPanelViewModel19 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            SelectedShippingInfo selectedShippingInfo = (SelectedShippingInfo) aISkuPanelViewModel19.B2().d();
            AISkuPanelViewModel aISkuPanelViewModel20 = this.c;
            if (aISkuPanelViewModel20 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            List list2 = (List) aISkuPanelViewModel20.Z2().d();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("selectedShippingInfo", selectedShippingInfo);
            linkedHashMap2.put("shippingDataList", list2);
            AISkuPanelViewModel aISkuPanelViewModel21 = this.c;
            if (aISkuPanelViewModel21 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            linkedHashMap2.put("productId", aISkuPanelViewModel21.F2().d());
            EventCenter.b().d(EventBean.build(EventType.build("DX_UpdateShippingEvent", SecExceptionCode.SEC_ERROR_ATLAS_ENC), linkedHashMap2));
            EventCenter eventCenterB3 = EventCenter.b();
            EventType eventTypeBuild3 = EventType.build("skuVehicleInfoMap".concat(str), 108);
            AISkuPanelViewModel aISkuPanelViewModel22 = this.c;
            if (aISkuPanelViewModel22 != null) {
                eventCenterB3.d(EventBean.build(eventTypeBuild3, aISkuPanelViewModel22.w2().d()));
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void r3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24832821")) {
            iSurgeon.surgeon$dispatch("24832821", new Object[]{this});
            return;
        }
        EventCenter.b().e(this, new EventType[]{EventType.build("simpleDialog", 1795)});
        EventCenter.b().e(this, new EventType[]{EventType.build("DX_UpdateShippingEvent", SecExceptionCode.SEC_ERROR_ATLAS_ENC)});
        EventCenter.b().e(this, new EventType[]{EventType.build("ChangeShoppingCartCount", 100)});
        EventCenter.b().e(this, new EventType[]{EventType.build("toDiscountCouponPanel", 821)});
        EventCenter.b().e(this, new EventType[]{EventType.build("check_sku_selection", 1365)});
        EventCenter.b().e(this, new EventType[]{EventType.build("back_from_black_light", 1799)});
        EventCenter.b().e(this, new EventType[]{EventType.build("superLinkEvent", 1800)});
        EventCenter.b().e(this, new EventType[]{EventType.build("skuLadderPrice", 1798)});
        EventCenter.b().e(this, new EventType[]{EventType.build("buy_together_fold", 1840)});
        EventCenter.b().e(this, new EventType[]{EventType.build("buy_together_select_product", 1841)});
        if (this.P == null && getActivity() != null) {
            this.P = new h70.b(getActivity());
        }
        h70.b bVar = this.P;
        if (bVar != null) {
            bVar.b("popHalfH5Page", new s70.d(new AISkuPanelFragment$registerEventBus$1(this)));
        }
        h70.b bVar2 = this.P;
        if (bVar2 != null) {
            bVar2.b("goToReviewPic", new s70.b());
        }
        h70.b bVar3 = this.P;
        if (bVar3 != null) {
            bVar3.b("newReviewClick", new s70.c(new AISkuPanelFragment$registerEventBus$2(this)));
        }
        h70.b bVar4 = this.P;
        if (bVar4 != null) {
            bVar4.b("buyerShowClick", new s70.a(new AISkuPanelFragment$registerEventBus$3(this)));
        }
        h70.b bVar5 = this.P;
        if (bVar5 != null) {
            bVar5.b("scrollToIndex", new s70.f(new kv1.p<Integer, AHERuntimeContext, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$registerEventBus$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Number) obj).intValue(), (AHERuntimeContext) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(int i, @Nullable AHERuntimeContext aHERuntimeContext) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1773461286")) {
                        iSurgeon2.surgeon$dispatch("-1773461286", new Object[]{this, Integer.valueOf(i), aHERuntimeContext});
                    } else {
                        AISkuPanelFragment.k3(this.this$0).d(i, aHERuntimeContext);
                    }
                }
            }));
        }
        h70.b bVar6 = this.P;
        if (bVar6 != null) {
            bVar6.b("onScrollEnd", new s70.e(new kv1.l<AHERuntimeContext, kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$registerEventBus$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AHERuntimeContext) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable AHERuntimeContext aHERuntimeContext) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1326037440")) {
                        iSurgeon2.surgeon$dispatch("-1326037440", new Object[]{this, aHERuntimeContext});
                    } else {
                        AISkuPanelFragment.k3(this.this$0).c(aHERuntimeContext);
                    }
                }
            }));
        }
        vm.e.a().b(this.R);
    }

    public final void s3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490048997")) {
            iSurgeon.surgeon$dispatch("-490048997", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        AISkuPanelViewModel aISkuPanelViewModel = this.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (zVar.f0((JSONObject) aISkuPanelViewModel.o2().d())) {
            AISkuEdgeFrameLayout aISkuEdgeFrameLayout = this.r;
            if (aISkuEdgeFrameLayout == null) {
                kotlin.jvm.internal.i.o("flCartContainerChoice3");
                throw null;
            }
            aISkuEdgeFrameLayout.setVisibility(8);
            AISkuEdgeFrameLayout aISkuEdgeFrameLayout2 = this.k;
            if (aISkuEdgeFrameLayout2 != null) {
                aISkuEdgeFrameLayout2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("flCartContainer");
                throw null;
            }
        }
        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
        AISkuPanelViewModel aISkuPanelViewModel2 = this.c;
        if (aISkuPanelViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (tVar.g((JSONObject) aISkuPanelViewModel2.o2().d())) {
            FrameLayout frameLayout = this.s;
            if (frameLayout == null) {
                kotlin.jvm.internal.i.o("flFloatCartChoice3");
                throw null;
            }
            frameLayout.setVisibility(0);
            AISkuEdgeFrameLayout aISkuEdgeFrameLayout3 = this.r;
            if (aISkuEdgeFrameLayout3 == null) {
                kotlin.jvm.internal.i.o("flCartContainerChoice3");
                throw null;
            }
            aISkuEdgeFrameLayout3.setVisibility(0);
            AISkuCircularProgressBar aISkuCircularProgressBar = this.t;
            if (aISkuCircularProgressBar == null) {
                kotlin.jvm.internal.i.o("circularProgressBar");
                throw null;
            }
            aISkuCircularProgressBar.setStrokeWidth(com.aliexpress.service.utils.a.a(getContext(), 3.0f));
            com.aliexpress.android.moduleaisku.util.w wVar = this.K;
            if (wVar == null) {
                kotlin.jvm.internal.i.o("skuTracker");
                throw null;
            }
            com.aliexpress.android.moduleaisku.util.w.a(wVar, "Float_Cart_Exposure", "float_cart", null, null, false, 60);
            FrameLayout frameLayout2 = this.l;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.i.o("flFloatCart");
                throw null;
            }
            frameLayout2.setVisibility(8);
            AISkuEdgeFrameLayout aISkuEdgeFrameLayout4 = this.k;
            if (aISkuEdgeFrameLayout4 == null) {
                kotlin.jvm.internal.i.o("flCartContainer");
                throw null;
            }
            aISkuEdgeFrameLayout4.setVisibility(8);
            v3();
            AISkuPanelViewModel aISkuPanelViewModel3 = this.c;
            if (aISkuPanelViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuPanelViewModel3.C3(null);
        } else {
            AISkuPanelViewModel aISkuPanelViewModel4 = this.c;
            if (aISkuPanelViewModel4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (tVar.e((JSONObject) aISkuPanelViewModel4.o2().d())) {
                FrameLayout frameLayout3 = this.l;
                if (frameLayout3 == null) {
                    kotlin.jvm.internal.i.o("flFloatCart");
                    throw null;
                }
                frameLayout3.setVisibility(0);
                AISkuEdgeFrameLayout aISkuEdgeFrameLayout5 = this.k;
                if (aISkuEdgeFrameLayout5 == null) {
                    kotlin.jvm.internal.i.o("flCartContainer");
                    throw null;
                }
                aISkuEdgeFrameLayout5.setVisibility(0);
                com.aliexpress.android.moduleaisku.util.w wVar2 = this.K;
                if (wVar2 == null) {
                    kotlin.jvm.internal.i.o("skuTracker");
                    throw null;
                }
                com.aliexpress.android.moduleaisku.util.w.a(wVar2, "Float_Cart_Exposure", "float_cart", null, null, false, 60);
                try {
                    FrameLayout frameLayout4 = this.l;
                    if (frameLayout4 == null) {
                        kotlin.jvm.internal.i.o("flFloatCart");
                        throw null;
                    }
                    Drawable background = frameLayout4.getBackground();
                    LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
                    Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(2131366570) : null;
                    GradientDrawable gradientDrawable = drawableFindDrawableByLayerId instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setStroke(com.aliexpress.service.utils.a.a(getContext(), 1.5f), -1);
                    }
                    TextView textView = this.m;
                    if (textView == null) {
                        kotlin.jvm.internal.i.o("icCartIcon");
                        throw null;
                    }
                    textView.setTextColor(Color.parseColor("#191919"));
                    Result.constructor-impl(kotlin.l.a);
                    AISkuPanelViewModel aISkuPanelViewModel5 = this.c;
                    if (aISkuPanelViewModel5 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aISkuPanelViewModel5.C3(null);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                FrameLayout frameLayout5 = this.s;
                if (frameLayout5 == null) {
                    kotlin.jvm.internal.i.o("flFloatCartChoice3");
                    throw null;
                }
                frameLayout5.setVisibility(8);
                AISkuEdgeFrameLayout aISkuEdgeFrameLayout6 = this.r;
                if (aISkuEdgeFrameLayout6 == null) {
                    kotlin.jvm.internal.i.o("flCartContainerChoice3");
                    throw null;
                }
                aISkuEdgeFrameLayout6.setVisibility(8);
                FrameLayout frameLayout6 = this.l;
                if (frameLayout6 == null) {
                    kotlin.jvm.internal.i.o("flFloatCart");
                    throw null;
                }
                frameLayout6.setVisibility(8);
                AISkuEdgeFrameLayout aISkuEdgeFrameLayout7 = this.k;
                if (aISkuEdgeFrameLayout7 == null) {
                    kotlin.jvm.internal.i.o("flCartContainer");
                    throw null;
                }
                aISkuEdgeFrameLayout7.setVisibility(8);
            }
        }
        AISkuEdgeFrameLayout aISkuEdgeFrameLayout8 = this.k;
        if (aISkuEdgeFrameLayout8 == null) {
            kotlin.jvm.internal.i.o("flCartContainer");
            throw null;
        }
        aISkuEdgeFrameLayout8.setOnClickListener(new com.alibaba.global.payment.ui.widgets.s(this, 1));
        AISkuEdgeFrameLayout aISkuEdgeFrameLayout9 = this.r;
        if (aISkuEdgeFrameLayout9 != null) {
            aISkuEdgeFrameLayout9.setOnClickListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.m(this, 3));
        } else {
            kotlin.jvm.internal.i.o("flCartContainerChoice3");
            throw null;
        }
    }

    public final void t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662588051")) {
            iSurgeon.surgeon$dispatch("662588051", new Object[]{this});
            return;
        }
        AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout = this.w;
        if (aISkuMinMaxWidthLinearLayout == null) {
            kotlin.jvm.internal.i.o("llCartTagChoice3");
            throw null;
        }
        aISkuMinMaxWidthLinearLayout.setVisibility(8);
        AISkuCircularProgressBar aISkuCircularProgressBar = this.t;
        if (aISkuCircularProgressBar != null) {
            aISkuCircularProgressBar.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("circularProgressBar");
            throw null;
        }
    }

    public final void u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541377613")) {
            iSurgeon.surgeon$dispatch("541377613", new Object[]{this});
            return;
        }
        ContentLoadingProgressBar contentLoadingProgressBar = this.i;
        if (contentLoadingProgressBar == null) {
            kotlin.jvm.internal.i.o("loadingView");
            throw null;
        }
        contentLoadingProgressBar.setVisibility(0);
        ContentLoadingProgressBar contentLoadingProgressBar2 = this.i;
        if (contentLoadingProgressBar2 != null) {
            contentLoadingProgressBar2.show();
        } else {
            kotlin.jvm.internal.i.o("loadingView");
            throw null;
        }
    }

    public final void v3() {
        Object obj;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735037186")) {
            iSurgeon.surgeon$dispatch("735037186", new Object[]{this});
            return;
        }
        try {
            AISkuPanelViewModel aISkuPanelViewModel = this.c;
            if (aISkuPanelViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject jSONObject2 = (JSONObject) aISkuPanelViewModel.o2().d();
            if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("bottomBarExtraInfo")) == null || !jSONObject.getBooleanValue("showFloatingCartNumber")) {
                RemoteImageView remoteImageView = this.u;
                if (remoteImageView == null) {
                    kotlin.jvm.internal.i.o("icCartIconChoice3");
                    throw null;
                }
                remoteImageView.setImageResource(2131232222);
                AppCompatTextView appCompatTextView = this.v;
                if (appCompatTextView == null) {
                    kotlin.jvm.internal.i.o("tvCartItemNum");
                    throw null;
                }
                appCompatTextView.setVisibility(8);
            } else {
                RemoteImageView remoteImageView2 = this.u;
                if (remoteImageView2 == null) {
                    kotlin.jvm.internal.i.o("icCartIconChoice3");
                    throw null;
                }
                remoteImageView2.setImageResource(2131232223);
                int shopCartCache = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class).getShopCartCache();
                if (shopCartCache > 0) {
                    AppCompatTextView appCompatTextView2 = this.v;
                    if (appCompatTextView2 == null) {
                        kotlin.jvm.internal.i.o("tvCartItemNum");
                        throw null;
                    }
                    appCompatTextView2.setVisibility(0);
                    AISkuRollingTextView aISkuRollingTextView = this.v;
                    if (aISkuRollingTextView == null) {
                        kotlin.jvm.internal.i.o("tvCartItemNum");
                        throw null;
                    }
                    if (shopCartCache > 99) {
                        shopCartCache = 99;
                    }
                    aISkuRollingTextView.setNextNumber(shopCartCache);
                } else {
                    AppCompatTextView appCompatTextView3 = this.v;
                    if (appCompatTextView3 == null) {
                        kotlin.jvm.internal.i.o("tvCartItemNum");
                        throw null;
                    }
                    appCompatTextView3.setVisibility(8);
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void w3(final JSONObject jSONObject, final JSONObject jSONObject2, final AISkuPanelFragment$updateChoiceCartProgress$1 aISkuPanelFragment$updateChoiceCartProgress$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819957269")) {
            iSurgeon.surgeon$dispatch("-1819957269", new Object[]{this, jSONObject, jSONObject2, aISkuPanelFragment$updateChoiceCartProgress$1});
            return;
        }
        JSONObject jSONObject3 = jSONObject != null ? jSONObject.getJSONObject("progressRing") : null;
        JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("ringProgressStyle") : null;
        JSONArray jSONArray = jSONObject3 != null ? jSONObject3.getJSONArray("stageProgress") : null;
        String string = jSONObject4 != null ? jSONObject4.getString("startColor") : null;
        if (string == null) {
            string = "#ffffff";
        }
        int color = Color.parseColor(string);
        String string2 = jSONObject4 != null ? jSONObject4.getString("endColor") : null;
        int[] iArr = {color, Color.parseColor(string2 != null ? string2 : "#ffffff")};
        AISkuCircularProgressBar aISkuCircularProgressBar = this.t;
        if (aISkuCircularProgressBar == null) {
            kotlin.jvm.internal.i.o("circularProgressBar");
            throw null;
        }
        aISkuCircularProgressBar.setProgressGradientColors(iArr);
        AISkuCircularProgressBar aISkuCircularProgressBar2 = this.t;
        if (aISkuCircularProgressBar2 == null) {
            kotlin.jvm.internal.i.o("circularProgressBar");
            throw null;
        }
        String string3 = jSONObject4 != null ? jSONObject4.getString("backgroundColor") : null;
        if (string3 == null) {
            string3 = "#000000";
        }
        aISkuCircularProgressBar2.setBackgroundPaintColor(Color.parseColor(string3));
        final Ref.IntRef intRef = new Ref.IntRef();
        if (jSONArray != null) {
            for (Object obj : jSONArray) {
                if (obj != null && (obj instanceof String)) {
                    int i = intRef.element;
                    Integer numH = kotlin.text.s.h((String) obj);
                    intRef.element = i + (numH != null ? numH.intValue() : 0);
                }
            }
        }
        AISkuCircularProgressBar aISkuCircularProgressBar3 = this.t;
        if (aISkuCircularProgressBar3 == null) {
            kotlin.jvm.internal.i.o("circularProgressBar");
            throw null;
        }
        aISkuCircularProgressBar3.setVisibility(0);
        AISkuCircularProgressBar aISkuCircularProgressBar4 = this.t;
        if (aISkuCircularProgressBar4 == null) {
            kotlin.jvm.internal.i.o("circularProgressBar");
            throw null;
        }
        int progress = aISkuCircularProgressBar4.getProgress();
        int i2 = intRef.element;
        if (progress == i2) {
            o3(jSONObject, jSONObject2, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$updateCartProgressWithAnimation$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m795invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m795invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1239474156")) {
                        iSurgeon2.surgeon$dispatch("-1239474156", new Object[]{this});
                        return;
                    }
                    kv1.a<kotlin.l> aVar = aISkuPanelFragment$updateChoiceCartProgress$1;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                }
            }, intRef.element);
            return;
        }
        AISkuCircularProgressBar aISkuCircularProgressBar5 = this.t;
        if (aISkuCircularProgressBar5 == null) {
            kotlin.jvm.internal.i.o("circularProgressBar");
            throw null;
        }
        aISkuCircularProgressBar5.setProgress(i2, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$updateCartProgressWithAnimation$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m796invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m796invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1110391437")) {
                    iSurgeon2.surgeon$dispatch("-1110391437", new Object[]{this});
                    return;
                }
                AISkuPanelFragment aISkuPanelFragment = this.this$0;
                JSONObject jSONObject5 = jSONObject;
                JSONObject jSONObject6 = jSONObject2;
                final kv1.a<kotlin.l> aVar = aISkuPanelFragment$updateChoiceCartProgress$1;
                kv1.a<kotlin.l> aVar2 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$updateCartProgressWithAnimation$3.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m797invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m797invoke() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "2115662086")) {
                            iSurgeon3.surgeon$dispatch("2115662086", new Object[]{this});
                            return;
                        }
                        kv1.a<kotlin.l> aVar3 = aVar;
                        if (aVar3 != null) {
                            aVar3.invoke();
                        }
                    }
                };
                int i3 = intRef.element;
                AISkuPanelFragment.a aVar3 = AISkuPanelFragment.W;
                aISkuPanelFragment.o3(jSONObject5, jSONObject6, aVar2, i3);
            }
        });
        int i3 = intRef.element;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-320763039")) {
            iSurgeon2.surgeon$dispatch("-320763039", new Object[]{this, jSONObject, Integer.valueOf(i3)});
            return;
        }
        String string4 = jSONObject != null ? jSONObject.getString("cartText") : null;
        String string5 = jSONObject != null ? jSONObject.getString("cartTextBgColor") : null;
        if (string5 == null) {
            string5 = "#FFC50A";
        }
        if (TextUtils.isEmpty(string4)) {
            TextView textView = this.y;
            if (textView == null) {
                kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                throw null;
            }
            textView.setVisibility(0);
            AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout = this.w;
            if (aISkuMinMaxWidthLinearLayout == null) {
                kotlin.jvm.internal.i.o("llCartTagChoice3");
                throw null;
            }
            aISkuMinMaxWidthLinearLayout.setVisibility(0);
            RemoteImageView remoteImageView = this.x;
            if (remoteImageView == null) {
                kotlin.jvm.internal.i.o("icFreeCarChoice3");
                throw null;
            }
            remoteImageView.setVisibility(8);
            AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout2 = this.w;
            if (aISkuMinMaxWidthLinearLayout2 == null) {
                kotlin.jvm.internal.i.o("llCartTagChoice3");
                throw null;
            }
            Drawable background = aISkuMinMaxWidthLinearLayout2.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (!TextUtils.isEmpty(string5) && gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor(string5));
            }
            AISkuCircularProgressBar aISkuCircularProgressBar6 = this.t;
            if (aISkuCircularProgressBar6 == null) {
                kotlin.jvm.internal.i.o("circularProgressBar");
                throw null;
            }
            int progress2 = aISkuCircularProgressBar6.getProgress();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "289965117")) {
                iSurgeon3.surgeon$dispatch("289965117", new Object[]{this, Integer.valueOf(progress2), Integer.valueOf(i3)});
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(progress2 < 100 ? progress2 % 100 : 100, i3 < 100 ? i3 % 100 : 100);
            valueAnimatorOfInt.setDuration(600L);
            valueAnimatorOfInt.addUpdateListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.i(this, 1));
            valueAnimatorOfInt.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01de  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:149:0x0213  */
    /* JADX WARN: Code duplicated, block: B:151:0x0217  */
    /* JADX WARN: Code duplicated, block: B:153:0x021b  */
    public final void x3(JSONObject jSONObject) {
        TextView textView;
        TextView textView2;
        AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout;
        JSONObject jSONObject2;
        Object obj;
        String string;
        JSONObject jSONObject3;
        Integer numH;
        Object obj2;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13967742")) {
            iSurgeon.surgeon$dispatch("-13967742", new Object[]{this, jSONObject});
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("choicePdpPromotionViews");
        if (jSONArray == null || !(!jSONArray.isEmpty())) {
            try {
                FrameLayout frameLayout = this.l;
                if (frameLayout == null) {
                    kotlin.jvm.internal.i.o("flFloatCart");
                    throw null;
                }
                Drawable background = frameLayout.getBackground();
                LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
                Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(2131366570) : null;
                GradientDrawable gradientDrawable = drawableFindDrawableByLayerId instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke(com.aliexpress.service.utils.a.a(getContext(), 1.5f), -1);
                    kotlin.l lVar = kotlin.l.a;
                }
                TextView textView3 = this.m;
                if (textView3 == null) {
                    kotlin.jvm.internal.i.o("icCartIcon");
                    throw null;
                }
                textView3.setTextColor(Color.parseColor("#191919"));
                Result.constructor-impl(kotlin.l.a);
                this.M = false;
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout2 = this.o;
                if (aISkuMinMaxWidthLinearLayout2 == null) {
                    kotlin.jvm.internal.i.o("llCartTag");
                    throw null;
                }
                aISkuMinMaxWidthLinearLayout2.setVisibility(8);
                TextView textView4 = this.n;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                } else {
                    kotlin.jvm.internal.i.o("tvCartNum");
                    throw null;
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            JSONArray jSONArray2 = jSONObject.getJSONArray("choicePdpPromotionViews");
            JSONObject jSONObject4 = jSONArray2 != null ? jSONArray2.getJSONObject(0) : null;
            String string2 = (jSONObject4 == null || (obj2 = jSONObject4.get("chosenCount")) == null) ? null : obj2.toString();
            int iIntValue = (string2 == null || (numH = kotlin.text.s.h(string2)) == null) ? 0 : numH.intValue();
            if (iIntValue > 0) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    FrameLayout frameLayout2 = this.l;
                    if (frameLayout2 == null) {
                        kotlin.jvm.internal.i.o("flFloatCart");
                        throw null;
                    }
                    Drawable background2 = frameLayout2.getBackground();
                    LayerDrawable layerDrawable2 = background2 instanceof LayerDrawable ? (LayerDrawable) background2 : null;
                    Drawable drawableFindDrawableByLayerId2 = layerDrawable2 != null ? layerDrawable2.findDrawableByLayerId(2131366570) : null;
                    GradientDrawable gradientDrawable2 = drawableFindDrawableByLayerId2 instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId2 : null;
                    AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout3 = this.o;
                    if (aISkuMinMaxWidthLinearLayout3 == null) {
                        kotlin.jvm.internal.i.o("llCartTag");
                        throw null;
                    }
                    Drawable background3 = aISkuMinMaxWidthLinearLayout3.getBackground();
                    GradientDrawable gradientDrawable3 = background3 instanceof GradientDrawable ? (GradientDrawable) background3 : null;
                    AISkuPanelViewModel aISkuPanelViewModel = this.c;
                    if (aISkuPanelViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject5 = (JSONObject) aISkuPanelViewModel.o2().d();
                    String string3 = (jSONObject5 == null || (jSONObject3 = jSONObject5.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject3.getString("floatingCartColor");
                    if (string3 == null) {
                        string3 = "#009966";
                    }
                    if (gradientDrawable2 != null) {
                        gradientDrawable2.setStroke(com.aliexpress.service.utils.a.a(activity, 1.5f), Color.parseColor(string3));
                        kotlin.l lVar2 = kotlin.l.a;
                    }
                    TextView textView5 = this.m;
                    if (textView5 == null) {
                        kotlin.jvm.internal.i.o("icCartIcon");
                        throw null;
                    }
                    textView5.setTextColor(Color.parseColor(string3));
                    if (gradientDrawable3 != null) {
                        gradientDrawable3.setColor(Color.parseColor(string3));
                        kotlin.l lVar3 = kotlin.l.a;
                    }
                    TextView textView6 = this.n;
                    if (textView6 == null) {
                        kotlin.jvm.internal.i.o("tvCartNum");
                        throw null;
                    }
                    if (iIntValue > 99) {
                        string2 = "99+";
                    }
                    textView6.setText(string2);
                    TextView textView7 = this.n;
                    if (textView7 == null) {
                        kotlin.jvm.internal.i.o("tvCartNum");
                        throw null;
                    }
                    textView7.setVisibility(0);
                    boolean z = (jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("progressBarVO")) == null || (obj = jSONObject2.get("progressFinish")) == null || (string = obj.toString()) == null) ? false : Boolean.parseBoolean(string);
                    String string4 = jSONObject4 != null ? jSONObject4.getString("cartIcon") : null;
                    String string5 = jSONObject4 != null ? jSONObject4.getString("cartText") : null;
                    if (z && !this.M && kotlin.jvm.internal.i.a(jSONObject.get("actionType"), "async")) {
                        this.M = true;
                        AISkuPanelViewModel aISkuPanelViewModel2 = this.c;
                        if (aISkuPanelViewModel2 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        aISkuPanelViewModel2.V3(getParentFragmentManager());
                    }
                    if (TextUtils.isEmpty(string5)) {
                        TextView textView8 = this.q;
                        if (textView8 == null) {
                            kotlin.jvm.internal.i.o("tvFreeText");
                            throw null;
                        }
                        textView8.setVisibility(8);
                        TextView textView9 = this.q;
                        if (textView9 == null) {
                            kotlin.jvm.internal.i.o("tvFreeText");
                            throw null;
                        }
                        textView9.setText((CharSequence) null);
                        AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout4 = this.o;
                        if (aISkuMinMaxWidthLinearLayout4 == null) {
                            kotlin.jvm.internal.i.o("llCartTag");
                            throw null;
                        }
                        aISkuMinMaxWidthLinearLayout4.setVisibility(8);
                        RemoteImageView remoteImageView = this.p;
                        if (remoteImageView == null) {
                            kotlin.jvm.internal.i.o("icFreeCar");
                            throw null;
                        }
                        remoteImageView.setVisibility(8);
                    } else {
                        if (kotlin.jvm.internal.i.a(jSONObject.get("actionType"), "async")) {
                            if (string5 != null) {
                                TextView textView10 = this.q;
                                if (textView10 == null) {
                                    kotlin.jvm.internal.i.o("tvFreeText");
                                    throw null;
                                }
                                if (string5.equals(textView10.getText())) {
                                    textView = this.q;
                                    if (textView != null) {
                                        kotlin.jvm.internal.i.o("tvFreeText");
                                        throw null;
                                    }
                                    textView.setVisibility(0);
                                    textView2 = this.q;
                                    if (textView2 != null) {
                                        kotlin.jvm.internal.i.o("tvFreeText");
                                        throw null;
                                    }
                                    textView2.setText(string5);
                                    aISkuMinMaxWidthLinearLayout = this.o;
                                    if (aISkuMinMaxWidthLinearLayout != null) {
                                        kotlin.jvm.internal.i.o("llCartTag");
                                        throw null;
                                    }
                                    aISkuMinMaxWidthLinearLayout.setVisibility(0);
                                }
                            }
                            TextView textView11 = this.q;
                            if (textView11 == null) {
                                kotlin.jvm.internal.i.o("tvFreeText");
                                throw null;
                            }
                            textView11.setVisibility(0);
                            TextView textView12 = this.q;
                            if (textView12 == null) {
                                kotlin.jvm.internal.i.o("tvFreeText");
                                throw null;
                            }
                            textView12.setText(string5);
                            com.aliexpress.android.moduleaisku.ui.view.k kVar = new com.aliexpress.android.moduleaisku.ui.view.k();
                            AISkuEdgeFrameLayout aISkuEdgeFrameLayout = this.k;
                            if (aISkuEdgeFrameLayout == null) {
                                kotlin.jvm.internal.i.o("flCartContainer");
                                throw null;
                            }
                            aISkuEdgeFrameLayout.startAnimation(kVar);
                            AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout5 = this.o;
                            if (aISkuMinMaxWidthLinearLayout5 == null) {
                                kotlin.jvm.internal.i.o("llCartTag");
                                throw null;
                            }
                            aISkuMinMaxWidthLinearLayout5.postDelayed(new Runnable() { // from class: com.aliexpress.android.moduleaisku.ui.f2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i) {
                                        case 0:
                                            AISkuPanelFragment.V2((AISkuPanelFragment) this);
                                            break;
                                        default:
                                            String str = (String) this;
                                            wf.b.b.b("push_safe_switch", String.valueOf(str));
                                            wf.b.c.b("push_safe_switch", String.valueOf(str));
                                            break;
                                    }
                                }
                            }, 800L);
                        } else {
                            textView = this.q;
                            if (textView != null) {
                                kotlin.jvm.internal.i.o("tvFreeText");
                                throw null;
                            }
                            textView.setVisibility(0);
                            textView2 = this.q;
                            if (textView2 != null) {
                                kotlin.jvm.internal.i.o("tvFreeText");
                                throw null;
                            }
                            textView2.setText(string5);
                            aISkuMinMaxWidthLinearLayout = this.o;
                            if (aISkuMinMaxWidthLinearLayout != null) {
                                kotlin.jvm.internal.i.o("llCartTag");
                                throw null;
                            }
                            aISkuMinMaxWidthLinearLayout.setVisibility(0);
                        }
                        if (TextUtils.isEmpty(string4)) {
                            RemoteImageView remoteImageView2 = this.p;
                            if (remoteImageView2 == null) {
                                kotlin.jvm.internal.i.o("icFreeCar");
                                throw null;
                            }
                            remoteImageView2.setVisibility(8);
                        } else {
                            RemoteImageView remoteImageView3 = this.p;
                            if (remoteImageView3 == null) {
                                kotlin.jvm.internal.i.o("icFreeCar");
                                throw null;
                            }
                            remoteImageView3.setVisibility(0);
                            RemoteImageView remoteImageView4 = this.p;
                            if (remoteImageView4 == null) {
                                kotlin.jvm.internal.i.o("icFreeCar");
                                throw null;
                            }
                            remoteImageView4.load(string4);
                        }
                    }
                    kotlin.l lVar4 = kotlin.l.a;
                    return;
                }
                return;
            }
            try {
                FrameLayout frameLayout3 = this.l;
                if (frameLayout3 == null) {
                    kotlin.jvm.internal.i.o("flFloatCart");
                    throw null;
                }
                Drawable background4 = frameLayout3.getBackground();
                LayerDrawable layerDrawable3 = background4 instanceof LayerDrawable ? (LayerDrawable) background4 : null;
                Drawable drawableFindDrawableByLayerId3 = layerDrawable3 != null ? layerDrawable3.findDrawableByLayerId(2131366570) : null;
                GradientDrawable gradientDrawable4 = drawableFindDrawableByLayerId3 instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId3 : null;
                if (gradientDrawable4 != null) {
                    gradientDrawable4.setStroke(com.aliexpress.service.utils.a.a(getContext(), 1.5f), -1);
                    kotlin.l lVar5 = kotlin.l.a;
                }
                TextView textView13 = this.m;
                if (textView13 == null) {
                    kotlin.jvm.internal.i.o("icCartIcon");
                    throw null;
                }
                textView13.setTextColor(Color.parseColor("#191919"));
                Result.constructor-impl(kotlin.l.a);
                this.M = false;
                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout6 = this.o;
                if (aISkuMinMaxWidthLinearLayout6 == null) {
                    kotlin.jvm.internal.i.o("llCartTag");
                    throw null;
                }
                aISkuMinMaxWidthLinearLayout6.setVisibility(8);
                TextView textView14 = this.n;
                if (textView14 != null) {
                    textView14.setVisibility(8);
                } else {
                    kotlin.jvm.internal.i.o("tvCartNum");
                    throw null;
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.fastjson.JSONObject */
    /* JADX WARN: Code duplicated, block: B:265:0x040d  */
    /* JADX WARN: Code duplicated, block: B:266:0x0412  */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$updateChoiceCartProgress$1] */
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
    public final void y3(final JSONObject jSONObject) throws JSONObject {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        List<String> list;
        JSONObject jSONObject4;
        ArrayList arrayList;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        char c2;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        String string;
        List<String> list2;
        JSONObject string2;
        JSONObject jSONObject9;
        AISkuEdgeFrameLayout aISkuEdgeFrameLayout;
        Object next;
        JSONObject string3;
        Object tag;
        JSONObject string4;
        JSONObject string5;
        JSONObject string6;
        JSONObject jSONObject10;
        boolean zA;
        String string7;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21727101")) {
            iSurgeon.surgeon$dispatch("-21727101", new Object[]{this, jSONObject});
            return;
        }
        AISkuPanelViewModel aISkuPanelViewModel = this.c;
        JSONObject jSONObject11 = null;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        boolean zA2 = kotlin.jvm.internal.i.a(aISkuPanelViewModel.G2().d(), Boolean.FALSE);
        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
        if (zA2 && com.aliexpress.android.moduleaisku.util.z.a.J() && (jSONObject10 = jSONObject.getJSONObject("item")) != null) {
            String string8 = jSONObject10.getString("skuId");
            AISkuPanelViewModel aISkuPanelViewModel2 = this.c;
            if (aISkuPanelViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) aISkuPanelViewModel2.Q2().d();
            if (kotlin.jvm.internal.i.a(galaxySKUInfo != null ? t.b(galaxySKUInfo) : null, string8)) {
                String string9 = jSONObject10.getString("quantity");
                int iIntValue = (string9 == null || (numH = kotlin.text.s.h(string9)) == null) ? 0 : numH.intValue();
                JSONObject jSONObject12 = jSONObject10.getJSONObject("cart2PdpParams");
                String string10 = jSONObject12 != null ? jSONObject12.getString("pdpBusinessMode") : null;
                AISkuPanelViewModel aISkuPanelViewModel3 = this.c;
                if (aISkuPanelViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                JSONObject jSONObject13 = (JSONObject) aISkuPanelViewModel3.o2().d();
                if (jSONObject13 == null || (string7 = jSONObject13.getString("currentBusinessMode")) == null || string7.length() <= 0 || string10 == null || string10.length() <= 0) {
                    zA = true;
                } else {
                    AISkuPanelViewModel aISkuPanelViewModel4 = this.c;
                    if (aISkuPanelViewModel4 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject14 = (JSONObject) aISkuPanelViewModel4.o2().d();
                    zA = kotlin.jvm.internal.i.a(jSONObject14 != null ? jSONObject14.getString("currentBusinessMode") : null, string10);
                }
                if (iIntValue > 0) {
                    AISkuPanelViewModel aISkuPanelViewModel5 = this.c;
                    if (aISkuPanelViewModel5 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (aISkuPanelViewModel5.x1(true)) {
                        AISkuPanelViewModel aISkuPanelViewModel6 = this.c;
                        if (aISkuPanelViewModel6 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        JSONObject jSONObjectW1 = aISkuPanelViewModel6.W1();
                        if (tVar.j(jSONObjectW1 != null ? jSONObjectW1.getString("bottomBarType") : null) && zA) {
                            AISkuPanelViewModel aISkuPanelViewModel7 = this.c;
                            if (aISkuPanelViewModel7 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            aISkuPanelViewModel7.G2().m(Boolean.TRUE);
                            AISkuPanelViewModel aISkuPanelViewModel8 = this.c;
                            if (aISkuPanelViewModel8 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            aISkuPanelViewModel8.H2().m(Integer.valueOf(iIntValue));
                        }
                    }
                }
            }
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        JSONArray jSONArray = jSONObject.getJSONArray("choicePdpPromotionViews");
        if (jSONArray == null || !(!jSONArray.isEmpty())) {
            AISkuPanelViewModel aISkuPanelViewModel9 = this.c;
            if (aISkuPanelViewModel9 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject jSONObject15 = (JSONObject) aISkuPanelViewModel9.o2().d();
            List<String> listB = kotlin.collections.q.b((jSONObject15 == null || (jSONObject2 = jSONObject15.getJSONObject("bottomBarExtraInfo")) == null || (jSONObject3 = jSONObject2.getJSONObject("cartLayer")) == null) ? null : jSONObject3.getString("textContent"));
            t3();
            list = listB;
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1762675948")) {
                iSurgeon2.surgeon$dispatch("-1762675948", new Object[]{this, jSONObject});
            } else if (kotlin.jvm.internal.i.a(jSONObject.get("actionType"), "async") || kotlin.jvm.internal.i.a(jSONObject.get("actionType"), "add")) {
                com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class).showChoice3ProgressDialog(getActivity());
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("choicePdpPromotionViews");
            AISkuPanelViewModel aISkuPanelViewModel10 = this.c;
            if (aISkuPanelViewModel10 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            List<String> listC = tVar.c((JSONObject) aISkuPanelViewModel10.o2().d());
            if (jSONArray2 != null) {
                arrayList = new ArrayList();
                for (Object obj : jSONArray2) {
                    JSONObject jSONObject16 = jSONObject11;
                    boolean z = obj instanceof JSONObject;
                    JSONObject jSONObject17 = z ? (JSONObject) obj : jSONObject16;
                    if (jSONObject17 == null || (string6 = jSONObject17.getString("promotionIdentity")) == null) {
                        JSONObject jSONObject18 = z ? (JSONObject) obj : jSONObject16;
                        string5 = jSONObject18 != null ? jSONObject18.getString("promotionId") : jSONObject16;
                    } else {
                        string5 = string6;
                    }
                    if (string5 != null && listC != null && listC.contains(string5)) {
                        arrayList.add(obj);
                    }
                    jSONObject11 = jSONObject16;
                }
                jSONObject4 = jSONObject11;
            } else {
                jSONObject4 = null;
                arrayList = null;
            }
            JSONArray array = JSON.parseArray(JSON.toJSONString(arrayList));
            if (array == null || !(!array.isEmpty())) {
                AISkuPanelViewModel aISkuPanelViewModel11 = this.c;
                if (aISkuPanelViewModel11 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                JSONObject jSONObject19 = (JSONObject) aISkuPanelViewModel11.o2().d();
                List<String> listB2 = kotlin.collections.q.b((jSONObject19 == null || (jSONObject5 = jSONObject19.getJSONObject("bottomBarExtraInfo")) == null || (jSONObject6 = jSONObject5.getJSONObject("cartLayer")) == null) ? null : jSONObject6.getString("textContent"));
                t3();
                list = listB2;
            } else {
                final JSONObject jSONObject20 = array.getJSONObject(0);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1430386727")) {
                    c2 = 1;
                    list2 = (List) iSurgeon3.surgeon$dispatch("1430386727", new Object[]{this, array});
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    List listI0 = kotlin.collections.y.i0(array);
                    if (listI0 != null) {
                        for (Object obj2 : listI0) {
                            if (obj2 instanceof JSONObject) {
                                JSONObject jSONObject21 = (JSONObject) obj2;
                                String string11 = jSONObject21.getString("promotionIcon");
                                String string12 = jSONObject21.getString("promotionText");
                                StringBuilder sb = new StringBuilder();
                                if (!TextUtils.isEmpty(string11)) {
                                    sb.append(string11);
                                }
                                if (!TextUtils.isEmpty(string12)) {
                                    sb.append(string12);
                                }
                                arrayList2.add(sb.toString());
                            }
                        }
                    }
                    c2 = 1;
                    List listI1 = kotlin.collections.y.i0(array);
                    if (listI1 != null) {
                        for (Object obj3 : listI1) {
                            if ((obj3 instanceof JSONObject) && (string = ((JSONObject) obj3).getString("promotionTip")) != null && string.length() > 0) {
                                arrayList2.add(string);
                            }
                        }
                    }
                    boolean zIsEmpty = arrayList2.isEmpty();
                    list2 = arrayList2;
                    if (zIsEmpty) {
                        AISkuPanelViewModel aISkuPanelViewModel12 = this.c;
                        if (aISkuPanelViewModel12 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw jSONObject4;
                        }
                        JSONObject jSONObject22 = (JSONObject) aISkuPanelViewModel12.o2().d();
                        arrayList2.add((jSONObject22 == null || (jSONObject7 = jSONObject22.getJSONObject("bottomBarExtraInfo")) == null || (jSONObject8 = jSONObject7.getJSONObject("cartLayer")) == null) ? jSONObject4 : jSONObject8.getString("textContent"));
                        list2 = arrayList2;
                    }
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1088667263")) {
                    Object[] objArr = new Object[4];
                    objArr[0] = this;
                    objArr[c2] = jSONObject20;
                    objArr[2] = array;
                    objArr[3] = jSONObject;
                    iSurgeon4.surgeon$dispatch("1088667263", objArr);
                    list = list2;
                } else {
                    AISkuCircularProgressBar aISkuCircularProgressBar = this.t;
                    if (aISkuCircularProgressBar == null) {
                        JSONObject jSONObject23 = jSONObject4;
                        kotlin.jvm.internal.i.o("circularProgressBar");
                        throw jSONObject23;
                    }
                    aISkuCircularProgressBar.setVisibility(0);
                    if (jSONObject20 == null || (string2 = jSONObject20.getString("promotionIdentity")) == null) {
                        string2 = jSONObject20 != null ? jSONObject20.getString("promotionId") : jSONObject4;
                    }
                    AISkuEdgeFrameLayout aISkuEdgeFrameLayout2 = this.r;
                    if (aISkuEdgeFrameLayout2 == null) {
                        JSONObject jSONObject24 = jSONObject4;
                        kotlin.jvm.internal.i.o("flCartContainerChoice3");
                        throw jSONObject24;
                    }
                    Object tag2 = aISkuEdgeFrameLayout2.getTag();
                    if ((tag2 != null ? tag2.toString() : jSONObject4) != null) {
                        AISkuEdgeFrameLayout aISkuEdgeFrameLayout3 = this.r;
                        if (aISkuEdgeFrameLayout3 == null) {
                            kotlin.jvm.internal.i.o("flCartContainerChoice3");
                            throw null;
                        }
                        Object tag3 = aISkuEdgeFrameLayout3.getTag();
                        if (kotlin.jvm.internal.i.a(tag3 != null ? tag3.toString() : jSONObject4, string2)) {
                            jSONObject9 = null;
                        } else {
                            List listI2 = kotlin.collections.y.i0(array);
                            if (listI2 == null) {
                                next = jSONObject4;
                                break;
                            }
                            Iterator it = listI2.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = jSONObject4;
                                    break;
                                }
                                next = it.next();
                                boolean z2 = next instanceof JSONObject;
                                JSONObject jSONObject25 = z2 ? (JSONObject) next : jSONObject4;
                                if (jSONObject25 == null || (string4 = jSONObject25.getString("promotionIdentity")) == null) {
                                    JSONObject jSONObject26 = z2 ? (JSONObject) next : jSONObject4;
                                    string3 = jSONObject26 != null ? jSONObject26.getString("promotionId") : jSONObject4;
                                } else {
                                    string3 = string4;
                                }
                                AISkuEdgeFrameLayout aISkuEdgeFrameLayout4 = this.r;
                                if (aISkuEdgeFrameLayout4 == null) {
                                    kotlin.jvm.internal.i.o("flCartContainerChoice3");
                                    throw jSONObject4;
                                }
                                tag = aISkuEdgeFrameLayout4.getTag();
                            } while (!kotlin.jvm.internal.i.a(string3, tag != null ? tag.toString() : jSONObject4));
                            if (next == null) {
                                AISkuCircularProgressBar aISkuCircularProgressBar2 = this.t;
                                if (aISkuCircularProgressBar2 == null) {
                                    JSONObject jSONObject27 = jSONObject4;
                                    kotlin.jvm.internal.i.o("circularProgressBar");
                                    throw jSONObject27;
                                }
                                aISkuCircularProgressBar2.setVisibility(8);
                                AISkuCircularProgressBar aISkuCircularProgressBar3 = this.t;
                                if (aISkuCircularProgressBar3 == null) {
                                    JSONObject jSONObject28 = jSONObject4;
                                    kotlin.jvm.internal.i.o("circularProgressBar");
                                    throw jSONObject28;
                                }
                                aISkuCircularProgressBar3.resetProgress(0);
                                TextView textView = this.y;
                                jSONObject9 = jSONObject4;
                                if (textView == null) {
                                    kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                                    throw jSONObject9;
                                }
                                textView.setText((CharSequence) jSONObject9);
                                AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout = this.w;
                                if (aISkuMinMaxWidthLinearLayout == null) {
                                    kotlin.jvm.internal.i.o("llCartTagChoice3");
                                    throw jSONObject9;
                                }
                                aISkuMinMaxWidthLinearLayout.setVisibility(4);
                                w3(jSONObject20, jSONObject, jSONObject9);
                            } else {
                                w3(next instanceof JSONObject ? (JSONObject) next : null, jSONObject, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment$updateChoiceCartProgress$1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    public static final class a implements Animation.AnimationListener {
                                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                        public final /* synthetic */ AISkuPanelFragment a;
                                        public final /* synthetic */ JSONObject b;
                                        public final /* synthetic */ JSONObject c;

                                        public a(AISkuPanelFragment aISkuPanelFragment, JSONObject jSONObject, JSONObject jSONObject2) {
                                            this.a = aISkuPanelFragment;
                                            this.b = jSONObject;
                                            this.c = jSONObject2;
                                        }

                                        @Override // android.view.animation.Animation.AnimationListener
                                        public final void onAnimationEnd(@Nullable Animation animation) {
                                            ISurgeon iSurgeon = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon, "-189040961")) {
                                                iSurgeon.surgeon$dispatch("-189040961", new Object[]{this, animation});
                                                return;
                                            }
                                            AISkuPanelFragment aISkuPanelFragment = this.a;
                                            AISkuCircularProgressBar aISkuCircularProgressBar = aISkuPanelFragment.t;
                                            if (aISkuCircularProgressBar == null) {
                                                kotlin.jvm.internal.i.o("circularProgressBar");
                                                throw null;
                                            }
                                            aISkuCircularProgressBar.setVisibility(8);
                                            AISkuCircularProgressBar aISkuCircularProgressBar2 = aISkuPanelFragment.t;
                                            if (aISkuCircularProgressBar2 == null) {
                                                kotlin.jvm.internal.i.o("circularProgressBar");
                                                throw null;
                                            }
                                            aISkuCircularProgressBar2.resetProgress(0);
                                            TextView textView = aISkuPanelFragment.y;
                                            if (textView == null) {
                                                kotlin.jvm.internal.i.o("tvFreeTextChoice3");
                                                throw null;
                                            }
                                            textView.setText((CharSequence) null);
                                            AISkuMinMaxWidthLinearLayout aISkuMinMaxWidthLinearLayout = aISkuPanelFragment.w;
                                            if (aISkuMinMaxWidthLinearLayout == null) {
                                                kotlin.jvm.internal.i.o("llCartTagChoice3");
                                                throw null;
                                            }
                                            aISkuMinMaxWidthLinearLayout.setVisibility(4);
                                            aISkuPanelFragment.w3(this.b, this.c, null);
                                        }

                                        @Override // android.view.animation.Animation.AnimationListener
                                        public final void onAnimationRepeat(@Nullable Animation animation) {
                                            ISurgeon iSurgeon = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon, "-1529750443")) {
                                                iSurgeon.surgeon$dispatch("-1529750443", new Object[]{this, animation});
                                            }
                                        }

                                        @Override // android.view.animation.Animation.AnimationListener
                                        public final void onAnimationStart(@Nullable Animation animation) {
                                            ISurgeon iSurgeon = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon, "1510430296")) {
                                                iSurgeon.surgeon$dispatch("1510430296", new Object[]{this, animation});
                                            }
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m798invoke();
                                        return kotlin.l.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m798invoke() {
                                        ISurgeon iSurgeon5 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon5, "1444275306")) {
                                            iSurgeon5.surgeon$dispatch("1444275306", new Object[]{this});
                                            return;
                                        }
                                        com.aliexpress.android.moduleaisku.ui.view.k kVar = new com.aliexpress.android.moduleaisku.ui.view.k();
                                        kVar.setAnimationListener(new a(this.this$0, jSONObject20, jSONObject));
                                        AISkuEdgeFrameLayout aISkuEdgeFrameLayout5 = this.this$0.r;
                                        if (aISkuEdgeFrameLayout5 != null) {
                                            aISkuEdgeFrameLayout5.startAnimation(kVar);
                                        } else {
                                            kotlin.jvm.internal.i.o("flCartContainerChoice3");
                                            throw null;
                                        }
                                    }
                                });
                                jSONObject9 = null;
                            }
                        }
                        aISkuEdgeFrameLayout = this.r;
                        if (aISkuEdgeFrameLayout != null) {
                            kotlin.jvm.internal.i.o("flCartContainerChoice3");
                            throw jSONObject9;
                        }
                        aISkuEdgeFrameLayout.setTag(string2);
                        list = list2;
                    } else {
                        jSONObject9 = jSONObject4;
                    }
                    w3(jSONObject20, jSONObject, jSONObject9);
                    aISkuEdgeFrameLayout = this.r;
                    if (aISkuEdgeFrameLayout != null) {
                        kotlin.jvm.internal.i.o("flCartContainerChoice3");
                        throw jSONObject9;
                    }
                    aISkuEdgeFrameLayout.setTag(string2);
                    list = list2;
                }
            }
        }
        AISkuPanelViewModel aISkuPanelViewModel13 = this.c;
        if (aISkuPanelViewModel13 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuPanelViewModel13.G3(list);
    }
}
