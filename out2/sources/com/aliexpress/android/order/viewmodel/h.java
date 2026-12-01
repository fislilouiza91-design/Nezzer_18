package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h extends u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final JSONObject b;

    @Nullable
    public final IGalaxyComponent c;

    @Nullable
    public com.aliexpress.android.order.ui.c0 d;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(@NotNull IGalaxyComponent iGalaxyComponent) {
        String engineType = iGalaxyComponent.getEngineType();
        engineType = engineType == null ? "native" : engineType;
        String compName = iGalaxyComponent.getCompName();
        String str = InitSecurityBridge.BLANK_STRING;
        compName = compName == null ? InitSecurityBridge.BLANK_STRING : compName;
        JSONObject engineInfo = iGalaxyComponent.getEngineInfo();
        String string = engineInfo != null ? engineInfo.getString("version") : null;
        super(iGalaxyComponent, engineType, compName, string == null ? InitSecurityBridge.BLANK_STRING : string);
        JSONObject fields = iGalaxyComponent.getFields();
        this.b = fields == null ? null : fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38476715")) {
            iSurgeon.surgeon$dispatch("-38476715", new Object[]{this, iGalaxyComponent});
            return;
        }
        JSONObject engineInfo2 = iGalaxyComponent.getEngineInfo();
        String string2 = engineInfo2 != null ? engineInfo2.getString("compName") : null;
        if (engineInfo2 != null) {
            engineInfo2.getString(DialogData.ActionBtn.ACTION_URL);
        }
        String string3 = engineInfo2 != null ? engineInfo2.getString("version") : null;
        this.a = string2;
        String engineType2 = iGalaxyComponent.getEngineType();
        setFloorType(engineType2 == null ? IGlobalHouyiService.Constant.TYPE_AHE : engineType2);
        setFloorName(string2 == null ? InitSecurityBridge.BLANK_STRING : string2);
        setFloorVersion(string3 != null ? string3 : str);
        this.c = iGalaxyComponent;
    }

    @Nullable
    public final g N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1433815546") ? (g) iSurgeon.surgeon$dispatch("1433815546", new Object[]{this}) : this.d;
    }

    @Nullable
    public final JSONObject O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "755306103") ? (JSONObject) iSurgeon.surgeon$dispatch("755306103", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1430208469") ? (String) iSurgeon.surgeon$dispatch("1430208469", new Object[]{this}) : this.a;
    }

    public final void S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157908417")) {
            iSurgeon.surgeon$dispatch("-157908417", new Object[]{this});
        } else {
            this.d = null;
        }
    }

    public final void T0(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496311578")) {
            iSurgeon.surgeon$dispatch("-1496311578", new Object[]{this, c0Var});
        } else {
            kotlin.jvm.internal.i.f(c0Var, "ctx");
            this.d = c0Var;
        }
    }
}
