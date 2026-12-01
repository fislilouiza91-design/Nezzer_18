package com.aliexpress.android.aeaicart.repo.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    public final void a(@Nullable String str, @NotNull ProductAHEFloorViewModel productAHEFloorViewModel) {
        String strConcat;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344832626")) {
            iSurgeon.surgeon$dispatch("344832626", new Object[]{this, str, productAHEFloorViewModel});
            return;
        }
        i.f(productAHEFloorViewModel, "viewModel");
        LinkedHashMap linkedHashMap = b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "18905666")) {
            strConcat = (String) iSurgeon2.surgeon$dispatch("18905666", new Object[]{this, str});
        } else {
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            strConcat = str.concat("shippingMethod");
        }
        linkedHashMap.put(strConcat, productAHEFloorViewModel);
    }
}
