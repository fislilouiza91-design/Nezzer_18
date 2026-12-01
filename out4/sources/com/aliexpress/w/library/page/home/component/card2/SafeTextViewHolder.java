package com.aliexpress.w.library.page.home.component.card2;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import hd1.e1;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/home/component/card2/SafeTextViewHolder;", "Lcom/aliexpress/w/library/page/home/component/base2/WalletHomeBaseViewHolder;", "Lcom/aliexpress/w/library/page/home/component/card2/i;", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SafeTextViewHolder extends WalletHomeBaseViewHolder<i> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View c;

    @NotNull
    public final e1 d;

    public static final class a extends st.a<i> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeMyCardFragment a;

        public a(@NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
            this.a = walletHomeMyCardFragment;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351654006")) {
                return (SafeTextViewHolder) iSurgeon.surgeon$dispatch("-1351654006", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560094, viewGroup, viewGroup, "parent", false);
            kotlin.jvm.internal.i.e(viewB, "rootView");
            return new SafeTextViewHolder(viewB, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeTextViewHolder(@NotNull View view, @NotNull WalletHomeMyCardFragment walletHomeMyCardFragment) {
        super(view, walletHomeMyCardFragment);
        kotlin.jvm.internal.i.f(walletHomeMyCardFragment, "openContext");
        this.c = view;
        e1 e1VarA = e1.a(view);
        kotlin.jvm.internal.i.e(e1VarA, "bind(item)");
        this.d = e1VarA;
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void T(zd1.a aVar) {
        String strU0;
        Object obj;
        i iVar = (i) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804729338")) {
            iSurgeon.surgeon$dispatch("-804729338", new Object[]{this, iVar});
            return;
        }
        if (iVar == null || (strU0 = iVar.U0()) == null) {
            return;
        }
        try {
            obj = Result.constructor-impl(Html.fromHtml(strU0));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Spanned spanned = (Spanned) obj;
        CharSequence charSequence = strU0;
        if (spanned != null) {
            charSequence = spanned;
        }
        e1 e1Var = this.d;
        e1Var.b.setText(charSequence);
        String strT0 = iVar.T0();
        if (strT0 != null) {
            e1Var.a.load(strT0);
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.base2.WalletHomeBaseViewHolder
    public final void U(zd1.a aVar) {
        i iVar = (i) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366402163")) {
            iSurgeon.surgeon$dispatch("-1366402163", new Object[]{this, iVar});
        }
    }
}
