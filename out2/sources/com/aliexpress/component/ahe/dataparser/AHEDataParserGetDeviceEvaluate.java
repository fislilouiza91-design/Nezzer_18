package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.performance.DeviceEvaluateManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserGetDeviceEvaluate.DX_PARSER_GETDEVICEEVALUATE)
public class AHEDataParserGetDeviceEvaluate extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_GETDEVICEEVALUATE = -8738071967404545320L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "995852295")) {
            return iSurgeon.surgeon$dispatch("995852295", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            String str = (String) objArr[0];
            DeviceEvaluateManager deviceEvaluateManager = DeviceEvaluateManager.a;
            if ("level".equals(str)) {
                return Integer.valueOf(deviceEvaluateManager.b());
            }
            if ("levelEasy".equals(str)) {
                return Integer.valueOf(deviceEvaluateManager.c());
            }
            if ("levelForAE".equals(str)) {
                return Integer.valueOf(deviceEvaluateManager.d());
            }
            if ("score".equals(str)) {
                return Float.valueOf(deviceEvaluateManager.g());
            }
        }
        return null;
    }
}
