package com.aliexpress.w.library.page.home.component.pad2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import be1.o;
import be1.p;
import be1.q;
import be1.r;
import com.alibaba.aliexpress.android.search.core.loadmore.viewmore.SearchViewMoreDelegate;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.CreditAssetItem;
import com.aliexpress.w.library.page.home.bean.PADBillBean;
import com.aliexpress.w.library.page.home.bean.PADBillLink;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PendingBillViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import com.taobao.orange.OrangeConfig;
import hd1.n0;
import hd1.x0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/pad2/PendingBillViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lbe1/r;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PendingBillViewHolder extends WalletHomeBaseViewHolder<r> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final x0 d;
    public final boolean e;

    public static final class a extends st.a<r> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADFragment a;

        public a(@NotNull WalletHomePADFragment walletHomePADFragment) {
            this.a = walletHomePADFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "647410778")) {
                return (PendingBillViewHolder) iSurgeon.surgeon$dispatch("647410778", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560087, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new PendingBillViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendingBillViewHolder(@NotNull View view, @NotNull WalletHomePADFragment walletHomePADFragment) {
        super(view, walletHomePADFragment);
        i.f(walletHomePADFragment, "openContext");
        this.c = view;
        x0 x0VarA = x0.a(view);
        i.e(x0VarA, "bind(item)");
        this.d = x0VarA;
        this.e = "true".equals(OrangeConfig.getInstance().getConfig("my_account_api_config", "needRepayBtn", (String) null));
    }

    public static void V(View view, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74483389")) {
            iSurgeon.surgeon$dispatch("74483389", new Object[]{list, view});
        } else {
            Nav.d(view.getContext()).z(((CreditAssetItem) list.get(0)).getActionLink());
        }
    }

    public static void W(CreditAssetItem creditAssetItem, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655003185")) {
            iSurgeon.surgeon$dispatch("1655003185", new Object[]{creditAssetItem, view});
            return;
        }
        i.f(creditAssetItem, "$creditAssetItem");
        Nav.d(view.getContext()).z(creditAssetItem.getActionLink() + "&toRepay=true");
    }

    public static void X(r rVar, PendingBillViewHolder pendingBillViewHolder, PADBillLink pADBillLink, PADBillBean pADBillBean, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41890749")) {
            iSurgeon.surgeon$dispatch("41890749", new Object[]{rVar, pendingBillViewHolder, pADBillLink, pADBillBean, view});
            return;
        }
        i.f(rVar, "$viewModel");
        i.f(pendingBillViewHolder, "this$0");
        Context context = view.getContext();
        i.e(context, "it.context");
        rVar.V0(context, pendingBillViewHolder.S(), pADBillLink, pADBillBean.getUtParams());
    }

    public static void Y(View view, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997166972")) {
            iSurgeon.surgeon$dispatch("997166972", new Object[]{list, view});
        } else {
            Nav.d(view.getContext()).z(((CreditAssetItem) list.get(1)).getActionLink());
        }
    }

    public static void Z(View view, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919850555")) {
            iSurgeon.surgeon$dispatch("1919850555", new Object[]{list, view});
        } else {
            Nav.d(view.getContext()).z(((CreditAssetItem) list.get(2)).getActionLink());
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        final PADBillBean pADBillBeanT0;
        final int i = 0;
        final r rVar = (r) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197536060")) {
            iSurgeon.surgeon$dispatch("-197536060", new Object[]{this, rVar});
            return;
        }
        if (rVar == null || (pADBillBeanT0 = rVar.T0()) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "32286206")) {
            iSurgeon2.surgeon$dispatch("32286206", new Object[]{this, pADBillBeanT0, rVar});
            return;
        }
        String title = pADBillBeanT0.getTitle();
        x0 x0Var = this.d;
        if (title != null) {
            x0Var.i.setText(title);
        }
        final PADBillLink billsLink = pADBillBeanT0.getBillsLink();
        if (billsLink != null) {
            x0Var.j.setText(billsLink.getText());
            int color = Color.parseColor(billsLink.getColor());
            TextView textView = x0Var.j;
            textView.setTextColor(color);
            textView.setOnClickListener(new View.OnClickListener() { // from class: be1.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PendingBillViewHolder.X(rVar, this, billsLink, pADBillBeanT0, view);
                }
            });
        }
        final List<CreditAssetItem> creditAssetItems = pADBillBeanT0.getCreditAssetItems();
        if (creditAssetItems != null) {
            if (creditAssetItems.size() == 3) {
                x0Var.f.setVisibility(0);
                x0Var.f.setOnClickListener(new View.OnClickListener() { // from class: be1.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                PendingBillViewHolder.Z(view, (List) creditAssetItems);
                                break;
                            case 1:
                                BottomBarView.c(view, (BottomBarView) creditAssetItems);
                                break;
                            case 2:
                                AISkuCountrySizeTypeFragment.F2((AISkuCountrySizeTypeFragment) creditAssetItems, view);
                                break;
                            case 3:
                                SearchViewMoreDelegate.s((SearchViewMoreDelegate.a) creditAssetItems, view);
                                break;
                            default:
                                CouponCodeDialogV3Fragment.I2((CouponCodeDialogV3Fragment) creditAssetItems, view);
                                break;
                        }
                    }
                });
                n0 n0Var = x0Var.c;
                i.e(n0Var, "mBinding.bill2");
                a0(n0Var, creditAssetItems.get(2), rVar);
            }
            if (creditAssetItems.size() >= 2) {
                x0Var.e.setVisibility(0);
                x0Var.e.setOnClickListener(new o(creditAssetItems, 0));
                n0 n0Var2 = x0Var.b;
                i.e(n0Var2, "mBinding.bill1");
                a0(n0Var2, creditAssetItems.get(1), rVar);
            }
            if (creditAssetItems.isEmpty()) {
                return;
            }
            x0Var.d.setOnClickListener(new p(creditAssetItems, 0));
            n0 n0Var3 = x0Var.a;
            i.e(n0Var3, "mBinding.bill0");
            a0(n0Var3, creditAssetItems.get(0), rVar);
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        r rVar = (r) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037459531")) {
            iSurgeon.surgeon$dispatch("1037459531", new Object[]{this, rVar});
        }
    }

    public final void a0(n0 n0Var, CreditAssetItem creditAssetItem, r rVar) {
        String actionLink;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238948567")) {
            iSurgeon.surgeon$dispatch("1238948567", new Object[]{this, n0Var, creditAssetItem, rVar});
            return;
        }
        n0Var.d.setText(creditAssetItem.getTitle());
        List<String> infos = creditAssetItem.getInfos();
        if (infos != null && !infos.isEmpty()) {
            TextView textView = n0Var.c;
            textView.setVisibility(0);
            StringBuilder sb = new StringBuilder();
            int size = infos.size();
            for (int i = 0; i < size; i++) {
                sb.append(infos.get(i));
                if (i != infos.size() - 1) {
                    sb.append("\n");
                }
            }
            textView.setText(sb.toString());
        }
        CreditAssetItem.Description desc = creditAssetItem.getDesc();
        Integer numValueOf = null;
        String text = desc != null ? desc.getText() : null;
        TextView textView2 = n0Var.b;
        textView2.setText(text);
        try {
            CreditAssetItem.Description desc2 = creditAssetItem.getDesc();
            numValueOf = Integer.valueOf(Color.parseColor(desc2 != null ? desc2.getColor() : null));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        if (numValueOf != null) {
            textView2.setTextColor(numValueOf.intValue());
        }
        boolean z = this.e;
        TextView textView3 = n0Var.a;
        if (!z || !rVar.U0() || (actionLink = creditAssetItem.getActionLink()) == null || w.E(actionLink)) {
            textView3.setVisibility(8);
        } else {
            textView3.setOnClickListener(new q(creditAssetItem, 0));
            textView3.setVisibility(0);
        }
    }
}
