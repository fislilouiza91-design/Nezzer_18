package com.lazada.msg.ui.component.messageflow.message.ahe.dataparser;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.browser.trusted.a;
import androidx.core.widget.n;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.u;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nn1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEDataParserImGetContentHeight extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_IMGETCONTENTHEIGHT = 5710498224211509052L;
    private static final double DEFAULT_FONT_SIZE = 12.0d;

    private boolean boolValueFromObject(Object obj, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863835056")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1863835056", new Object[]{this, obj, Boolean.valueOf(z)})).booleanValue();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue() != 0.0d;
        }
        if (obj instanceof String) {
            String lowerCase = ((String) obj).trim().toLowerCase();
            if (lowerCase.length() != 0) {
                if ("true".equals(lowerCase) || "yes".equals(lowerCase) || "1".equals(lowerCase)) {
                    return true;
                }
                if ("false".equals(lowerCase) || "no".equals(lowerCase) || ConnectionServiceManager.TYPE_NONE.equals(lowerCase)) {
                    return false;
                }
                return Boolean.parseBoolean(lowerCase);
            }
        }
        return z;
    }

    private StaticLayout buildStaticLayout(CharSequence charSequence, TextPaint textPaint, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79792608")) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("79792608", new Object[]{this, charSequence, textPaint, Integer.valueOf(i)});
        }
        if (Build.VERSION.SDK_INT < 23) {
            return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, BitmapDescriptorFactory.HUE_RED, true);
        }
        StaticLayout.Builder builderA = u.a(charSequence, charSequence.length(), textPaint, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        return a.a(n.a(builderA.setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(BitmapDescriptorFactory.HUE_RED, 1.0f)));
    }

    private double doubleValueFromObject(Object obj, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893938237")) {
            return ((Double) iSurgeon.surgeon$dispatch("1893938237", new Object[]{this, obj, Double.valueOf(d)})).doubleValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            String strTrim = ((String) obj).trim();
            if (strTrim.length() != 0) {
                try {
                    return Double.parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                }
            }
        }
        return d;
    }

    private float getDensity(AHERuntimeContext aHERuntimeContext) {
        DisplayMetrics displayMetrics;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069349432")) {
            return ((Float) iSurgeon.surgeon$dispatch("1069349432", new Object[]{this, aHERuntimeContext})).floatValue();
        }
        Context contextA = aHERuntimeContext != null ? c.a(aHERuntimeContext) : null;
        if (contextA == null) {
            contextA = com.aidc.immortal.a.a;
        }
        if (contextA == null || (displayMetrics = contextA.getResources().getDisplayMetrics()) == null) {
            return 1.0f;
        }
        return displayMetrics.density;
    }

    private List<String> normalizeContents(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-955334762")) {
            return (List) iSurgeon.surgeon$dispatch("-955334762", new Object[]{this, obj});
        }
        ArrayList arrayList = new ArrayList();
        if (obj != null) {
            if (obj instanceof List) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    String strStringValueFromObject = stringValueFromObject(it.next());
                    if (strStringValueFromObject != null) {
                        arrayList.add(strStringValueFromObject);
                    }
                }
            } else {
                String strStringValueFromObject2 = stringValueFromObject(obj);
                if (strStringValueFromObject2 != null && strStringValueFromObject2.length() > 0) {
                    arrayList.add(strStringValueFromObject2);
                }
            }
        }
        return arrayList;
    }

    private String stringValueFromObject(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759196559")) {
            return (String) iSurgeon.surgeon$dispatch("-1759196559", new Object[]{this, obj});
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return String.valueOf(obj);
        }
        return null;
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410401244")) {
            return iSurgeon.surgeon$dispatch("-1410401244", new Object[]{this, objArr, aHERuntimeContext});
        }
        double d = 0.0d;
        if (objArr == null || objArr.length < 4) {
            return Double.valueOf(0.0d);
        }
        List<String> listNormalizeContents = normalizeContents(objArr[0]);
        double dDoubleValueFromObject = doubleValueFromObject(objArr[1], 0.0d);
        if (Double.isNaN(dDoubleValueFromObject) || Double.isInfinite(dDoubleValueFromObject)) {
            dDoubleValueFromObject = 0.0d;
        }
        double dDoubleValueFromObject2 = doubleValueFromObject(objArr[2], 0.0d);
        if (Double.isNaN(dDoubleValueFromObject2) || Double.isInfinite(dDoubleValueFromObject2)) {
            dDoubleValueFromObject2 = 0.0d;
        }
        double dDoubleValueFromObject3 = doubleValueFromObject(objArr[3], 0.0d);
        if (dDoubleValueFromObject3 <= 0.0d || Double.isNaN(dDoubleValueFromObject3) || Double.isInfinite(dDoubleValueFromObject3)) {
            dDoubleValueFromObject3 = DEFAULT_FONT_SIZE;
        }
        boolean zBoolValueFromObject = objArr.length > 4 ? boolValueFromObject(objArr[4], false) : false;
        if (listNormalizeContents.isEmpty() || dDoubleValueFromObject <= 0.0d) {
            return Double.valueOf(Math.max(dDoubleValueFromObject2, 0.0d));
        }
        float density = getDensity(aHERuntimeContext);
        if (density <= BitmapDescriptorFactory.HUE_RED || Float.isNaN(density) || Float.isInfinite(density)) {
            density = 1.0f;
        }
        double d2 = density;
        float f = (float) (dDoubleValueFromObject * d2);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize((float) (dDoubleValueFromObject3 * d2));
        textPaint.setTypeface(zBoolValueFromObject ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        int iMax = Math.max(0, Math.round(f));
        double dCeil = 0.0d;
        for (String str : listNormalizeContents) {
            if (!TextUtils.isEmpty(str)) {
                dCeil += Math.ceil(buildStaticLayout(str, textPaint, iMax).getHeight());
            }
        }
        double d3 = (dCeil / d2) + dDoubleValueFromObject2;
        if (d3 >= 0.0d && !Double.isNaN(d3) && !Double.isInfinite(d3)) {
            d = d3;
        }
        return Double.valueOf(d);
    }
}
