package com.aliexpress.w.library.page.home.fragment2;

import ae1.d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.appcompat.app.p;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.payment.ui.viewholder2.y;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.component.bonus2.BonusNoneViewHolder;
import com.aliexpress.w.library.page.home.component.bonus2.BonusViewHolder;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import com.aliexpress.w.library.page.home.vm2.GopWalletHomeBonusModel;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.widget.g;
import com.iap.ac.android.common.log.ACMonitor;
import ee1.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBonusFragment;", "Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletHomeBonusFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletHomeBonusFragment.kt\ncom/aliexpress/w/library/page/home/fragment2/WalletHomeBonusFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
public final class WalletHomeBonusFragment extends WalletHomeBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @Nullable
    public GopWalletHomeBonusModel f;

    @NotNull
    public final WalletHomeBonusFragment$resultBroadcastReceiver$1 g = new BroadcastReceiver() { // from class: com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment$resultBroadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1312589307")) {
                iSurgeon.surgeon$dispatch("-1312589307", new Object[]{this, context, intent});
                return;
            }
            GopWalletHomeBonusModel gopWalletHomeBonusModel = this.this$0.f;
            if (gopWalletHomeBonusModel != null) {
                gopWalletHomeBonusModel.e();
            }
        }
    };

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeBonusFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "868747371") ? (WalletHomeBonusFragment) iSurgeon.surgeon$dispatch("868747371", new Object[]{this}) : new WalletHomeBonusFragment();
        }
    }

    public static void S2(WalletHomeBonusFragment walletHomeBonusFragment, SelectType selectType) {
        Map linkedHashMap;
        e0<Map<String, String>> e0VarG1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754114335")) {
            iSurgeon.surgeon$dispatch("754114335", new Object[]{walletHomeBonusFragment, selectType});
            return;
        }
        i.f(walletHomeBonusFragment, "this$0");
        if (selectType == SelectType.Bonus) {
            GopWalletHomeBonusModel gopWalletHomeBonusModel = walletHomeBonusFragment.f;
            if (((gopWalletHomeBonusModel == null || (e0VarG1 = gopWalletHomeBonusModel.g1()) == null) ? null : (Map) e0VarG1.d()) == null) {
                GopWalletHomeBonusModel gopWalletHomeBonusModel2 = walletHomeBonusFragment.f;
                e0<Map<String, String>> e0VarG2 = gopWalletHomeBonusModel2 != null ? gopWalletHomeBonusModel2.g1() : null;
                if (e0VarG2 == null) {
                    return;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1933838215")) {
                    linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-1933838215", new Object[]{walletHomeBonusFragment});
                } else {
                    linkedHashMap = new LinkedHashMap();
                    String strG = e.q().g();
                    i.e(strG, "getInstance().countryCode");
                    linkedHashMap.put("country", strG);
                    linkedHashMap.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, "aliexpress");
                    linkedHashMap.put("sceneId", "bonus");
                    linkedHashMap.put("moduleId", "bonus");
                    linkedHashMap.put("platform", "android");
                }
                e0VarG2.m(linkedHashMap);
            }
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863763640")) {
            iSurgeon.surgeon$dispatch("-1863763640", new Object[]{this});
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
            bVarK.O0().f(this, new y(this, 4));
            l2.a aVarB = l2.a.b(activity);
            IntentFilter intentFilterA = p.a(OpenWalletData.BROADCAST_PROCESS_SUCCESS);
            l lVar = l.a;
            aVarB.c(this.g, intentFilterA);
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2066758901") ? (String) iSurgeon.surgeon$dispatch("2066758901", new Object[]{this}) : "walletHomeBonus";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1703846470") ? (String) iSurgeon.surgeon$dispatch("1703846470", new Object[]{this}) : "Bonus_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final BaseFloorContainerViewModel P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427318438")) {
            return (GopWalletHomeBonusModel) iSurgeon.surgeon$dispatch("427318438", new Object[]{this});
        }
        if (this.f == null) {
            this.f = id1.a.h(this);
        }
        GopWalletHomeBonusModel gopWalletHomeBonusModel = this.f;
        i.c(gopWalletHomeBonusModel);
        return gopWalletHomeBonusModel;
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029145441")) {
            iSurgeon.surgeon$dispatch("1029145441", new Object[]{this});
            return;
        }
        GopWalletHomeBonusModel gopWalletHomeBonusModel = this.f;
        lt.e eVarC1 = gopWalletHomeBonusModel != null ? gopWalletHomeBonusModel.c1() : null;
        if (eVarC1 != null) {
            eVarC1.c(new ae1.i.a("home_all_bonus_opened"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new d.a("home_all_bonus_none"));
        }
        RecyclerView recyclerView = O2().a.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new g(com.aliexpress.service.utils.a.a(getContext(), 16.0f), 0, com.aliexpress.service.utils.a.a(getContext(), 12.0f), com.aliexpress.service.utils.a.a(getContext(), 12.0f), true));
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void R2(@NotNull ANCAdapterHelper aNCAdapterHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435177452")) {
            iSurgeon.surgeon$dispatch("1435177452", new Object[]{this, aNCAdapterHelper});
            return;
        }
        i.f(aNCAdapterHelper, "viewHolderFactory");
        aNCAdapterHelper.o(ae1.i.class, new BonusViewHolder.a(this));
        aNCAdapterHelper.o(d.class, new BonusNoneViewHolder.a(this));
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1511197891") ? (String) iSurgeon.surgeon$dispatch("-1511197891", new Object[]{this}) : "Wallet_Bonus_Page";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-450419781") ? (String) iSurgeon.surgeon$dispatch("-450419781", new Object[]{this}) : "bonus";
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114272183")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1114272183", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196033747")) {
            iSurgeon.surgeon$dispatch("-1196033747", new Object[]{this});
            return;
        }
        super.onDestroy();
        if (getContext() != null) {
            Context context = getContext();
            i.c(context);
            l2.a.b(context).e(this.g);
        }
    }
}
