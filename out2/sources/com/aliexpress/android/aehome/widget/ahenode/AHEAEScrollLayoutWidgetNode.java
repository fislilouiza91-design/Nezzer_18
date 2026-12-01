package com.aliexpress.android.aehome.widget.ahenode;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEScrollerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEScrollLayoutWidgetNode extends AHEScrollerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String AHE_AE_SCROLLER_LAYOUT_VIEW_TAG = "AHE_AE_SCROLLER_LAYOUT_VIEW_TAG";

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1733382763") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1733382763", new Object[]{this, obj}) : new AHEAEScrollLayoutWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1628436222") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1628436222", new Object[]{this, obj}) : new AHEAEScrollLayoutWidgetNode();
    }

    public void measureHorizontal(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971502840")) {
            iSurgeon.surgeon$dispatch("-1971502840", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        try {
            if (getAHERuntimeContext() != null && getAHERuntimeContext().t() != null) {
                Object obj = getAHERuntimeContext().t().get("width");
                Object obj2 = getAHERuntimeContext().t().get("height");
                if (obj != null && obj2 != null) {
                    setMeasuredDimension(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super/*com.ahe.android.hybridengine.widget.AHEScrollLayoutBase*/.measureHorizontal(i, i2);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "895900590")) {
            iSurgeon.surgeon$dispatch("895900590", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495518390") ? (View) iSurgeon.surgeon$dispatch("-1495518390", new Object[]{this, context}) : super.onCreateView(context);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913146685")) {
            iSurgeon.surgeon$dispatch("1913146685", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode*/.onLayout(z, i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666687435")) {
            iSurgeon.surgeon$dispatch("1666687435", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEScrollLayoutBase*/.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428702224")) {
            iSurgeon.surgeon$dispatch("-1428702224", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view != null) {
            view.setTag(AHE_AE_SCROLLER_LAYOUT_VIEW_TAG);
        }
    }
}
