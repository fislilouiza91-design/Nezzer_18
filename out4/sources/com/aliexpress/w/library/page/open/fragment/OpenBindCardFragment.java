package com.aliexpress.w.library.page.open.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.aeaicart.ui.j;
import com.aliexpress.android.moduleaisku.viewmodel.a1;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.bean.CardItem;
import com.aliexpress.w.library.page.open.bean.OpenBindCardPageData;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.taobao.accs.utl.BaseMonitor;
import hd1.r;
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
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenBindCardFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenBindCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenBindCardFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenBindCardFragment\n+ 2 Ext.kt\ncom/aliexpress/w/library/ext/ExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n144#2:306\n145#2,2:308\n147#2:311\n1855#3:307\n1856#3:310\n1#4:312\n*S KotlinDebug\n*F\n+ 1 OpenBindCardFragment.kt\ncom/aliexpress/w/library/page/open/fragment/OpenBindCardFragment\n*L\n84#1:306\n84#1:308,2\n84#1:311\n84#1:307\n84#1:310\n*E\n"})
public class OpenBindCardFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a t = new a();
    public r o;

    @Nullable
    public OpenBindCardPageData p;
    public com.aliexpress.w.library.page.open.vm.d q;

    @Nullable
    public vm.b r;

    @NotNull
    public final ne1.d n = new ne1.d(new l<String, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$adapter$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return kotlin.l.a;
        }

        public final void invoke(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "811862839")) {
                iSurgeon.surgeon$dispatch("811862839", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "redirectUrl");
                Nav.d(this.this$0.getContext()).z(str);
            }
        }
    }, new l<ne1.c, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$adapter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ne1.c) obj);
            return kotlin.l.a;
        }

        public final void invoke(@Nullable ne1.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1914217541")) {
                iSurgeon.surgeon$dispatch("-1914217541", new Object[]{this, cVar});
            } else {
                this.this$0.w3().X0(cVar);
            }
        }
    });

    @NotNull
    public final io.reactivex.disposables.a s = new io.reactivex.disposables.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenBindCardFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-529729345") ? (OpenBindCardFragment) iSurgeon.surgeon$dispatch("-529729345", new Object[]{this}) : new OpenBindCardFragment();
        }
    }

    public static final class b extends RecyclerView.ItemDecoration {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Deprecated(message = "Deprecated in Java")
        public final void getItemOffsets(@NotNull Rect rect, int i, @NotNull RecyclerView recyclerView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-589965780")) {
                iSurgeon.surgeon$dispatch("-589965780", new Object[]{this, rect, Integer.valueOf(i), recyclerView});
                return;
            }
            kotlin.jvm.internal.i.f(rect, "outRect");
            kotlin.jvm.internal.i.f(recyclerView, "parent");
            OpenBindCardFragment openBindCardFragment = OpenBindCardFragment.this;
            if (openBindCardFragment.n.getCurrentList().get(i) instanceof ne1.e) {
                rect.bottom = com.aliexpress.service.utils.a.a(recyclerView.getContext(), 6.5f);
            }
            if ((openBindCardFragment.n.getCurrentList().get(i) instanceof ne1.c) || (openBindCardFragment.n.getCurrentList().get(i) instanceof ne1.b)) {
                rect.top = com.aliexpress.service.utils.a.a(recyclerView.getContext(), 10.0f);
            }
            if (openBindCardFragment.n.getCurrentList().get(i) instanceof ne1.i) {
                rect.top = com.aliexpress.service.utils.a.a(recyclerView.getContext(), 16.0f);
            }
        }
    }

    public static EventStatus n3(OpenBindCardFragment openBindCardFragment, xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097957488")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1097957488", new Object[]{openBindCardFragment, aVar});
        }
        kotlin.jvm.internal.i.f(openBindCardFragment, "this$0");
        if (aVar != null && "DidBindCardSuccessfulNotification".equals(aVar.a) && openBindCardFragment.q != null) {
            e0<Map<String, String>> e0VarT0 = openBindCardFragment.K2().T0();
            Pair pair = new Pair("currentPage", openBindCardFragment.f3());
            String strC = pe1.a.a.c();
            if (strC == null) {
                strC = "";
            }
            e0VarT0.m(i0.i(new Pair[]{pair, new Pair(OpenSourceData.BIZ_SCENE_URL, strC)}));
            FragmentManager fragmentManager = openBindCardFragment.getFragmentManager();
            if (fragmentManager != null) {
                fragmentManager.P();
            }
        }
        return EventStatus.SUCCESS;
    }

    public static void o3(OpenBindCardFragment$initObserver$4 openBindCardFragment$initObserver$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462793944")) {
            iSurgeon.surgeon$dispatch("1462793944", new Object[]{openBindCardFragment$initObserver$4, obj});
        } else {
            openBindCardFragment$initObserver$4.invoke(obj);
        }
    }

    public static void p3(OpenBindCardFragment$initObserver$3 openBindCardFragment$initObserver$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1024784441")) {
            iSurgeon.surgeon$dispatch("1024784441", new Object[]{openBindCardFragment$initObserver$3, obj});
        } else {
            openBindCardFragment$initObserver$3.invoke(obj);
        }
    }

    public static void q3(OpenBindCardFragment$initObserver$2 openBindCardFragment$initObserver$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586774938")) {
            iSurgeon.surgeon$dispatch("586774938", new Object[]{openBindCardFragment$initObserver$2, obj});
        } else {
            openBindCardFragment$initObserver$2.invoke(obj);
        }
    }

    public static void r3(OpenBindCardFragment$initObserver$1 openBindCardFragment$initObserver$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148765435")) {
            iSurgeon.surgeon$dispatch("148765435", new Object[]{openBindCardFragment$initObserver$1, obj});
        } else {
            openBindCardFragment$initObserver$1.invoke(obj);
        }
    }

    public static final void s3(final OpenBindCardFragment openBindCardFragment, OpenWalletData openWalletData) {
        final Context context;
        openBindCardFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461038354")) {
            iSurgeon.surgeon$dispatch("-461038354", new Object[]{openBindCardFragment, openWalletData});
            return;
        }
        openBindCardFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status != 1) {
            if (status != 3) {
                return;
            }
            openBindCardFragment.K2().O0().j(openWalletData);
        } else {
            OpenBindCardPageData openBindCardPageData = openBindCardFragment.p;
            if (!kotlin.jvm.internal.i.a(openBindCardPageData != null ? openBindCardPageData.getOperateType() : null, "changRepaymentCard") || (context = openBindCardFragment.getContext()) == null || openWalletData.getDialogData() == null) {
                return;
            }
            openBindCardFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new l<ResultDialog.DialogStatus, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$handleBindCardResult$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ResultDialog.DialogStatus) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-121478451")) {
                        iSurgeon2.surgeon$dispatch("-121478451", new Object[]{this, dialogStatus});
                        return;
                    }
                    kotlin.jvm.internal.i.f(dialogStatus, "it");
                    OpenBindCardPageData openBindCardPageDataV3 = this.this$0.v3();
                    if (kotlin.jvm.internal.i.a(openBindCardPageDataV3 != null ? openBindCardPageDataV3.getOperateType() : null, "changRepaymentCard")) {
                        l2.a.b(context).d(new Intent("refresh_pad_home"));
                    }
                    this.this$0.finishActivity();
                }
            });
        }
    }

    public static final void t3(OpenBindCardFragment openBindCardFragment, OpenWalletData.DialogData dialogData) {
        openBindCardFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903113838")) {
            iSurgeon.surgeon$dispatch("-903113838", new Object[]{openBindCardFragment, dialogData});
            return;
        }
        ResultDialog resultDialog = new ResultDialog();
        resultDialog.j = dialogData.getTitle();
        resultDialog.h = dialogData.getText();
        resultDialog.i = dialogData.getConfirmBtnText();
        resultDialog.E2(ResultDialog.DialogStatus.FALSE);
        OpenWalletBaseFragment.i.a(openBindCardFragment.getFragmentManager());
        FragmentManager fragmentManager = openBindCardFragment.getFragmentManager();
        if (fragmentManager != null) {
            resultDialog.show(fragmentManager, "tip_dialog");
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1471160791")) {
            iSurgeon.surgeon$dispatch("1471160791", new Object[]{this, view});
            return;
        }
        r rVarA = r.a(view);
        kotlin.jvm.internal.i.e(rVarA, "bind(root)");
        this.o = rVarA;
        rVarA.c.setLayoutManager(new LinearLayoutManager(view.getContext()));
        r rVar = this.o;
        if (rVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        rVar.c.setAdapter(this.n);
        r rVar2 = this.o;
        if (rVar2 != null) {
            rVar2.c.addItemDecoration(new b());
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521164229")) {
            return ((Integer) iSurgeon.surgeon$dispatch("521164229", new Object[]{this})).intValue();
        }
        return 2131560049;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$initObserver$1] */
    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1704951869")) {
            iSurgeon.surgeon$dispatch("-1704951869", new Object[]{this});
            return;
        }
        super.H2();
        if (this.p == null) {
            return;
        }
        com.aliexpress.w.library.page.open.vm.d dVarX3 = x3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1294812251")) {
            iSurgeon2.surgeon$dispatch("1294812251", new Object[]{this, dVarX3});
        } else {
            kotlin.jvm.internal.i.f(dVarX3, "<set-?>");
            this.q = dVarX3;
        }
        OpenBindCardPageData openBindCardPageData = this.p;
        kotlin.jvm.internal.i.c(openBindCardPageData);
        List<ne1.h> listA = ke1.a.a(openBindCardPageData);
        this.n.submitList(listA);
        Iterator<T> it = listA.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof ne1.c));
        ne1.c cVar = (ne1.c) next;
        if (cVar != null && cVar.i()) {
            w3().X0(cVar);
        }
        r rVar = this.o;
        if (rVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenBindCardPageData openBindCardPageData2 = this.p;
        kotlin.jvm.internal.i.c(openBindCardPageData2);
        rVar.e.setText(openBindCardPageData2.getButtonText());
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1491312361")) {
            iSurgeon3.surgeon$dispatch("-1491312361", new Object[]{this});
        } else {
            LiveData<Boolean> liveDataS0 = w3().S0();
            final ?? r3 = new l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$initObserver$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Boolean) obj);
                    return kotlin.l.a;
                }

                public final void invoke(Boolean bool) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-753582575")) {
                        iSurgeon4.surgeon$dispatch("-753582575", new Object[]{this, bool});
                        return;
                    }
                    OpenBindCardFragment openBindCardFragment = this.this$0;
                    kotlin.jvm.internal.i.e(bool, "it");
                    openBindCardFragment.showLoading(bool.booleanValue());
                }
            };
            liveDataS0.f(this, new f0() { // from class: com.aliexpress.w.library.page.open.fragment.a
                public final void onChanged(Object obj) {
                    OpenBindCardFragment.r3(r3, obj);
                }
            });
            w3().T0().f(this, new a1(new l<OpenWalletData, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$initObserver$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OpenWalletData) obj);
                    return kotlin.l.a;
                }

                public final void invoke(OpenWalletData openWalletData) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-2121413602")) {
                        iSurgeon4.surgeon$dispatch("-2121413602", new Object[]{this, openWalletData});
                        return;
                    }
                    OpenBindCardFragment openBindCardFragment = this.this$0;
                    kotlin.jvm.internal.i.e(openWalletData, "it");
                    OpenBindCardFragment.s3(openBindCardFragment, openWalletData);
                }
            }, 2));
            w3().P0().f(this, new com.aliexpress.module.navigation.ahe.c(new l<SimpleViewModel.a, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$initObserver$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SimpleViewModel.a) obj);
                    return kotlin.l.a;
                }

                public final void invoke(SimpleViewModel.a aVar) {
                    String operateType;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-942225546")) {
                        iSurgeon4.surgeon$dispatch("-942225546", new Object[]{this, aVar});
                        return;
                    }
                    if (aVar.b() == null) {
                        this.this$0.R2(aVar.c(), null);
                    } else {
                        OpenBindCardFragment.t3(this.this$0, aVar.b());
                    }
                    OpenBindCardFragment openBindCardFragment = this.this$0;
                    String strJ = ke.i.j(openBindCardFragment, openBindCardFragment.getSPM_B(), "page_wallet_pad_paycard_error", "Wallet_PaD_PayCard_error_exp");
                    String page = this.this$0.getPage();
                    kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
                    OpenBindCardFragment openBindCardFragment2 = this.this$0;
                    LinkedHashMap linkedHashMapS = i0.s(openBindCardFragment2.getKvMap());
                    OpenBindCardFragment openBindCardFragment3 = this.this$0;
                    linkedHashMapS.put("errorCode", aVar.a());
                    linkedHashMapS.put(ErrorResponseData.JSON_ERROR_MESSAGE, aVar.c());
                    OpenBindCardPageData openBindCardPageDataV3 = openBindCardFragment3.v3();
                    if (openBindCardPageDataV3 == null || (operateType = openBindCardPageDataV3.getOperateType()) == null) {
                        operateType = BaseMonitor.ALARM_POINT_BIND;
                    }
                    linkedHashMapS.put("operate_type", operateType);
                    kotlin.l lVar = kotlin.l.a;
                    gd1.a.b(page, "error_exp", strJ, openBindCardFragment2.h3(linkedHashMapS));
                }
            }, 1));
            w3().W0().f(this, new j(new l<ne1.c, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenBindCardFragment$initObserver$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$2(OpenBindCardFragment openBindCardFragment, ne1.c cVar2, View view) {
                    String operateType;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1825579028")) {
                        iSurgeon4.surgeon$dispatch("-1825579028", new Object[]{openBindCardFragment, cVar2, view});
                        return;
                    }
                    kotlin.jvm.internal.i.f(openBindCardFragment, "this$0");
                    openBindCardFragment.y3(cVar2);
                    String strJ = ke.i.j(openBindCardFragment, openBindCardFragment.getSPM_B(), "page_wallet_set_padcard_next", "Wallet_Set_PaDCard_next_click");
                    String page = openBindCardFragment.getPage();
                    Map<String, String> kvMap = openBindCardFragment.getKvMap();
                    kvMap.put("card_bin", cVar2.d());
                    kvMap.put("card_brand", cVar2.c());
                    OpenBindCardPageData openBindCardPageDataV3 = openBindCardFragment.v3();
                    if (openBindCardPageDataV3 == null || (operateType = openBindCardPageDataV3.getOperateType()) == null) {
                        operateType = BaseMonitor.ALARM_POINT_BIND;
                    }
                    kvMap.put("operate_type", operateType);
                    kotlin.l lVar = kotlin.l.a;
                    gd1.a.a(page, "Next_click", strJ, kvMap);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ne1.c) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable ne1.c cVar2) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-429572146")) {
                        iSurgeon4.surgeon$dispatch("-429572146", new Object[]{this, cVar2});
                        return;
                    }
                    if (cVar2 == null) {
                        r rVar2 = this.this$0.o;
                        if (rVar2 != null) {
                            rVar2.e.setUse(false);
                            return;
                        } else {
                            kotlin.jvm.internal.i.o("binding");
                            throw null;
                        }
                    }
                    OpenBindCardFragment openBindCardFragment = this.this$0;
                    String strJ = ke.i.j(openBindCardFragment, openBindCardFragment.getSPM_B(), "page_wallet_set_padcard_choose", "Wallet_Set_PaDCard_choose_click");
                    String page = this.this$0.getPage();
                    Map<String, String> kvMap = this.this$0.getKvMap();
                    kvMap.put("card_bin", cVar2.d());
                    kvMap.put("card_brand", cVar2.c());
                    kotlin.l lVar = kotlin.l.a;
                    gd1.a.a(page, "choose_click", strJ, kvMap);
                    r rVar3 = this.this$0.o;
                    if (rVar3 == null) {
                        kotlin.jvm.internal.i.o("binding");
                        throw null;
                    }
                    rVar3.e.setUse(true);
                    this.this$0.n.q(cVar2);
                    OpenBindCardFragment openBindCardFragment2 = this.this$0;
                    r rVar4 = openBindCardFragment2.o;
                    if (rVar4 != null) {
                        rVar4.e.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.i(openBindCardFragment2, cVar2, 1));
                    } else {
                        kotlin.jvm.internal.i.o("binding");
                        throw null;
                    }
                }
            }, 3));
        }
        this.r = new vm.b("DidBindCardSuccessfulNotification", new androidx.credentials.playservices.j(this, 2));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496573535")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-1496573535", new Object[]{this});
        }
        r rVar = this.o;
        if (rVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = rVar.b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "binding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38792388")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-38792388", new Object[]{this});
        }
        r rVar = this.o;
        if (rVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = rVar.d;
        kotlin.jvm.internal.i.e(openWalletPageBar, "binding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1256846109") ? (String) iSurgeon.surgeon$dispatch("-1256846109", new Object[]{this}) : "select_auto_pay_card_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169087094")) {
            return (String) iSurgeon.surgeon$dispatch("-169087094", new Object[]{this});
        }
        OpenBindCardPageData openBindCardPageData = this.p;
        return (openBindCardPageData == null || (countryCode = openBindCardPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        String countryCode;
        List<CardItem> availableCardList;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307529079")) {
            return (Map) iSurgeon.surgeon$dispatch("307529079", new Object[]{this});
        }
        LinkedHashMap linkedHashMapS = i0.s(X2());
        OpenBindCardPageData openBindCardPageData = this.p;
        if (openBindCardPageData == null || (countryCode = openBindCardPageData.getCountryCode()) == null) {
            countryCode = "";
        }
        linkedHashMapS.put("country", countryCode);
        OpenBindCardPageData openBindCardPageData2 = this.p;
        if (openBindCardPageData2 != null && (availableCardList = openBindCardPageData2.getAvailableCardList()) != null) {
            size = availableCardList.size();
        }
        linkedHashMapS.put("card_count", String.valueOf(size));
        linkedHashMapS.putAll(super.getKvMap());
        return linkedHashMapS;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364241848") ? (String) iSurgeon.surgeon$dispatch("364241848", new Object[]{this}) : "Wallet_Set_PaDCard";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1853637280") ? (String) iSurgeon.surgeon$dispatch("1853637280", new Object[]{this}) : "wallet_set_padcard";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172070327")) {
            iSurgeon.surgeon$dispatch("1172070327", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Back_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947643668")) {
            iSurgeon.surgeon$dispatch("947643668", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Exit_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "267525480")) {
            iSurgeon.surgeon$dispatch("267525480", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenBindCardPageData openBindCardPageData = (OpenBindCardPageData) JSON.toJavaObject(jSONObject, OpenBindCardPageData.class);
            if (openBindCardPageData != null) {
                this.p = openBindCardPageData;
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742469788")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1742469788", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroy() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567836142")) {
            iSurgeon.surgeon$dispatch("-567836142", new Object[]{this});
            return;
        }
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        vm.e.a().g(this.r);
        this.r = null;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023092111")) {
            iSurgeon.surgeon$dispatch("-2023092111", new Object[]{this});
            return;
        }
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        vm.e.a().b(this.r);
    }

    @NotNull
    public final io.reactivex.disposables.a u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1588935661") ? (io.reactivex.disposables.a) iSurgeon.surgeon$dispatch("1588935661", new Object[]{this}) : this.s;
    }

    @Nullable
    public final OpenBindCardPageData v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "17901769") ? (OpenBindCardPageData) iSurgeon.surgeon$dispatch("17901769", new Object[]{this}) : this.p;
    }

    @NotNull
    public final com.aliexpress.w.library.page.open.vm.d w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968840451")) {
            return (com.aliexpress.w.library.page.open.vm.d) iSurgeon.surgeon$dispatch("-1968840451", new Object[]{this});
        }
        com.aliexpress.w.library.page.open.vm.d dVar = this.q;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.i.o("mViewModel");
        throw null;
    }

    @NotNull
    public com.aliexpress.w.library.page.open.vm.d x3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "26337473") ? (com.aliexpress.w.library.page.open.vm.d) iSurgeon.surgeon$dispatch("26337473", new Object[]{this}) : (com.aliexpress.w.library.page.open.vm.d) new z0(this, new com.aliexpress.w.library.page.open.vm.e(new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister"), this.s)).a(com.aliexpress.w.library.page.open.vm.d.class);
    }

    public void y3(@NotNull ne1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807198110")) {
            iSurgeon.surgeon$dispatch("-807198110", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "cardData");
        com.aliexpress.w.library.page.open.vm.d dVarW3 = w3();
        Pair pair = new Pair("currentPage", f3());
        OpenBindCardPageData openBindCardPageData = this.p;
        Pair pair2 = new Pair("walletCountry", openBindCardPageData != null ? openBindCardPageData.getCountryCode() : null);
        Pair pair3 = new Pair("cardToken", cVar.d());
        Pair pair4 = new Pair("hashCode", cVar.f());
        OpenBindCardPageData openBindCardPageData2 = this.p;
        dVarW3.V0(i0.i(new Pair[]{pair, pair2, new Pair("bizParams", new JSONObject(i0.i(new Pair[]{pair3, pair4, new Pair("operateType", openBindCardPageData2 != null ? openBindCardPageData2.getOperateType() : null)})).toJSONString()), new Pair("extensions", Y2())}));
    }
}
