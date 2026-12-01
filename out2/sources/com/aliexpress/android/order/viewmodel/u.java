package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class u extends jt.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Illegal instructions before constructor call */
    public u(IGalaxyComponent iGalaxyComponent) {
        String engineType = iGalaxyComponent.getEngineType();
        String str = InitSecurityBridge.BLANK_STRING;
        engineType = engineType == null ? InitSecurityBridge.BLANK_STRING : engineType;
        String strB = ht.d.b(iGalaxyComponent);
        JSONObject engineInfo = iGalaxyComponent.getEngineInfo();
        String string = engineInfo != null ? engineInfo.getString("version") : null;
        str = string != null ? string : str;
        kotlin.jvm.internal.i.f(strB, "floorName");
        super(iGalaxyComponent, engineType, strB, str);
    }

    @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065812749")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1065812749", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return false;
    }
}
