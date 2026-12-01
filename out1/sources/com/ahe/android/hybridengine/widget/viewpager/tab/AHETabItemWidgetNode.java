package com.ahe.android.hybridengine.widget.viewpager.tab;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETabItemWidgetNode extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHETABITEM_SELECTED = 6456471229575806289L;
    public static final long AHETABITEM_TABITEM = 4171026242059638573L;
    public static final String TYPE_NORMAL = "normal";
    public static final String TYPE_SELECTED = "selected";
    private boolean selected = false;

    @WidgetNode(id = AHETabItemWidgetNode.AHETABITEM_TABITEM)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1658561216") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1658561216", new Object[]{this, obj}) : new AHETabItemWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1089583319") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1089583319", new Object[]{this, obj}) : new AHETabItemWidgetNode();
    }

    public boolean isSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1066755148") ? ((Boolean) iSurgeon.surgeon$dispatch("-1066755148", new Object[]{this})).booleanValue() : this.selected;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821730269")) {
            iSurgeon.surgeon$dispatch("-821730269", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041544821")) {
            iSurgeon.surgeon$dispatch("2041544821", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHETabItemWidgetNode)) {
                return;
            }
            super.onClone(aHEWidgetNode, z10);
            this.selected = ((AHETabItemWidgetNode) aHEWidgetNode).selected;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "665831477") ? (View) iSurgeon.surgeon$dispatch("665831477", new Object[]{this, context}) : super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564619240")) {
            iSurgeon.surgeon$dispatch("564619240", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052994358")) {
            iSurgeon.surgeon$dispatch("1052994358", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148634213")) {
            iSurgeon.surgeon$dispatch("1148634213", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404873636")) {
            iSurgeon.surgeon$dispatch("1404873636", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (j10 == 6456471229575806289L) {
            this.selected = i10 == 1;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }
}
