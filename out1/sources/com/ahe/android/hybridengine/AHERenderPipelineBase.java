package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERenderPipelineBase extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0 f4842d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AHEPipelineStage {
    }

    public final int d(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608034914")) {
            return ((Integer) iSurgeon.surgeon$dispatch("608034914", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)})).intValue();
        }
        if (aHEWidgetNode == null) {
            return 1;
        }
        if (aHEWidgetNode.getStatInPrivateFlags(1024) || aHEWidgetNode.getStatInPrivateFlags(1)) {
            return 2;
        }
        if (aHEWidgetNode.getStatInPrivateFlags(4) || aHEWidgetNode.getStatInPrivateFlags(AHEWidgetNode.AHE_WIDGET_NODE_FORCE_LAYOUT)) {
            return 3;
        }
        if (aHEWidgetNode.getStatInPrivateFlags(16)) {
            return 4;
        }
        if (aHEWidgetNode.getStatInPrivateFlags(32)) {
            return 5;
        }
        return i10;
    }

    public final void e(e0 e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2047245724")) {
            iSurgeon.surgeon$dispatch("-2047245724", new Object[]{this, e0Var});
        } else {
            this.f4842d = e0Var;
        }
    }
}
