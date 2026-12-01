package com.aliexpress.module.cart.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"cart_autoGetCoupon", "", "", "getCart_autoGetCoupon", "()[Ljava/lang/String;", "[Ljava/lang/String;", "module-cart_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NSCartAutoGetCouponKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private static final String[] cart_autoGetCoupon = {"mtop.ae.ump.piggybank.couponCode.send", "mtop.ae.ump.piggybank.couponCode.send", "1.0", "POST"};

    @NotNull
    public static final String[] getCart_autoGetCoupon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-537050418") ? (String[]) iSurgeon.surgeon$dispatch("-537050418", new Object[0]) : cart_autoGetCoupon;
    }
}
