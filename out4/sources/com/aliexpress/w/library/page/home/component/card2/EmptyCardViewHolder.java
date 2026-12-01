package com.aliexpress.w.library.page.home.component.card2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import hd1.c1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/card2/EmptyCardViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/library/page/home/component/card2/h;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmptyCardViewHolder extends WalletHomeBaseViewHolder<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final c1 d;

    public static final class a extends st.a<h> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a;

        public a(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
            this.a = walletHomeMyCardFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "96073514")) {
                return (EmptyCardViewHolder) iSurgeon.surgeon$dispatch("96073514", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560092, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "rootView");
            return new EmptyCardViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyCardViewHolder(@NotNull View view, @NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        super(view, walletHomeMyCardFragment);
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "openContext");
        this.c = view;
        c1 c1VarA = c1.a(view);
        kotlin.jvm.internal.i.e(c1VarA, "bind(item)");
        this.d = c1VarA;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        String strT0;
        h hVar = (h) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345311184")) {
            iSurgeon.surgeon$dispatch("-1345311184", new Object[]{this, hVar});
        } else {
            if (hVar == null || (strT0 = hVar.T0()) == null) {
                return;
            }
            this.d.a.setText(strT0);
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        h hVar = (h) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885503159")) {
            iSurgeon.surgeon$dispatch("-885503159", new Object[]{this, hVar});
        }
    }
}
