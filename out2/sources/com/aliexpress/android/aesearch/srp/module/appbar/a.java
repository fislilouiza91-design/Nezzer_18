package com.aliexpress.android.aesearch.srp.module.appbar;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shopcart.service.IShopCartService;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements IShopCartService.IAddonViewListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ com.aliexpress.android.aesearch.srp.module.appbar.banner.a a;
    public final /* synthetic */ b b;

    public a(com.aliexpress.android.aesearch.srp.module.appbar.banner.a aVar, b bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public final void onAddView(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597085987")) {
            iSurgeon.surgeon$dispatch("1597085987", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        this.a.Y0();
        b.p(this.b);
    }

    public final void onRemoveView(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000145850")) {
            iSurgeon.surgeon$dispatch("-1000145850", new Object[]{this, view});
        } else {
            this.a.V0();
        }
    }
}
