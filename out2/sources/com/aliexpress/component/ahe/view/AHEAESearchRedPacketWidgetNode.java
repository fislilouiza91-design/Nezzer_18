package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.widgets.RedPacketContainer;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAESearchRedPacketWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_WIDGET_AESEARCHREDPACKET = -6227688849101617056L;
    private WeakReference<View> weakView;

    @WidgetNode(id = AHEAESearchRedPacketWidgetNode.AHE_WIDGET_AESEARCHREDPACKET)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "330742591") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("330742591", new Object[]{this, obj}) : new AHEAESearchRedPacketWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1374506664") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1374506664", new Object[]{this, obj}) : new AHEAESearchRedPacketWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1791012156")) {
            iSurgeon.surgeon$dispatch("-1791012156", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229980212")) {
            iSurgeon.surgeon$dispatch("1229980212", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAESearchRedPacketWidgetNode)) {
                return;
            }
            super.onClone(aHEWidgetNode, z);
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327300980")) {
            return (View) iSurgeon.surgeon$dispatch("1327300980", new Object[]{this, context});
        }
        WeakReference<View> weakReference = this.weakView;
        if (weakReference != null && weakReference.get() != null) {
            return this.weakView.get();
        }
        RedPacketContainer redPacketContainer = new RedPacketContainer(context);
        this.weakView = new WeakReference<>(redPacketContainer);
        return redPacketContainer;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719404277")) {
            iSurgeon.surgeon$dispatch("1719404277", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179352326")) {
            iSurgeon.surgeon$dispatch("179352326", new Object[]{this, context, view});
            return;
        }
        if (view instanceof RedPacketContainer) {
            ((RedPacketContainer) view).init();
        }
        super.onRenderView(context, view);
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1050863616")) {
            iSurgeon.surgeon$dispatch("1050863616", new Object[]{this, Long.valueOf(j), str});
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
