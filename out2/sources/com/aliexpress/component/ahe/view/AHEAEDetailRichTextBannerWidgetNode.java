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
public class AHEAEDetailRichTextBannerWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEDETAILRICHTEXTBANNER_AEDETAILRICHTEXTBANNER = -425611175922075024L;
    public static final long DXAEDETAILRICHTEXTBANNER_BLOCK1 = 8911324016529090L;
    public static final long DXAEDETAILRICHTEXTBANNER_BLOCK2 = 8911324016529155L;
    public static final long DXAEDETAILRICHTEXTBANNER_BLOCK3 = 8911324016529220L;
    public static final long DXAEDETAILRICHTEXTBANNER_BLOCK4 = 8911324016529285L;
    public static final long DXAEDETAILRICHTEXTBANNER_ITEMSEPERATOR = 471473503879148401L;
    public static final long DXAEDETAILRICHTEXTBANNER_LEFTIMAGE = -3812165193929924201L;

    @Nullable
    private String block1;

    @Nullable
    private String block2;

    @Nullable
    private String block3;

    @Nullable
    private String block4;

    @Nullable
    private String itemSeperator;

    @Nullable
    private String leftImage;

    @WidgetNode(id = AHEAEDetailRichTextBannerWidgetNode.DXAEDETAILRICHTEXTBANNER_AEDETAILRICHTEXTBANNER)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-989131098") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-989131098", new Object[]{this, obj}) : new AHEAEDetailRichTextBannerWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-821888753") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-821888753", new Object[]{this, obj}) : new AHEAEDetailRichTextBannerWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857854333")) {
            iSurgeon.surgeon$dispatch("857854333", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117542693")) {
            iSurgeon.surgeon$dispatch("-2117542693", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEDetailRichTextBannerWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEDetailRichTextBannerWidgetNode aHEAEDetailRichTextBannerWidgetNode = (AHEAEDetailRichTextBannerWidgetNode) aHEWidgetNode;
        this.block1 = aHEAEDetailRichTextBannerWidgetNode.block1;
        this.block2 = aHEAEDetailRichTextBannerWidgetNode.block2;
        this.block3 = aHEAEDetailRichTextBannerWidgetNode.block3;
        this.block4 = aHEAEDetailRichTextBannerWidgetNode.block4;
        this.itemSeperator = aHEAEDetailRichTextBannerWidgetNode.itemSeperator;
        this.leftImage = aHEAEDetailRichTextBannerWidgetNode.leftImage;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1912387685") ? (View) iSurgeon.surgeon$dispatch("-1912387685", new Object[]{this, context}) : new AHEAEDetailRichTextContainer(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510566812")) {
            iSurgeon.surgeon$dispatch("1510566812", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i2);
        setMeasuredDimension(iA == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i) : 0, iA2 == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i2) : 0);
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466748481")) {
            iSurgeon.surgeon$dispatch("-1466748481", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view instanceof AHEAEDetailRichTextContainer) {
            ((AHEAEDetailRichTextContainer) view).refreshData(this.leftImage, this.itemSeperator, this.block1, this.block2, this.block3, this.block4);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257219033")) {
            iSurgeon.surgeon$dispatch("-1257219033", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 8911324016529090L) {
            this.block1 = str;
            return;
        }
        if (j == 8911324016529155L) {
            this.block2 = str;
            return;
        }
        if (j == 8911324016529220L) {
            this.block3 = str;
            return;
        }
        if (j == 8911324016529285L) {
            this.block4 = str;
            return;
        }
        if (j == 471473503879148401L) {
            this.itemSeperator = str;
        } else if (j == -3812165193929924201L) {
            this.leftImage = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
