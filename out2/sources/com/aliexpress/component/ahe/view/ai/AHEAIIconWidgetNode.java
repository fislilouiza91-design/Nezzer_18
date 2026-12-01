package com.aliexpress.component.ahe.view.ai;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import bc0.l;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o6.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAIIconWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AI_ICON_NODE = 25767328349L;
    public static final long AHE_AI_ICON_NODE_COLOR = 17177074245540L;
    public static final long AHE_AI_ICON_NODE_NAME = 36442092789L;
    public static final long AHE_AI_ICON_NODE_SIZE = 37893972655L;
    private static int DEFAULT_TEXT_SIZE;
    private int iconColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    private int iconSize;
    private String name;

    @WidgetNode(id = AHEAIIconWidgetNode.AHE_AI_ICON_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-274871415") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-274871415", new Object[]{this, obj}) : new AHEAIIconWidgetNode();
        }
    }

    public AHEAIIconWidgetNode() {
        if (DEFAULT_TEXT_SIZE != 0 || AHEngine.p() == null) {
            return;
        }
        DEFAULT_TEXT_SIZE = d.c(AHEngine.p(), 15.0f);
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1247393550") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1247393550", new Object[]{this, obj}) : new AHEAIIconWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535201078")) {
            return ((Integer) iSurgeon.surgeon$dispatch("535201078", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        return j == 17177074245540L ? AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR : super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185822406")) {
            iSurgeon.surgeon$dispatch("-185822406", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271948798")) {
            iSurgeon.surgeon$dispatch("1271948798", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAIIconWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAIIconWidgetNode aHEAIIconWidgetNode = (AHEAIIconWidgetNode) aHEWidgetNode;
        this.iconSize = aHEAIIconWidgetNode.iconSize;
        this.name = aHEAIIconWidgetNode.name;
        this.iconColor = aHEAIIconWidgetNode.iconColor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "824891966") ? (View) iSurgeon.surgeon$dispatch("824891966", new Object[]{this, context}) : new AEIconFontView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851253569")) {
            iSurgeon.surgeon$dispatch("-851253569", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(i, i2);
            return;
        }
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            int i3 = this.iconSize;
            if (i3 == 0) {
                i3 = DEFAULT_TEXT_SIZE;
            }
            setMeasuredDimension(i, i3);
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            int i4 = this.iconSize;
            if (i4 == 0) {
                i4 = DEFAULT_TEXT_SIZE;
            }
            setMeasuredDimension(i4, i2);
            return;
        }
        int i5 = this.iconSize;
        if (i5 == 0) {
            i5 = DEFAULT_TEXT_SIZE;
        }
        setMeasuredDimension(i5, i5);
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784542076")) {
            iSurgeon.surgeon$dispatch("1784542076", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (TextUtils.isEmpty(this.name) || !(view instanceof AEIconFontView) || context == null) {
            return;
        }
        String str = this.name;
        int i = this.iconSize;
        if (i == 0) {
            i = DEFAULT_TEXT_SIZE;
        }
        if (!str.startsWith("icon_")) {
            str = "icon_" + this.name;
        }
        int iC = l.c(context, str);
        if (iC != 0) {
            AEIconFontView aEIconFontView = (AEIconFontView) view;
            aEIconFontView.setTextColor(this.iconColor);
            aEIconFontView.setTextSize(0, i);
            aEIconFontView.setText(iC);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758156845")) {
            iSurgeon.surgeon$dispatch("758156845", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 17177074245540L) {
            this.iconColor = i;
        } else if (j == 37893972655L) {
            this.iconSize = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1853909814")) {
            iSurgeon.surgeon$dispatch("-1853909814", new Object[]{this, Long.valueOf(j), str});
        } else if (j == 36442092789L) {
            this.name = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
