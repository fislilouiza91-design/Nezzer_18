package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERatingBarWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_RATINGBAR = -3526671746197382645L;
    public static final long DX_RATINGBAR_RATINGS = 5286125886821536383L;
    public static final long DX_RATINGBAR_TYPE = 38200462374L;
    public static final long USER_DEFINE_PARAM_HASH_CODE = 9999999999L;
    public String ratings;
    public String type;
    private String userDefineParam;

    @WidgetNode(id = AHERatingBarWidgetNode.DX_RATINGBAR)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "832802920") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("832802920", new Object[]{this, obj}) : new AHERatingBarWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1479385903") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1479385903", new Object[]{this, obj}) : new AHERatingBarWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104377545")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-104377545", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == USER_DEFINE_PARAM_HASH_CODE) {
            return -100;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public int getSuggestedMinimumHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837225880") ? ((Integer) iSurgeon.surgeon$dispatch("-1837225880", new Object[]{this})).intValue() : com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 24.0f);
    }

    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-633277582")) {
            iSurgeon.surgeon$dispatch("-633277582", new Object[]{this});
        } else {
            super.onBeforeBindChildData();
        }
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395021445")) {
            iSurgeon.surgeon$dispatch("-1395021445", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85910499")) {
            iSurgeon.surgeon$dispatch("-85910499", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHERatingBarWidgetNode)) {
            return;
        }
        AHERatingBarWidgetNode aHERatingBarWidgetNode = (AHERatingBarWidgetNode) aHEWidgetNode;
        this.userDefineParam = aHERatingBarWidgetNode.userDefineParam;
        this.ratings = aHERatingBarWidgetNode.ratings;
        this.type = aHERatingBarWidgetNode.type;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "370243549") ? (View) iSurgeon.surgeon$dispatch("370243549", new Object[]{this, context}) : new AHERatingBarView(context, this.ratings, this.type);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "990508766")) {
            iSurgeon.surgeon$dispatch("990508766", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575343037")) {
            iSurgeon.surgeon$dispatch("575343037", new Object[]{this, context, view});
        } else {
            if (view == null || !(view instanceof AHERatingBarView)) {
                return;
            }
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "498815081")) {
            iSurgeon.surgeon$dispatch("498815081", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 5286125886821536383L) {
            this.ratings = str;
        } else if (j == 38200462374L) {
            this.type = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
