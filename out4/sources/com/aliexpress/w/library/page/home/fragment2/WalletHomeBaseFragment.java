package com.aliexpress.w.library.page.home.fragment2;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import be1.o;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.x0;
import com.alibaba.arch.h;
import com.alibaba.arch.lifecycle.c;
import com.alibaba.global.payment.ui.viewholder2.w;
import com.alibaba.global.payment.ui.viewholder2.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.w.library.page.base.BaseFragment;
import com.aliexpress.w.library.page.home.adapter.WalletAheAdapterDelegate2;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import com.aliexpress.w.library.widget.CommonError;
import com.aliexpress.w.library.widget.event.AHEAeChangeFieldsEventHandler;
import com.etao.feimagesearch.model.ModelConstant;
import com.taobao.accs.connection.ConnectionServiceManager;
import hd1.l0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import tg0.e;
import yd1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment;", "Lcom/aliexpress/w/library/page/base/BaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletHomeBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletHomeBaseFragment.kt\ncom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment\n+ 2 ANCAdapterHelper.kt\ncom/aliexpress/anc/core/container/ANCAdapterHelper\n+ 3 MultiTypeAdapter.kt\ncom/aliexpress/anc/adapter/MultiTypeAdapter\n*L\n1#1,173:1\n70#2,2:174\n72#2:178\n150#3,2:176\n*S KotlinDebug\n*F\n+ 1 WalletHomeBaseFragment.kt\ncom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment\n*L\n130#1:174,2\n130#1:178\n130#1:176,2\n*E\n"})
public abstract class WalletHomeBaseFragment extends BaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public x0 b;
    public WalletAheAdapterDelegate2 c;
    public l0 d;

    @NotNull
    public final LinkedHashMap e;

    public WalletHomeBaseFragment() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strG = e.q().g();
        i.e(strG, "getInstance().countryCode");
        linkedHashMap.put("shipTo", strG);
        this.e = linkedHashMap;
    }

    public static void I2(WalletHomeBaseFragment walletHomeBaseFragment, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700313491")) {
            iSurgeon.surgeon$dispatch("-700313491", new Object[]{walletHomeBaseFragment, hVar});
            return;
        }
        i.f(walletHomeBaseFragment, "this$0");
        String message = null;
        if (hVar.a()) {
            walletHomeBaseFragment.O2().c.setVisibility(8);
            CommonError commonError = walletHomeBaseFragment.O2().b;
            String str = hVar.b;
            if (str == null) {
                Throwable th = hVar.c;
                if (th != null) {
                    message = th.getMessage();
                }
            } else {
                message = str;
            }
            commonError.showError(true, message);
            return;
        }
        if (hVar.equals(h.d)) {
            walletHomeBaseFragment.O2().c.setVisibility(8);
            CommonError commonError2 = walletHomeBaseFragment.O2().b;
            i.e(commonError2, "mBinding.llError");
            CommonError.showError$default(commonError2, false, null, 2, null);
            return;
        }
        if (hVar.equals(h.e)) {
            walletHomeBaseFragment.O2().c.setVisibility(0);
            CommonError commonError3 = walletHomeBaseFragment.O2().b;
            i.e(commonError3, "mBinding.llError");
            CommonError.showError$default(commonError3, false, null, 2, null);
        }
    }

    public static void J2(WalletHomeBaseFragment walletHomeBaseFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-559780788")) {
            iSurgeon.surgeon$dispatch("-559780788", new Object[]{walletHomeBaseFragment, list});
            return;
        }
        i.f(walletHomeBaseFragment, "this$0");
        if (list != null) {
            WalletAheAdapterDelegate2 walletAheAdapterDelegate2 = walletHomeBaseFragment.c;
            if (walletAheAdapterDelegate2 != null) {
                walletAheAdapterDelegate2.x(list);
            } else {
                i.o("mAHEDelegate");
                throw null;
            }
        }
    }

    public static void K2(BaseFloorContainerViewModel baseFloorContainerViewModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779482518")) {
            iSurgeon.surgeon$dispatch("-1779482518", new Object[]{baseFloorContainerViewModel, view});
        } else {
            i.f(baseFloorContainerViewModel, "$model");
            baseFloorContainerViewModel.e();
        }
    }

    public static final Map L2(WalletHomeBaseFragment walletHomeBaseFragment, Map map) {
        walletHomeBaseFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567473457")) {
            return (Map) iSurgeon.surgeon$dispatch("-1567473457", new Object[]{walletHomeBaseFragment, map});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.putAll(walletHomeBaseFragment.e);
        return linkedHashMap;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442310242")) {
            iSurgeon.surgeon$dispatch("-442310242", new Object[]{this, view});
            return;
        }
        l0 l0VarA = l0.a(view);
        i.e(l0VarA, "bind(root)");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "793361246")) {
            iSurgeon2.surgeon$dispatch("793361246", new Object[]{this, l0VarA});
        } else {
            this.d = l0VarA;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17726580")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-17726580", new Object[]{this})).intValue();
        }
        return 2131560074;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877690716")) {
            iSurgeon.surgeon$dispatch("877690716", new Object[]{this});
            return;
        }
        x0 x0Var = new x0(new AHEEngineConfig.a(M2()).k(true).d().a());
        this.b = x0Var;
        this.c = new WalletAheAdapterDelegate2(x0Var);
        BaseFloorContainerViewModel<Map<String, String>> baseFloorContainerViewModelP2 = P2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1267979510")) {
            iSurgeon2.surgeon$dispatch("-1267979510", new Object[]{this, baseFloorContainerViewModelP2});
        } else {
            O2().b.getRefresh().setOnClickListener(new o(baseFloorContainerViewModelP2, 5));
            baseFloorContainerViewModelP2.a1().f(this, new c(new l<b, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment$iniObserver$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((b) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull b bVar) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-979992491")) {
                        iSurgeon3.surgeon$dispatch("-979992491", new Object[]{this, bVar});
                        return;
                    }
                    i.f(bVar, "it");
                    WalletHomeBaseFragment walletHomeBaseFragment = this.this$0;
                    gd1.a.a(this.this$0.getPage(), bVar.a(), ke.i.j(walletHomeBaseFragment, walletHomeBaseFragment.getSPM_B(), bVar.c(), bVar.a()), WalletHomeBaseFragment.L2(this.this$0, bVar.b()));
                }
            }));
            baseFloorContainerViewModelP2.D0().f(this, new c(new l<yd1.c, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment$iniObserver$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((yd1.c) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull yd1.c cVar) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "915166939")) {
                        iSurgeon3.surgeon$dispatch("915166939", new Object[]{this, cVar});
                        return;
                    }
                    i.f(cVar, "it");
                    WalletHomeBaseFragment walletHomeBaseFragment = this.this$0;
                    String strJ = ke.i.j(walletHomeBaseFragment, walletHomeBaseFragment.getSPM_B(), cVar.c(), cVar.a());
                    String page = this.this$0.getPage();
                    String strA = cVar.a();
                    i.e(strJ, ModelConstant.SPM);
                    gd1.a.b(page, strA, strJ, WalletHomeBaseFragment.L2(this.this$0, cVar.b()));
                }
            }));
            baseFloorContainerViewModelP2.getState().f(this, new w(this, 4));
            baseFloorContainerViewModelP2.b1().f(this, new x(this, 3));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "301252500")) {
            iSurgeon3.surgeon$dispatch("301252500", new Object[]{this, baseFloorContainerViewModelP2});
        } else {
            ANCContainerView aNCContainerView = O2().a;
            ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
            WalletAheAdapterDelegate2 walletAheAdapterDelegate2 = this.c;
            if (walletAheAdapterDelegate2 == null) {
                i.o("mAHEDelegate");
                throw null;
            }
            walletAheAdapterDelegate2.setLifecycleOwner(adapterHelper.h());
            adapterHelper.g().E().k(IAncItemModel.class, walletAheAdapterDelegate2);
            Lifecycle lifecycle = getLifecycle();
            i.e(lifecycle, "lifecycle");
            aNCContainerView.bindObserver(lifecycle);
            Q2();
            aNCContainerView.setViewModel(baseFloorContainerViewModelP2);
            R2(aNCContainerView.getAdapterHelper());
        }
        x0 x0Var2 = this.b;
        if (x0Var2 == null) {
            i.o("mAHEEngineRouter");
            throw null;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-128360428")) {
            iSurgeon4.surgeon$dispatch("-128360428", new Object[]{this, x0Var2});
        } else {
            x0Var2.n(AHEAeChangeFieldsEventHandler.DX_EVENT_AECHANGEFIELDS, new AHEAeChangeFieldsEventHandler());
        }
    }

    @NotNull
    public abstract String M2();

    @NotNull
    public abstract String N2();

    @NotNull
    public final l0 O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8598772")) {
            return (l0) iSurgeon.surgeon$dispatch("8598772", new Object[]{this});
        }
        l0 l0Var = this.d;
        if (l0Var != null) {
            return l0Var;
        }
        i.o("mBinding");
        throw null;
    }

    @NotNull
    public abstract BaseFloorContainerViewModel<Map<String, String>> P2();

    public abstract void Q2();

    public abstract void R2(@NotNull ANCAdapterHelper aNCAdapterHelper);

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110294631")) {
            iSurgeon.surgeon$dispatch("-2110294631", new Object[]{this});
            return;
        }
        super.onDestroy();
        x0 x0Var = this.b;
        if (x0Var != null) {
            if (x0Var != null) {
                x0Var.h().B();
            } else {
                i.o("mAHEEngineRouter");
                throw null;
            }
        }
    }

    public final void setUserVisibleHint(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955545366")) {
            iSurgeon.surgeon$dispatch("-1955545366", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            String strJ = ke.i.j(this, getSPM_B(), ConnectionServiceManager.TYPE_NONE, N2());
            String page = getPage();
            String strN2 = N2();
            i.e(strJ, ModelConstant.SPM);
            gd1.a.b(page, strN2, strJ, this.e);
        }
        super/*tf0.b*/.setUserVisibleHint(z);
    }
}
