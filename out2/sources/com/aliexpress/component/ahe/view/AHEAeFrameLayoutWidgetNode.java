package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeFrameLayoutWidgetNode extends AHEFrameLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @WidgetNode(id = 8095935013984139892L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "179131877") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("179131877", new Object[]{this, obj}) : new AHEAeFrameLayoutWidgetNode();
        }
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-182194354") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-182194354", new Object[]{this, obj}) : new AHEAeFrameLayoutWidgetNode();
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-898326630") ? (View) iSurgeon.surgeon$dispatch("-898326630", new Object[]{this, context}) : new AHEAeNativeFrameLayout(context);
    }
}
