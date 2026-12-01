package com.aliexpress.w.library.page.home.fragment2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.appcompat.app.p;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.RecyclerView;
import be1.h;
import be1.k;
import be1.l;
import be1.r;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.component.pad2.PADAutoPaymentCardViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PADBillViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PADDueAmountViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PADHeaderViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PendingBillViewHolder;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import com.aliexpress.w.library.page.home.vm2.GopWalletHomePADModel;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.widget.g;
import com.iap.ac.android.common.log.ACMonitor;
import ee1.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/home/fragment2/WalletHomePADFragment;", "Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletHomePADFragment extends WalletHomeBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @Nullable
    public GopWalletHomePADModel f;

    @Nullable
    public BroadcastReceiver g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "84733315") ? (WalletHomePADFragment) iSurgeon.surgeon$dispatch("84733315", new Object[]{this}) : new WalletHomePADFragment();
        }
    }

    public static void S2(WalletHomePADFragment walletHomePADFragment, SelectType selectType) {
        Map linkedHashMap;
        e0<Map<String, String>> e0VarG1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "556479798")) {
            iSurgeon.surgeon$dispatch("556479798", new Object[]{walletHomePADFragment, selectType});
            return;
        }
        i.f(walletHomePADFragment, "this$0");
        if (selectType == SelectType.PAD) {
            GopWalletHomePADModel gopWalletHomePADModel = walletHomePADFragment.f;
            if (((gopWalletHomePADModel == null || (e0VarG1 = gopWalletHomePADModel.g1()) == null) ? null : (Map) e0VarG1.d()) == null) {
                GopWalletHomePADModel gopWalletHomePADModel2 = walletHomePADFragment.f;
                e0<Map<String, String>> e0VarG2 = gopWalletHomePADModel2 != null ? gopWalletHomePADModel2.g1() : null;
                if (e0VarG2 == null) {
                    return;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1085178285")) {
                    linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("1085178285", new Object[]{walletHomePADFragment});
                } else {
                    linkedHashMap = new LinkedHashMap();
                    String strG = e.q().g();
                    i.e(strG, "getInstance().countryCode");
                    linkedHashMap.put("country", strG);
                    linkedHashMap.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, "aliexpress");
                    linkedHashMap.put("sceneId", "aew_pad");
                    linkedHashMap.put("moduleId", "2848747");
                    linkedHashMap.put("platform", "android");
                }
                e0VarG2.m(linkedHashMap);
            }
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1748339564")) {
            iSurgeon.surgeon$dispatch("-1748339564", new Object[]{this});
            return;
        }
        super.H2();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            b bVarK = id1.a.k(activity);
            if (bVarK == null) {
                i.o("mWalletHomeViewModel");
                throw null;
            }
            bVarK.O0().f(this, new com.alibaba.global.payment.ui.viewholder2.e0(this, 2));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1598737973")) {
            iSurgeon2.surgeon$dispatch("1598737973", new Object[]{this});
            return;
        }
        IntentFilter intentFilterA = p.a("refresh_pad_home");
        ISurgeon iSurgeon3 = $surgeonFlag;
        BroadcastReceiver broadcastReceiver = InstrumentAPI.support(iSurgeon3, "-1800510520") ? (BroadcastReceiver) iSurgeon3.surgeon$dispatch("-1800510520", new Object[]{this}) : new BroadcastReceiver() { // from class: com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment$makeReceiver$rec$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                GopWalletHomePADModel gopWalletHomePADModel;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1953734719")) {
                    iSurgeon4.surgeon$dispatch("1953734719", new Object[]{this, context, intent});
                    return;
                }
                if (!i.a(intent != null ? intent.getAction() : null, "refresh_pad_home") || (gopWalletHomePADModel = this.this$0.f) == null) {
                    return;
                }
                gopWalletHomePADModel.e();
            }
        };
        this.g = broadcastReceiver;
        l2.a.b(com.aidc.immortal.a.a).c(broadcastReceiver, intentFilterA);
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "790808105") ? (String) iSurgeon.surgeon$dispatch("790808105", new Object[]{this}) : "walletHomePAD";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-182568326") ? (String) iSurgeon.surgeon$dispatch("-182568326", new Object[]{this}) : "PAD_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final BaseFloorContainerViewModel<Map<String, String>> P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64607674")) {
            return (BaseFloorContainerViewModel) iSurgeon.surgeon$dispatch("-64607674", new Object[]{this});
        }
        if (this.f == null) {
            this.f = id1.a.j(this);
        }
        GopWalletHomePADModel gopWalletHomePADModel = this.f;
        i.c(gopWalletHomePADModel);
        return gopWalletHomePADModel;
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658932563")) {
            iSurgeon.surgeon$dispatch("-1658932563", new Object[]{this});
            return;
        }
        GopWalletHomePADModel gopWalletHomePADModel = this.f;
        lt.e eVarC1 = gopWalletHomePADModel != null ? gopWalletHomePADModel.c1() : null;
        if (eVarC1 != null) {
            eVarC1.c(new be1.b.a("w_pad_card"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new k.a("w_pad_summary"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new h.a("w_pad_bill_flow"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new r.a("w_pad_pending_bill_flow"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new l.a("w_home_head_tab"));
        }
        RecyclerView recyclerView = O2().a.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new g(0, com.aliexpress.service.utils.a.a(getContext(), 10.0f), 0, 0, true));
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void R2(@NotNull ANCAdapterHelper aNCAdapterHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353024968")) {
            iSurgeon.surgeon$dispatch("-353024968", new Object[]{this, aNCAdapterHelper});
            return;
        }
        i.f(aNCAdapterHelper, "viewHolderFactory");
        aNCAdapterHelper.o(be1.b.class, new PADAutoPaymentCardViewHolder.a(this));
        aNCAdapterHelper.o(k.class, new PADDueAmountViewHolder.a(this));
        aNCAdapterHelper.o(h.class, new PADBillViewHolder.a(this));
        aNCAdapterHelper.o(r.class, new PendingBillViewHolder.a(this));
        aNCAdapterHelper.o(l.class, new PADHeaderViewHolder.a(this));
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634023560")) {
            return (Map) iSurgeon.surgeon$dispatch("1634023560", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        pe1.a aVar = pe1.a.a;
        OpenSourceData openSourceDataD = aVar.d();
        linkedHashMap.put("source", openSourceDataD != null ? openSourceDataD.getSource() : null);
        linkedHashMap.put("biz_scene", aVar.c());
        linkedHashMap.put("country", e.q().g());
        return linkedHashMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-479848823") ? (String) iSurgeon.surgeon$dispatch("-479848823", new Object[]{this}) : "Wallet_PaD_home_Page";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1456630255") ? (String) iSurgeon.surgeon$dispatch("1456630255", new Object[]{this}) : "wallet_pad_home";
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397451243")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("397451243", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912854687")) {
            iSurgeon.surgeon$dispatch("-1912854687", new Object[]{this});
            return;
        }
        super.onDestroy();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "819000188")) {
            iSurgeon2.surgeon$dispatch("819000188", new Object[]{this});
            return;
        }
        BroadcastReceiver broadcastReceiver = this.g;
        if (broadcastReceiver != null) {
            l2.a.b(com.aidc.immortal.a.a).e(broadcastReceiver);
        }
    }
}
