package com.aliexpress.w.library.page.open.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.moduleaidetail.ui.headerimage.n;
import com.aliexpress.android.moduleaidetail.ui.headerimage.o;
import com.aliexpress.android.moduleaisku.ui.u1;
import com.aliexpress.android.moduleaisku.ui.v1;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.common.bean.ProcessBar;
import com.aliexpress.w.library.page.open.bean.OpenSetAddressPageData;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import hd1.l;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenSetAddressFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenSetAddressFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenSetAddressFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenSetAddressFragment\n+ 2 Ext.kt\ncom/aliexpress/w/library/ext/ExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n144#2:277\n145#2,2:279\n147#2:282\n1855#3:278\n1856#3:281\n*S KotlinDebug\n*F\n+ 1 OpenSetAddressFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenSetAddressFragment\n*L\n88#1:277\n88#1:279,2\n88#1:282\n88#1:278\n88#1:281\n*E\n"})
public final class OpenSetAddressFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a t = new a();
    public l n;

    @Nullable
    public OpenSetAddressPageData o;
    public com.aliexpress.w.library.page.open.vm.a p;

    @NotNull
    public final me1.b q = new me1.b(new kv1.l<me1.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((me1.a) obj);
            return kotlin.l.a;
        }

        public final void invoke(@Nullable me1.a aVar) {
            String strE;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1188783637")) {
                iSurgeon.surgeon$dispatch("1188783637", new Object[]{this, aVar});
                return;
            }
            com.aliexpress.w.library.page.open.vm.a aVar2 = this.this$0.p;
            if (aVar2 == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            aVar2.X0(aVar);
            OpenSetAddressFragment openSetAddressFragment = this.this$0;
            String strJ = ke.i.j(openSetAddressFragment, openSetAddressFragment.getSPM_B(), "page_wallet_set_avs_choose", "Wallet_set_AVS_choose_click");
            String page = this.this$0.getPage();
            LinkedHashMap linkedHashMapS = i0.s(this.this$0.getKvMap());
            if (aVar == null || (strE = aVar.e()) == null) {
                strE = "";
            }
            linkedHashMapS.put("addressid", strE);
            kotlin.l lVar = kotlin.l.a;
            gd1.a.a(page, "choose_click", strJ, linkedHashMapS);
        }
    }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m12invoke();
            return kotlin.l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m12invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-579281817")) {
                iSurgeon.surgeon$dispatch("-579281817", new Object[]{this});
                return;
            }
            this.this$0.u3("", true);
            OpenSetAddressFragment openSetAddressFragment = this.this$0;
            gd1.a.a(this.this$0.getPage(), "choose_click_Add_New_Click", ke.i.j(openSetAddressFragment, openSetAddressFragment.getSPM_B(), "page_wallet_set_avs_add_new", "Wallet_set_AVS_choose_click_Add_New_Click"), this.this$0.getKvMap());
        }
    });

    @NotNull
    public final vm.b r = new vm.b("action_open_wallet_address_exit", new ym.b() { // from class: com.aliexpress.w.library.page.open.fragment.b
        public final EventStatus U(xm.a aVar) {
            return OpenSetAddressFragment.q3(this.a, aVar);
        }
    });

    @NotNull
    public final vm.b s = new vm.b("action_open_wallet_address_add", new com.aliexpress.module.cart.anc.engine.f(this, 3));

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenSetAddressFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-972541131") ? (OpenSetAddressFragment) iSurgeon.surgeon$dispatch("-972541131", new Object[]{this}) : new OpenSetAddressFragment();
        }
    }

    public static final class b extends RecyclerView.ItemDecoration {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Deprecated(message = "Deprecated in Java")
        public final void getItemOffsets(@NotNull Rect rect, int i, @NotNull RecyclerView recyclerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "960672263")) {
                iSurgeon.surgeon$dispatch("960672263", new Object[]{this, rect, Integer.valueOf(i), recyclerView});
                return;
            }
            kotlin.jvm.internal.i.f(rect, "outRect");
            kotlin.jvm.internal.i.f(recyclerView, "parent");
            OpenSetAddressFragment openSetAddressFragment = OpenSetAddressFragment.this;
            if (openSetAddressFragment.q.getCurrentList().get(i) instanceof me1.a) {
                if (i == openSetAddressFragment.q.getItemCount() - 1) {
                    rect.bottom = com.aliexpress.service.utils.a.a(recyclerView.getContext(), 97.5f);
                } else {
                    rect.bottom = com.aliexpress.service.utils.a.a(recyclerView.getContext(), 10.0f);
                }
            }
        }
    }

    public static void n3(OpenSetAddressFragment$initObserver$2 openSetAddressFragment$initObserver$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906675105")) {
            iSurgeon.surgeon$dispatch("1906675105", new Object[]{openSetAddressFragment$initObserver$2, obj});
        } else {
            openSetAddressFragment$initObserver$2.invoke(obj);
        }
    }

    public static void o3(OpenSetAddressFragment$initObserver$1 openSetAddressFragment$initObserver$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468665602")) {
            iSurgeon.surgeon$dispatch("1468665602", new Object[]{openSetAddressFragment$initObserver$1, obj});
        } else {
            openSetAddressFragment$initObserver$1.invoke(obj);
        }
    }

    public static void p3(OpenSetAddressFragment$initObserver$3 openSetAddressFragment$initObserver$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950282688")) {
            iSurgeon.surgeon$dispatch("-1950282688", new Object[]{openSetAddressFragment$initObserver$3, obj});
        } else {
            openSetAddressFragment$initObserver$3.invoke(obj);
        }
    }

    public static EventStatus q3(OpenSetAddressFragment openSetAddressFragment, xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339271598")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1339271598", new Object[]{openSetAddressFragment, aVar});
        }
        if (aVar == null) {
            return EventStatus.SUCCESS;
        }
        openSetAddressFragment.finishActivity();
        return EventStatus.SUCCESS;
    }

    public static EventStatus r3(OpenSetAddressFragment openSetAddressFragment, xm.a aVar) {
        String string;
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913293176")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-913293176", new Object[]{openSetAddressFragment, aVar});
        }
        if (aVar == null || openSetAddressFragment.p == null) {
            return EventStatus.SUCCESS;
        }
        Object objA = aVar.a();
        Long l = objA instanceof Long ? (Long) objA : null;
        String str = "";
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        com.aliexpress.w.library.page.open.vm.a aVar2 = openSetAddressFragment.p;
        if (aVar2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        Pair pair = new Pair("currentPage", openSetAddressFragment.f3());
        OpenSetAddressPageData openSetAddressPageData = openSetAddressFragment.o;
        if (openSetAddressPageData != null && (countryCode = openSetAddressPageData.getCountryCode()) != null) {
            str = countryCode;
        }
        aVar2.V0(i0.i(new Pair[]{pair, new Pair("walletCountry", str), new Pair("bizParams", new JSONObject(com.alibaba.global.payment.cards.d.a("userAddressId", string)).toJSONString()), new Pair("extensions", openSetAddressFragment.Y2())}));
        return EventStatus.SUCCESS;
    }

    public static void s3(OpenSetAddressFragment$initObserver$4 openSetAddressFragment$initObserver$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512273185")) {
            iSurgeon.surgeon$dispatch("-1512273185", new Object[]{openSetAddressFragment$initObserver$4, obj});
        } else {
            openSetAddressFragment$initObserver$4.invoke(obj);
        }
    }

    public static final void t3(final OpenSetAddressFragment openSetAddressFragment, OpenWalletData openWalletData) {
        openSetAddressFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588283863")) {
            iSurgeon.surgeon$dispatch("-1588283863", new Object[]{openSetAddressFragment, openWalletData});
            return;
        }
        openSetAddressFragment.M2(openWalletData);
        if (openWalletData.getStatus() == 3) {
            openSetAddressFragment.K2().O0().j(openWalletData);
        } else if (openWalletData.getDialogData() != null) {
            openSetAddressFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new kv1.l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$handleBindAddressResult$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ResultDialog.DialogStatus) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1267501176")) {
                        iSurgeon2.surgeon$dispatch("-1267501176", new Object[]{this, dialogStatus});
                    } else {
                        kotlin.jvm.internal.i.f(dialogStatus, "it");
                        this.this$0.finishActivity();
                    }
                }
            });
        } else {
            openSetAddressFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855748452")) {
            iSurgeon.surgeon$dispatch("-1855748452", new Object[]{this, view});
            return;
        }
        l lVarA = l.a(view);
        kotlin.jvm.internal.i.e(lVarA, "bind(root)");
        this.n = lVarA;
        OpenSetAddressPageData openSetAddressPageData = this.o;
        lVarA.e.setText(openSetAddressPageData != null ? openSetAddressPageData.getButtonText() : null);
        l lVar = this.n;
        if (lVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        lVar.c.setLayoutManager(new LinearLayoutManager(view.getContext()));
        l lVar2 = this.n;
        if (lVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        lVar2.c.setAdapter(this.q);
        l lVar3 = this.n;
        if (lVar3 != null) {
            lVar3.c.addItemDecoration(new b());
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696078710")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1696078710", new Object[]{this})).intValue();
        }
        return 2131560043;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084049122")) {
            iSurgeon.surgeon$dispatch("-2084049122", new Object[]{this});
            return;
        }
        super.H2();
        if (this.o == null) {
            return;
        }
        this.p = com.aliexpress.w.library.page.open.vm.c.a(this);
        OpenSetAddressPageData openSetAddressPageData = this.o;
        kotlin.jvm.internal.i.c(openSetAddressPageData);
        List<me1.e> listA = ke1.b.a(openSetAddressPageData);
        this.q.submitList(listA);
        Iterator<T> it = listA.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof me1.a));
        me1.a aVar = (me1.a) next;
        if (aVar == null) {
            l lVar = this.n;
            if (lVar == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            lVar.a.setVisibility(0);
            showLoading(true);
            u3("", false);
        } else {
            com.aliexpress.w.library.page.open.vm.a aVar2 = this.p;
            if (aVar2 == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            aVar2.X0(aVar);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1506366734")) {
            iSurgeon2.surgeon$dispatch("-1506366734", new Object[]{this});
            return;
        }
        com.aliexpress.w.library.page.open.vm.a aVar3 = this.p;
        if (aVar3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        aVar3.S0().f(this, new n(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return kotlin.l.a;
            }

            public final void invoke(Boolean bool) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1498381972")) {
                    iSurgeon3.surgeon$dispatch("-1498381972", new Object[]{this, bool});
                    return;
                }
                OpenSetAddressFragment openSetAddressFragment = this.this$0;
                kotlin.jvm.internal.i.e(bool, "it");
                openSetAddressFragment.showLoading(bool.booleanValue());
            }
        }, 3));
        com.aliexpress.w.library.page.open.vm.a aVar4 = this.p;
        if (aVar4 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        aVar4.T0().f(this, new o(new kv1.l<OpenWalletData, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OpenWalletData) obj);
                return kotlin.l.a;
            }

            public final void invoke(OpenWalletData openWalletData) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1708255837")) {
                    iSurgeon3.surgeon$dispatch("-1708255837", new Object[]{this, openWalletData});
                    return;
                }
                OpenSetAddressFragment openSetAddressFragment = this.this$0;
                kotlin.jvm.internal.i.e(openWalletData, "it");
                OpenSetAddressFragment.t3(openSetAddressFragment, openWalletData);
            }
        }, 3));
        com.aliexpress.w.library.page.open.vm.a aVar5 = this.p;
        if (aVar5 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        aVar5.P0().f(this, new u1(new kv1.l<SimpleViewModel.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SimpleViewModel.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(SimpleViewModel.a aVar6) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "708882107")) {
                    iSurgeon3.surgeon$dispatch("708882107", new Object[]{this, aVar6});
                    return;
                }
                this.this$0.R2(aVar6.c(), null);
                OpenSetAddressFragment openSetAddressFragment = this.this$0;
                String strJ = ke.i.j(openSetAddressFragment, openSetAddressFragment.getSPM_B(), "page_wallet_set_avs_save_error", "Wallet_set_AVS_Save_Error_Exp");
                String page = this.this$0.getPage();
                kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
                gd1.a.b(page, "Save_Error_Exp", strJ, this.this$0.getKvMap());
            }
        }, 2));
        com.aliexpress.w.library.page.open.vm.a aVar6 = this.p;
        if (aVar6 != null) {
            aVar6.W0().f(this, new v1(new kv1.l<me1.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$1(OpenSetAddressFragment openSetAddressFragment, me1.a aVar7, View view) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-620740371")) {
                        iSurgeon3.surgeon$dispatch("-620740371", new Object[]{openSetAddressFragment, aVar7, view});
                        return;
                    }
                    kotlin.jvm.internal.i.f(openSetAddressFragment, "this$0");
                    openSetAddressFragment.u3(aVar7.e(), true);
                    String strJ = ke.i.j(openSetAddressFragment, openSetAddressFragment.getSPM_B(), "page_wallet_set_avs_next", "Wallet_set_AVS_Next_Click");
                    String page = openSetAddressFragment.getPage();
                    LinkedHashMap linkedHashMapS = i0.s(openSetAddressFragment.getKvMap());
                    linkedHashMapS.put("addressid", aVar7.e());
                    kotlin.l lVar2 = kotlin.l.a;
                    gd1.a.a(page, "Next_Click", strJ, linkedHashMapS);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((me1.a) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable me1.a aVar7) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "711379839")) {
                        iSurgeon3.surgeon$dispatch("711379839", new Object[]{this, aVar7});
                        return;
                    }
                    if (aVar7 == null) {
                        l lVar2 = this.this$0.n;
                        if (lVar2 != null) {
                            lVar2.e.setUse(false);
                            return;
                        } else {
                            kotlin.jvm.internal.i.o("binding");
                            throw null;
                        }
                    }
                    l lVar3 = this.this$0.n;
                    if (lVar3 == null) {
                        kotlin.jvm.internal.i.o("binding");
                        throw null;
                    }
                    lVar3.e.setUse(true);
                    this.this$0.q.q(aVar7);
                    OpenSetAddressFragment openSetAddressFragment = this.this$0;
                    l lVar4 = openSetAddressFragment.n;
                    if (lVar4 != null) {
                        lVar4.e.setOnClickListener(new com.aliexpress.module.global.payment.front.ui.e(openSetAddressFragment, aVar7, 1));
                    } else {
                        kotlin.jvm.internal.i.o("binding");
                        throw null;
                    }
                }
            }, 2));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733000772")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-733000772", new Object[]{this});
        }
        l lVar = this.n;
        if (lVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = lVar.b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "binding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631896383")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-631896383", new Object[]{this});
        }
        l lVar = this.n;
        if (lVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = lVar.d;
        kotlin.jvm.internal.i.e(openWalletPageBar, "binding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143039550") ? (String) iSurgeon.surgeon$dispatch("1143039550", new Object[]{this}) : "set_address_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119177073")) {
            return (String) iSurgeon.surgeon$dispatch("-2119177073", new Object[]{this});
        }
        OpenSetAddressPageData openSetAddressPageData = this.o;
        return (openSetAddressPageData == null || (countryCode = openSetAddressPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "260864402") ? (Map) iSurgeon.surgeon$dispatch("260864402", new Object[]{this}) : h3(i0.e());
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1530839789") ? (String) iSurgeon.surgeon$dispatch("-1530839789", new Object[]{this}) : "Wallet_set_AVS";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059318619") ? (String) iSurgeon.surgeon$dispatch("-1059318619", new Object[]{this}) : "wallet_set_avs";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854019118")) {
            iSurgeon.surgeon$dispatch("-1854019118", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Back_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628151385")) {
            iSurgeon.surgeon$dispatch("1628151385", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Exit_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834602365")) {
            iSurgeon.surgeon$dispatch("-1834602365", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenSetAddressPageData openSetAddressPageData = (OpenSetAddressPageData) JSON.toJavaObject(jSONObject, OpenSetAddressPageData.class);
            if (openSetAddressPageData != null) {
                this.o = openSetAddressPageData;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419610463")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1419610463", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565050903")) {
            iSurgeon.surgeon$dispatch("565050903", new Object[]{this});
            return;
        }
        super.onDestroy();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "921372864")) {
            iSurgeon2.surgeon$dispatch("921372864", new Object[]{this});
        } else {
            vm.e.a().g(this.r);
            vm.e.a().g(this.s);
        }
    }

    public final void u3(String str, boolean z) {
        String title;
        ProcessBar processBar;
        ProcessBar processBar2;
        int currentStep = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1034778236")) {
            iSurgeon.surgeon$dispatch("-1034778236", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1448992679")) {
            iSurgeon2.surgeon$dispatch("-1448992679", new Object[]{this});
        } else {
            vm.e.a().b(this.r);
            vm.e.a().b(this.s);
        }
        Bundle bundle = new Bundle();
        Navigation navigationC3 = c3();
        if (navigationC3 == null || (title = navigationC3.getTitle()) == null) {
            title = "";
        }
        bundle.putString("pageTitle", title);
        bundle.putBoolean("canBack", z);
        bundle.putString("addressId", str);
        OpenSetAddressPageData openSetAddressPageData = this.o;
        bundle.putString("country", openSetAddressPageData != null ? openSetAddressPageData.getCountryCode() : null);
        OpenSetAddressPageData openSetAddressPageData2 = this.o;
        bundle.putString("title", openSetAddressPageData2 != null ? openSetAddressPageData2.getTitle() : null);
        OpenSetAddressPageData openSetAddressPageData3 = this.o;
        bundle.putString("content", openSetAddressPageData3 != null ? openSetAddressPageData3.getSubTitle() : null);
        Navigation navigationC4 = c3();
        bundle.putInt("stepAll", (navigationC4 == null || (processBar2 = navigationC4.getProcessBar()) == null) ? 0 : processBar2.getTotalSteps());
        Navigation navigationC5 = c3();
        if (navigationC5 != null && (processBar = navigationC5.getProcessBar()) != null) {
            currentStep = processBar.getCurrentStep();
        }
        bundle.putInt("step", currentStep);
        OpenSetAddressPageData openSetAddressPageData4 = this.o;
        bundle.putString("phone", openSetAddressPageData4 != null ? openSetAddressPageData4.getPhone() : null);
        OpenSetAddressPageData openSetAddressPageData5 = this.o;
        bundle.putString("phonePrefixCode", openSetAddressPageData5 != null ? openSetAddressPageData5.getPhoneAreaCode() : null);
        pe1.a aVar = pe1.a.a;
        OpenSourceData openSourceDataD = aVar.d();
        bundle.putString("source", openSourceDataD != null ? openSourceDataD.getSource() : null);
        bundle.putString("biz_scene", aVar.c());
        OpenSetAddressPageData openSetAddressPageData6 = this.o;
        bundle.putString("channel", openSetAddressPageData6 != null ? openSetAddressPageData6.getAddressChannel() : null);
        Nav.d(getContext()).C(bundle).z("https://m.aliexpress.com/w/addaddress.htm");
    }
}
