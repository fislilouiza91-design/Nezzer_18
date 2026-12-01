package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserLinearGradient extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_LINEAR_GRADIENT = 5808997026297879479L;

    public static Object aheEvalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        GradientDrawable.Orientation orientation;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902414307")) {
            return iSurgeon.surgeon$dispatch("-1902414307", new Object[]{objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 3) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        int[] iArr = new int[objArr.length - 1];
        int length = objArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            try {
                iArr[i10 - 1] = Color.parseColor(String.valueOf(objArr[i10]));
            } catch (Exception unused) {
                Object obj2 = objArr[i10];
                if (obj2 != null) {
                    obj2.toString();
                }
                iArr[i10 - 1] = -12303292;
            }
        }
        if ("toLeft".equals(str)) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if ("toRight".equals(str)) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if ("toTop".equals(str)) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if ("toBottom".equals(str)) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else if ("toTopLeft".equals(str)) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if ("toTopRight".equals(str)) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if ("toBottomLeft".equals(str)) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else {
            orientation = "toBottomRight".equals(str) ? GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.LEFT_RIGHT;
        }
        AHEWidgetNode.d dVar = new AHEWidgetNode.d();
        dVar.d();
        dVar.f(orientation);
        dVar.e(iArr);
        return dVar;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1626454587") ? iSurgeon.surgeon$dispatch("1626454587", new Object[]{this, objArr, aHERuntimeContext}) : aheEvalWithArgs(objArr, aHERuntimeContext);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2011141830") ? (String) iSurgeon.surgeon$dispatch("2011141830", new Object[]{this}) : "linearGradient";
    }
}
