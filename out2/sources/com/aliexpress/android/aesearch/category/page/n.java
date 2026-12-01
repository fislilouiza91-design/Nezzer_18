package com.aliexpress.android.aesearch.category.page;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.f0;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a = new a();

    public static final class a implements ISearchService.IAddonViewListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService.IAddonViewListener
        public final void onAddView(@Nullable View view, @Nullable Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-354213805")) {
                iSurgeon.surgeon$dispatch("-354213805", new Object[]{this, view, bool});
            }
        }

        @Override // com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService.IAddonViewListener
        public final void onRemoveView(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "892954959")) {
                iSurgeon.surgeon$dispatch("892954959", new Object[]{this, view});
            }
        }
    }

    @Override // com.aliexpress.android.aesearch.category.usecase.f0
    public final void a(@NotNull JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878617419")) {
            iSurgeon.surgeon$dispatch("878617419", new Object[]{this, jSONObject});
            return;
        }
        try {
            obj = Result.constructor-impl((IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) obj;
        if (iGlobalHouyiFacadeService == null) {
            return;
        }
        try {
            iGlobalHouyiFacadeService.processIncrementActivitiesAndTriggerImmediatelyForSearch(jSONObject, this.a);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
