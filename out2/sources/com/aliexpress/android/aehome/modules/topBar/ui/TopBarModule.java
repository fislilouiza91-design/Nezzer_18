package com.aliexpress.android.aehome.modules.topBar.ui;

import android.content.Context;
import android.taobao.windvane.extra.uc.m;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.topBar.viewmodel.TopBarViewModel;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import com.aliexpress.module.coinsdk.service.account.CoinAccountDataHandle;
import com.aliexpress.module.coinsdk.service.account.CoinModel;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TopBarModule extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TopBarViewModel c;

    @NotNull
    public final jw.d d;

    @Nullable
    public TopBarContainerView e;

    @Nullable
    public LinearLayout f;

    @NotNull
    public String g;

    @Nullable
    public lw.g h;

    @Nullable
    public h i;

    @Nullable
    public CoinAccountDataHandle j;

    @NotNull
    public final TopBarModule$zipComponentProvider$1 k;

    @NotNull
    public final TopBarModule$coinAccountServiceProvider$1 l;

    public TopBarModule(@NotNull TopBarViewModel topBarViewModel, @NotNull jw.d dVar) {
        i.f(topBarViewModel, "viewModel");
        i.f(dVar, ManifestProperty.FetchType.CONFIG);
        this.c = topBarViewModel;
        this.d = dVar;
        this.g = "topbar";
        this.k = TopBarModule$zipComponentProvider$1.INSTANCE;
        this.l = TopBarModule$coinAccountServiceProvider$1.INSTANCE;
    }

    public static void B(TopBarModule topBarModule, FragmentActivity fragmentActivity) {
        TopBarContainerView topBarContainerView = topBarModule.e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222392461")) {
            iSurgeon.surgeon$dispatch("-222392461", new Object[]{topBarModule, fragmentActivity, topBarContainerView});
            return;
        }
        if (topBarContainerView == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-561153935")) {
            iSurgeon2.surgeon$dispatch("-561153935", new Object[]{topBarModule, topBarContainerView});
        } else {
            topBarContainerView.detachZipEntry();
        }
        topBarModule.x(topBarContainerView, fragmentActivity);
    }

    public static void q(TopBarContainerView topBarContainerView, TopBarModule topBarModule, lw.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061042702")) {
            iSurgeon.surgeon$dispatch("-1061042702", new Object[]{topBarContainerView, topBarModule, iVar});
            return;
        }
        i.f(topBarModule, "this$0");
        if (iVar != null) {
            topBarContainerView.renderState(iVar, topBarModule.h);
            if (topBarContainerView.getPigView().getParent() != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1711392237")) {
                    iSurgeon2.surgeon$dispatch("1711392237", new Object[]{topBarModule});
                } else if (topBarModule.i == null) {
                    h hVar = new h(topBarModule);
                    topBarModule.i = hVar;
                    z0.d.c().a(hVar);
                    vw.e eVar = vw.e.a;
                    if (eVar.f()) {
                        System.out.println((Object) "HomeFlowLog_New: [TopBarModule] pig WVEventListener registered");
                        if (eVar.g()) {
                            eVar.a().add("[TopBarModule] pig WVEventListener registered");
                        }
                    }
                }
            }
            topBarModule.A();
        }
    }

    public static void r(TopBarModule topBarModule, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038696981")) {
            iSurgeon.surgeon$dispatch("-1038696981", new Object[]{topBarModule, str});
            return;
        }
        i.f(topBarModule, "this$0");
        CoinAccountDataHandle coinAccountDataHandle = topBarModule.j;
        topBarModule.y(coinAccountDataHandle != null ? coinAccountDataHandle.getCoinModel() : null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    public static final void s(TopBarModule topBarModule, String str) {
        AEBasicFragment aEBasicFragmentD;
        Context context;
        CoinEntryView coinView;
        topBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774723591")) {
            iSurgeon.surgeon$dispatch("-1774723591", new Object[]{topBarModule, str});
            return;
        }
        TopBarContainerView topBarContainerView = topBarModule.e;
        if (topBarContainerView != null && (coinView = topBarContainerView.getCoinView()) != null) {
            vw.f fVar = vw.f.a;
            fVar.d(coinView, topBarModule.g, fVar.a());
        }
        topBarModule.k(str, "home.page.topBar.coinCenter.jump");
        com.aliexpress.android.aehome.modules.base.c cVarD = topBarModule.d();
        if (cVarD == null || (aEBasicFragmentD = cVarD.d()) == null || (context = aEBasicFragmentD.getContext()) == null) {
            return;
        }
        if (str == null) {
            str = topBarModule.d.a();
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = topBarModule.d.a();
            }
        }
        try {
            Nav.d(context).z(str);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[TopBarModule] nav threw "), new StringBuilder("HomeFlowLog_New: ")));
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1840118040")) {
            iSurgeon2.surgeon$dispatch("-1840118040", new Object[]{topBarModule});
            return;
        }
        try {
            CoinAccountDataHandle coinAccountDataHandle = topBarModule.j;
            if (coinAccountDataHandle != null) {
                coinAccountDataHandle.notifyCoinChannelReturn();
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public static final void t(TopBarModule topBarModule) {
        MessageEntryView messageView;
        topBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133405987")) {
            iSurgeon.surgeon$dispatch("2133405987", new Object[]{topBarModule});
            return;
        }
        TopBarContainerView topBarContainerView = topBarModule.e;
        if (topBarContainerView != null && (messageView = topBarContainerView.getMessageView()) != null) {
            vw.f fVar = vw.f.a;
            fVar.d(messageView, topBarModule.g, fVar.b());
        }
        topBarModule.k(l.a, "home.page.topBar.messageCenter.jump");
    }

    public static final boolean u(TopBarModule topBarModule, Object obj) {
        String string;
        JSONObject object;
        String string2;
        JSONObject jSONObject;
        boolean zBooleanValue;
        JSONObject jSONObject2;
        topBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54894592")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("54894592", new Object[]{topBarModule, obj})).booleanValue();
        }
        if (obj != null && (string = obj.toString()) != null && (object = JSON.parseObject(string)) != null && (string2 = object.getString("event")) != null && t.t(string2, "PiggybankCache", false) && (jSONObject = object.getJSONObject("param")) != null) {
            String string3 = jSONObject.getString("cacheKey");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1505336481")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1505336481", new Object[]{topBarModule, string3})).booleanValue();
            } else {
                String strG = tg0.e.q().g();
                if (string3 == null || string3.length() == 0 || strG == null || strG.length() == 0) {
                    zBooleanValue = true;
                } else {
                    boolean zEqualsIgnoreCase = string3.equalsIgnoreCase("PiggybankCache_".concat(strG));
                    if (!zEqualsIgnoreCase) {
                        vw.e eVar = vw.e.a;
                        if (eVar.f()) {
                            String strA = m.a("[TopBarModule] pig cache shipTo mismatch: cacheKey=", string3, " current=", strG, ", drop");
                            System.out.println((Object) ("HomeFlowLog_New: " + m.a("[TopBarModule] pig cache shipTo mismatch: cacheKey=", string3, " current=", strG, ", drop")));
                            if (eVar.g()) {
                                eVar.a().add(strA);
                            }
                        }
                    }
                    zBooleanValue = zEqualsIgnoreCase;
                }
            }
            if (zBooleanValue && (jSONObject2 = jSONObject.getJSONObject("cacheValue")) != null && jSONObject2.containsKey("showRedDot")) {
                long longValue = jSONObject.getLongValue("cacheExpireTimestamp");
                if (longValue > 0) {
                    lw.d dVar = new lw.d(longValue, jSONObject2.getBooleanValue("showRedDot"));
                    vw.e eVar2 = vw.e.a;
                    if (eVar2.f()) {
                        String str = "[TopBarModule] pig cache received event=" + string2 + ' ' + dVar;
                        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                        sb.append("[TopBarModule] pig cache received event=" + string2 + ' ' + dVar);
                        System.out.println((Object) sb.toString());
                        if (eVar2.g()) {
                            eVar2.a().add(str);
                        }
                    }
                    topBarModule.c.f(dVar);
                    if (y51.c.b().a().isDebug()) {
                        ToastUtil.b(com.aidc.immortal.a.a, 1, "pigCacheEvent " + dVar);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    public static final void v(TopBarModule topBarModule, String str) {
        AEBasicFragment aEBasicFragmentD;
        Context context;
        PigEntryView pigView;
        topBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787838860")) {
            iSurgeon.surgeon$dispatch("-1787838860", new Object[]{topBarModule, str});
            return;
        }
        TopBarContainerView topBarContainerView = topBarModule.e;
        if (topBarContainerView != null && (pigView = topBarContainerView.getPigView()) != null) {
            vw.f fVar = vw.f.a;
            fVar.d(pigView, topBarModule.g, fVar.c());
        }
        topBarModule.k(str, "home.page.topBar.pig.jump");
        com.aliexpress.android.aehome.modules.base.c cVarD = topBarModule.d();
        if (cVarD == null || (aEBasicFragmentD = cVarD.d()) == null || (context = aEBasicFragmentD.getContext()) == null) {
            return;
        }
        if (str == null) {
            str = topBarModule.d.b();
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = topBarModule.d.b();
            }
        }
        try {
            Nav.d(context).z(str);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[TopBarModule] nav threw "), new StringBuilder("HomeFlowLog_New: ")));
            }
        }
    }

    public static final void w(TopBarModule topBarModule) {
        topBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899762179")) {
            iSurgeon.surgeon$dispatch("-1899762179", new Object[]{topBarModule});
            return;
        }
        try {
            CoinAccountDataHandle coinAccountDataHandle = topBarModule.j;
            if (coinAccountDataHandle != null) {
                coinAccountDataHandle.refreshFromHost();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010744487")) {
            iSurgeon.surgeon$dispatch("-2010744487", new Object[]{this});
            return;
        }
        TopBarContainerView topBarContainerView = this.e;
        if (topBarContainerView == null) {
            return;
        }
        CoinEntryView coinView = topBarContainerView.getCoinView();
        String str = this.g;
        vw.f fVar = vw.f.a;
        z(coinView, str, fVar.a());
        z(topBarContainerView.getPigView(), this.g, fVar.c());
        z(topBarContainerView.getMessageView(), this.g, fVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    public final void C(@Nullable lw.g gVar) {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122995825")) {
            iSurgeon.surgeon$dispatch("-1122995825", new Object[]{this, gVar});
            return;
        }
        this.h = gVar;
        if (gVar == null || (strJ = gVar.j()) == null) {
            strJ = "topbar";
        } else {
            if (strJ.length() <= 0) {
                strJ = null;
            }
            if (strJ == null) {
                strJ = "topbar";
            }
        }
        this.g = strJ;
        mw.a.a.a(gVar);
        this.c.h(gVar);
        k(gVar, "home.page.topBar.fieldsReceived");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0141  */
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull com.aliexpress.android.aehome.modules.base.c cVar) {
        CoinAccountDataHandle coinAccountDataHandleCreateCoinAccountDataHandle;
        String str;
        List<lw.h> listE;
        List<lw.h> listE2;
        String strJ;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2017749482")) {
            iSurgeon.surgeon$dispatch("-2017749482", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        LinearLayout linearLayout = (LinearLayout) cVar.e().findViewById(2131363805);
        this.f = linearLayout;
        if (linearLayout == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New: [TopBarModule] home_top_bar_host not found, module degraded");
                return;
            }
            return;
        }
        Context contextRequireContext = cVar.d().requireContext();
        i.e(contextRequireContext, "context.fragment.requireContext()");
        final TopBarContainerView topBarContainerView = new TopBarContainerView(contextRequireContext, null, 0, 6, null);
        this.e = topBarContainerView;
        linearLayout.addView(topBarContainerView, new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setVisibility(0);
        topBarContainerView.getCoinView().setOnCoinClick(new kv1.l<String, l>() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2055443521")) {
                    iSurgeon2.surgeon$dispatch("2055443521", new Object[]{this, str2});
                } else {
                    TopBarModule.s(this.this$0, str2);
                }
            }
        });
        topBarContainerView.getPigView().setOnPigClick(new kv1.l<String, l>() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule$onCreate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2066759648")) {
                    iSurgeon2.surgeon$dispatch("2066759648", new Object[]{this, str2});
                } else {
                    TopBarModule.v(this.this$0, str2);
                }
            }
        });
        topBarContainerView.getMessageView().setOnMessageClick(new kv1.a<l>() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule$onCreate$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m249invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m249invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1785541877")) {
                    iSurgeon2.surgeon$dispatch("1785541877", new Object[]{this});
                } else {
                    TopBarModule.t(this.this$0);
                }
            }
        });
        FragmentActivity activity = cVar.d().getActivity();
        topBarContainerView.getMessageView().attachMsgRemindView(activity);
        x(topBarContainerView, activity);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1498770579")) {
            iSurgeon2.surgeon$dispatch("-1498770579", new Object[]{this});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "450721780")) {
                coinAccountDataHandleCreateCoinAccountDataHandle = (CoinAccountDataHandle) iSurgeon3.surgeon$dispatch("450721780", new Object[]{this});
            } else {
                try {
                    ICoinAccountService iCoinAccountService = (ICoinAccountService) this.l.invoke();
                    coinAccountDataHandleCreateCoinAccountDataHandle = (iCoinAccountService == null || !iCoinAccountService.isCoinAccountExperimentEnabled()) ? null : iCoinAccountService.createCoinAccountDataHandle("AEHomePage", new g(this, 0));
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (coinAccountDataHandleCreateCoinAccountDataHandle != null) {
                this.j = coinAccountDataHandleCreateCoinAccountDataHandle;
                y(coinAccountDataHandleCreateCoinAccountDataHandle.getCoinModel());
            }
        }
        TopBarViewModel topBarViewModel = this.c;
        topBarViewModel.a().f(cVar.d().getViewLifecycleOwner(), new f(topBarContainerView, this, i));
        o("home.page.userAssets.updated", new kv1.l<Object, l>() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule$onCreate$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m250invoke(obj);
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m250invoke(@Nullable Object obj) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "800393423")) {
                    iSurgeon4.surgeon$dispatch("800393423", new Object[]{this, obj});
                } else {
                    this.this$0.c.i();
                    TopBarModule.w(this.this$0);
                }
            }
        });
        o("home.page.data.received", new kv1.l<Object, l>() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule$onCreate$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m251invoke(obj);
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m251invoke(@Nullable Object obj) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "811709550")) {
                    iSurgeon4.surgeon$dispatch("811709550", new Object[]{this, obj});
                } else {
                    this.this$0.c.d();
                    TopBarModule.w(this.this$0);
                }
            }
        });
        o("home.page.theme.changed", new kv1.l<vv.e, l>() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.TopBarModule$onCreate$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((vv.e) obj);
                return l.a;
            }

            public final void invoke(@Nullable vv.e eVar) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "896916762")) {
                    iSurgeon4.surgeon$dispatch("896916762", new Object[]{this, eVar});
                } else if (eVar != null) {
                    TopBarModule topBarModule = this.this$0;
                    TopBarContainerView topBarContainerView2 = topBarContainerView;
                    topBarModule.c.g(eVar.d());
                    topBarContainerView2.applyTheme(eVar);
                }
            }
        });
        lw.g gVarB = topBarViewModel.b();
        this.h = gVarB;
        if (gVarB == null || (strJ = gVarB.j()) == null) {
            str = "topbar";
        } else {
            str = strJ.length() > 0 ? strJ : null;
            if (str == null) {
                str = "topbar";
            }
        }
        this.g = str;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sb = new StringBuilder("[TopBar-Debug] Module.onCreate lastFloorData=");
            sb.append(this.h != null);
            sb.append(" items=");
            lw.g gVar = this.h;
            sb.append((gVar == null || (listE2 = gVar.e()) == null) ? 0 : listE2.size());
            sb.append(" willDispatch=");
            sb.append(this.h != null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            StringBuilder sb3 = new StringBuilder("[TopBar-Debug] Module.onCreate lastFloorData=");
            sb3.append(this.h != null);
            sb3.append(" items=");
            lw.g gVar2 = this.h;
            sb3.append((gVar2 == null || (listE = gVar2.e()) == null) ? 0 : listE.size());
            sb3.append(" willDispatch=");
            System.out.println((Object) a8.a.b(sb3, this.h != null, sb2));
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        lw.g gVar3 = this.h;
        if (gVar3 != null) {
            topBarViewModel.h(gVar3);
        }
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918946371")) {
            iSurgeon.surgeon$dispatch("1918946371", new Object[]{this});
            return;
        }
        h hVar = this.i;
        if (hVar != null) {
            z0.d.c().f(hVar);
        }
        this.i = null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2099574346")) {
            iSurgeon2.surgeon$dispatch("2099574346", new Object[]{this});
        } else {
            CoinAccountDataHandle coinAccountDataHandle = this.j;
            if (coinAccountDataHandle != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1058038497")) {
                    iSurgeon3.surgeon$dispatch("-1058038497", new Object[]{this, coinAccountDataHandle});
                } else {
                    try {
                        coinAccountDataHandle.dispose();
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            }
            this.j = null;
        }
        TopBarContainerView topBarContainerView = this.e;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-561153935")) {
            iSurgeon4.surgeon$dispatch("-561153935", new Object[]{this, topBarContainerView});
        } else if (topBarContainerView != null) {
            topBarContainerView.detachZipEntry();
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.removeView(this.e);
        }
        this.e = null;
        this.f = null;
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1892218677")) {
            iSurgeon.surgeon$dispatch("-1892218677", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1877773587")) {
            iSurgeon2.surgeon$dispatch("1877773587", new Object[]{this});
        } else {
            try {
                CoinAccountDataHandle coinAccountDataHandle = this.j;
                if (coinAccountDataHandle != null) {
                    coinAccountDataHandle.syncOnPageEnter();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        this.c.e();
        A();
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void m(@Nullable com.aliexpress.android.aehome.modules.base.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977063692")) {
            iSurgeon.surgeon$dispatch("977063692", new Object[]{this, bVar});
        }
    }

    public final void x(@NotNull TopBarContainerView topBarContainerView, @Nullable FragmentActivity fragmentActivity) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314599872")) {
            iSurgeon.surgeon$dispatch("1314599872", new Object[]{this, topBarContainerView, fragmentActivity});
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1579488353")) {
            view = (View) iSurgeon2.surgeon$dispatch("-1579488353", new Object[]{this, fragmentActivity});
        } else {
            try {
                s51.a aVar = (s51.a) this.k.invoke();
                view = aVar != null ? aVar.getView(fragmentActivity) : null;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        if (view == null) {
            return;
        }
        topBarContainerView.attachZipEntry(view);
    }

    public final void y(CoinModel coinModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54600452")) {
            iSurgeon.surgeon$dispatch("-54600452", new Object[]{this, coinModel});
        } else {
            this.c.c(coinModel != null ? coinModel.amountText : null, coinModel != null ? coinModel.coinNum : null, coinModel != null ? coinModel.showRedDot : null);
        }
    }

    public final void z(FrameLayout frameLayout, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129330023")) {
            iSurgeon.surgeon$dispatch("-129330023", new Object[]{this, frameLayout, str, str2});
            return;
        }
        if (frameLayout.getParent() == null || frameLayout.getVisibility() != 0) {
            return;
        }
        try {
            vw.f.a.e(str, str2);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[TopBarModule] track threw "), new StringBuilder("HomeFlowLog_New: ")));
            }
        }
    }
}
