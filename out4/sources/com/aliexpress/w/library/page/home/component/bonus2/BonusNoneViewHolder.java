package com.aliexpress.w.library.page.home.component.bonus2;

import ae1.d;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.arch.lifecycle.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.cart.widget.AddonUniProgressBar;
import com.aliexpress.module.placeorder.biz.components_v2.pay_after_delivery.galaxy.PayAfterDeliveryVH;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.bean.BonusBalanceResp;
import com.aliexpress.w.library.page.home.bean.HomeBonusBean;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.component.bonus2.BonusNoneViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment;
import hd1.z0;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import yd1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/bonus2/BonusNoneViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lae1/d;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusNoneViewHolder extends WalletHomeBaseViewHolder<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final z0 d;

    public static final class a extends st.a<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeBonusFragment a;

        public a(@NotNull WalletHomeBonusFragment walletHomeBonusFragment) {
            this.a = walletHomeBonusFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1788732480")) {
                return (BonusNoneViewHolder) iSurgeon.surgeon$dispatch("-1788732480", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560089, viewGroup, viewGroup, "parent", false);
            i.e(viewB, "rootView");
            return new BonusNoneViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BonusNoneViewHolder(@NotNull View view, @NotNull WalletHomeBonusFragment walletHomeBonusFragment) {
        super(view, walletHomeBonusFragment);
        i.f(walletHomeBonusFragment, "openContext");
        this.c = view;
        z0 z0VarA = z0.a(view);
        i.e(z0VarA, "bind(item)");
        this.d = z0VarA;
    }

    public static void V(BonusNoneViewHolder bonusNoneViewHolder, BonusBalanceResp bonusBalanceResp, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798638223")) {
            iSurgeon.surgeon$dispatch("-1798638223", new Object[]{bonusNoneViewHolder, bonusBalanceResp, view});
        } else {
            i.f(bonusNoneViewHolder, "this$0");
            Nav.d(bonusNoneViewHolder.c.getContext()).z(bonusBalanceResp.getTotalUrl());
        }
    }

    public static void W(d dVar, HomeBonusBean homeBonusBean, BonusNoneViewHolder bonusNoneViewHolder, yd1.d dVar2, View view) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029295766")) {
            iSurgeon.surgeon$dispatch("-1029295766", new Object[]{dVar, homeBonusBean, bonusNoneViewHolder, dVar2, view});
            return;
        }
        i.f(dVar, "$viewModel");
        i.f(bonusNoneViewHolder, "this$0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("promotionId", dVar2.b());
        dVar.d().j(new b(new yd1.b("Bonus_Page_activation_click", "page_bonus_activation", linkedHashMap)));
        String registerLink = homeBonusBean.getRegisterLink();
        if (registerLink == null || registerLink.length() == 0) {
            str = "https://m.aliexpress.com/app/w/activation.htm?source=wallet_home_activation";
        } else {
            str = homeBonusBean.getRegisterLink() + Uri.encode("&source=wallet_home_activation");
        }
        androidx.recyclerview.widget.a.c(bonusNoneViewHolder.c, str);
    }

    public static void X(BonusNoneViewHolder bonusNoneViewHolder, BonusBalanceResp bonusBalanceResp, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991569424")) {
            iSurgeon.surgeon$dispatch("-1991569424", new Object[]{bonusNoneViewHolder, bonusBalanceResp, view});
        } else {
            i.f(bonusNoneViewHolder, "this$0");
            Nav.d(bonusNoneViewHolder.c.getContext()).z(bonusBalanceResp.getTotalUrl());
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        final HomeBonusBean homeBonusBeanT0;
        Object obj;
        Object obj2;
        final int i = 0;
        final d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313324892")) {
            iSurgeon.surgeon$dispatch("-1313324892", new Object[]{this, dVar});
            return;
        }
        if (dVar == null || (homeBonusBeanT0 = dVar.T0()) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-473826042")) {
            iSurgeon2.surgeon$dispatch("-473826042", new Object[]{this, dVar, homeBonusBeanT0});
            return;
        }
        final BonusBalanceResp bonusBalanceResp = homeBonusBeanT0.getBonusBalanceResp();
        z0 z0Var = this.d;
        if (bonusBalanceResp != null) {
            z0Var.g.setText(bonusBalanceResp.getTotalAmountTitle());
            z0Var.h.setText(bonusBalanceResp.getTotalAmountString());
            z0Var.e.setText(bonusBalanceResp.getBonusTab());
            String iconLink = bonusBalanceResp.getIconLink();
            if (iconLink != null) {
                z0Var.a.load(iconLink);
            }
            String totalUrl = bonusBalanceResp.getTotalUrl();
            AppCompatTextView appCompatTextView = z0Var.j;
            if (totalUrl == null || !(!w.E(totalUrl))) {
                appCompatTextView.setVisibility(8);
            } else {
                appCompatTextView.setVisibility(0);
                appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: ae1.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                BonusNoneViewHolder.X((BonusNoneViewHolder) this, (BonusBalanceResp) bonusBalanceResp, view);
                                break;
                            default:
                                PayAfterDeliveryVH.create.1.X((RemoteImageView) this, bonusBalanceResp, view);
                                break;
                        }
                    }
                });
                z0Var.g.setOnClickListener(new View.OnClickListener() { // from class: ae1.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                BonusNoneViewHolder.V((BonusNoneViewHolder) this, (BonusBalanceResp) bonusBalanceResp, view);
                                break;
                            default:
                                AddonUniProgressBar.a(view, (AddonUniProgressBar) this, (String) bonusBalanceResp);
                                break;
                        }
                    }
                });
            }
            String tips = bonusBalanceResp.getTips();
            AppCompatTextView appCompatTextView2 = z0Var.i;
            if (tips == null || !(!w.E(tips))) {
                appCompatTextView2.setVisibility(8);
            } else {
                appCompatTextView2.setVisibility(0);
                appCompatTextView2.setText(bonusBalanceResp.getTips());
            }
            String helpLink = bonusBalanceResp.getHelpLink();
            if (helpLink != null) {
                try {
                    obj2 = Result.constructor-impl(Html.fromHtml(helpLink));
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(g.a(th));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Spanned spanned = (Spanned) obj2;
                CharSequence charSequence = helpLink;
                if (spanned != null) {
                    charSequence = spanned;
                }
                TextView textView = z0Var.f;
                textView.setText(charSequence);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        HomeHeaderBean homeHeaderBean = homeBonusBeanT0.getHomeHeaderBean();
        if (homeHeaderBean != null) {
            dVar.s().j(new b(homeHeaderBean));
        }
        String promotionText = homeBonusBeanT0.getPromotionText();
        if (promotionText == null) {
            promotionText = "";
        }
        String buttonText = homeBonusBeanT0.getButtonText();
        if (buttonText == null) {
            buttonText = "";
        }
        String promotionId = homeBonusBeanT0.getPromotionId();
        if (promotionId == null) {
            promotionId = "";
        }
        yd1.d dVar2 = new yd1.d(promotionText, buttonText, promotionId);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2093647400")) {
            iSurgeon3.surgeon$dispatch("-2093647400", new Object[]{this, dVar, dVar2});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("promotionId", dVar2.b());
            dVar.S().j(new b(new c("Bonus_Floor_unopen_exp", "page_bonus_floor_unopen", linkedHashMap)));
            String strC = dVar2.c();
            try {
                obj = Result.constructor-impl(Html.fromHtml(strC));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Spanned spanned2 = (Spanned) (Result.isFailure-impl(obj) ? null : obj);
            CharSequence charSequence2 = strC;
            if (spanned2 != null) {
                charSequence2 = spanned2;
            }
            z0Var.c.setText(charSequence2);
            z0Var.d.setText(dVar2.a());
        }
        String promotionText2 = homeBonusBeanT0.getPromotionText();
        if (promotionText2 == null) {
            promotionText2 = "";
        }
        String buttonText2 = homeBonusBeanT0.getButtonText();
        if (buttonText2 == null) {
            buttonText2 = "";
        }
        String promotionId2 = homeBonusBeanT0.getPromotionId();
        final yd1.d dVar3 = new yd1.d(promotionText2, buttonText2, promotionId2 != null ? promotionId2 : "");
        z0Var.d.setOnClickListener(new View.OnClickListener() { // from class: ae1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yd1.d dVar4 = dVar3;
                BonusNoneViewHolder.W(dVar, homeBonusBeanT0, this, dVar4, view);
            }
        });
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "315611883")) {
            iSurgeon.surgeon$dispatch("315611883", new Object[]{this, dVar});
        }
    }
}
