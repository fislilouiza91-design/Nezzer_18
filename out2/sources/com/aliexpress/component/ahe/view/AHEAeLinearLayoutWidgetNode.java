package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeLinearLayoutWidgetNode extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @WidgetNode(id = 5971992526290704869L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1861374735") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1861374735", new Object[]{this, obj}) : new AHEAeLinearLayoutWidgetNode();
        }
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "619034232") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("619034232", new Object[]{this, obj}) : new AHEAeLinearLayoutWidgetNode();
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-931218108") ? (View) iSurgeon.surgeon$dispatch("-931218108", new Object[]{this, context}) : new AHEAeNativeLinearLayout(context);
    }
}
