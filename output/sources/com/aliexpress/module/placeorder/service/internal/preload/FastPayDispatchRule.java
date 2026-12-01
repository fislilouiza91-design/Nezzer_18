package com.aliexpress.module.placeorder.service.internal.preload;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J.\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lcom/aliexpress/module/placeorder/service/internal/preload/FastPayDispatchRule;", "", "()V", "isFastPay", "", "checkoutMode", "", "shouldRouteToAddressForm", "isVirtualProduct", "experimentPO", "", "noAddressChecked", "androidMOrAbove", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FastPayDispatchRule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final FastPayDispatchRule INSTANCE = new FastPayDispatchRule();

    private FastPayDispatchRule() {
    }

    public final boolean isFastPay(@Nullable String checkoutMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177750635") ? ((Boolean) iSurgeon.surgeon$dispatch("177750635", new Object[]{this, checkoutMode})).booleanValue() : i.a(checkoutMode, "fastPay");
    }

    public final boolean shouldRouteToAddressForm(boolean isFastPay, boolean isVirtualProduct, int experimentPO, boolean noAddressChecked, boolean androidMOrAbove) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1277252509")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1277252509", new Object[]{this, Boolean.valueOf(isFastPay), Boolean.valueOf(isVirtualProduct), Integer.valueOf(experimentPO), Boolean.valueOf(noAddressChecked), Boolean.valueOf(androidMOrAbove)})).booleanValue();
        }
        return (isFastPay || isVirtualProduct || experimentPO <= 1 || noAddressChecked || !androidMOrAbove) ? false : true;
    }
}
