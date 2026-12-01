package com.aliexpress.android.aeaicart.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.config.CartFloorRegistry;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.ui.dialog.AEGCartOrderLocalizeFragment;
import com.aliexpress.android.aeaicart.ui.dialog.CartManageDialog;
import com.aliexpress.android.aeaicart.ui.widget.BagsPopupManager;
import com.aliexpress.android.aeaicart.usecase.CartCoreService;
import com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1;
import com.aliexpress.android.aeaicart.usecase.a0;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$prepareReloadState$1;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$repackageAndReload$5$1;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartAddOnTrackEventHandler;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.GlobalHouyiFragmentConfiguration;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.onboard.ui.shipto.NewUserShipToFragment;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.taobao.monitor.logger.Logger;
import dh0.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.Ref;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@GlobalHouyiFragmentConfiguration(fragmentName = "CartFragment")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/CartPageFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lcom/aliexpress/android/aeaicart/viewmodel/g;", "Leg0/d;", "Led0/b$a;", "<init>", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartPageFragment extends AEBasicFragment implements com.aliexpress.android.aeaicart.viewmodel.g, eg0.d, ed0.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public PageViewModel c;

    @Nullable
    public ANCContainerView d;

    @Nullable
    public ProgressBar e;

    @Nullable
    public View f;

    @Nullable
    public String g;
    public boolean j;

    @NotNull
    public final com.alibaba.aliexpress.android.search.core.ahe.holder.a m;

    @Nullable
    public PageViewModel$prepareReloadState$1 n;

    @NotNull
    public final com.alibaba.aliexpress.android.search.core.ahe.holder.b o;
    public boolean p;
    public boolean q;

    @Nullable
    public b r;

    @Nullable
    public View s;
    public boolean a = true;

    @NotNull
    public final kotlin.e b = kotlin.f.b(new kv1.a<CartPageFragment$cartBroadcastReceiver$2.AnonymousClass1>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$cartBroadcastReceiver$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aeaicart.ui.CartPageFragment$cartBroadcastReceiver$2$1] */
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 m105invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "756637137")) {
                return (AnonymousClass1) iSurgeon.surgeon$dispatch("756637137", new Object[]{this});
            }
            final CartPageFragment cartPageFragment = this.this$0;
            return new BroadcastReceiver() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$cartBroadcastReceiver$2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-845966633")) {
                        iSurgeon2.surgeon$dispatch("-845966633", new Object[]{this, context, intent});
                        return;
                    }
                    kotlin.jvm.internal.i.f(context, "context");
                    kotlin.jvm.internal.i.f(intent, "intent");
                    if (kotlin.jvm.internal.i.a(intent.getAction(), "app_switch_tab_broadcast_event")) {
                        String stringExtra = intent.getStringExtra("currentSelectTab");
                        cartPageFragment.a = kotlin.jvm.internal.i.a(stringExtra, "Cart");
                        CartPageFragment cartPageFragment2 = cartPageFragment;
                        if (cartPageFragment2.a) {
                            return;
                        }
                        cartPageFragment2.R2();
                        com.aliexpress.service.utils.l.a("AICART", "[cartBroadcast] switch tab away: " + stringExtra + ", cancel guide", new Object[0]);
                    }
                }
            };
        }
    });

    @NotNull
    public final Handler h = new Handler(Looper.getMainLooper());

    @NotNull
    public final com.alibaba.aliexpress.android.search.core.ahe.common.a i = new com.alibaba.aliexpress.android.search.core.ahe.common.a(this, 2);

    @NotNull
    public final HashSet<String> k = new HashSet<>(30);

    @NotNull
    public final i l = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.ui.i
        public final void onEventHandler(EventBean eventBean) {
            CartPageFragment.P2(this.a, eventBean);
        }
    };

    /* JADX WARN: Type inference failed for: r1v5, types: [com.aliexpress.android.aeaicart.ui.i] */
    public CartPageFragment() {
        Logger.setDebug(true);
        W2("init");
        this.m = new com.alibaba.aliexpress.android.search.core.ahe.holder.a(this, 1);
        this.o = new com.alibaba.aliexpress.android.search.core.ahe.holder.b(this, 1);
    }

    public static void E2(IAncItemModel iAncItemModel, CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527357029")) {
            iSurgeon.surgeon$dispatch("-527357029", new Object[]{iAncItemModel, cartPageFragment});
            return;
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "$floor");
        kotlin.jvm.internal.i.f(cartPageFragment, "this$0");
        ANCContainerView aNCContainerView = cartPageFragment.d;
        if (aNCContainerView != null) {
            aNCContainerView.scrollToFloor(iAncItemModel, 0, true);
        }
    }

    public static void F2(CartPageFragment cartPageFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339051609")) {
            iSurgeon.surgeon$dispatch("-339051609", new Object[]{cartPageFragment, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        com.aliexpress.service.utils.l.c("errorMsgNotHandled4Checkout", str, new Object[0]);
        Context context = cartPageFragment.getContext();
        if (context != null) {
            ToastUtil.b(context, 1, str);
        }
    }

    public static void G2(IAncItemModel iAncItemModel, CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2033505817")) {
            iSurgeon.surgeon$dispatch("2033505817", new Object[]{iAncItemModel, cartPageFragment});
            return;
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "$floor");
        kotlin.jvm.internal.i.f(cartPageFragment, "this$0");
        int iA = com.aliexpress.service.utils.a.a(cartPageFragment.requireContext(), 100.0f);
        ANCContainerView aNCContainerView = cartPageFragment.d;
        if (aNCContainerView != null) {
            aNCContainerView.scrollToFloor(iAncItemModel, iA, true);
        }
    }

    public static void H2(CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068838015")) {
            iSurgeon.surgeon$dispatch("-2068838015", new Object[]{cartPageFragment});
            return;
        }
        kotlin.jvm.internal.i.f(cartPageFragment, "this$0");
        ANCContainerView aNCContainerView = cartPageFragment.d;
        if (aNCContainerView != null) {
            ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
        }
    }

    public static void I2(CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811451520")) {
            iSurgeon.surgeon$dispatch("-811451520", new Object[]{cartPageFragment});
            return;
        }
        PageViewModel pageViewModel = cartPageFragment.c;
        if (pageViewModel == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        List list = (List) pageViewModel.L().d();
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof com.aliexpress.android.aeaicart.viewmodel.floor.f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.aliexpress.android.aeaicart.viewmodel.floor.f) it.next()).f1();
        }
        PageViewModel pageViewModel2 = cartPageFragment.c;
        if (pageViewModel2 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel2.L().m(list);
    }

    public static WindowInsetsCompat J2(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236596505")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-1236596505", new Object[]{view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "view");
        o1.b bVarF = windowInsetsCompat.a.f(1);
        kotlin.jvm.internal.i.e(bVarF, "windowInsets.getInsets(W…Compat.Type.statusBars())");
        view.setPadding(view.getPaddingLeft(), bVarF.b, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    public static void K2(CartPageFragment$showGuideStep$2 cartPageFragment$showGuideStep$2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594068688")) {
            iSurgeon.surgeon$dispatch("1594068688", new Object[]{cartPageFragment$showGuideStep$2, view});
        } else {
            cartPageFragment$showGuideStep$2.invoke();
        }
    }

    public static void L2(CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121165008")) {
            iSurgeon.surgeon$dispatch("2121165008", new Object[]{cartPageFragment});
        } else {
            cartPageFragment.S2();
        }
    }

    public static void M2(CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194966343")) {
            iSurgeon.surgeon$dispatch("-194966343", new Object[]{cartPageFragment});
            return;
        }
        kotlin.jvm.internal.i.f(cartPageFragment, "this$0");
        cartPageFragment.S2();
        if (cartPageFragment.f != null) {
            Handler handler = cartPageFragment.h;
            com.alibaba.aliexpress.android.search.core.ahe.common.a aVar = cartPageFragment.i;
            handler.removeCallbacks(aVar);
            handler.postDelayed(aVar, fu.a.a.c());
        }
    }

    public static void N2(CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329049592")) {
            iSurgeon.surgeon$dispatch("-329049592", new Object[]{cartPageFragment});
            return;
        }
        kotlin.jvm.internal.i.f(cartPageFragment, "this$0");
        PageViewModel pageViewModel = cartPageFragment.c;
        if (pageViewModel != null) {
            pageViewModel.B().y(null);
        } else {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
    }

    public static void O2(CartPageFragment cartPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047892626")) {
            iSurgeon.surgeon$dispatch("1047892626", new Object[]{cartPageFragment});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1956819078")) {
            iSurgeon2.surgeon$dispatch("1956819078", new Object[]{cartPageFragment});
            return;
        }
        cartPageFragment.W2("simpleCartClose");
        cartPageFragment.h.removeCallbacks(cartPageFragment.i);
        cartPageFragment.getWhiteScreenRecorder().k("simpleCartStatus", "hide");
        View view = cartPageFragment.f;
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        cartPageFragment.f = null;
    }

    public static void P2(CartPageFragment cartPageFragment, EventBean eventBean) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569283967")) {
            iSurgeon.surgeon$dispatch("569283967", new Object[]{cartPageFragment, eventBean});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1210543282")) {
            iSurgeon2.surgeon$dispatch("1210543282", new Object[]{cartPageFragment, eventBean});
            return;
        }
        if (eventBean != null && kotlin.jvm.internal.i.a(eventBean.getEventName(), AHECartAddOnTrackEventHandler.ADD_ON_JS_TRACK_EVENT_NAME) && eventBean.getEventId() == 2) {
            Object obj = eventBean.object;
            AHECartAddOnTrackEventHandler.b bVar = obj instanceof AHECartAddOnTrackEventHandler.b ? (AHECartAddOnTrackEventHandler.b) obj : null;
            if (bVar == null) {
                return;
            }
            PageViewModel pageViewModel = cartPageFragment.c;
            if (pageViewModel == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            Object obj2 = pageViewModel.B().i().get("filter_type");
            String str = obj2 instanceof String ? (String) obj2 : null;
            JSONObject jSONObjectA = bVar.a();
            if (jSONObjectA != null) {
                jSONObjectA.put("spmc", "addon_cart_bundle");
                jSONObjectA.put("filter_type", str);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObjectA2 = bVar.a();
            if (jSONObjectA2 != null) {
                for (Map.Entry entry : jSONObjectA2.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    kotlin.jvm.internal.i.e(str2, "key");
                    if (value == null || (string = value.toString()) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put(str2, string);
                }
            }
            AHECartAddOnTrackEventHandler.c cVarC = bVar.c();
            if (!(cVarC instanceof AHECartAddOnTrackEventHandler.c.C0034c)) {
                if (cVarC instanceof AHECartAddOnTrackEventHandler.c.a) {
                    wu.d.j(wu.d.a, cartPageFragment, bVar.b(), linkedHashMap, null, 24);
                    return;
                } else {
                    if (cVarC instanceof AHECartAddOnTrackEventHandler.c.b) {
                        wu.d.f(wu.d.a, cartPageFragment, bVar.b(), linkedHashMap);
                        return;
                    }
                    return;
                }
            }
            String str3 = (String) linkedHashMap.get("uniqueExposureKey");
            if (str3 == null || w.E(str3)) {
                wu.d.h(wu.d.a, cartPageFragment, bVar.b(), linkedHashMap, null, 24);
                return;
            }
            HashSet<String> hashSet = cartPageFragment.k;
            if (hashSet.contains(str3)) {
                return;
            }
            hashSet.add(str3);
            wu.d.h(wu.d.a, cartPageFragment, bVar.b(), linkedHashMap, null, 24);
        }
    }

    public static void Q2(CartPageFragment cartPageFragment, Context context, RecyclerView recyclerView, JSONArray jSONArray, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367243895")) {
            iSurgeon.surgeon$dispatch("1367243895", new Object[]{cartPageFragment, context, recyclerView, jSONArray, Integer.valueOf(i)});
        } else {
            BagsPopupManager.a.h();
            cartPageFragment.V2(context, recyclerView, jSONArray, i + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.aeaicart.ui.CartPageFragment$showSimpleCartView$view$1] */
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
    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void C() {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071153109")) {
            iSurgeon.surgeon$dispatch("-1071153109", new Object[]{this});
            return;
        }
        if (this.f == null && (context = getContext()) != null) {
            W2("simpleCartOpen");
            getWhiteScreenRecorder().k("simpleCartStatus", "renderStart");
            Bundle arguments = getArguments();
            View viewB = su.d.a.b(context, kotlin.jvm.internal.i.a(arguments != null ? arguments.getString("from") : null, "tab"), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showSimpleCartView$view$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m110invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m110invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "518170857")) {
                        iSurgeon2.surgeon$dispatch("518170857", new Object[]{this});
                    } else {
                        this.this$0.getWhiteScreenRecorder().k("simpleCartStatus", "renderEnd");
                    }
                }
            });
            SwipeRefreshLayout swipeRefreshLayout = this.d;
            ViewParent parent = swipeRefreshLayout != null ? swipeRefreshLayout.getParent() : null;
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout != null) {
                frameLayout.addView(viewB);
            }
            this.f = viewB;
            Handler handler = this.h;
            com.alibaba.aliexpress.android.search.core.ahe.common.a aVar = this.i;
            handler.removeCallbacks(aVar);
            handler.postDelayed(aVar, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void I0(@NotNull final IAncItemModel iAncItemModel, boolean z) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900841359")) {
            iSurgeon.surgeon$dispatch("-1900841359", new Object[]{this, iAncItemModel, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "floor");
        if (z) {
            SwipeRefreshLayout swipeRefreshLayout = this.d;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.post(new f(iAncItemModel, this, i));
                return;
            }
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.d;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.postDelayed(new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.g
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            CartPageFragment.E2((IAncItemModel) iAncItemModel, (CartPageFragment) this);
                            break;
                        case 1:
                            ((sk1.b) ((Map.Entry) iAncItemModel).getKey()).handle((sk1.a) this);
                            break;
                        case 2:
                            d51.c.b((Context) iAncItemModel, (Ref.ObjectRef) this);
                            break;
                        default:
                            NewUserShipToFragment newUserShipToFragment = ((NewUserShipToFragment.a) iAncItemModel).a;
                            if (newUserShipToFragment.isAlive() && newUserShipToFragment.isAdded()) {
                                String strG = tg0.e.q().g();
                                String str = (String) this;
                                if (!str.equals(strG) && !TextUtils.isEmpty(str)) {
                                    newUserShipToFragment.Q2(str);
                                    aj1.j.c(newUserShipToFragment.getPage(), "country_ip_select", newUserShipToFragment.getKvMap());
                                    break;
                                }
                            }
                            break;
                    }
                }
            }, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aeaicart.ui.CartPageFragment$showSplitOrderDialog$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void K1(@NotNull Bundle bundle) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414284466")) {
            iSurgeon.surgeon$dispatch("-414284466", new Object[]{this, bundle});
            return;
        }
        AEGCartOrderLocalizeFragment aEGCartOrderLocalizeFragmentA = AEGCartOrderLocalizeFragment.p.a(bundle);
        aEGCartOrderLocalizeFragmentA.H2(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showSplitOrderDialog$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str) {
                PageConfig.PriceLogInfo priceLogInfo;
                JSONObject cartPriceInfo;
                Object obj;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1940369073")) {
                    iSurgeon2.surgeon$dispatch("1940369073", new Object[]{this, str});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "selectedCartIds");
                CartPageFragment cartPageFragment = this.this$0;
                kotlin.l lVar = null;
                try {
                    List listM = w.M(str, new String[]{","}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listM) {
                        if (!w.E((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    Pair pair = new Pair("sku_count_num", String.valueOf(arrayList.size()));
                    try {
                        obj = Result.constructor-impl(String.valueOf(v.a.a()));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = InitSecurityBridge.BLANK_STRING;
                    }
                    LinkedHashMap linkedHashMapK = i0.k(new Pair[]{pair, new Pair("deviceLevel", obj)});
                    wu.d dVar = wu.d.a;
                    PageViewModel pageViewModel = cartPageFragment.c;
                    if (pageViewModel == null) {
                        kotlin.jvm.internal.i.o("pageViewModel");
                        throw null;
                    }
                    wu.d.j(dVar, pageViewModel.B().h(), "Click_split_checkout", linkedHashMapK, null, 24);
                    Result.constructor-impl(kotlin.l.a);
                    CartPageFragment cartPageFragment2 = this.this$0;
                    Bundle bundle2 = new Bundle();
                    CartPageFragment cartPageFragment3 = this.this$0;
                    bundle2.putString("shopcartIds", str);
                    bundle2.putBoolean("hasSplitOrder", true);
                    bundle2.putString("pageFrom", "cart");
                    bundle2.putString("enablePreloadFromCart", "false");
                    try {
                        PageViewModel pageViewModel2 = cartPageFragment3.c;
                        if (pageViewModel2 == null) {
                            kotlin.jvm.internal.i.o("pageViewModel");
                            throw null;
                        }
                        PageConfig pageConfigG = pageViewModel2.B().g();
                        if (pageConfigG != null && (priceLogInfo = pageConfigG.getPriceLogInfo()) != null && (cartPriceInfo = priceLogInfo.getCartPriceInfo()) != null) {
                            bundle2.putString("lastPagePriceInfo", cartPriceInfo.toJSONString());
                            lVar = kotlin.l.a;
                        }
                        Result.constructor-impl(lVar);
                        bundle2.putString("lastPageLogisticsInfo", "{\"fromPage\":\"cart\"}");
                        cartPageFragment2.t(bundle2);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
        });
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        aEGCartOrderLocalizeFragmentA.show(supportFragmentManager, "AEGShopCartLocalizeFragment");
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void L1() {
        IGalaxyComponent data;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436181956")) {
            iSurgeon.surgeon$dispatch("1436181956", new Object[]{this});
            return;
        }
        if (!this.j) {
            getWhiteScreenRecorder().k("renderStatus", "renderEnd");
        }
        if (!this.j) {
            this.j = true;
            try {
                PageViewModel pageViewModel = this.c;
                if (pageViewModel == null) {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
                EmptyList emptyList = (List) pageViewModel.L().d();
                if (emptyList == null) {
                    emptyList = EmptyList.INSTANCE;
                }
                List<IAncItemModel> list = (Iterable) emptyList;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (IAncItemModel iAncItemModel : list) {
                        com.aliexpress.android.aeaicart.viewmodel.a aVar = iAncItemModel instanceof com.aliexpress.android.aeaicart.viewmodel.a ? (com.aliexpress.android.aeaicart.viewmodel.a) iAncItemModel : null;
                        if (kotlin.jvm.internal.i.a((aVar == null || (data = aVar.getData()) == null) ? null : data.getCompName(), "app_cart_empty_component_ahe")) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    getWhiteScreenRecorder().g(1, (String) null);
                } else if (emptyList.size() <= 10) {
                    getWhiteScreenRecorder().g(2, (String) null);
                }
                getWhiteScreenRecorder().k("floorCount", String.valueOf(emptyList.size()));
                getWhiteScreenRecorder().k("isEmptyCart", z ? "true" : "false");
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        Handler handler = this.h;
        com.alibaba.aliexpress.android.search.core.ahe.holder.a aVar2 = this.m;
        handler.removeCallbacks(aVar2);
        handler.postDelayed(aVar2, 2000L);
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void N(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430836634")) {
            iSurgeon.surgeon$dispatch("1430836634", new Object[]{this, str});
            return;
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(Nav.d(requireContext()).z(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("AICART", i.a.a(th2, new StringBuilder("[executeGrowthCommand] failed: ")), new Object[0]);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void R(@NotNull String str, @NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347058968")) {
            iSurgeon.surgeon$dispatch("-347058968", new Object[]{this, str, 1000L, aVar});
        } else {
            com.aliexpress.android.aeaicart.viewmodel.g.a.a(this, str, aVar);
        }
    }

    public final void R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235145609")) {
            iSurgeon.surgeon$dispatch("1235145609", new Object[]{this});
            return;
        }
        if (this.p) {
            b bVar = this.r;
            if (bVar != null) {
                this.h.removeCallbacks(bVar);
            }
            BagsPopupManager.a.h();
            T2();
            this.p = false;
            com.aliexpress.service.utils.l.a("AICART", "[cancelGuide] guide cancelled", new Object[0]);
        }
    }

    public final void S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955243779")) {
            iSurgeon.surgeon$dispatch("955243779", new Object[]{this});
            return;
        }
        PageViewModel$prepareReloadState$1 pageViewModel$prepareReloadState$1 = this.n;
        if (pageViewModel$prepareReloadState$1 == null) {
            return;
        }
        this.n = null;
        this.h.removeCallbacks(this.o);
        pageViewModel$prepareReloadState$1.invoke();
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418505463")) {
            iSurgeon.surgeon$dispatch("-418505463", new Object[]{this});
            return;
        }
        View view = this.s;
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
        this.s = null;
    }

    public final void U2(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311177525")) {
            iSurgeon.surgeon$dispatch("-311177525", new Object[]{this, intent});
            return;
        }
        if (intent == null || (intent.getFlags() & 131072) == 0) {
            return;
        }
        PageViewModel pageViewModel = this.c;
        if (pageViewModel == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel.B().r(null);
        PageViewModel pageViewModel2 = this.c;
        if (pageViewModel2 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel2.B().A(CartScene.Default.INSTANCE);
        PageViewModel pageViewModel3 = this.c;
        if (pageViewModel3 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel3.B().c().a("reload", h0.b(new Pair("trigger", "firstRender")));
        try {
            ke.i.t(getPage(), "Page_Cart_NewIntent", new LinkedHashMap());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        try {
            ke.i.K("Page_Cart");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void V1(@NotNull JSONObject jSONObject, @NotNull PageViewModel$repackageAndReload$5$1 pageViewModel$repackageAndReload$5$1) {
        Object obj;
        kotlin.l lVar;
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429311712")) {
            iSurgeon.surgeon$dispatch("-1429311712", new Object[]{this, jSONObject, pageViewModel$repackageAndReload$5$1});
            return;
        }
        if (isHidden() || !isAdded() || getActivity() == null) {
            com.aliexpress.service.utils.l.a("CartManageDialog", "showCartManageDialog: fragment inactive don't show", new Object[0]);
            return;
        }
        try {
            CartManageDialog cartManageDialogA = CartManageDialog.t.a(jSONObject);
            cartManageDialogA.L2(new k(pageViewModel$repackageAndReload$5$1));
            cartManageDialogA.M2(new h(this));
            FragmentActivity activity = getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                lVar = null;
            } else {
                cartManageDialogA.show(supportFragmentManager, "cartM");
                lVar = kotlin.l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("CartManageDialog", i.a.a(th2, new StringBuilder("showCartManageDialog: ")), new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Code duplicated, block: B:54:0x013b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.aliexpress.android.aeaicart.ui.b, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$1] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$3] */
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
    public final void V2(final Context context, final RecyclerView recyclerView, final JSONArray jSONArray, final int i) {
        View view;
        View rootView;
        View viewFindViewById;
        final ?? r0;
        kv1.a<kotlin.l> aVar;
        ISurgeon iSurgeon;
        SwipeRefreshLayout swipeRefreshLayout;
        ViewParent parent;
        FrameLayout frameLayout;
        BagsPopupManager bagsPopupManager;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1264002929")) {
            iSurgeon2.surgeon$dispatch("1264002929", new Object[]{this, context, recyclerView, jSONArray, Integer.valueOf(i)});
            return;
        }
        b bVar = this.r;
        Handler handler = this.h;
        if (bVar != null) {
            handler.removeCallbacks(bVar);
        }
        if (i >= jSONArray.size()) {
            BagsPopupManager.a.k(context);
            this.p = false;
            T2();
            com.aliexpress.service.utils.l.a("AICART", "[showGuideStep] all steps done, marked", new Object[0]);
            return;
        }
        JSONObject jSONObject = jSONArray.getJSONObject(i);
        if (jSONObject == null) {
            V2(context, recyclerView, jSONArray, i + 1);
            return;
        }
        String string = jSONObject.getString("type");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "365512613")) {
            if (!string.equals("BUSINESS_CART") || (rootView = recyclerView.getRootView()) == null) {
                view = null;
            } else {
                viewFindViewById = rootView.findViewById(2131363890);
            }
            if (view == null) {
                com.aliexpress.service.utils.l.a("AICART", android.taobao.windvane.extra.uc.i.b("[showGuideStep] targetView not found for type=", string, ", skip step"), new Object[0]);
                V2(context, recyclerView, jSONArray, i + 1);
                return;
            }
            r0 = new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.b
                @Override // java.lang.Runnable
                public final void run() {
                    CartPageFragment.Q2(this.a, context, recyclerView, jSONArray, i);
                }
            };
            this.r = r0;
            aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m106invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m106invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1223282322")) {
                        iSurgeon4.surgeon$dispatch("1223282322", new Object[]{this});
                        return;
                    }
                    CartPageFragment cartPageFragment = this.this$0;
                    b bVar2 = cartPageFragment.r;
                    if (bVar2 != null) {
                        cartPageFragment.h.removeCallbacks(bVar2);
                    }
                    r0.run();
                }
            };
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1635808405")) {
                iSurgeon.surgeon$dispatch("-1635808405", new Object[]{this, aVar});
            } else if (this.s == null) {
                swipeRefreshLayout = this.d;
                if (swipeRefreshLayout != null) {
                    parent = swipeRefreshLayout.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof FrameLayout) {
                    frameLayout = (FrameLayout) parent;
                } else {
                    frameLayout = null;
                }
                if (frameLayout != null) {
                    View view2 = new View(frameLayout.getContext());
                    view2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    view2.setBackgroundColor(1711276032);
                    view2.setOnClickListener(new av0.c(aVar, 2));
                    frameLayout.addView(view2);
                    this.s = view2;
                }
            }
            bagsPopupManager = BagsPopupManager.a;
            if (bagsPopupManager.g(context, null, jSONObject, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m107invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m107invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1354357110")) {
                        iSurgeon4.surgeon$dispatch("1354357110", new Object[]{this});
                        return;
                    }
                    CartPageFragment cartPageFragment = this.this$0;
                    b bVar2 = cartPageFragment.r;
                    if (bVar2 != null) {
                        cartPageFragment.h.removeCallbacks(bVar2);
                    }
                    BagsPopupManager bagsPopupManager2 = BagsPopupManager.a;
                    bagsPopupManager2.h();
                    bagsPopupManager2.k(context);
                    CartPageFragment cartPageFragment2 = this.this$0;
                    cartPageFragment2.p = false;
                    cartPageFragment2.T2();
                    com.aliexpress.service.utils.l.a("AICART", "[showGuideStep] skipped at step=" + i, new Object[0]);
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m108invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m108invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1483439829")) {
                        iSurgeon4.surgeon$dispatch("1483439829", new Object[]{this});
                        return;
                    }
                    CartPageFragment cartPageFragment = this.this$0;
                    b bVar2 = cartPageFragment.r;
                    if (bVar2 != null) {
                        cartPageFragment.h.removeCallbacks(bVar2);
                    }
                    r0.run();
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m109invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m109invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1612522548")) {
                        iSurgeon4.surgeon$dispatch("1612522548", new Object[]{this});
                        return;
                    }
                    CartPageFragment cartPageFragment = this.this$0;
                    b bVar2 = cartPageFragment.r;
                    if (bVar2 != null) {
                        cartPageFragment.h.removeCallbacks(bVar2);
                    }
                    BagsPopupManager bagsPopupManager2 = BagsPopupManager.a;
                    bagsPopupManager2.h();
                    this.this$0.T2();
                    bagsPopupManager2.k(context);
                    this.this$0.p = false;
                    com.aliexpress.service.utils.l.a("AICART", com.alibaba.fastjson.serializer.b.c(i, ", guide marked done", new StringBuilder("[showGuideStep] item clicked at step=")), new Object[0]);
                }
            }) != null) {
                V2(context, recyclerView, jSONArray, i + 1);
            } else {
                bagsPopupManager.o(view, jSONObject, null);
                handler.postDelayed(r0, 8000L);
            }
        }
        viewFindViewById = (View) iSurgeon3.surgeon$dispatch("365512613", new Object[]{this, recyclerView, string});
        view = viewFindViewById;
        if (view == null) {
            com.aliexpress.service.utils.l.a("AICART", android.taobao.windvane.extra.uc.i.b("[showGuideStep] targetView not found for type=", string, ", skip step"), new Object[0]);
            V2(context, recyclerView, jSONArray, i + 1);
            return;
        }
        r0 = new Runnable() { // from class: com.aliexpress.android.aeaicart.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                CartPageFragment.Q2(this.a, context, recyclerView, jSONArray, i);
            }
        };
        this.r = r0;
        aVar = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m106invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m106invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1223282322")) {
                    iSurgeon4.surgeon$dispatch("1223282322", new Object[]{this});
                    return;
                }
                CartPageFragment cartPageFragment = this.this$0;
                b bVar2 = cartPageFragment.r;
                if (bVar2 != null) {
                    cartPageFragment.h.removeCallbacks(bVar2);
                }
                r0.run();
            }
        };
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1635808405")) {
            iSurgeon.surgeon$dispatch("-1635808405", new Object[]{this, aVar});
        } else if (this.s == null) {
            swipeRefreshLayout = this.d;
            if (swipeRefreshLayout != null) {
                parent = swipeRefreshLayout.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof FrameLayout) {
                frameLayout = (FrameLayout) parent;
            } else {
                frameLayout = null;
            }
            if (frameLayout != null) {
                View view3 = new View(frameLayout.getContext());
                view3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                view3.setBackgroundColor(1711276032);
                view3.setOnClickListener(new av0.c(aVar, 2));
                frameLayout.addView(view3);
                this.s = view3;
            }
        }
        bagsPopupManager = BagsPopupManager.a;
        if (bagsPopupManager.g(context, null, jSONObject, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m107invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m107invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1354357110")) {
                    iSurgeon4.surgeon$dispatch("1354357110", new Object[]{this});
                    return;
                }
                CartPageFragment cartPageFragment = this.this$0;
                b bVar2 = cartPageFragment.r;
                if (bVar2 != null) {
                    cartPageFragment.h.removeCallbacks(bVar2);
                }
                BagsPopupManager bagsPopupManager2 = BagsPopupManager.a;
                bagsPopupManager2.h();
                bagsPopupManager2.k(context);
                CartPageFragment cartPageFragment2 = this.this$0;
                cartPageFragment2.p = false;
                cartPageFragment2.T2();
                com.aliexpress.service.utils.l.a("AICART", "[showGuideStep] skipped at step=" + i, new Object[0]);
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m108invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m108invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1483439829")) {
                    iSurgeon4.surgeon$dispatch("1483439829", new Object[]{this});
                    return;
                }
                CartPageFragment cartPageFragment = this.this$0;
                b bVar2 = cartPageFragment.r;
                if (bVar2 != null) {
                    cartPageFragment.h.removeCallbacks(bVar2);
                }
                r0.run();
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.CartPageFragment$showGuideStep$bubbleView$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m109invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m109invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1612522548")) {
                    iSurgeon4.surgeon$dispatch("1612522548", new Object[]{this});
                    return;
                }
                CartPageFragment cartPageFragment = this.this$0;
                b bVar2 = cartPageFragment.r;
                if (bVar2 != null) {
                    cartPageFragment.h.removeCallbacks(bVar2);
                }
                BagsPopupManager bagsPopupManager2 = BagsPopupManager.a;
                bagsPopupManager2.h();
                this.this$0.T2();
                bagsPopupManager2.k(context);
                this.this$0.p = false;
                com.aliexpress.service.utils.l.a("AICART", com.alibaba.fastjson.serializer.b.c(i, ", guide marked done", new StringBuilder("[showGuideStep] item clicked at step=")), new Object[0]);
            }
        }) != null) {
            V2(context, recyclerView, jSONArray, i + 1);
        } else {
            bagsPopupManager.o(view, jSONObject, null);
            handler.postDelayed(r0, 8000L);
        }
    }

    public final void W2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887825494")) {
            iSurgeon.surgeon$dispatch("887825494", new Object[]{this, str});
            return;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("stage=", str, ", timestamp=");
        sbA.append(System.currentTimeMillis());
        com.aliexpress.service.utils.l.a("CartAPMTest", sbA.toString(), new Object[0]);
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void d0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070087414")) {
            iSurgeon.surgeon$dispatch("-2070087414", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ProgressBar progressBar = this.e;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(z ? 0 : 8);
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void g2(@NotNull JSONArray jSONArray) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945406620")) {
            iSurgeon.surgeon$dispatch("-1945406620", new Object[]{this, jSONArray});
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (!this.a) {
            com.aliexpress.service.utils.l.a("AICART", "[showInitGuide] not in cart tab, skip", new Object[0]);
            return;
        }
        if (this.q || BagsPopupManager.a.j(context)) {
            com.aliexpress.service.utils.l.a("AICART", "[showInitGuide] guide already shown, skip", new Object[0]);
            return;
        }
        if (this.p) {
            com.aliexpress.service.utils.l.a("AICART", "[showInitGuide] guide already running, skip", new Object[0]);
            return;
        }
        ANCContainerView aNCContainerView = this.d;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        this.q = true;
        this.p = true;
        V2(context, recyclerView, jSONArray, 0);
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        String cartLinesInfo;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328705113")) {
            return (Map) iSurgeon.surgeon$dispatch("1328705113", new Object[]{this});
        }
        Map<String, String> kvMap = super.getKvMap();
        try {
            PageViewModel pageViewModel = this.c;
            if (pageViewModel == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            PageConfig pageConfigG = pageViewModel.B().g();
            if (pageConfigG == null || (cartLinesInfo = pageConfigG.getCartLinesInfo()) == null) {
                cartLinesInfo = "0";
            }
            kotlin.jvm.internal.i.e(kvMap, "map");
            kvMap.put("sku_num", cartLinesInfo);
            PageViewModel pageViewModel2 = this.c;
            if (pageViewModel2 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            String strD = pageViewModel2.B().d();
            if (strD != null && strD.length() != 0) {
                z = true;
            }
            kvMap.put("tab_status", z ? "true" : "false");
            wu.d dVar = wu.d.a;
            String strC = dVar.c(this);
            if (strC != null) {
                kvMap.put("cart_trace_id", strC);
            }
            kvMap.put("is_search_result", dVar.e(this) ? "true" : "false");
            Result.constructor-impl(kotlin.l.a);
            kotlin.jvm.internal.i.e(kvMap, "map");
            return kvMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1833100262") ? (String) iSurgeon.surgeon$dispatch("-1833100262", new Object[]{this}) : "Cart";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1839458690") ? (String) iSurgeon.surgeon$dispatch("-1839458690", new Object[]{this}) : "cart";
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void k0(@NotNull CheckoutUseCase$handleCheckout$1 checkoutUseCase$handleCheckout$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541617562")) {
            iSurgeon.surgeon$dispatch("-1541617562", new Object[]{this, checkoutUseCase$handleCheckout$1});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("scene", "cart_buy_now");
            map.put("source", "Cart");
            map.put(PhotoPickerActivity.BIZ_CODE, "order");
            bg0.a.c(getActivity(), map, new l(checkoutUseCase$handleCheckout$1));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "720063098")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("720063098", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View view;
        Map mapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485690068")) {
            return (View) iSurgeon.surgeon$dispatch("1485690068", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        com.aliexpress.service.utils.l.a("AICART", "[onCreateView] start", new Object[0]);
        W2("onCreateView");
        getWhiteScreenRecorder().k("renderStatus", "renderStart");
        ed0.b.a.g(this, this);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-820187225")) {
            view = (FrameLayout) iSurgeon2.surgeon$dispatch("-820187225", new Object[]{this, contextRequireContext});
        } else {
            FrameLayout frameLayout = new FrameLayout(contextRequireContext);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(-1);
            c cVar = new c();
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(frameLayout, cVar);
            ?? aNCContainerView = new ANCContainerView(contextRequireContext);
            aNCContainerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(aNCContainerView);
            this.d = aNCContainerView;
            ProgressBar progressBar = new ProgressBar(contextRequireContext);
            progressBar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            progressBar.setVisibility(8);
            frameLayout.addView(progressBar);
            this.e = progressBar;
            view = frameLayout;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "204451385")) {
                mapE = (Map) iSurgeon3.surgeon$dispatch("204451385", new Object[]{this, arguments});
            } else {
                Set<String> setKeySet = arguments.keySet();
                kotlin.jvm.internal.i.e(setKeySet, "keySet()");
                int iA = h0.a(s.m(setKeySet));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Object obj : setKeySet) {
                    linkedHashMap.put(obj, arguments.get((String) obj));
                }
                mapE = linkedHashMap;
            }
            if (mapE == null) {
                mapE = i0.e();
            }
        } else {
            mapE = i0.e();
        }
        PageViewModel pageViewModel = new PageViewModel(this, mapE);
        this.c = pageViewModel;
        pageViewModel.B().w(this);
        PageViewModel pageViewModel2 = this.c;
        if (pageViewModel2 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        boolean zA = kotlin.jvm.internal.i.a(pageViewModel2.B().l(), CartScene.Search.INSTANCE);
        wu.d dVar = wu.d.a;
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext2, "requireContext()");
        dVar.d(this, contextRequireContext2, zA);
        if (zA) {
            PageViewModel pageViewModel3 = this.c;
            if (pageViewModel3 == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            Map<String, Object> mapI = pageViewModel3.B().i();
            Object obj2 = mapI != null ? mapI.get("searchKeywords") : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str != null && str.length() != 0) {
                com.aliexpress.android.aeaicart.repo.repository.a.a.o(str);
                this.g = str;
            }
        }
        com.aliexpress.service.utils.l.a("AICART", "[onCreateView] PageViewModel created", new Object[0]);
        PageViewModel pageViewModel4 = this.c;
        if (pageViewModel4 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        ANCContainerView aNCContainerView2 = this.d;
        kotlin.jvm.internal.i.c(aNCContainerView2);
        pageViewModel4.G(aNCContainerView2);
        com.aliexpress.service.utils.l.a("AICART", "[onCreateView] initAHE done", new Object[0]);
        ANCContainerView aNCContainerView3 = this.d;
        kotlin.jvm.internal.i.c(aNCContainerView3);
        RecyclerView recyclerView = aNCContainerView3.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        }
        ANCContainerView aNCContainerView4 = this.d;
        kotlin.jvm.internal.i.c(aNCContainerView4);
        RecyclerView recyclerView2 = aNCContainerView4.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setItemViewCacheSize(12);
        }
        ANCContainerView aNCContainerView5 = this.d;
        kotlin.jvm.internal.i.c(aNCContainerView5);
        PageViewModel pageViewModel5 = this.c;
        if (pageViewModel5 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        aNCContainerView5.setViewModel(pageViewModel5);
        ANCContainerView aNCContainerView6 = this.d;
        kotlin.jvm.internal.i.c(aNCContainerView6);
        aNCContainerView6.bindObserver(getViewLifecycleOwner().getLifecycle());
        Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
        PageViewModel pageViewModel6 = this.c;
        if (pageViewModel6 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        lifecycle.a(pageViewModel6);
        CartFloorRegistry cartFloorRegistry = CartFloorRegistry.a;
        ANCContainerView aNCContainerView7 = this.d;
        kotlin.jvm.internal.i.c(aNCContainerView7);
        cartFloorRegistry.b(aNCContainerView7.getAdapterHelper());
        PageViewModel pageViewModel7 = this.c;
        if (pageViewModel7 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel7.x().f(getViewLifecycleOwner(), new j(this, 0));
        EventCenter.b().e(this.l, new EventType[]{EventType.build(AHECartAddOnTrackEventHandler.ADD_ON_JS_TRACK_EVENT_NAME, 2)});
        com.aliexpress.service.utils.l.a("AICART", "[onCreateView] posting firstRender RELOAD", new Object[0]);
        PageViewModel pageViewModel8 = this.c;
        if (pageViewModel8 == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel8.B().c().a("reload", h0.b(new Pair("trigger", "firstRender")));
        l2.a aVarB = l2.a.b(com.aidc.immortal.a.a);
        ISurgeon iSurgeon4 = $surgeonFlag;
        aVarB.c(InstrumentAPI.support(iSurgeon4, "-96141975") ? (CartPageFragment$cartBroadcastReceiver$2.AnonymousClass1) iSurgeon4.surgeon$dispatch("-96141975", new Object[]{this}) : (CartPageFragment$cartBroadcastReceiver$2.AnonymousClass1) this.b.getValue(), new IntentFilter("app_switch_tab_broadcast_event"));
        return view;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808057461")) {
            iSurgeon.surgeon$dispatch("-1808057461", new Object[]{this});
            return;
        }
        super.onDestroyView();
        if (this.g != null) {
            com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
            if (kotlin.jvm.internal.i.a(aVar.l(), this.g)) {
                aVar.q();
            }
        }
        ed0.b.a.i(this);
        EventCenter.b().f(this.l);
        try {
            l2.a aVarB = l2.a.b(com.aidc.immortal.a.a);
            ISurgeon iSurgeon2 = $surgeonFlag;
            aVarB.e(InstrumentAPI.support(iSurgeon2, "-96141975") ? (CartPageFragment$cartBroadcastReceiver$2.AnonymousClass1) iSurgeon2.surgeon$dispatch("-96141975", new Object[]{this}) : (CartPageFragment$cartBroadcastReceiver$2.AnonymousClass1) this.b.getValue());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        R2();
        this.h.removeCallbacks(this.i);
        this.f = null;
    }

    public final void onHiddenChanged(boolean z) {
        PageViewModel pageViewModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40326228")) {
            iSurgeon.surgeon$dispatch("40326228", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super/*tf0.b*/.onHiddenChanged(z);
        if (z || (pageViewModel = this.c) == null) {
            return;
        }
        if (pageViewModel == null) {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
        pageViewModel.q();
        PageViewModel pageViewModel2 = this.c;
        if (pageViewModel2 != null) {
            pageViewModel2.t();
        } else {
            kotlin.jvm.internal.i.o("pageViewModel");
            throw null;
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1130515667")) {
            iSurgeon.surgeon$dispatch("1130515667", new Object[]{this});
            return;
        }
        super.onResume();
        PageViewModel pageViewModel = this.c;
        if (pageViewModel != null) {
            if (pageViewModel == null) {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
            pageViewModel.q();
            PageViewModel pageViewModel2 = this.c;
            if (pageViewModel2 != null) {
                pageViewModel2.t();
            } else {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
        }
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233277026")) {
            iSurgeon.surgeon$dispatch("-1233277026", new Object[]{this});
            return;
        }
        super.onStop();
        PageViewModel pageViewModel = this.c;
        if (pageViewModel != null) {
            CartCoreService cartCoreService = CartCoreService.a;
            if (pageViewModel != null) {
                cartCoreService.k(pageViewModel.B().l());
            } else {
                kotlin.jvm.internal.i.o("pageViewModel");
                throw null;
            }
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237589954")) {
            iSurgeon.surgeon$dispatch("-237589954", new Object[]{this});
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.d;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.postDelayed(new e(this, 0), 100L);
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void p0(int i, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014208249")) {
            iSurgeon.surgeon$dispatch("2014208249", new Object[]{this, str, str2, Integer.valueOf(i)});
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        a0 a0Var = a0.a;
        if (a0Var.a(context, i, str2)) {
            com.aliexpress.service.utils.l.a("AICART", "[showTipToast] fatigued, bizType=".concat(str2), new Object[0]);
            return;
        }
        ToastUtil.b(context, 1, str);
        a0Var.b(context, str2);
        com.aliexpress.service.utils.l.a("AICART", "[showTipToast] shown, bizType=".concat(str2), new Object[0]);
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final boolean q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206826361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("206826361", new Object[]{this})).booleanValue();
        }
        return isResumed() && !isHidden();
    }

    public final /* synthetic */ void refreshView(Map map) {
    }

    @Override // ed0.b.a
    public final void s2(long j, long j2, long j3, long j4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288588936")) {
            iSurgeon.surgeon$dispatch("288588936", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)});
            return;
        }
        getWhiteScreenRecorder().e();
        W2("simpleCartClose");
        this.h.post(new d(this, 0));
    }

    public final void scrollviewTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811714056")) {
            iSurgeon.surgeon$dispatch("811714056", new Object[]{this});
            return;
        }
        try {
            ANCContainerView aNCContainerView = this.d;
            kotlin.l lVar = null;
            if (aNCContainerView != null) {
                ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void t(@NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877145240")) {
            iSurgeon.surgeon$dispatch("-1877145240", new Object[]{this, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(bundle, "bundle");
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(requireContext()).C(bundle).z(PlaceOrderActivity.GLOBAL_URL)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void w(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1235663507")) {
            iSurgeon.surgeon$dispatch("-1235663507", new Object[]{this, str});
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        com.aliexpress.service.utils.l.c("errorMsgNotHandled4Checkout", str, new Object[0]);
        ToastUtil.b(context, 1, str);
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.g
    public final void x1(long j, @NotNull PageViewModel$prepareReloadState$1 pageViewModel$prepareReloadState$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950633065")) {
            iSurgeon.surgeon$dispatch("950633065", new Object[]{this, Long.valueOf(j), pageViewModel$prepareReloadState$1});
        } else {
            this.n = pageViewModel$prepareReloadState$1;
            this.h.postDelayed(this.o, j);
        }
    }
}
