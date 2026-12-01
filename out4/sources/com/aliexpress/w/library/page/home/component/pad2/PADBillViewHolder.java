package com.aliexpress.w.library.page.home.component.pad2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import be1.f;
import be1.h;
import com.alibaba.aliexpress.android.search.core.header.rapid.ai.AIFilterItemView;
import com.alibaba.global.payment.ui.widgets.VerifyOtpView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.AISkuCardShippingVH;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV2Fragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.CreditAssetItem;
import com.aliexpress.w.library.page.home.bean.PADBillBean;
import com.aliexpress.w.library.page.home.bean.PADBillLink;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PADBillViewHolder;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/pad2/PADBillViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lbe1/h;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PADBillViewHolder extends WalletHomeBaseViewHolder<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final x0 d;
    public final boolean e;

    public static final class a extends st.a<h> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADFragment a;

        public a(@NotNull WalletHomePADFragment walletHomePADFragment) {
            this.a = walletHomePADFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1821094370")) {
                return (PADBillViewHolder) iSurgeon.surgeon$dispatch("1821094370", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560087, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new PADBillViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PADBillViewHolder(@NotNull View view, @NotNull WalletHomePADFragment walletHomePADFragment) {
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
        if (InstrumentAPI.support(iSurgeon, "-1221181639")) {
            iSurgeon.surgeon$dispatch("-1221181639", new Object[]{list, view});
        } else {
            Nav.d(view.getContext()).z(((CreditAssetItem) list.get(0)).getActionLink());
        }
    }

    public static void W(h hVar, PADBillViewHolder pADBillViewHolder, PADBillLink pADBillLink, PADBillBean pADBillBean, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922219193")) {
            iSurgeon.surgeon$dispatch("922219193", new Object[]{hVar, pADBillViewHolder, pADBillLink, pADBillBean, view});
            return;
        }
        i.f(hVar, "$viewModel");
        i.f(pADBillViewHolder, "this$0");
        Context context = view.getContext();
        i.e(context, "it.context");
        hVar.V0(context, pADBillViewHolder.S(), pADBillLink, pADBillBean.getUtParams());
    }

    public static void X(CreditAssetItem creditAssetItem, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405220435")) {
            iSurgeon.surgeon$dispatch("-405220435", new Object[]{creditAssetItem, view});
            return;
        }
        i.f(creditAssetItem, "$creditAssetItem");
        Nav.d(view.getContext()).z(creditAssetItem.getActionLink() + "&toRepay=true");
    }

    public static void Y(View view, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624185527")) {
            iSurgeon.surgeon$dispatch("624185527", new Object[]{list, view});
        } else {
            Nav.d(view.getContext()).z(((CreditAssetItem) list.get(2)).getActionLink());
        }
    }

    public static void Z(View view, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298498056")) {
            iSurgeon.surgeon$dispatch("-298498056", new Object[]{list, view});
        } else {
            Nav.d(view.getContext()).z(((CreditAssetItem) list.get(1)).getActionLink());
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        final PADBillBean pADBillBeanT0;
        final int i = 0;
        final h hVar = (h) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475795004")) {
            iSurgeon.surgeon$dispatch("-475795004", new Object[]{this, hVar});
            return;
        }
        if (hVar == null || (pADBillBeanT0 = hVar.T0()) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2078025354")) {
            iSurgeon2.surgeon$dispatch("-2078025354", new Object[]{this, pADBillBeanT0, hVar});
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
            textView.setOnClickListener(new View.OnClickListener() { // from class: be1.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PADBillViewHolder.W(hVar, this, billsLink, pADBillBeanT0, view);
                }
            });
        }
        final List<CreditAssetItem> creditAssetItems = pADBillBeanT0.getCreditAssetItems();
        if (creditAssetItems != null) {
            if (creditAssetItems.size() == 3) {
                x0Var.f.setVisibility(0);
                x0Var.f.setOnClickListener(new View.OnClickListener() { // from class: be1.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                PADBillViewHolder.Y(view, (List) creditAssetItems);
                                break;
                            case 1:
                                VerifyOtpView.d((VerifyOtpView) creditAssetItems, view);
                                break;
                            case 2:
                                AISkuCardShippingVH.U((AISkuCardShippingVH) creditAssetItems, view);
                                break;
                            case 3:
                                AIFilterItemView.a((AIFilterItemView) creditAssetItems, view);
                                break;
                            case 4:
                                vl0.a.R2((vl0.a) creditAssetItems, view);
                                break;
                            default:
                                xk0.a.I2((xk0.a) creditAssetItems, view);
                                break;
                        }
                    }
                });
                n0 n0Var = x0Var.c;
                i.e(n0Var, "mBinding.bill2");
                a0(n0Var, creditAssetItems.get(2), hVar);
            }
            if (creditAssetItems.size() >= 2) {
                x0Var.e.setVisibility(0);
                x0Var.e.setOnClickListener(new View.OnClickListener() { // from class: be1.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                PADBillViewHolder.Z(view, (List) creditAssetItems);
                                break;
                            case 1:
                                PlaceOrderActivity.v((PlaceOrderActivity) creditAssetItems, view);
                                break;
                            case 2:
                                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.t((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) creditAssetItems, view);
                                break;
                            case 3:
                                CouponCodeDialogV2Fragment.J2((CouponCodeDialogV2Fragment) creditAssetItems, view);
                                break;
                            default:
                                vl0.a.P2((vl0.a) creditAssetItems, view);
                                break;
                        }
                    }
                });
                n0 n0Var2 = x0Var.b;
                i.e(n0Var2, "mBinding.bill1");
                a0(n0Var2, creditAssetItems.get(1), hVar);
            }
            if (creditAssetItems.isEmpty()) {
                return;
            }
            x0Var.d.setOnClickListener(new f(creditAssetItems, 0));
            n0 n0Var3 = x0Var.a;
            i.e(n0Var3, "mBinding.bill0");
            a0(n0Var3, creditAssetItems.get(0), hVar);
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        h hVar = (h) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79149109")) {
            iSurgeon.surgeon$dispatch("-79149109", new Object[]{this, hVar});
        }
    }

    public final void a0(n0 n0Var, CreditAssetItem creditAssetItem, h hVar) {
        String actionLink;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485712983")) {
            iSurgeon.surgeon$dispatch("485712983", new Object[]{this, n0Var, creditAssetItem, hVar});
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
        if (!z || !hVar.U0() || (actionLink = creditAssetItem.getActionLink()) == null || w.E(actionLink)) {
            textView3.setVisibility(8);
        } else {
            textView3.setOnClickListener(new be1.g(creditAssetItem, 0));
            textView3.setVisibility(0);
        }
    }
}
