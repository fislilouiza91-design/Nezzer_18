package com.aliexpress.w.library.page.home.fragment2;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.global.payment.ui.viewholder2.d0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.module.placeorder.biz.ui.y;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.component.card2.AddCardViewHolder;
import com.aliexpress.w.library.page.home.component.card2.CardTitleViewHolder;
import com.aliexpress.w.library.page.home.component.card2.CardTransactionViewHolder;
import com.aliexpress.w.library.page.home.component.card2.CardViewHolder;
import com.aliexpress.w.library.page.home.component.card2.EmptyCardViewHolder;
import com.aliexpress.w.library.page.home.component.card2.SafeTextViewHolder;
import com.aliexpress.w.library.page.home.fragment.RemoveCardDialogFragment;
import com.aliexpress.w.library.page.home.vm2.AStoreWalletHomeMyCardModel;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import com.aliexpress.w.library.widget.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import lt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeMyCardFragment;", "Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment;", "Lcom/aliexpress/w/library/page/home/fragment/RemoveCardDialogFragment$a;", "Lym/b;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletHomeMyCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletHomeMyCardFragment.kt\ncom/aliexpress/w/library/page/home/fragment2/WalletHomeMyCardFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,302:1\n1855#2,2:303\n1855#2,2:305\n*S KotlinDebug\n*F\n+ 1 WalletHomeMyCardFragment.kt\ncom/aliexpress/w/library/page/home/fragment2/WalletHomeMyCardFragment\n*L\n194#1:303,2\n198#1:305,2\n*E\n"})
public final class WalletHomeMyCardFragment extends WalletHomeBaseFragment implements RemoveCardDialogFragment.a, b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a k = new a();
    public ee1.b g;

    @Nullable
    public AStoreWalletHomeMyCardModel h;

    @NotNull
    public final ArrayList f = new ArrayList();

    @NotNull
    public final e i = f.b(new kv1.a<RemoveCardDialogFragment>() { // from class: com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment$mRemoveDialogFragment$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RemoveCardDialogFragment m7invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-292534299") ? (RemoveCardDialogFragment) iSurgeon.surgeon$dispatch("-292534299", new Object[]{this}) : new RemoveCardDialogFragment();
        }
    });
    public boolean j = true;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1362818649") ? (WalletHomeMyCardFragment) iSurgeon.surgeon$dispatch("-1362818649", new Object[]{this}) : new WalletHomeMyCardFragment();
        }
    }

    public static void S2(WalletHomeMyCardFragment walletHomeMyCardFragment, i iVar) {
        AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel;
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-68246092")) {
            iSurgeon.surgeon$dispatch("-68246092", new Object[]{walletHomeMyCardFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "this$0");
        boolean zA = iVar.a.a();
        h hVar = iVar.a;
        if (!zA) {
            if (kotlin.jvm.internal.i.a(hVar, h.e)) {
                walletHomeMyCardFragment.O2().c.setVisibility(0);
                return;
            }
            walletHomeMyCardFragment.O2().c.setVisibility(8);
            c cVar = (c) iVar.b;
            if (cVar == null || (aStoreWalletHomeMyCardModel = walletHomeMyCardFragment.h) == null) {
                return;
            }
            aStoreWalletHomeMyCardModel.e1(cVar);
            return;
        }
        walletHomeMyCardFragment.O2().c.setVisibility(8);
        AeResultException aeResultException = hVar.c;
        AeResultException aeResultException2 = aeResultException instanceof AeResultException ? aeResultException : null;
        String str = aeResultException2 != null ? aeResultException2.serverErrorCode : null;
        if (aeResultException == null || (message = aeResultException.getMessage()) == null) {
            return;
        }
        if (kotlin.jvm.internal.i.a(str, "B_PORTAL_DELETE_REPAYMENT_EXCEPTION")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1088299152")) {
                iSurgeon2.surgeon$dispatch("1088299152", new Object[]{walletHomeMyCardFragment, message});
                return;
            }
            Context context = walletHomeMyCardFragment.getContext();
            if (context == null) {
                return;
            }
            ve1.b bVar = new ve1.b(context);
            bVar.d(r.g(new ve1.b.a[]{new ve1.b.a(walletHomeMyCardFragment.getString(2131886776), 1), new ve1.b.a(walletHomeMyCardFragment.getString(2131886775), 0)}), new com.aliexpress.w.library.page.home.fragment2.a(walletHomeMyCardFragment));
            ve1.b.c(bVar.e(walletHomeMyCardFragment.getString(2131886777)), message).f();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "533117379")) {
            iSurgeon3.surgeon$dispatch("533117379", new Object[]{walletHomeMyCardFragment, message});
            return;
        }
        FragmentManager fragmentManager = walletHomeMyCardFragment.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        ResultDialog resultDialog = new ResultDialog();
        resultDialog.j = walletHomeMyCardFragment.getString(2131891581);
        resultDialog.h = message;
        resultDialog.i = walletHomeMyCardFragment.getString(2131891586);
        resultDialog.E2(ResultDialog.DialogStatus.NOTICE);
        resultDialog.show(fragmentManager, "WalletHomeMyCard");
    }

    public static void T2(WalletHomeMyCardFragment walletHomeMyCardFragment, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730335668")) {
            iSurgeon.surgeon$dispatch("1730335668", new Object[]{walletHomeMyCardFragment, objectRef, objectRef2});
            return;
        }
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "this$0");
        String str = (String) objectRef.element;
        String str2 = (String) objectRef2.element;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-579250864")) {
            iSurgeon2.surgeon$dispatch("-579250864", new Object[]{walletHomeMyCardFragment, str, str2, null});
            return;
        }
        FragmentManager fragmentManager = walletHomeMyCardFragment.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        ResultDialog resultDialog = new ResultDialog();
        resultDialog.j = str;
        resultDialog.h = str2;
        resultDialog.i = walletHomeMyCardFragment.getString(2131891586);
        resultDialog.E2(ResultDialog.DialogStatus.SUCCESS);
        resultDialog.k = null;
        resultDialog.show(fragmentManager, "WalletHomeMyCard");
    }

    public static void U2(WalletHomeMyCardFragment walletHomeMyCardFragment, SelectType selectType) {
        e0<Map<String, String>> e0VarI1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105651832")) {
            iSurgeon.surgeon$dispatch("105651832", new Object[]{walletHomeMyCardFragment, selectType});
            return;
        }
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "this$0");
        if (selectType == SelectType.MyCard) {
            AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel = walletHomeMyCardFragment.h;
            if (((aStoreWalletHomeMyCardModel == null || (e0VarI1 = aStoreWalletHomeMyCardModel.i1()) == null) ? null : (Map) e0VarI1.d()) == null) {
                AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel2 = walletHomeMyCardFragment.h;
                e0<Map<String, String>> e0VarI2 = aStoreWalletHomeMyCardModel2 != null ? aStoreWalletHomeMyCardModel2.i1() : null;
                if (e0VarI2 == null) {
                    return;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                e0VarI2.m(InstrumentAPI.support(iSurgeon2, "415252712") ? (Map) iSurgeon2.surgeon$dispatch("415252712", new Object[]{walletHomeMyCardFragment}) : new LinkedHashMap());
            }
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315378033")) {
            iSurgeon.surgeon$dispatch("1315378033", new Object[]{this});
            return;
        }
        super.H2();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.g = id1.a.k(activity);
            AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel = this.h;
            if (aStoreWalletHomeMyCardModel != null) {
                aStoreWalletHomeMyCardModel.j1().f(this, new com.alibaba.arch.lifecycle.c(new l<yd1.e, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment$initData$1$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((yd1.e) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull yd1.e eVar) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-2063729095")) {
                            iSurgeon2.surgeon$dispatch("-2063729095", new Object[]{this, eVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(eVar, "it");
                        FragmentManager fragmentManager = this.this$0.getFragmentManager();
                        Fragment fragmentB = fragmentManager != null ? fragmentManager.B("RemoveCardDialogFragment") : null;
                        if (fragmentB != null) {
                            RemoveCardDialogFragment removeCardDialogFragment = fragmentB instanceof RemoveCardDialogFragment ? (RemoveCardDialogFragment) fragmentB : null;
                            if (removeCardDialogFragment != null) {
                                removeCardDialogFragment.dismissAllowingStateLoss();
                            }
                        }
                        this.this$0.V2().J2(this.this$0);
                        FragmentManager fragmentManager2 = this.this$0.getFragmentManager();
                        if (fragmentManager2 != null) {
                            this.this$0.V2().show(fragmentManager2, "RemoveCardDialogFragment");
                        }
                    }
                }));
                aStoreWalletHomeMyCardModel.m1().f(this, new y(this, 1));
            }
            if (this.j) {
                ee1.b bVar = this.g;
                if (bVar == null) {
                    kotlin.jvm.internal.i.o("mWalletHomeViewModel");
                    throw null;
                }
                bVar.O0().f(this, new d0(this, 5));
            } else {
                AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel2 = this.h;
                e0<Map<String, String>> e0VarI1 = aStoreWalletHomeMyCardModel2 != null ? aStoreWalletHomeMyCardModel2.i1() : null;
                if (e0VarI1 != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    e0VarI1.m(InstrumentAPI.support(iSurgeon2, "415252712") ? (Map) iSurgeon2.surgeon$dispatch("415252712", new Object[]{this}) : new LinkedHashMap());
                }
            }
            ArrayList arrayList = this.f;
            arrayList.add(new vm.b("DidBindCardSuccessfulNotification", this));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1025437325")) {
                iSurgeon3.surgeon$dispatch("-1025437325", new Object[]{this});
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                vm.e.a().b((vm.b) it.next());
            }
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "873166892") ? (String) iSurgeon.surgeon$dispatch("873166892", new Object[]{this}) : "walletHomeMyCard";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157724995") ? (String) iSurgeon.surgeon$dispatch("-1157724995", new Object[]{this}) : "Cards_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final BaseFloorContainerViewModel P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519699410")) {
            return (AStoreWalletHomeMyCardModel) iSurgeon.surgeon$dispatch("1519699410", new Object[]{this});
        }
        if (this.h == null) {
            this.h = id1.a.i(this);
        }
        AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel = this.h;
        kotlin.jvm.internal.i.c(aStoreWalletHomeMyCardModel);
        return aStoreWalletHomeMyCardModel;
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860955786")) {
            iSurgeon.surgeon$dispatch("860955786", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = O2().a.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new g(com.aliexpress.service.utils.a.a(getContext(), 16.0f), 0, com.aliexpress.service.utils.a.a(getContext(), 12.0f), com.aliexpress.service.utils.a.a(getContext(), 12.0f), false));
        }
        AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel = this.h;
        lt.e eVarC1 = aStoreWalletHomeMyCardModel != null ? aStoreWalletHomeMyCardModel.c1() : null;
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.library.page.home.component.card2.g.a());
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.library.page.home.component.card2.i.a("safetyText"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.library.page.home.component.card2.b.a("bindButton"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.library.page.home.component.card2.h.a("emtpyCardManagement"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.library.page.home.component.card2.c.a("cardManageTitle"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.library.page.home.component.card2.e.a("cardTransaction"));
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void R2(@NotNull ANCAdapterHelper aNCAdapterHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911365973")) {
            iSurgeon.surgeon$dispatch("1911365973", new Object[]{this, aNCAdapterHelper});
            return;
        }
        kotlin.jvm.internal.i.f(aNCAdapterHelper, "viewHolderFactory");
        aNCAdapterHelper.o(com.aliexpress.w.library.page.home.component.card2.g.class, new CardViewHolder.a(this));
        aNCAdapterHelper.o(com.aliexpress.w.library.page.home.component.card2.i.class, new SafeTextViewHolder.a(this));
        aNCAdapterHelper.o(com.aliexpress.w.library.page.home.component.card2.b.class, new AddCardViewHolder.a(this));
        aNCAdapterHelper.o(com.aliexpress.w.library.page.home.component.card2.h.class, new EmptyCardViewHolder.a(this));
        aNCAdapterHelper.o(com.aliexpress.w.library.page.home.component.card2.c.class, new CardTitleViewHolder.a(this));
        aNCAdapterHelper.o(com.aliexpress.w.library.page.home.component.card2.e.class, new CardTransactionViewHolder.a(this));
    }

    @NotNull
    public final EventStatus U(@Nullable xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232224291")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("232224291", new Object[]{this, aVar});
        }
        if (aVar != null && "DidBindCardSuccessfulNotification".equals(aVar.a)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = getString(2131886693);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (aVar.a() instanceof Map) {
                Object objA = aVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
                Map map = (Map) objA;
                objectRef.element = map.get("title");
                objectRef2.element = map.get("content");
            }
            postDelayed(new com.aliexpress.module.cart.us.header.a(1, this, objectRef, objectRef2), 1000L);
            AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel = this.h;
            if (aStoreWalletHomeMyCardModel != null) {
                aStoreWalletHomeMyCardModel.e();
            }
        }
        return EventStatus.SUCCESS;
    }

    public final RemoveCardDialogFragment V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2052264051") ? (RemoveCardDialogFragment) iSurgeon.surgeon$dispatch("-2052264051", new Object[]{this}) : (RemoveCardDialogFragment) this.i.getValue();
    }

    public final void W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642975127")) {
            iSurgeon.surgeon$dispatch("1642975127", new Object[]{this, Boolean.FALSE});
        } else {
            this.j = false;
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment.RemoveCardDialogFragment.a
    public final void X0() {
        LiveData<com.alibaba.arch.lifecycle.b<yd1.e>> liveDataJ1;
        com.alibaba.arch.lifecycle.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579109902")) {
            iSurgeon.surgeon$dispatch("-1579109902", new Object[]{this});
            return;
        }
        AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel = this.h;
        yd1.e eVar = (aStoreWalletHomeMyCardModel == null || (liveDataJ1 = aStoreWalletHomeMyCardModel.j1()) == null || (bVar = (com.alibaba.arch.lifecycle.b) liveDataJ1.d()) == null) ? null : (yd1.e) bVar.b;
        if (eVar != null) {
            AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel2 = this.h;
            e0<yd1.e> e0VarN1 = aStoreWalletHomeMyCardModel2 != null ? aStoreWalletHomeMyCardModel2.n1() : null;
            if (e0VarN1 != null) {
                e0VarN1.m(eVar);
            }
        }
        V2().dismissAllowingStateLoss();
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537956710") ? (String) iSurgeon.surgeon$dispatch("1537956710", new Object[]{this}) : "Wallet_Cards_Page";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415907662") ? (String) iSurgeon.surgeon$dispatch("-415907662", new Object[]{this}) : "cards";
    }

    @Override // com.aliexpress.w.library.page.home.fragment.RemoveCardDialogFragment.a
    public final void h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1158003146")) {
            iSurgeon.surgeon$dispatch("-1158003146", new Object[]{this});
        } else {
            V2().dismissAllowingStateLoss();
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883416238")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("883416238", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815843775")) {
            iSurgeon.surgeon$dispatch("1815843775", new Object[]{this});
            return;
        }
        super.onDestroyView();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1851693808")) {
            iSurgeon2.surgeon$dispatch("1851693808", new Object[]{this});
            return;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            vm.e.a().g((vm.b) it.next());
        }
    }
}
