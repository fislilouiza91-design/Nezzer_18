package com.aliexpress.w.library.page.home.fragment2;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import ke.i;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import ve1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ WalletHomeMyCardFragment a;

    public a(WalletHomeMyCardFragment walletHomeMyCardFragment) {
        this.a = walletHomeMyCardFragment;
    }

    public final void a(int i, @NotNull b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217357671")) {
            iSurgeon.surgeon$dispatch("-1217357671", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        WalletHomeMyCardFragment walletHomeMyCardFragment = this.a;
        if (i == 0) {
            Context context = walletHomeMyCardFragment.getContext();
            if (context == null) {
                return;
            } else {
                Nav.d(context).z("https://www.aliexpress.com/app/w/update_paymentcard.htm?source=card_repayment_page");
            }
        }
        i.F(walletHomeMyCardFragment.getPage(), "Del_Card_Dialog", i0.k(new Pair[]{new Pair("index", String.valueOf(i)), new Pair("text", aVar.b())}));
    }
}
