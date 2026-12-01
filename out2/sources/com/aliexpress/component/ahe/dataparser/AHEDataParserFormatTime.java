package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserFormatTime.DX_PARSER_FORMATTIME)
public class AHEDataParserFormatTime extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_FORMATTIME = 3088147011996588578L;

    public static Object aheEvalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529843092")) {
            return iSurgeon.surgeon$dispatch("1529843092", new Object[]{objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (Exception unused) {
                return null;
            }
        } else {
            jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        }
        if (objArr.length == 2) {
            return timeStamp2Date(jLongValue, (String) objArr[1]);
        }
        return objArr.length > 2 ? b.b(aHERuntimeContext.q().getApplicationContext(), jLongValue, (String) objArr[2]) : b.a(aHERuntimeContext.q().getApplicationContext(), jLongValue);
    }

    public static String timeStamp2Date(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560347530")) {
            return (String) iSurgeon.surgeon$dispatch("-560347530", new Object[]{Long.valueOf(j), str});
        }
        if (str == null || str.isEmpty()) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return new SimpleDateFormat(str).format(new Date(j));
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4280796") ? iSurgeon.surgeon$dispatch("-4280796", new Object[]{this, objArr, aHERuntimeContext}) : aheEvalWithArgs(objArr, aHERuntimeContext);
    }
}
