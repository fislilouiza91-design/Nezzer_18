package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class q0 extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f23506c = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public JSONObject f23507b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull IGalaxyComponent data) {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "444333996")) {
                return (String) iSurgeon.surgeon$dispatch("444333996", new Object[]{this, data});
            }
            kotlin.jvm.internal.i.f(data, "data");
            String compName = data.getCompName();
            if (compName == null) {
                return "";
            }
            int iC = kotlin.text.w.C(compName, WeexUrlConvertRule.KEY_QUERY_PATH_VALUE, 0, false, 6);
            if (iC == -1) {
                return compName;
            }
            try {
                String strSubstring = compName.substring(0, iC);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                objM197constructorimpl = Result.m197constructorimpl(strSubstring);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            return (String) (Result.m203isFailureimpl(objM197constructorimpl) ? "" : objM197constructorimpl);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q0(@NotNull IGalaxyComponent data, @NotNull AISkuPanelViewModel skuVM) {
        kotlin.jvm.internal.i.f(skuVM, "skuVM");
        kotlin.jvm.internal.i.f(data, "data");
        String engineType = data.getEngineType();
        super(skuVM, data, engineType == null ? "" : engineType, f23506c.a(data));
    }

    @Nullable
    public final JSONObject getDataRoot() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1216169067") ? (JSONObject) iSurgeon.surgeon$dispatch("1216169067", new Object[]{this}) : this.f23507b;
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
    public final boolean sameContent(@NotNull dt.a other) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905742364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("905742364", new Object[]{this, other})).booleanValue();
        }
        kotlin.jvm.internal.i.f(other, "other");
        if (sameFloor((IAncItemModel) other)) {
            JSONObject fields = getData().getFields();
            jt.b bVar = (jt.b) other;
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
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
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
            this.f23507b = jSONObject;
        }
    }
}
