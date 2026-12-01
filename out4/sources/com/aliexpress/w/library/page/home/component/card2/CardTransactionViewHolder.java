package com.aliexpress.w.library.page.home.component.card2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.home.bean.Button;
import com.aliexpress.w.library.page.home.bean.CardTransactionBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import hd1.b1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/card2/CardTransactionViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/library/page/home/component/card2/e;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardTransactionViewHolder extends WalletHomeBaseViewHolder<e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final b1 d;

    public static final class a extends st.a<e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a;

        public a(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
            this.a = walletHomeMyCardFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1417942774")) {
                return (CardTransactionViewHolder) iSurgeon.surgeon$dispatch("-1417942774", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560091, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "rootView");
            return new CardTransactionViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardTransactionViewHolder(@NotNull View view, @NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        super(view, walletHomeMyCardFragment);
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "openContext");
        this.c = view;
        b1 b1VarA = b1.a(view);
        kotlin.jvm.internal.i.e(b1VarA, "bind(item)");
        this.d = b1VarA;
    }

    public static void V(e eVar, CardTransactionViewHolder cardTransactionViewHolder, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754424525")) {
            iSurgeon.surgeon$dispatch("1754424525", new Object[]{eVar, cardTransactionViewHolder, str, view});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "$model");
        kotlin.jvm.internal.i.f(cardTransactionViewHolder, "this$0");
        eVar.d().j(new com.alibaba.arch.lifecycle.b(new yd1.b("Cards_Page_transaction_click", "page_cards_home", null)));
        androidx.recyclerview.widget.a.c(cardTransactionViewHolder.c, str);
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        Button button;
        final String url;
        Button button2;
        String text;
        String icon;
        String text2;
        final e eVar = (e) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93481838")) {
            iSurgeon.surgeon$dispatch("-93481838", new Object[]{this, eVar});
            return;
        }
        if (eVar != null) {
            CardTransactionBean cardTransactionBeanV0 = eVar.V0();
            b1 b1Var = this.d;
            if (cardTransactionBeanV0 != null && (text2 = cardTransactionBeanV0.getText()) != null) {
                b1Var.b.setText(text2);
            }
            CardTransactionBean cardTransactionBeanV1 = eVar.V0();
            if (cardTransactionBeanV1 != null && (icon = cardTransactionBeanV1.getIcon()) != null) {
                b1Var.a.load(icon);
            }
            CardTransactionBean cardTransactionBeanV2 = eVar.V0();
            if (cardTransactionBeanV2 != null && (button2 = cardTransactionBeanV2.getButton()) != null && (text = button2.getText()) != null) {
                b1Var.c.setText(text);
            }
            CardTransactionBean cardTransactionBeanV3 = eVar.V0();
            if (cardTransactionBeanV3 != null && (button = cardTransactionBeanV3.getButton()) != null && (url = button.getUrl()) != null) {
                b1Var.c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.w.library.page.home.component.card2.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CardTransactionViewHolder.V(eVar, this, url, view);
                    }
                });
            }
            eVar.S().j(new com.alibaba.arch.lifecycle.b(new yd1.c("Cards_Page_transaction_exp", "page_cards_home", null)));
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        e eVar = (e) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437146325")) {
            iSurgeon.surgeon$dispatch("-1437146325", new Object[]{this, eVar});
        }
    }
}
