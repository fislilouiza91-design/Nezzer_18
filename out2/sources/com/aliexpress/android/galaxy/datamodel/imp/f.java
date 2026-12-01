package com.aliexpress.android.galaxy.datamodel.imp;

import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final a a;

    public f(a aVar) {
        this.a = aVar;
    }

    public final o20.a a() {
        o20.a aVarValidate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560139106")) {
            return (o20.a) iSurgeon.surgeon$dispatch("-560139106", new Object[]{this});
        }
        Map<String, GalaxyComponent> mapN = this.a.n();
        if (mapN != null && mapN.size() > 0) {
            for (GalaxyComponent galaxyComponent : mapN.values()) {
                if (galaxyComponent.getStatus() != 0 && (aVarValidate = galaxyComponent.validate()) != null && !aVarValidate.getValidateState()) {
                    UmbrellaTracker.commitFailureStability("formValidationFailed", "ValidateModule", "1.0", "Galaxy", (String) null, (Map) null, "errorcode", aVarValidate.getValidateFailedMsg());
                    return aVarValidate;
                }
            }
        }
        return new o20.a();
    }
}
