package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.widgets.ProgressContainer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAECombineOrders2024WidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAECOMBINEORDERS2024_AECOMBINEORDERS2024 = 3827766310632582797L;
    public static final long AHEAECOMBINEORDERS2024_HOSTPAGE = 3228677720596095043L;
    public static final long AHEAECOMBINEORDERS2024_SCENE = 19473721412211L;
    public static final long AHEAECOMBINEORDERS2024_STYLE = 19483287734262L;
    private String hostPage;
    private String scene;
    private String style;

    @WidgetNode(id = AHEAECombineOrders2024WidgetNode.AHEAECOMBINEORDERS2024_AECOMBINEORDERS2024)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1440319022") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1440319022", new Object[]{this, obj}) : new AHEAECombineOrders2024WidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "94523451") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("94523451", new Object[]{this, obj}) : new AHEAECombineOrders2024WidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822211375")) {
            iSurgeon.surgeon$dispatch("-822211375", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593817863")) {
            iSurgeon.surgeon$dispatch("593817863", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAECombineOrders2024WidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAECombineOrders2024WidgetNode aHEAECombineOrders2024WidgetNode = (AHEAECombineOrders2024WidgetNode) aHEWidgetNode;
        this.hostPage = aHEAECombineOrders2024WidgetNode.hostPage;
        this.scene = aHEAECombineOrders2024WidgetNode.scene;
        this.style = aHEAECombineOrders2024WidgetNode.style;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966583353") ? (View) iSurgeon.surgeon$dispatch("-1966583353", new Object[]{this, context}) : new ProgressContainer(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004075064")) {
            iSurgeon.surgeon$dispatch("-1004075064", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148153107")) {
            iSurgeon.surgeon$dispatch("1148153107", new Object[]{this, context, view});
            return;
        }
        if (view instanceof ProgressContainer) {
            ((ProgressContainer) view).init(this.scene, this.hostPage, this.style);
        }
        super.onRenderView(context, view);
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895009197")) {
            iSurgeon.surgeon$dispatch("-895009197", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == AHEAECOMBINEORDERS2024_HOSTPAGE) {
            this.hostPage = str;
            return;
        }
        if (j == 19473721412211L) {
            this.scene = str;
        } else if (j == 19483287734262L) {
            this.style = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
