package com.aliexpress.w.library.page.home.component.bonus2;

import ae1.i;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.lifecycle.e0;
import com.alibaba.arch.lifecycle.b;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.global.payment.ui.viewholder2.PaymentResultFooterOperationViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.ui.floors.semiaddress.SemiAddressHolder;
import com.aliexpress.component.ahe.view.AHEAERankingAnimatorView;
import com.aliexpress.module.cart.widget.AddonUniProgressBar;
import com.aliexpress.module.home.v4.viewholder.ANCChoiceTitleViewHolder;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.bean.BonusBalanceResp;
import com.aliexpress.w.library.page.home.bean.HomeBonusBean;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.component.bonus2.BonusViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment;
import hd1.y0;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yd1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/bonus2/BonusViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lae1/i;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusViewHolder extends WalletHomeBaseViewHolder<i> implements CompoundButton.OnCheckedChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final y0 d;

    @Nullable
    public BonusBalanceResp e;

    @NotNull
    public final String f;

    public static final class a extends st.a<i> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeBonusFragment a;

        public a(@NotNull WalletHomeBonusFragment walletHomeBonusFragment) {
            this.a = walletHomeBonusFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-513892752")) {
                return (BonusViewHolder) iSurgeon.surgeon$dispatch("-513892752", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560088, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "rootView");
            return new BonusViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BonusViewHolder(@NotNull View view, @NotNull WalletHomeBonusFragment walletHomeBonusFragment) {
        super(view, walletHomeBonusFragment);
        kotlin.jvm.internal.i.f(walletHomeBonusFragment, "openContext");
        this.c = view;
        y0 y0VarA = y0.a(view);
        kotlin.jvm.internal.i.e(y0VarA, "bind(item)");
        this.d = y0VarA;
        this.f = "****";
    }

    public static void V(i iVar, BonusBalanceResp bonusBalanceResp, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925842925")) {
            iSurgeon.surgeon$dispatch("1925842925", new Object[]{iVar, bonusBalanceResp, view});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "$model");
        e0<b<yd1.b>> e0VarD = iVar.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String availableAmountString = bonusBalanceResp.getAvailableAmountString();
        if (availableAmountString == null) {
            availableAmountString = "";
        }
        linkedHashMap.put("amount", availableAmountString);
        l lVar = l.a;
        e0VarD.j(new b(new yd1.b("Bonus_Page_Used_Button_click", "page_bonus_used_button", linkedHashMap)));
        Nav.d(view.getContext()).z("https://m.aliexpress.com/app/w/bonus/history.htm");
    }

    public static void W(i iVar, BonusBalanceResp bonusBalanceResp, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587555375")) {
            iSurgeon.surgeon$dispatch("1587555375", new Object[]{iVar, bonusBalanceResp, view});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "$model");
        e0<b<yd1.b>> e0VarD = iVar.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String frozenAmount = bonusBalanceResp.getFrozenAmount();
        if (frozenAmount == null) {
            frozenAmount = "";
        }
        linkedHashMap.put("amount", frozenAmount);
        l lVar = l.a;
        e0VarD.j(new b(new yd1.b("Bonus_Page_Frozen_Button_click", "page_bonus_frozen_button", linkedHashMap)));
        Nav.d(view.getContext()).z("https://m.aliexpress.com/app/w/bonus.htm?index=frozen");
    }

    public static void X(i iVar, BonusBalanceResp bonusBalanceResp, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798318710")) {
            iSurgeon.surgeon$dispatch("-798318710", new Object[]{iVar, bonusBalanceResp, view});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "$model");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String availableAmount = bonusBalanceResp.getAvailableAmount();
        if (availableAmount == null) {
            availableAmount = "";
        }
        linkedHashMap.put("amount", availableAmount);
        iVar.d().j(new b(new yd1.b("Bonus_Page_Avaliable_Button_click", "page_bonus_avaliable_button", linkedHashMap)));
        Nav.d(view.getContext()).z("https://m.aliexpress.com/app/w/bonus.htm?index=available");
    }

    public static void Y(i iVar, BonusBalanceResp bonusBalanceResp, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136606260")) {
            iSurgeon.surgeon$dispatch("-1136606260", new Object[]{iVar, bonusBalanceResp, view});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "$model");
        e0<b<yd1.b>> e0VarD = iVar.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String pendingAmount = bonusBalanceResp.getPendingAmount();
        if (pendingAmount == null) {
            pendingAmount = "";
        }
        linkedHashMap.put("amount", pendingAmount);
        l lVar = l.a;
        e0VarD.j(new b(new yd1.b("Bonus_Page_Pending_Button_click", "page_bonus_pending_button", linkedHashMap)));
        Nav.d(view.getContext()).z("https://m.aliexpress.com/app/w/bonus.htm?index=pending");
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        HomeBonusBean homeBonusBeanT0;
        Object obj;
        final int i = 0;
        final i iVar = (i) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469281444")) {
            iSurgeon.surgeon$dispatch("469281444", new Object[]{this, iVar});
            return;
        }
        if (iVar == null || (homeBonusBeanT0 = iVar.T0()) == null) {
            return;
        }
        final BonusBalanceResp bonusBalanceResp = homeBonusBeanT0.getBonusBalanceResp();
        if (bonusBalanceResp != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1522576245")) {
                iSurgeon2.surgeon$dispatch("-1522576245", new Object[]{this, iVar, bonusBalanceResp});
            } else {
                iVar.S().j(new b(new c("Bonus_Floor_open_exp", "page_bonus_floor_open", null)));
                this.e = bonusBalanceResp;
                String iconLink = bonusBalanceResp.getIconLink();
                y0 y0Var = this.d;
                if (iconLink != null) {
                    y0Var.b.load(iconLink);
                }
                String tips = bonusBalanceResp.getTips();
                if (tips == null || !(!w.E(tips))) {
                    y0Var.u.setVisibility(8);
                } else {
                    y0Var.u.setVisibility(0);
                    y0Var.u.setText(bonusBalanceResp.getTips());
                }
                y0Var.j.setText(bonusBalanceResp.getBonusTab());
                y0Var.q.setText(bonusBalanceResp.getRecordTitle());
                y0Var.s.setText(bonusBalanceResp.getTotalAmountTitle());
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ae1.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object obj2 = iVar;
                        Object obj3 = bonusBalanceResp;
                        switch (i) {
                            case 0:
                                BonusViewHolder.Y((i) obj2, (BonusBalanceResp) obj3, view);
                                break;
                            case 1:
                                PaymentResultFooterOperationViewHolder.V((PaymentResultFooterOperationViewHolder.b) obj2, (OperationButtonGroupData.ButtonItemData) obj3, view);
                                break;
                            case 2:
                                int i2 = AHEAERankingAnimatorView.d;
                                AHEAERankingAnimatorView aHEAERankingAnimatorView = (AHEAERankingAnimatorView) obj2;
                                if ((aHEAERankingAnimatorView.getContext() instanceof ke.f) && (aHEAERankingAnimatorView.getTag(2131362113) instanceof String)) {
                                    ke.f context = aHEAERankingAnimatorView.getContext();
                                    String str = (String) aHEAERankingAnimatorView.getTag(2131362113);
                                    ke.f fVarA = ke.g.a(context);
                                    if (fVarA != null && fVarA.needTrack()) {
                                        fVarA.getSpmTracker().g(str);
                                    }
                                }
                                Nav.d(aHEAERankingAnimatorView.getContext()).z(((JSONObject) obj3).getString("url"));
                                break;
                            default:
                                AddonUniProgressBar.d(view, (AddonUniProgressBar) obj3, (String) obj2);
                                break;
                        }
                    }
                };
                RelativeLayout relativeLayout = y0Var.f;
                relativeLayout.setOnClickListener(onClickListener);
                View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: ae1.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                BonusViewHolder.X((i) iVar, (BonusBalanceResp) bonusBalanceResp, view);
                                break;
                            default:
                                PaymentResultFooterOperationViewHolder.U(iVar, (OperationButtonGroupData.ButtonItemData) bonusBalanceResp, view);
                                break;
                        }
                    }
                };
                RelativeLayout relativeLayout2 = y0Var.d;
                relativeLayout2.setOnClickListener(onClickListener2);
                View.OnClickListener onClickListener3 = new View.OnClickListener() { // from class: ae1.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BonusViewHolder.W(iVar, bonusBalanceResp, view);
                    }
                };
                RelativeLayout relativeLayout3 = y0Var.e;
                relativeLayout3.setOnClickListener(onClickListener3);
                y0Var.c.setOnClickListener(new View.OnClickListener() { // from class: ae1.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i) {
                            case 0:
                                BonusViewHolder.V((i) iVar, (BonusBalanceResp) bonusBalanceResp, view);
                                break;
                            case 1:
                                SemiAddressHolder.S((SemiAddressHolder) iVar, (com.aliexpress.android.placeorder.ui.floors.semiaddress.c) bonusBalanceResp, view);
                                break;
                            default:
                                ANCChoiceTitleViewHolder.k0((ANCChoiceTitleViewHolder) iVar, (JSONObject) bonusBalanceResp, view);
                                break;
                        }
                    }
                });
                String helpLink = bonusBalanceResp.getHelpLink();
                if (helpLink != null) {
                    try {
                        obj = Result.constructor-impl(Html.fromHtml(helpLink));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                    Spanned spanned = (Spanned) (Result.isFailure-impl(obj) ? null : obj);
                    CharSequence charSequence = helpLink;
                    if (spanned != null) {
                        charSequence = spanned;
                    }
                    TextView textView = y0Var.r;
                    textView.setText(charSequence);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1645105613")) {
                    iSurgeon3.surgeon$dispatch("1645105613", new Object[]{this, bonusBalanceResp});
                } else {
                    if (bonusBalanceResp.getAvailableAmountString() == null || bonusBalanceResp.getAvailableAmountTitle() == null) {
                        relativeLayout2.setVisibility(8);
                    } else {
                        relativeLayout2.setVisibility(0);
                        y0Var.k.setText(bonusBalanceResp.getAvailableAmountTitle());
                    }
                    if (bonusBalanceResp.getFrozenAmountString() == null || bonusBalanceResp.getFrozenAmountTitle() == null) {
                        relativeLayout3.setVisibility(8);
                    } else {
                        relativeLayout3.setVisibility(0);
                        y0Var.m.setText(bonusBalanceResp.getFrozenAmountTitle());
                    }
                    if (bonusBalanceResp.getPendingAmountString() == null || bonusBalanceResp.getPendingAmountTitle() == null) {
                        relativeLayout.setVisibility(8);
                    } else {
                        relativeLayout.setVisibility(0);
                        y0Var.o.setText(bonusBalanceResp.getPendingAmountTitle());
                    }
                }
                AppCompatCheckBox appCompatCheckBox = y0Var.a;
                appCompatCheckBox.setOnCheckedChangeListener(this);
                boolean zA = ib0.a.c().a("_sp_hidden_bonus", true);
                if (zA != appCompatCheckBox.isChecked()) {
                    appCompatCheckBox.setChecked(zA);
                } else {
                    Z(zA);
                }
            }
        }
        HomeHeaderBean homeHeaderBean = homeBonusBeanT0.getHomeHeaderBean();
        if (homeHeaderBean != null) {
            iVar.s().j(new b(homeHeaderBean));
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        i iVar = (i) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997277589")) {
            iSurgeon.surgeon$dispatch("-1997277589", new Object[]{this, iVar});
        }
    }

    public final void Z(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758080289")) {
            iSurgeon.surgeon$dispatch("758080289", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        y0 y0Var = this.d;
        if (!z) {
            TextView textView = y0Var.t;
            String str = this.f;
            textView.setText(str);
            y0Var.l.setText(str);
            y0Var.n.setText(str);
            y0Var.p.setText(str);
            return;
        }
        BonusBalanceResp bonusBalanceResp = this.e;
        if (bonusBalanceResp != null) {
            y0Var.l.setText(bonusBalanceResp.getAvailableAmountString());
            y0Var.t.setText(bonusBalanceResp.getTotalAmountString());
            y0Var.n.setText(bonusBalanceResp.getFrozenAmountString());
            y0Var.p.setText(bonusBalanceResp.getPendingAmountString());
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(@Nullable CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1403540604")) {
            iSurgeon.surgeon$dispatch("-1403540604", new Object[]{this, compoundButton, Boolean.valueOf(z)});
        } else {
            ib0.a.c().u("_sp_hidden_bonus", z);
            Z(z);
        }
    }
}
