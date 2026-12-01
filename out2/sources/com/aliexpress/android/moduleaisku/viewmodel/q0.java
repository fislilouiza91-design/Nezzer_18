package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class q0 extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @Nullable
    public JSONObject b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "444333996")) {
                return (String) iSurgeon.surgeon$dispatch("444333996", new Object[]{this, iGalaxyComponent});
            }
            kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
            String compName = iGalaxyComponent.getCompName();
            Object obj2 = InitSecurityBridge.BLANK_STRING;
            if (compName == null) {
                return InitSecurityBridge.BLANK_STRING;
            }
            int iC = kotlin.text.w.C(compName, "$", 0, false, 6);
            if (iC == -1) {
                return compName;
            }
            try {
                String strSubstring = compName.substring(0, iC);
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
    public q0(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVM");
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        String engineType = iGalaxyComponent.getEngineType();
        super(aISkuPanelViewModel, iGalaxyComponent, engineType == null ? InitSecurityBridge.BLANK_STRING : engineType, c.a(iGalaxyComponent));
    }

    @Nullable
    public final JSONObject getDataRoot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1216169067") ? (JSONObject) iSurgeon.surgeon$dispatch("1216169067", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212094339")) {
            return (String) iSurgeon.surgeon$dispatch("212094339", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0067  */
    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905742364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("905742364", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (sameFloor((IAncItemModel) aVar)) {
            JSONObject fields = getData().getFields();
            jt.b bVar = (jt.b) aVar;
            JSONObject fields2 = bVar.getData().getFields();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-725580665")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-725580665", new Object[]{this, fields, fields2})).booleanValue();
            } else if (fields != null) {
                try {
                    if (fields.equals(fields2)) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue && getData().getStatus() == bVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    public final void setDataRoot(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1476618735")) {
            iSurgeon.surgeon$dispatch("-1476618735", new Object[]{this, jSONObject});
        } else {
            this.b = jSONObject;
        }
    }
}
