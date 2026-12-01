package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.floorV1.base.widget.MarqueeLayout;
import p4.o;
import p4.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAERankingAnimationViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAERANKINGANIMATIONVIEW_AERANKINGANIMATIONVIEW = 7082120901858585761L;
    public static final long DXAERANKINGANIMATIONVIEW_ANIMATION = -60331626368423735L;
    public static final long DXAERANKINGANIMATIONVIEW_ASPECTRATIO = 7594222789952419722L;
    public static final long DXAERANKINGANIMATIONVIEW_ITEMS = 18043628918535L;
    public static final long DXAERANKINGANIMATIONVIEW_TIMEINTERVAL = 7198436042212750848L;
    public static final int STATE_INIT = -1;
    public static final int STATE_PAUSE = 1;
    public static final int STATE_RESUME = 0;
    private double aspectRatio;
    private JSONArray items;
    private int state = -1;
    private boolean animation = true;
    private int timeInterval = MarqueeLayout.AUTOSWITCH_MSG;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1153091315") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1153091315", new Object[]{this, obj}) : new AHEAERankingAnimationViewWidgetNode();
        }
    }

    private void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750478449")) {
            iSurgeon.surgeon$dispatch("750478449", new Object[]{this});
        } else {
            if (this.state == 1 || !(getAHERuntimeContext().K() instanceof AHEAERankingAnimatorView)) {
                return;
            }
            ((AHEAERankingAnimatorView) getAHERuntimeContext().K()).doPause();
            this.state = 1;
        }
    }

    private void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-857185354")) {
            iSurgeon.surgeon$dispatch("-857185354", new Object[]{this});
        } else {
            if (this.state == 0 || !(getAHERuntimeContext().K() instanceof AHEAERankingAnimatorView)) {
                return;
            }
            ((AHEAERankingAnimatorView) getAHERuntimeContext().K()).doResume();
            this.state = 0;
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1404940708") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1404940708", new Object[]{this, obj}) : new AHEAERankingAnimationViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452904180")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1452904180", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAERANKINGANIMATIONVIEW_ANIMATION) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875365096")) {
            iSurgeon.surgeon$dispatch("1875365096", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAERankingAnimationViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAERankingAnimationViewWidgetNode aHEAERankingAnimationViewWidgetNode = (AHEAERankingAnimationViewWidgetNode) aHEWidgetNode;
        this.animation = aHEAERankingAnimationViewWidgetNode.animation;
        this.timeInterval = aHEAERankingAnimationViewWidgetNode.timeInterval;
        this.aspectRatio = aHEAERankingAnimationViewWidgetNode.aspectRatio;
        this.items = aHEAERankingAnimationViewWidgetNode.items;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112767528")) {
            return (View) iSurgeon.surgeon$dispatch("2112767528", new Object[]{this, context});
        }
        AHEAERankingAnimatorView aHEAERankingAnimatorView = new AHEAERankingAnimatorView(context);
        aHEAERankingAnimatorView.isAnimated = this.animation;
        aHEAERankingAnimatorView.mTimeInterval = this.timeInterval;
        return aHEAERankingAnimatorView;
    }

    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805263510")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-805263510", new Object[]{this, cVar})).booleanValue();
        }
        try {
            if (cVar instanceof p) {
                onPause();
            } else if (cVar instanceof o) {
                onResume();
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("DXRollOverProductNode", e, new Object[0]);
        }
        return super.onEvent(cVar);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838830505")) {
            iSurgeon.surgeon$dispatch("838830505", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        double d = this.aspectRatio;
        if (d > 0.0d) {
            setMeasuredDimension(AHEWidgetNode.getDefaultSize(getSuggestedMinimumWidth(), i), AHEWidgetNode.getDefaultSize(getSuggestedMinimumHeight(), View.MeasureSpec.makeMeasureSpec((int) (((double) size) / d), 1073741824)));
        } else {
            setMeasuredDimension(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240988462")) {
            iSurgeon.surgeon$dispatch("-1240988462", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view instanceof AHEAERankingAnimatorView) {
            ((AHEAERankingAnimatorView) view).bindItems(this.items);
        }
        this.state = 0;
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744279596")) {
            iSurgeon.surgeon$dispatch("-1744279596", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j == DXAERANKINGANIMATIONVIEW_ASPECTRATIO) {
            this.aspectRatio = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356997353")) {
            iSurgeon.surgeon$dispatch("-356997353", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAERANKINGANIMATIONVIEW_ANIMATION) {
            this.animation = i != 0;
        } else if (j == DXAERANKINGANIMATIONVIEW_TIMEINTERVAL) {
            this.timeInterval = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetListAttribute(long j, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735864101")) {
            iSurgeon.surgeon$dispatch("1735864101", new Object[]{this, Long.valueOf(j), jSONArray});
        } else if (j == DXAERANKINGANIMATIONVIEW_ITEMS) {
            this.items = jSONArray;
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    public void setRealViewLayoutParam(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436119538")) {
            iSurgeon.surgeon$dispatch("-1436119538", new Object[]{this, view});
            return;
        }
        super.setRealViewLayoutParam(view);
        if (getAHERuntimeContext().K() instanceof AHEAERankingAnimatorView) {
            ((AHEAERankingAnimatorView) getAHERuntimeContext().K()).setChildLayoutParams(getMeasuredWidth(), getMeasuredHeight());
        }
    }
}
