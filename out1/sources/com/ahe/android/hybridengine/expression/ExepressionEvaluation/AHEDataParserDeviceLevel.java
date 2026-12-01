package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.IAHEHardwareInterface;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class AHEDataParserDeviceLevel extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_AHEDEVICELEVEL = 3863236816138429745L;
    public static final String PARAM_LEVEL_HIGH = "high";
    public static final String PARAM_LEVEL_LOW = "low";
    public static final String PARAM_LEVEL_MEDIUM = "medium";
    public static final String PARAM_LEVEL_UNKNOWN = "unknown";

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451952342")) {
            return iSurgeon.surgeon$dispatch("1451952342", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return Boolean.FALSE;
        }
        IAHEHardwareInterface iAHEHardwareInterfaceC = j.c();
        if (iAHEHardwareInterfaceC == null) {
            return Boolean.FALSE;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return Boolean.FALSE;
        }
        String lowerCase = ((String) obj).toLowerCase();
        try {
            int deviceLevel = iAHEHardwareInterfaceC.getDeviceLevel();
            if (PARAM_LEVEL_LOW.equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == 3);
            }
            if ("medium".equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == 1);
            }
            if (PARAM_LEVEL_HIGH.equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == 0);
            }
            if (PARAM_LEVEL_UNKNOWN.equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == -1);
            }
            return Boolean.FALSE;
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }
}
