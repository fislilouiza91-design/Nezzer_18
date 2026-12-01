package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.content.pm.PackageManager;
import android.os.Build;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserAHEEnv extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_AHE_ENV = 9060459234603530L;
    private static final String ANDROID_SYS = "1";
    private static final String APP_VERSION = "appversion";
    private static final String OS_VERSION = "osversion";
    private static final String PLATFORM = "platform";
    private static final String PLATFORM_DETAIL = "platformdetail";
    private static final String PLATFORM_MODEL = "platformmodel";
    private static final String SDK_VERSION = "sdkversion";
    private static final String SYSTEM_TIME = "systemtime";
    private static final String UNKNOWN_TYPE = "-1";

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334906623")) {
            return iSurgeon.surgeon$dispatch("-334906623", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            String lowerCase = ((String) obj).toLowerCase();
            if (lowerCase.equals(PLATFORM)) {
                return ANDROID_SYS;
            }
            if (lowerCase.equals(PLATFORM_DETAIL)) {
                return UNKNOWN_TYPE;
            }
            if (lowerCase.equals(PLATFORM_MODEL)) {
                return Build.MODEL;
            }
            if (lowerCase.equals(OS_VERSION)) {
                return Build.VERSION.INCREMENTAL;
            }
            if (lowerCase.equals(APP_VERSION)) {
                if (aHERuntimeContext == null || aHERuntimeContext.q() == null) {
                    return null;
                }
                try {
                    return aHERuntimeContext.q().getPackageManager().getPackageInfo(aHERuntimeContext.q().getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException e10) {
                    e10.printStackTrace();
                    return null;
                }
            }
            if (lowerCase.equals(SDK_VERSION)) {
                return "0.0.1";
            }
            if (lowerCase.equals(SYSTEM_TIME)) {
                return String.valueOf(System.currentTimeMillis());
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404068288") ? (String) iSurgeon.surgeon$dispatch("-404068288", new Object[]{this}) : "AHE_env";
    }
}
