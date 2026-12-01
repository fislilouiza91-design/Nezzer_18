package com.aliexpress.android.moduleaidetail.ui.description;

import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends c0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull IGalaxyComponent iGalaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, iGalaxyComponent, renderDataType);
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
    }
}
