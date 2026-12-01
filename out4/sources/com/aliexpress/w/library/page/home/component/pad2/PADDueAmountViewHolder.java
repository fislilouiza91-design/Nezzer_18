package com.aliexpress.w.library.page.home.component.pad2;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import be1.k;
import com.alibaba.aliexpress.android.search.image.view.SearchProductSimilarFragment;
import com.alibaba.aliexpresshd.home.ui.MiddlePageActivity;
import com.alibaba.arch.lifecycle.b;
import com.alibaba.global.payment.ui.widgets.VerifyPasswordView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuUSSKUPropertyValuesViewV2;
import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.PADDueAmountBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.component.pad2.PADDueAmountViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import hd1.d1;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yd1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/pad2/PADDueAmountViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lbe1/k;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PADDueAmountViewHolder extends WalletHomeBaseViewHolder<k> implements CompoundButton.OnCheckedChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final d1 d;

    @Nullable
    public PADDueAmountBean.CreditAssetResp e;

    public static final class a extends st.a<k> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADFragment a;

        public a(@NotNull WalletHomePADFragment walletHomePADFragment) {
            this.a = walletHomePADFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "107342952")) {
                return (PADDueAmountViewHolder) iSurgeon.surgeon$dispatch("107342952", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560093, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new PADDueAmountViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PADDueAmountViewHolder(@NotNull View view, @NotNull WalletHomePADFragment walletHomePADFragment) {
        super(view, walletHomePADFragment);
        i.f(walletHomePADFragment, "openContext");
        this.c = view;
        d1 d1VarA = d1.a(view);
        i.e(d1VarA, "bind(item)");
        this.d = d1VarA;
    }

    public static void V(View view, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290476685")) {
            iSurgeon.surgeon$dispatch("-1290476685", new Object[]{str, view});
        } else {
            androidx.recyclerview.widget.a.c(view, str);
        }
    }

    public static void W(PADDueAmountViewHolder pADDueAmountViewHolder, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185380500")) {
            iSurgeon.surgeon$dispatch("185380500", new Object[]{pADDueAmountViewHolder, str, view});
            return;
        }
        i.f(pADDueAmountViewHolder, "this$0");
        ke.i.F(pADDueAmountViewHolder.S().b().getPage(), "history_click", new LinkedHashMap());
        Nav.d(view.getContext()).z(str);
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        PADDueAmountBean pADDueAmountBeanU0;
        PADDueAmountBean.CreditAssetResp creditAssetResp;
        PADDueAmountBean.HistoryLink historyLink;
        PADDueAmountBean.Hints hints;
        final String helpLink;
        String helpImageUrl;
        String amountTitle;
        final int i = 0;
        k kVar = (k) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151728832")) {
            iSurgeon.surgeon$dispatch("-1151728832", new Object[]{this, kVar});
            return;
        }
        if (kVar == null || (pADDueAmountBeanU0 = kVar.U0()) == null || (creditAssetResp = pADDueAmountBeanU0.getCreditAssetResp()) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1659558524")) {
            iSurgeon2.surgeon$dispatch("-1659558524", new Object[]{this, kVar, creditAssetResp});
            return;
        }
        kVar.S().j(new b(new c("PAD_Due_Amount_Floor_open_exp", null, null)));
        this.e = creditAssetResp;
        String title = creditAssetResp.getTitle();
        d1 d1Var = this.d;
        if (title != null) {
            d1Var.f.setText(title);
        }
        PADDueAmountBean.CreditAssetResp creditAssetResp2 = this.e;
        if (creditAssetResp2 != null && (amountTitle = creditAssetResp2.getAmountTitle()) != null) {
            d1Var.g.setText(amountTitle);
        }
        PADDueAmountBean.CreditAssetResp creditAssetResp3 = this.e;
        if (creditAssetResp3 != null && (helpImageUrl = creditAssetResp3.getHelpImageUrl()) != null) {
            d1Var.b.load(helpImageUrl);
        }
        PADDueAmountBean.CreditAssetResp creditAssetResp4 = this.e;
        if (creditAssetResp4 != null && (helpLink = creditAssetResp4.getHelpLink()) != null) {
            d1Var.b.setOnClickListener(new View.OnClickListener() { // from class: be1.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            PADDueAmountViewHolder.V(view, (String) helpLink);
                            break;
                        case 1:
                            MiddlePageActivity.p((MiddlePageActivity) helpLink, view);
                            break;
                        case 2:
                            VerifyPasswordView.c((VerifyPasswordView) helpLink, view);
                            break;
                        case 3:
                            AISkuUSSKUPropertyValuesViewV2.a((GalaxySKUProperty) helpLink, view);
                            break;
                        case 4:
                            CartPersistenceService.h((LinkedHashMap) helpLink, view);
                            break;
                        case 5:
                            PlaceOrderActivity.p((PopupWindow) helpLink, view);
                            break;
                        default:
                            SearchProductSimilarFragment.E2((SearchProductSimilarFragment) helpLink, view);
                            break;
                    }
                }
            });
        }
        PADDueAmountBean.CreditAssetResp creditAssetResp5 = this.e;
        if (creditAssetResp5 != null && (hints = creditAssetResp5.getHints()) != null) {
            String text = hints.getText();
            if (text != null) {
                d1Var.h.setText(text);
            }
            String color = hints.getColor();
            if (color != null) {
                d1Var.h.setTextColor(Color.parseColor(color));
            }
        }
        PADDueAmountBean.CreditAssetResp creditAssetResp6 = this.e;
        if (creditAssetResp6 != null && (historyLink = creditAssetResp6.getHistoryLink()) != null) {
            String text2 = historyLink.getText();
            if (text2 != null) {
                d1Var.d.setText(text2);
            }
            final String link = historyLink.getLink();
            if (link != null) {
                d1Var.d.setOnClickListener(new View.OnClickListener() { // from class: be1.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PADDueAmountViewHolder.W(this.a, link, view);
                    }
                });
            }
            String color2 = historyLink.getColor();
            if (color2 != null) {
                d1Var.d.setTextColor(Color.parseColor(color2));
            }
        }
        d1Var.a.setOnCheckedChangeListener(this);
        boolean zA = ib0.a.c().a("_sp_hidden_pad_due_amount", true);
        d1Var.a.setChecked(zA);
        X(zA);
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        k kVar = (k) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078890535")) {
            iSurgeon.surgeon$dispatch("-1078890535", new Object[]{this, kVar});
        }
    }

    public final void X(boolean z) {
        String amountString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005573799")) {
            iSurgeon.surgeon$dispatch("1005573799", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        d1 d1Var = this.d;
        if (!z) {
            d1Var.e.setText("****");
            return;
        }
        PADDueAmountBean.CreditAssetResp creditAssetResp = this.e;
        if (creditAssetResp == null || (amountString = creditAssetResp.getAmountString()) == null) {
            return;
        }
        d1Var.e.setText(amountString);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(@Nullable CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325482828")) {
            iSurgeon.surgeon$dispatch("-325482828", new Object[]{this, compoundButton, Boolean.valueOf(z)});
        } else {
            ib0.a.c().u("_sp_hidden_pad_due_amount", z);
            X(z);
        }
    }
}
