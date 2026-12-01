package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFlashData;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenSavingFlashData;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.dataprocessor.GalaxyFirstScreenFloorDataProcessor;
import com.aliexpress.android.moduleaisku.util.z;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final List<IGalaxyComponent> a(@Nullable String str, @NotNull String str2, @NotNull String str3) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885013182")) {
            return (List) iSurgeon.surgeon$dispatch("-885013182", new Object[]{this, str, str2, str3});
        }
        kotlin.jvm.internal.i.f(str3, "productId");
        if (!z.a.R0(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            obj = Result.constructor-impl(PageFlashCenter.j.a().k(str2, str3));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        FirstScreenSavingFlashData firstScreenSavingFlashData = obj instanceof FirstScreenSavingFlashData ? (FirstScreenSavingFlashData) obj : null;
        List<IGalaxyComponent> listGenerateComponentList = GalaxyFirstScreenFloorDataProcessor.INSTANCE.generateComponentList(firstScreenSavingFlashData != null ? new FirstScreenFlashData(firstScreenSavingFlashData, str2, null, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)) : null);
        if (listGenerateComponentList == null || listGenerateComponentList.isEmpty()) {
            return null;
        }
        return listGenerateComponentList;
    }
}
