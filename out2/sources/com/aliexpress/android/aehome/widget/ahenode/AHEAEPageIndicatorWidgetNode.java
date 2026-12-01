package com.aliexpress.android.aehome.widget.ahenode;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;
import p4.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEPageIndicatorWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEPAGEINDICATOR_AEPAGEINDICATOR = -114821142905378641L;
    public static final long DXAEPAGEINDICATOR_HIDESFORSINGLEPAGE = 5486881853309576485L;
    public static final long DXAEPAGEINDICATOR_INDEXISBOLD = -8298639367066521248L;
    public static final long DXAEPAGEINDICATOR_PAGECOUNT = 7816476278377541039L;
    public static final long DXAEPAGEINDICATOR_PAGEINDEX = 7816489696776271262L;
    public static final long DXAEPAGEINDICATOR_TEXTCOLOR = 5737767606580872653L;
    public static final long DXAEPAGEINDICATOR_TEXTSIZE = 6751005219504497256L;
    private TextView curPageTv;
    private boolean hidesForSinglePage = false;
    private boolean indexIsBold = true;
    private int pageCount = 0;
    private int pageIndex = 1;
    private String textColor;
    private int textSize;
    private TextView totalPageTv;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "259593296") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("259593296", new Object[]{this, obj}) : new AHEAEPageIndicatorWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1891518649") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1891518649", new Object[]{this, obj}) : new AHEAEPageIndicatorWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493325233")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-493325233", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAEPAGEINDICATOR_HIDESFORSINGLEPAGE) {
            return 0;
        }
        if (j == DXAEPAGEINDICATOR_INDEXISBOLD) {
            return 1;
        }
        if (j == DXAEPAGEINDICATOR_PAGECOUNT || j == DXAEPAGEINDICATOR_PAGEINDEX) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160288915")) {
            iSurgeon.surgeon$dispatch("160288915", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57835013")) {
            iSurgeon.surgeon$dispatch("57835013", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEPageIndicatorWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEPageIndicatorWidgetNode aHEAEPageIndicatorWidgetNode = (AHEAEPageIndicatorWidgetNode) aHEWidgetNode;
        this.hidesForSinglePage = aHEAEPageIndicatorWidgetNode.hidesForSinglePage;
        this.indexIsBold = aHEAEPageIndicatorWidgetNode.indexIsBold;
        this.pageCount = aHEAEPageIndicatorWidgetNode.pageCount;
        this.pageIndex = aHEAEPageIndicatorWidgetNode.pageIndex;
        this.textColor = aHEAEPageIndicatorWidgetNode.textColor;
        this.textSize = aHEAEPageIndicatorWidgetNode.textSize;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657795131") ? (View) iSurgeon.surgeon$dispatch("-1657795131", new Object[]{this, context}) : new KRDXNativePageIndicator(context);
    }

    public boolean onEvent(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048805895")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1048805895", new Object[]{this, cVar})).booleanValue();
        }
        if (super.onEvent(cVar)) {
            return true;
        }
        if (cVar.b() != -8975195222378757716L) {
            return false;
        }
        if (this.pageCount <= 0) {
            return true;
        }
        g gVar = (g) cVar;
        KRDXNativePageIndicator kRDXNativePageIndicator = (KRDXNativePageIndicator) getAHERuntimeContext().K();
        if (kRDXNativePageIndicator != null) {
            kRDXNativePageIndicator.setSelectedView(gVar.d);
        }
        this.pageIndex = gVar.d;
        return true;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244514502")) {
            iSurgeon.surgeon$dispatch("1244514502", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130653397")) {
            iSurgeon.surgeon$dispatch("2130653397", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view != null) {
            KRDXNativePageIndicator kRDXNativePageIndicator = (KRDXNativePageIndicator) view;
            kRDXNativePageIndicator.pageCount = ((AHEAEPageIndicatorWidgetNode) getAHERuntimeContext().b0()).pageCount;
            kRDXNativePageIndicator.currentIndex = -1;
            if (this.pageCount > 1) {
                kRDXNativePageIndicator.setSelectedView(0);
            }
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745323724")) {
            iSurgeon.surgeon$dispatch("-1745323724", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEPAGEINDICATOR_HIDESFORSINGLEPAGE) {
            this.hidesForSinglePage = i != 0;
            return;
        }
        if (j == DXAEPAGEINDICATOR_INDEXISBOLD) {
            this.indexIsBold = i != 0;
            return;
        }
        if (j == DXAEPAGEINDICATOR_PAGECOUNT) {
            this.pageCount = i;
            return;
        }
        if (j == DXAEPAGEINDICATOR_PAGEINDEX) {
            this.pageIndex = i;
        } else if (j == 6751005219504497256L) {
            this.textSize = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806518703")) {
            iSurgeon.surgeon$dispatch("-1806518703", new Object[]{this, Long.valueOf(j), str});
        } else if (j == 5737767606580872653L) {
            this.textColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
