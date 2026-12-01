package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c0 extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @Nullable
    public JSONObject e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "753725964")) {
                return (String) iSurgeon.surgeon$dispatch("753725964", new Object[]{this, iGalaxyComponent});
            }
            kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
            String compName = iGalaxyComponent.getCompName();
            Object obj2 = InitSecurityBridge.BLANK_STRING;
            if (compName == null) {
                return InitSecurityBridge.BLANK_STRING;
            }
            int iB = kotlin.text.w.B(compName, '$', 0, 6);
            if (iB == -1) {
                return compName;
            }
            try {
                String strSubstring = compName.substring(0, iB);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                obj = Result.constructor-impl(strSubstring);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (!Result.isFailure-impl(obj)) {
                obj2 = obj;
            }
            return (String) obj2;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull IGalaxyComponent iGalaxyComponent, @NotNull RenderDataType renderDataType) {
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVM");
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        String engineType = iGalaxyComponent.getEngineType();
        super(aIProductDetailViewModel, iGalaxyComponent, engineType == null ? InitSecurityBridge.BLANK_STRING : engineType, f.a(iGalaxyComponent), renderDataType);
    }

    @Nullable
    public final JSONObject getDataRoot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-776927541") ? (JSONObject) iSurgeon.surgeon$dispatch("-776927541", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834733789")) {
            return (String) iSurgeon.surgeon$dispatch("-1834733789", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName();
    }

    public final void setDataRoot(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161895857")) {
            iSurgeon.surgeon$dispatch("1161895857", new Object[]{this, jSONObject});
        } else {
            this.e = jSONObject;
        }
    }
}
