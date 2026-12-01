package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativeListLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEListLayout extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @WidgetNode(id = 2372426597927978788L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-585357439") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-585357439", new Object[]{this, obj}) : new AHEListLayout();
        }
    }

    public AHEListLayout() {
        this.propertyInitFlag |= 2;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "509353194") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("509353194", new Object[]{this, obj}) : new AHEListLayout();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1425523658") ? (View) iSurgeon.surgeon$dispatch("-1425523658", new Object[]{this, context}) : new AHENativeListLayout(context);
    }
}
