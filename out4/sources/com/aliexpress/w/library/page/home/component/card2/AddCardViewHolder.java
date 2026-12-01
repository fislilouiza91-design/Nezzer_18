package com.aliexpress.w.library.page.home.component.card2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.home.bean.AddCardInfo;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import hd1.v0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/card2/AddCardViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/library/page/home/component/card2/b;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AddCardViewHolder extends WalletHomeBaseViewHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final v0 d;

    public static final class a extends st.a<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a;

        public a(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
            this.a = walletHomeMyCardFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-797908118")) {
                return (AddCardViewHolder) iSurgeon.surgeon$dispatch("-797908118", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560085, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "rootView");
            return new AddCardViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddCardViewHolder(@NotNull View view, @NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        super(view, walletHomeMyCardFragment);
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "openContext");
        this.c = view;
        v0 v0VarA = v0.a(view);
        kotlin.jvm.internal.i.e(v0VarA, "bind(item)");
        this.d = v0VarA;
    }

    public static void V(AddCardInfo addCardInfo, b bVar, AddCardViewHolder addCardViewHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649657096")) {
            iSurgeon.surgeon$dispatch("649657096", new Object[]{addCardInfo, bVar, addCardViewHolder, view});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "$model");
        kotlin.jvm.internal.i.f(addCardViewHolder, "this$0");
        String redirectUrl = addCardInfo.getRedirectUrl();
        if (redirectUrl != null) {
            bVar.d().j(new com.alibaba.arch.lifecycle.b(new yd1.b("Cards_Page_Card_AddCard_click", "page_cards_card_addcard", null)));
            androidx.recyclerview.widget.a.c(addCardViewHolder.c, redirectUrl);
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        final AddCardInfo addCardInfoT0;
        final b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840118760")) {
            iSurgeon.surgeon$dispatch("-840118760", new Object[]{this, bVar});
        } else {
            if (bVar == null || (addCardInfoT0 = bVar.T0()) == null) {
                return;
            }
            v0 v0Var = this.d;
            v0Var.b.setText(addCardInfoT0.getTitle());
            v0Var.b().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.w.library.page.home.component.card2.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddCardViewHolder.V(addCardInfoT0, bVar, this, view);
                }
            });
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2007465359")) {
            iSurgeon.surgeon$dispatch("-2007465359", new Object[]{this, bVar});
        }
    }
}
