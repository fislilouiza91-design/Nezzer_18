package com.aliexpress.component.ahe.dataparser;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.monitor.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import pb0.a;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserLocalString.DX_PARSER_LOCALSTRING)
public class AHEDataParserLocalString extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_LOCALSTRING = -1275073822505938803L;

    public static Object aheEvalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249293736")) {
            return iSurgeon.surgeon$dispatch("1249293736", new Object[]{objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            try {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    String str = (String) obj;
                    Context contextA = a.a(aHERuntimeContext);
                    if (contextA == null) {
                        return null;
                    }
                    return getStringByName(contextA, str);
                }
            } catch (Exception unused) {
                e.i("DXDataParserLocalString format exception", new Object[0]);
            }
        }
        return null;
    }

    private static String getStringByName(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761608501")) {
            return (String) iSurgeon.surgeon$dispatch("1761608501", new Object[]{context, str});
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        try {
            int identifier = context.getResources().getIdentifier(str, "string", context.getPackageName());
            if (identifier == 0) {
                identifier = context.getResources().getIdentifier(str, "string", context.getPackageName() + ".ugc");
            }
            if (identifier == 0) {
                return InitSecurityBridge.BLANK_STRING;
            }
            j.a().e(Integer.valueOf(identifier), str);
            return context.getString(identifier);
        } catch (Throwable th) {
            th.printStackTrace();
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "115515024") ? iSurgeon.surgeon$dispatch("115515024", new Object[]{this, objArr, aHERuntimeContext}) : aheEvalWithArgs(objArr, aHERuntimeContext);
    }
}
