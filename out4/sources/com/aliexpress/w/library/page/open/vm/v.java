package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final SimpleViewModel a(@NotNull OpenWalletCommonPageFragment openWalletCommonPageFragment, @NotNull SimpleRepository simpleRepository) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252120085")) {
            return (SimpleViewModel) iSurgeon.surgeon$dispatch("-1252120085", new Object[]{openWalletCommonPageFragment, simpleRepository});
        }
        kotlin.jvm.internal.i.f(simpleRepository, "mRepository");
        return (SimpleViewModel) new z0(openWalletCommonPageFragment, new u(simpleRepository)).a(SimpleViewModel.class);
    }
}
