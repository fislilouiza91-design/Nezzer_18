package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.StackLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEStackCardLayoutWidgetNode extends AHEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHESTACKCARDLAYOUT_ISINFINITE = -3537170322378136036L;
    public static final long AHESTACKCARDLAYOUT_LINESPACE = -1442719518478951523L;
    public static final long AHESTACKCARDLAYOUT_MINALPHA = 4694181126962650162L;
    public static final long AHESTACKCARDLAYOUT_MINSCALE = 4694181399715426612L;
    public static final long AHESTACKCARDLAYOUT_ONPAGECHANGE = -8975195222378757716L;
    public static final long AHESTACKCARDLAYOUT_OVERLAPCOUNT = -1670650961945227762L;
    public static final long AHESTACKCARDLAYOUT_PAGINGENABLED = 8689803490594880558L;
    public static final long AHESTACKCARDLAYOUT_STACKCARDLAYOUT = 1002171220417013501L;
    private boolean isInfinite = false;
    private double lineSpace = 15.0d;
    private double minAlpha = 0.30000001192092896d;
    private double minScale = 0.800000011920929d;
    private int overlapCount = 3;
    private boolean pagingEnabled = true;
    private final p4.g AHEPageChangeEvent = new p4.g(-8975195222378757716L);
    private int currentPos = 0;

    @WidgetNode(id = AHEStackCardLayoutWidgetNode.AHESTACKCARDLAYOUT_STACKCARDLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1839772753") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1839772753", new Object[]{this, obj}) : new AHEStackCardLayoutWidgetNode();
        }
    }

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-855744366")) {
                iSurgeon.surgeon$dispatch("-855744366", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            AHEStackCardLayoutWidgetNode aHEStackCardLayoutWidgetNode = AHEStackCardLayoutWidgetNode.this;
            if (i10 != aHEStackCardLayoutWidgetNode.currentPos) {
                aHEStackCardLayoutWidgetNode.AHEPageChangeEvent.f(i10);
                aHEStackCardLayoutWidgetNode.postEvent(aHEStackCardLayoutWidgetNode.AHEPageChangeEvent);
                aHEStackCardLayoutWidgetNode.currentPos = i10;
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922401862") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1922401862", new Object[]{this, obj}) : new AHEStackCardLayoutWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654561138")) {
            iSurgeon.surgeon$dispatch("1654561138", new Object[]{this, context, view, Long.valueOf(j10)});
        } else {
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414392634")) {
            iSurgeon.surgeon$dispatch("-1414392634", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEStackCardLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEStackCardLayoutWidgetNode aHEStackCardLayoutWidgetNode = (AHEStackCardLayoutWidgetNode) aHEWidgetNode;
        this.isInfinite = aHEStackCardLayoutWidgetNode.isInfinite;
        this.lineSpace = aHEStackCardLayoutWidgetNode.lineSpace;
        this.minAlpha = aHEStackCardLayoutWidgetNode.minAlpha;
        this.minScale = aHEStackCardLayoutWidgetNode.minScale;
        this.overlapCount = aHEStackCardLayoutWidgetNode.overlapCount;
        this.pagingEnabled = aHEStackCardLayoutWidgetNode.pagingEnabled;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1854090502") ? (View) iSurgeon.surgeon$dispatch("1854090502", new Object[]{this, context}) : super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110852615")) {
            iSurgeon.surgeon$dispatch("-2110852615", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518503033")) {
            iSurgeon.surgeon$dispatch("-518503033", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-670041676")) {
            iSurgeon.surgeon$dispatch("-670041676", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043295030")) {
            iSurgeon.surgeon$dispatch("2043295030", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
            return;
        }
        if (j10 == AHESTACKCARDLAYOUT_LINESPACE) {
            this.lineSpace = d10;
            return;
        }
        if (j10 == AHESTACKCARDLAYOUT_MINALPHA) {
            this.minAlpha = d10;
        } else if (j10 == AHESTACKCARDLAYOUT_MINSCALE) {
            this.minScale = d10;
        } else {
            super.onSetDoubleAttribute(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout, com.ahe.android.hybridengine.widget.AHEScrollLayoutBase, com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841388299")) {
            iSurgeon.surgeon$dispatch("-1841388299", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == -3537170322378136036L) {
            this.isInfinite = i10 != 0;
            return;
        }
        if (j10 == AHESTACKCARDLAYOUT_OVERLAPCOUNT) {
            this.overlapCount = i10;
        } else if (j10 == AHESTACKCARDLAYOUT_PAGINGENABLED) {
            this.pagingEnabled = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEScrollerLayout
    public void setLayoutManager(Context context, AHEScrollerLayout aHEScrollerLayout, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670960100")) {
            iSurgeon.surgeon$dispatch("670960100", new Object[]{this, context, aHEScrollerLayout, recyclerView});
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.c cVar = new com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.c();
            cVar.f(o6.d.b((float) this.lineSpace, context)).g(this.overlapCount).d(getOrientation() == 0 ? StackLayoutManager.ScrollOrientation.LEFT : StackLayoutManager.ScrollOrientation.TOP).a(this.isInfinite).e(this.pagingEnabled).c((float) this.minScale).b((float) this.minAlpha);
            StackLayoutManager stackLayoutManager = new StackLayoutManager(cVar);
            stackLayoutManager.v(new a());
            recyclerView.setLayoutManager(stackLayoutManager);
            layoutManager = stackLayoutManager;
        }
        if ((recyclerView instanceof AHENativeRecyclerView) && (layoutManager instanceof StackLayoutManager)) {
            ((AHENativeRecyclerView) recyclerView).setNeedFixScrollConflict(layoutManager.canScrollHorizontally() ? 1 : 2);
        }
    }
}
