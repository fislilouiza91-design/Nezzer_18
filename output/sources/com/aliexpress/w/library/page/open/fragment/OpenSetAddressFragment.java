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
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.common.bean.ProcessBar;
import com.aliexpress.w.library.page.open.bean.OpenSetAddressPageData;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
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

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final a f40646t = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f40647n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public OpenSetAddressPageData f40648o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.aliexpress.w.library.page.open.vm.a f40649p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final me1.b f40650q = new me1.b(new kv1.l<me1.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        @Override // kv1.l
        public /* bridge */ /* synthetic */ kotlin.l invoke(me1.a aVar) {
            invoke2(aVar);
            return kotlin.l.f58020a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@Nullable me1.a aVar) {
            String strE;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1188783637")) {
                iSurgeon.surgeon$dispatch("1188783637", new Object[]{this, aVar});
                return;
            }
            com.aliexpress.w.library.page.open.vm.a aVar2 = this.this$0.f40649p;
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
            kotlin.l lVar = kotlin.l.f58020a;
            gd1.a.a(page, "choose_click", strJ, linkedHashMapS);
        }
    }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$adapter$2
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

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final vm.b f40651r = new vm.b("action_open_wallet_address_exit", new ym.b() { // from class: com.aliexpress.w.library.page.open.fragment.b
        @Override // ym.b
        public final EventStatus U(xm.a aVar) {
            return OpenSetAddressFragment.q3(this.f40736a, aVar);
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final vm.b f40652s = new vm.b("action_open_wallet_address_add", new com.aliexpress.module.cart.anc.engine.f(this, 3));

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

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        @Deprecated(message = "Deprecated in Java")
        public final void getItemOffsets(@NotNull Rect outRect, int i12, @NotNull RecyclerView parent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "960672263")) {
                iSurgeon.surgeon$dispatch("960672263", new Object[]{this, outRect, Integer.valueOf(i12), parent});
                return;
            }
            kotlin.jvm.internal.i.f(outRect, "outRect");
            kotlin.jvm.internal.i.f(parent, "parent");
            OpenSetAddressFragment openSetAddressFragment = OpenSetAddressFragment.this;
            if (openSetAddressFragment.f40650q.getCurrentList().get(i12) instanceof me1.a) {
                if (i12 == openSetAddressFragment.f40650q.getItemCount() - 1) {
                    outRect.bottom = com.aliexpress.service.utils.a.a(parent.getContext(), 97.5f);
                } else {
                    outRect.bottom = com.aliexpress.service.utils.a.a(parent.getContext(), 10.0f);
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
        if (aVar == null || openSetAddressFragment.f40649p == null) {
            return EventStatus.SUCCESS;
        }
        Object objA = aVar.a();
        Long l12 = objA instanceof Long ? (Long) objA : null;
        String str = "";
        if (l12 == null || (string = l12.toString()) == null) {
            string = "";
        }
        com.aliexpress.w.library.page.open.vm.a aVar2 = openSetAddressFragment.f40649p;
        if (aVar2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        Pair pair = new Pair("currentPage", openSetAddressFragment.f3());
        OpenSetAddressPageData openSetAddressPageData = openSetAddressFragment.f40648o;
        if (openSetAddressPageData != null && (countryCode = openSetAddressPageData.getCountryCode()) != null) {
            str = countryCode;
        }
        aVar2.V0(i0.i(pair, new Pair("walletCountry", str), new Pair("bizParams", new JSONObject((Map<String, Object>) com.alibaba.global.payment.cards.d.a("userAddressId", string)).toJSONString()), new Pair("extensions", openSetAddressFragment.Y2())));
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

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(ResultDialog.DialogStatus dialogStatus) {
                    invoke2(dialogStatus);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ResultDialog.DialogStatus it) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1267501176")) {
                        iSurgeon2.surgeon$dispatch("-1267501176", new Object[]{this, it});
                    } else {
                        kotlin.jvm.internal.i.f(it, "it");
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
        this.f40647n = lVarA;
        OpenSetAddressPageData openSetAddressPageData = this.f40648o;
        lVarA.f54767e.setText(openSetAddressPageData != null ? openSetAddressPageData.getButtonText() : null);
        l lVar = this.f40647n;
        if (lVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        lVar.f54765c.setLayoutManager(new LinearLayoutManager(view.getContext()));
        l lVar2 = this.f40647n;
        if (lVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        lVar2.f54765c.setAdapter(this.f40650q);
        l lVar3 = this.f40647n;
        if (lVar3 != null) {
            lVar3.f54765c.addItemDecoration(new b());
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
        int i12 = 2;
        int i13 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084049122")) {
            iSurgeon.surgeon$dispatch("-2084049122", new Object[]{this});
            return;
        }
        super.H2();
        if (this.f40648o == null) {
            return;
        }
        this.f40649p = com.aliexpress.w.library.page.open.vm.c.a(this);
        OpenSetAddressPageData openSetAddressPageData = this.f40648o;
        kotlin.jvm.internal.i.c(openSetAddressPageData);
        List<me1.e> listA = ke1.b.a(openSetAddressPageData);
        this.f40650q.submitList(listA);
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
            l lVar = this.f40647n;
            if (lVar == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            lVar.f54763a.setVisibility(0);
            showLoading(true);
            u3("", false);
        } else {
            com.aliexpress.w.library.page.open.vm.a aVar2 = this.f40649p;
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
        com.aliexpress.w.library.page.open.vm.a aVar3 = this.f40649p;
        if (aVar3 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        aVar3.S0().f(this, new n(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$1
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
            public final void invoke2(Boolean it2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1498381972")) {
                    iSurgeon3.surgeon$dispatch("-1498381972", new Object[]{this, it2});
                    return;
                }
                OpenSetAddressFragment openSetAddressFragment = this.this$0;
                kotlin.jvm.internal.i.e(it2, "it");
                openSetAddressFragment.showLoading(it2.booleanValue());
            }
        }, i13));
        com.aliexpress.w.library.page.open.vm.a aVar4 = this.f40649p;
        if (aVar4 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        aVar4.T0().f(this, new o(new kv1.l<OpenWalletData, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(OpenWalletData openWalletData) {
                invoke2(openWalletData);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OpenWalletData it2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1708255837")) {
                    iSurgeon3.surgeon$dispatch("-1708255837", new Object[]{this, it2});
                    return;
                }
                OpenSetAddressFragment openSetAddressFragment = this.this$0;
                kotlin.jvm.internal.i.e(it2, "it");
                OpenSetAddressFragment.t3(openSetAddressFragment, it2);
            }
        }, i13));
        com.aliexpress.w.library.page.open.vm.a aVar5 = this.f40649p;
        if (aVar5 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        aVar5.P0().f(this, new u1(new kv1.l<SimpleViewModel.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(SimpleViewModel.a aVar6) {
                invoke2(aVar6);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SimpleViewModel.a aVar6) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "708882107")) {
                    iSurgeon3.surgeon$dispatch("708882107", new Object[]{this, aVar6});
                    return;
                }
                this.this$0.R2(aVar6.c(), null);
                OpenSetAddressFragment openSetAddressFragment = this.this$0;
                String spm = ke.i.j(openSetAddressFragment, openSetAddressFragment.getSPM_B(), "page_wallet_set_avs_save_error", "Wallet_set_AVS_Save_Error_Exp");
                String page = this.this$0.getPage();
                kotlin.jvm.internal.i.e(spm, "spm");
                gd1.a.b(page, "Save_Error_Exp", spm, this.this$0.getKvMap());
            }
        }, i12));
        com.aliexpress.w.library.page.open.vm.a aVar6 = this.f40649p;
        if (aVar6 != null) {
            aVar6.W0().f(this, new v1(new OpenSetAddressFragment$initObserver$4(this), i12));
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
        l lVar = this.f40647n;
        if (lVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = lVar.f54764b;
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
        l lVar = this.f40647n;
        if (lVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = lVar.f54766d;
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
        OpenSetAddressPageData openSetAddressPageData = this.f40648o;
        return (openSetAddressPageData == null || (countryCode = openSetAddressPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.framework.base.AEBasicFragment, tf0.b, ke.e
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "260864402") ? (Map) iSurgeon.surgeon$dispatch("260864402", new Object[]{this}) : h3(i0.e());
    }

    @Override // tf0.b, ke.e
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1530839789") ? (String) iSurgeon.surgeon$dispatch("-1530839789", new Object[]{this}) : "Wallet_set_AVS";
    }

    @Override // tf0.b, ke.f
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
                this.f40648o = openSetAddressPageData;
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment, tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419610463")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1419610463", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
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
            vm.e.a().g(this.f40651r);
            vm.e.a().g(this.f40652s);
        }
    }

    public final void u3(String str, boolean z12) {
        String title;
        ProcessBar processBar;
        ProcessBar processBar2;
        int currentStep = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1034778236")) {
            iSurgeon.surgeon$dispatch("-1034778236", new Object[]{this, str, Boolean.valueOf(z12)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1448992679")) {
            iSurgeon2.surgeon$dispatch("-1448992679", new Object[]{this});
        } else {
            vm.e.a().b(this.f40651r);
            vm.e.a().b(this.f40652s);
        }
        Bundle bundle = new Bundle();
        Navigation navigationC3 = c3();
        if (navigationC3 == null || (title = navigationC3.getTitle()) == null) {
            title = "";
        }
        bundle.putString("pageTitle", title);
        bundle.putBoolean("canBack", z12);
        bundle.putString("addressId", str);
        OpenSetAddressPageData openSetAddressPageData = this.f40648o;
        bundle.putString("country", openSetAddressPageData != null ? openSetAddressPageData.getCountryCode() : null);
        OpenSetAddressPageData openSetAddressPageData2 = this.f40648o;
        bundle.putString("title", openSetAddressPageData2 != null ? openSetAddressPageData2.getTitle() : null);
        OpenSetAddressPageData openSetAddressPageData3 = this.f40648o;
        bundle.putString("content", openSetAddressPageData3 != null ? openSetAddressPageData3.getSubTitle() : null);
        Navigation navigationC4 = c3();
        bundle.putInt("stepAll", (navigationC4 == null || (processBar2 = navigationC4.getProcessBar()) == null) ? 0 : processBar2.getTotalSteps());
        Navigation navigationC5 = c3();
        if (navigationC5 != null && (processBar = navigationC5.getProcessBar()) != null) {
            currentStep = processBar.getCurrentStep();
        }
        bundle.putInt("step", currentStep);
        OpenSetAddressPageData openSetAddressPageData4 = this.f40648o;
        bundle.putString("phone", openSetAddressPageData4 != null ? openSetAddressPageData4.getPhone() : null);
        OpenSetAddressPageData openSetAddressPageData5 = this.f40648o;
        bundle.putString("phonePrefixCode", openSetAddressPageData5 != null ? openSetAddressPageData5.getPhoneAreaCode() : null);
        pe1.a aVar = pe1.a.f65599a;
        OpenSourceData openSourceDataD = aVar.d();
        bundle.putString("source", openSourceDataD != null ? openSourceDataD.getSource() : null);
        bundle.putString("biz_scene", aVar.c());
        OpenSetAddressPageData openSetAddressPageData6 = this.f40648o;
        bundle.putString(WidgetConstant.CHANNEL, openSetAddressPageData6 != null ? openSetAddressPageData6.getAddressChannel() : null);
        Nav.d(getContext()).C(bundle).z("https://m.aliexpress.com/w/addaddress.htm");
    }
}
