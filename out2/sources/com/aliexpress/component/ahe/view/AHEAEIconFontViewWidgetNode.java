package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEIconFontViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEICONFONTVIEW_AEICONFONTVIEW = 418460212092869967L;
    public static final long DXAEICONFONTVIEW_ICONCOLOR = 2996147367631721393L;
    public static final long DXAEICONFONTVIEW_ICONSIZE = 3509390040415201356L;
    public static final long DXAEICONFONTVIEW_TOKENTEXT = -6860600212882715441L;
    private int iconColor = 2236962;
    private int iconSize;
    private String tokenText;

    @WidgetNode(id = AHEAEIconFontViewWidgetNode.DXAEICONFONTVIEW_AEICONFONTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1121249133") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1121249133", new Object[]{this, obj}) : new AHEAEIconFontViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946239274") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-946239274", new Object[]{this, obj}) : new AHEAEIconFontViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935239634")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1935239634", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == 2996147367631721393L) {
            return 2236962;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158840022")) {
            iSurgeon.surgeon$dispatch("1158840022", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950371554")) {
            iSurgeon.surgeon$dispatch("950371554", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEIconFontViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEIconFontViewWidgetNode aHEAEIconFontViewWidgetNode = (AHEAEIconFontViewWidgetNode) aHEWidgetNode;
        this.iconSize = aHEAEIconFontViewWidgetNode.iconSize;
        this.tokenText = aHEAEIconFontViewWidgetNode.tokenText;
        this.iconColor = aHEAEIconFontViewWidgetNode.iconColor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1561004834") ? (View) iSurgeon.surgeon$dispatch("1561004834", new Object[]{this, context}) : new AEIconFontView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879829597")) {
            iSurgeon.surgeon$dispatch("-879829597", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165762792")) {
            iSurgeon.surgeon$dispatch("-1165762792", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (TextUtils.isEmpty(this.tokenText) || !(view instanceof AEIconFontView) || context == null) {
            return;
        }
        String str = this.tokenText;
        if (!str.startsWith("icon_")) {
            str = "icon_" + this.tokenText;
        }
        int iC = bc0.l.c(context, str);
        if (iC != 0) {
            AEIconFontView aEIconFontView = (AEIconFontView) view;
            aEIconFontView.setTextColor(this.iconColor);
            aEIconFontView.setTextSize(this.iconSize);
            aEIconFontView.setText(iC);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145820399")) {
            iSurgeon.surgeon$dispatch("-2145820399", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 2996147367631721393L) {
            this.iconColor = i;
        } else if (j == DXAEICONFONTVIEW_ICONSIZE) {
            this.iconSize = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302386606")) {
            iSurgeon.surgeon$dispatch("302386606", new Object[]{this, Long.valueOf(j), str});
        } else if (j == DXAEICONFONTVIEW_TOKENTEXT) {
            this.tokenText = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
