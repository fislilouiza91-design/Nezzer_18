package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEGridItemWidgetNode extends AHEFrameLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEGRIDITEM_COLSPAN = 4730601489860228727L;
    public static final long AHEGRIDITEM_GRIDITEM = -6485779477873704419L;
    public static final long AHEGRIDITEM_ROWSPAN = 5288152402748508561L;
    private int colspan = 1;
    private int rowspan = 1;

    @WidgetNode(id = AHEGridItemWidgetNode.AHEGRIDITEM_GRIDITEM)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1974758808") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1974758808", new Object[]{this, obj}) : new AHEGridItemWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1315662337") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1315662337", new Object[]{this, obj}) : new AHEGridItemWidgetNode();
    }

    public int getColspan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1758856892") ? ((Integer) iSurgeon.surgeon$dispatch("1758856892", new Object[]{this})).intValue() : this.colspan;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750256647")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1750256647", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 4730601489860228727L || j10 == AHEGRIDITEM_ROWSPAN) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public int getRowspan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "802198818") ? ((Integer) iSurgeon.surgeon$dispatch("802198818", new Object[]{this})).intValue() : this.rowspan;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898305099")) {
            iSurgeon.surgeon$dispatch("1898305099", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467219277")) {
            iSurgeon.surgeon$dispatch("1467219277", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEGridItemWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEGridItemWidgetNode aHEGridItemWidgetNode = (AHEGridItemWidgetNode) aHEWidgetNode;
        this.colspan = aHEGridItemWidgetNode.colspan;
        this.rowspan = aHEGridItemWidgetNode.rowspan;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "337932557") ? (View) iSurgeon.surgeon$dispatch("337932557", new Object[]{this, context}) : super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55959872")) {
            iSurgeon.surgeon$dispatch("-55959872", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405749234")) {
            iSurgeon.surgeon$dispatch("-1405749234", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426297715")) {
            iSurgeon.surgeon$dispatch("-426297715", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247747972")) {
            iSurgeon.surgeon$dispatch("-1247747972", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 4730601489860228727L) {
            this.colspan = i10;
        } else if (j10 == AHEGRIDITEM_ROWSPAN) {
            this.rowspan = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }
}
