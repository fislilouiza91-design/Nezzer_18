package com.ahe.android.hybridengine.widget.richtext;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.view.richtext.AHENativeRichText;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import f6.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeRichTextWidgetNode extends AHERichTextWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean needUpdate;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-474393460") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-474393460", new Object[]{this, obj}) : new AHEOptimizeRichTextWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-856652555") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-856652555", new Object[]{this, obj}) : new AHEOptimizeRichTextWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212794370")) {
            iSurgeon.surgeon$dispatch("1212794370", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (this.needUpdate) {
            refreshRender();
            AHENativeRichText aHENativeRichText = (AHENativeRichText) getNativeView();
            if (aHENativeRichText != null) {
                aHENativeRichText.setRichTextRender(this.richTextRender);
            }
            this.needUpdate = false;
        }
        f.a aVarI = this.richTextRender.i(i10, i11);
        if (aVarI == null) {
            setMeasuredDimension(AHEWidgetNode.getDefaultSize(getSuggestedMinimumWidth(), i10), AHEWidgetNode.getDefaultSize(getSuggestedMinimumHeight(), i11));
        } else {
            setMeasuredDimension(aVarI.b(), aVarI.a());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809532135")) {
            iSurgeon.surgeon$dispatch("-809532135", new Object[]{this, context, view});
        } else if (view instanceof AHENativeRichText) {
            this.needUpdate = true;
        }
    }
}
