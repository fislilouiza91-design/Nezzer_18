package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAutoBreakLinearLayoutWidgetNode extends AHEAeLinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_AUTOBREAKLINEARLAYOUT = -2920979773733550740L;

    @WidgetNode(id = AHEAutoBreakLinearLayoutWidgetNode.DX_AUTOBREAKLINEARLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1654737391") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1654737391", new Object[]{this, obj}) : new AHEAutoBreakLinearLayoutWidgetNode();
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeLinearLayoutWidgetNode
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1428044666") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1428044666", new Object[]{this, obj}) : new AHEAutoBreakLinearLayoutWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAeLinearLayoutWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-707273018") ? (View) iSurgeon.surgeon$dispatch("-707273018", new Object[]{this, context}) : new AHEAeAutoBreakNativeLinearLayout(context);
    }
}
