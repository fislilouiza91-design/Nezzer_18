package com.aliexpress.w.library.page.home.component.card2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/card2/CardTitleViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/library/page/home/component/card2/c;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardTitleViewHolder extends WalletHomeBaseViewHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    public static final class a extends st.a<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a;

        public a(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
            this.a = walletHomeMyCardFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-485065782")) {
                return (CardTitleViewHolder) iSurgeon.surgeon$dispatch("-485065782", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            return new CardTitleViewHolder(view, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardTitleViewHolder(@NotNull View view, @NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        super(view, walletHomeMyCardFragment);
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "openContext");
        this.c = view;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        HomeHeaderBean homeHeaderBeanT0;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405583551")) {
            iSurgeon.surgeon$dispatch("-1405583551", new Object[]{this, cVar});
        } else {
            if (cVar == null || (homeHeaderBeanT0 = cVar.T0()) == null) {
                return;
            }
            cVar.s().j(new com.alibaba.arch.lifecycle.b(homeHeaderBeanT0));
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887898010")) {
            iSurgeon.surgeon$dispatch("887898010", new Object[]{this, cVar});
        }
    }
}
