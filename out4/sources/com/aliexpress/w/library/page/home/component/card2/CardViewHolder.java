package com.aliexpress.w.library.page.home.component.card2;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.CreditCardInfo;
import com.aliexpress.w.library.page.home.bean.CreditCardOperations;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.taobao.android.ultron.common.model.IDMComponent;
import hd1.a1;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/card2/CardViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/library/page/home/component/card2/g;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardViewHolder extends WalletHomeBaseViewHolder<g> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final a1 d;

    public static final class a extends st.a<g> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a;

        public a(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
            this.a = walletHomeMyCardFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1424837534")) {
                return (CardViewHolder) iSurgeon.surgeon$dispatch("1424837534", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560090, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "rootView");
            return new CardViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardViewHolder(@NotNull View view, @NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        super(view, walletHomeMyCardFragment);
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "openContext");
        this.c = view;
        a1 a1VarA = a1.a(view);
        kotlin.jvm.internal.i.e(a1VarA, "bind(item)");
        this.d = a1VarA;
    }

    public static void V(CardViewHolder$onBindImpl$1$onBottomItemCLick$1 cardViewHolder$onBindImpl$1$onBottomItemCLick$1, CreditCardOperations creditCardOperations, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-636143712")) {
            iSurgeon.surgeon$dispatch("-636143712", new Object[]{cardViewHolder$onBindImpl$1$onBottomItemCLick$1, creditCardOperations, view});
        } else {
            cardViewHolder$onBindImpl$1$onBottomItemCLick$1.invoke(creditCardOperations);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.aliexpress.w.library.page.home.component.card2.CardViewHolder$onBindImpl$1$3$1] */
    public static void W(CreditCardInfo creditCardInfo, CardViewHolder cardViewHolder, final CardViewHolder$onBindImpl$1$onBottomItemCLick$1 cardViewHolder$onBindImpl$1$onBottomItemCLick$1, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990228446")) {
            iSurgeon.surgeon$dispatch("990228446", new Object[]{creditCardInfo, cardViewHolder, cardViewHolder$onBindImpl$1$onBottomItemCLick$1, view});
            return;
        }
        kotlin.jvm.internal.i.f(cardViewHolder, "this$0");
        List<CreditCardOperations> buttons = creditCardInfo.getButtons();
        if (buttons == null) {
            return;
        }
        View view2 = cardViewHolder.c;
        Context context = view2.getContext();
        kotlin.jvm.internal.i.e(context, "item.context");
        final com.aliexpress.w.library.widget.b bVar = new com.aliexpress.w.library.widget.b(context, buttons);
        bVar.setWidth(com.aliexpress.service.utils.a.a(view2.getContext(), 100.0f));
        bVar.setHeight(-2);
        bVar.setBackgroundDrawable(new ColorDrawable(0));
        bVar.b(new l<CreditCardOperations, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.component.card2.CardViewHolder$onBindImpl$1$3$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CreditCardOperations) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull CreditCardOperations creditCardOperations) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-397900976")) {
                    iSurgeon2.surgeon$dispatch("-397900976", new Object[]{this, creditCardOperations});
                    return;
                }
                kotlin.jvm.internal.i.f(creditCardOperations, "it");
                cardViewHolder$onBindImpl$1$onBottomItemCLick$1.invoke(creditCardOperations);
                bVar.dismiss();
            }
        });
        bVar.showAsDropDown(cardViewHolder.d.a, -150, 0);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x014d  */
    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        List<CreditCardOperations> buttons;
        CreditCardOperations creditCardOperations;
        String text;
        final g gVar = (g) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696367546")) {
            iSurgeon.surgeon$dispatch("-1696367546", new Object[]{this, gVar});
            return;
        }
        if (gVar != null) {
            final CreditCardInfo creditCardInfoU0 = gVar.U0();
            a1 a1Var = this.d;
            a1Var.i.setEnabled(creditCardInfoU0.getEnable());
            a1Var.e.setText(creditCardInfoU0.getCardBrand());
            String expireDate = creditCardInfoU0.getExpireDate();
            TextView textView = a1Var.d;
            textView.setText(expireDate);
            a1Var.h.setText(creditCardInfoU0.getCardNumber());
            if (creditCardInfoU0.isExpired()) {
                textView.setVisibility(0);
                textView.setText(creditCardInfoU0.getExpireDate());
                gVar.S().j(new com.alibaba.arch.lifecycle.b(new yd1.c("Cards_Page_expired_exp", "page_cards_expire", new LinkedHashMap())));
            } else {
                textView.setVisibility(8);
            }
            String desc = creditCardInfoU0.getDesc();
            TextView textView2 = a1Var.f;
            if (desc == null || desc.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(Html.fromHtml(creditCardInfoU0.getDesc()));
                id1.b.a(textView2, new f(gVar, creditCardInfoU0), 58);
                gVar.S().j(new com.alibaba.arch.lifecycle.b(new yd1.c("Cards_Page_rebind_click", "page_cards_rebind", i0.k(new Pair[]{new Pair("enable", String.valueOf(creditCardInfoU0.getEnable()))}))));
            }
            l<CreditCardOperations, kotlin.l> lVar = new l<CreditCardOperations, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.component.card2.CardViewHolder$onBindImpl$1$onBottomItemCLick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CreditCardOperations) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull CreditCardOperations creditCardOperations2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-846510088")) {
                        iSurgeon2.surgeon$dispatch("-846510088", new Object[]{this, creditCardOperations2});
                        return;
                    }
                    kotlin.jvm.internal.i.f(creditCardOperations2, "it");
                    if (kotlin.jvm.internal.i.a(creditCardOperations2.getActionType(), "REMOVE")) {
                        gVar.d().j(new com.alibaba.arch.lifecycle.b(new yd1.b("Cards_Page_Card_Remove_click", "page_cards_card_remove", null)));
                        e0<com.alibaba.arch.lifecycle.b<yd1.e>> e0VarR = gVar.R();
                        IDMComponent data = gVar.getData();
                        String cardToken = creditCardInfoU0.getCardToken();
                        if (cardToken == null) {
                            cardToken = "";
                        }
                        e0VarR.j(new com.alibaba.arch.lifecycle.b(new yd1.e(data, com.alibaba.global.payment.cards.d.a("removeCardToken", cardToken))));
                    }
                    String url = creditCardOperations2.getUrl();
                    if (url != null && url.length() != 0) {
                        Bundle bundle = new Bundle();
                        bundle.putString("extraParams", creditCardInfoU0.getExtraParams());
                        Nav.d(this.c.getContext()).C(bundle).z(creditCardOperations2.getUrl());
                    }
                    e0<com.alibaba.arch.lifecycle.b<yd1.b>> e0VarD = gVar.d();
                    String actionType = creditCardOperations2.getActionType();
                    e0VarD.j(new com.alibaba.arch.lifecycle.b(new yd1.b("Cards_Page_operation_click", "page_cards_operation", i0.k(new Pair[]{new Pair("actionType", actionType != null ? actionType : "")}))));
                }
            };
            List<CreditCardOperations> buttons2 = creditCardInfoU0.getButtons();
            FrameLayout frameLayout = a1Var.c;
            FrameLayout frameLayout2 = a1Var.a;
            Drawable drawableA = null;
            if (buttons2 == null || buttons2.size() != 1) {
                frameLayout2.setVisibility(0);
                frameLayout.setVisibility(8);
            } else {
                List<CreditCardOperations> buttons3 = creditCardInfoU0.getButtons();
                if ((buttons3 != null ? buttons3.get(0) : null) == null || (buttons = creditCardInfoU0.getButtons()) == null || (creditCardOperations = buttons.get(0)) == null || (text = creditCardOperations.getText()) == null || text.length() <= 0) {
                    frameLayout2.setVisibility(0);
                    frameLayout.setVisibility(8);
                } else {
                    frameLayout2.setVisibility(8);
                    frameLayout.setVisibility(0);
                    List<CreditCardOperations> buttons4 = creditCardInfoU0.getButtons();
                    CreditCardOperations creditCardOperations2 = buttons4 != null ? buttons4.get(0) : null;
                    kotlin.jvm.internal.i.c(creditCardOperations2);
                    SpannableString spannableString = new SpannableString(creditCardOperations2.getText());
                    UnderlineSpan underlineSpan = new UnderlineSpan();
                    String text2 = creditCardOperations2.getText();
                    kotlin.jvm.internal.i.c(text2);
                    spannableString.setSpan(underlineSpan, 0, text2.length(), 0);
                    a1Var.g.setText(spannableString);
                    frameLayout.setOnClickListener(new com.aliexpress.android.moduleaisku.ui.l(lVar, creditCardOperations2, 1));
                }
            }
            frameLayout2.setOnClickListener(new com.aliexpress.module.cart.manage.a(1, creditCardInfoU0, this, lVar));
            String cardBrand = creditCardInfoU0.getCardBrand();
            if (cardBrand != null) {
                String str = com.aliexpress.w.library.page.base.b.a.a().get(cardBrand);
                View view = this.c;
                if (str != null) {
                    Context context = view.getContext();
                    kotlin.jvm.internal.i.e(context, "item.context");
                    drawableA = id1.a.a(context, str);
                }
                ImageView imageView = a1Var.b;
                if (drawableA == null) {
                    imageView.setVisibility(4);
                    return;
                }
                imageView.setVisibility(0);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "444695268")) {
                    iSurgeon2.surgeon$dispatch("444695268", new Object[]{this, drawableA});
                } else if (drawableA.getIntrinsicHeight() > 0) {
                    float intrinsicWidth = ((drawableA.getIntrinsicWidth() * 1.0f) / drawableA.getIntrinsicHeight()) * 1.0f;
                    if (intrinsicWidth > BitmapDescriptorFactory.HUE_RED) {
                        imageView.getLayoutParams().width = (int) (com.aliexpress.service.utils.a.a(view.getContext(), 100.0f) * intrinsicWidth);
                    }
                }
                imageView.setImageDrawable(drawableA);
            }
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        g gVar = (g) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622067763")) {
            iSurgeon.surgeon$dispatch("-622067763", new Object[]{this, gVar});
        }
    }
}
