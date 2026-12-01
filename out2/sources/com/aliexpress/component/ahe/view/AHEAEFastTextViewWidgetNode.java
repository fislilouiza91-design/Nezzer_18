package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEFastTextWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEFastTextViewWidgetNode extends AHEFastTextWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEFASTTEXTVIEW_AEFASTTEXTVIEW = 847476079938524258L;
    public static final long DXAEFASTTEXTVIEW_FONTFAMILY = -1608910353835416797L;
    String textFontFamily = "regular";

    @WidgetNode(ids = {6637736565700605658L, AHEAEFastTextViewWidgetNode.DXAEFASTTEXTVIEW_AEFASTTEXTVIEW})
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1289765330") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1289765330", new Object[]{this, obj}) : new AHEAEFastTextViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1835249815") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1835249815", new Object[]{this, obj}) : new AHEAEFastTextViewWidgetNode();
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381314946")) {
            return (String) iSurgeon.surgeon$dispatch("-381314946", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? "regular" : super.getDefaultValueForStringAttr(j);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    public Typeface getTypeface(int i) {
        int i2;
        Typeface typefaceC;
        byte b = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214831229")) {
            return (Typeface) iSurgeon.surgeon$dispatch("-214831229", new Object[]{this, Integer.valueOf(i)});
        }
        if (i == 0) {
            i2 = 0;
        } else if (i == 1) {
            i2 = 1;
        } else if (i == 2) {
            i2 = 2;
        } else if (i != 3) {
            i2 = 0;
        } else {
            i2 = 3;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        if (aHERuntimeContext != null && aHERuntimeContext.q() != null && (typefaceC = bc0.j.a.c(aHERuntimeContext.q(), i2, this.textFontFamily)) != null) {
            return typefaceC;
        }
        String str = this.textFontFamily;
        str.getClass();
        switch (str.hashCode()) {
            case -1078030475:
                if (!str.equals("medium")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 3559065:
                if (!str.equals("thin")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 93818879:
                if (!str.equals("black")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 102970646:
                if (!str.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT)) {
                    b = -1;
                }
                break;
            case 1086463900:
                if (!str.equals("regular")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return Typeface.create("sans-serif-medium", i2);
            case 1:
                return Typeface.create("sans-serif-thin", i2);
            case 2:
                return Typeface.create("sans-serif-black", i2);
            case 3:
                return Typeface.create("sans-serif-light", i2);
            case 4:
                return Typeface.defaultFromStyle(i2);
            default:
                return Typeface.defaultFromStyle(0);
        }
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420870389")) {
            iSurgeon.surgeon$dispatch("420870389", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034623075")) {
            iSurgeon.surgeon$dispatch("2034623075", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEFastTextViewWidgetNode)) {
                return;
            }
            super.onClone(aHEWidgetNode, z);
            this.textFontFamily = ((AHEAEFastTextViewWidgetNode) aHEWidgetNode).textFontFamily;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1649389277") ? (View) iSurgeon.surgeon$dispatch("-1649389277", new Object[]{this, context}) : super.onCreateView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039128356")) {
            iSurgeon.surgeon$dispatch("2039128356", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903732425")) {
            iSurgeon.surgeon$dispatch("-1903732425", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170822225")) {
            iSurgeon.surgeon$dispatch("-170822225", new Object[]{this, Long.valueOf(j), str});
        } else if (j == -1608910353835416797L) {
            this.textFontFamily = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
