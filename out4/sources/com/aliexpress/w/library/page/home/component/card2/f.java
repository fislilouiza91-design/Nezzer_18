package com.aliexpress.w.library.page.home.component.card2;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.CreditCardInfo;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements id1.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ g a;
    public final /* synthetic */ CreditCardInfo b;

    public f(g gVar, CreditCardInfo creditCardInfo) {
        this.a = gVar;
        this.b = creditCardInfo;
    }

    @Override // id1.b.a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904144939")) {
            iSurgeon.surgeon$dispatch("1904144939", new Object[]{this, str});
        } else {
            this.a.d().j(new com.alibaba.arch.lifecycle.b(new yd1.b("Cards_Page_rebind_click", "page_cards_rebind", i0.k(new Pair[]{new Pair("enable", String.valueOf(this.b.getEnable()))}))));
        }
    }
}
