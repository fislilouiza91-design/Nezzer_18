package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.graphics.Color;
import com.ahe.android.hybridengine.AHEDarkModeCenter;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserColorMap extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_COLORMAP = 1756245084560162885L;

    private int parseColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316242162")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1316242162", new Object[]{this, str})).intValue();
        }
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return -12303292;
        }
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96572343")) {
            return iSurgeon.surgeon$dispatch("96572343", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length >= 2 && objArr.length % 2 != 1 && AHEDarkModeCenter.c()) {
            HashMap map = new HashMap(5);
            for (int i10 = 0; i10 < objArr.length / 2; i10++) {
                int i11 = i10 * 2;
                Object obj = objArr[i11];
                if (obj instanceof String) {
                    Object obj2 = objArr[i11 + 1];
                    if (obj2 instanceof String) {
                        map.put((String) obj, Integer.valueOf(parseColor((String) obj2)));
                    }
                }
                return null;
            }
            if (map.size() > 0) {
                return map;
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1690854454") ? (String) iSurgeon.surgeon$dispatch("-1690854454", new Object[]{this}) : "colorMap";
    }
}
