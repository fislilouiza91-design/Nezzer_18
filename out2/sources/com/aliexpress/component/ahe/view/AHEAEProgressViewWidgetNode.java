package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEProgressViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEPROGRESSVIEW_AEPROGRESSVIEW = 5221565283794097540L;
    public static final long DXAEPROGRESSVIEW_ANIMATED = 1166125168016292427L;
    public static final long DXAEPROGRESSVIEW_DETAILONAPPEAR = 2068752589014396311L;
    public static final long DXAEPROGRESSVIEW_MINPROGRESS = -5380684346642975068L;
    public static final long DXAEPROGRESSVIEW_NEEDMINIPROGRESS = 7414778988783899790L;
    public static final long DXAEPROGRESSVIEW_PROGRESS = 5587939702916175485L;
    public static final long DXAEPROGRESSVIEW_PROGRESSCOLOR = -8545652221886607999L;
    public static final long DXAEPROGRESSVIEW_PROGRESSIMAGE = -8545438055681801883L;
    public static final long DXAEPROGRESSVIEW_PROGRESSTITLECOLOR = -3812542585884738424L;
    public static final long DXAEPROGRESSVIEW_TITLE = 19621076582151L;
    public static final long DXAEPROGRESSVIEW_TRACKCOLOR = -1826592614308629474L;
    public static final long DXAEPROGRESSVIEW_TRACKIMAGE = -1826565820660402174L;
    public static final long DXAEPROGRESSVIEW_TRACKTITLECOLOR = 5888692886602779941L;
    private boolean detailOnAppear;
    private double minProgress;
    private double progress;
    private int progressColor;
    private String progressImage;
    private int progressTitleColor;
    private String title;
    private int trackColor;
    private String trackImage;
    private int trackTitleColor;
    private boolean animated = true;
    private boolean needMiniProgress = true;

    @WidgetNode(id = AHEAEProgressViewWidgetNode.DXAEPROGRESSVIEW_AEPROGRESSVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1570007730") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1570007730", new Object[]{this, obj}) : new AHEAEProgressViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2130649371") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2130649371", new Object[]{this, obj}) : new AHEAEProgressViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616307155")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1616307155", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAEPROGRESSVIEW_ANIMATED || j == DXAEPROGRESSVIEW_NEEDMINIPROGRESS) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028085263")) {
            iSurgeon.surgeon$dispatch("-2028085263", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-488715801")) {
            iSurgeon.surgeon$dispatch("-488715801", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEProgressViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEProgressViewWidgetNode aHEAEProgressViewWidgetNode = (AHEAEProgressViewWidgetNode) aHEWidgetNode;
        this.animated = aHEAEProgressViewWidgetNode.animated;
        this.detailOnAppear = aHEAEProgressViewWidgetNode.detailOnAppear;
        this.minProgress = aHEAEProgressViewWidgetNode.minProgress;
        this.needMiniProgress = aHEAEProgressViewWidgetNode.needMiniProgress;
        this.progress = aHEAEProgressViewWidgetNode.progress;
        this.progressColor = aHEAEProgressViewWidgetNode.progressColor;
        this.progressImage = aHEAEProgressViewWidgetNode.progressImage;
        this.progressTitleColor = aHEAEProgressViewWidgetNode.progressTitleColor;
        this.title = aHEAEProgressViewWidgetNode.title;
        this.trackColor = aHEAEProgressViewWidgetNode.trackColor;
        this.trackImage = aHEAEProgressViewWidgetNode.trackImage;
        this.trackTitleColor = aHEAEProgressViewWidgetNode.trackTitleColor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204367193")) {
            return (View) iSurgeon.surgeon$dispatch("-204367193", new Object[]{this, context});
        }
        com.aliexpress.service.utils.l.e("progressbar", "  onCreateView  ------  ", new Object[0]);
        return new AHESaleTextProgressBar(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154525528")) {
            iSurgeon.surgeon$dispatch("-154525528", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        int i;
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57720781")) {
            iSurgeon.surgeon$dispatch("-57720781", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view != null && (view instanceof AHESaleTextProgressBar) && com.alibaba.aliexpress.painter.util.m.b()) {
            AHESaleTextProgressBar aHESaleTextProgressBar = (AHESaleTextProgressBar) view;
            if (!TextUtils.isEmpty(this.title)) {
                aHESaleTextProgressBar.setText(this.title);
            }
            int i3 = this.progressColor;
            if (i3 != 0) {
                aHESaleTextProgressBar.setProgressColor(i3);
            }
            int i4 = this.trackColor;
            if (i4 != 0) {
                aHESaleTextProgressBar.setProgressBgColor(i4);
            }
            int i5 = this.progressTitleColor;
            if (i5 != 0) {
                aHESaleTextProgressBar.setTextColor(i5);
            }
            int i6 = this.trackTitleColor;
            if (i6 != 0) {
                aHESaleTextProgressBar.setBgTextColor(i6);
            }
            aHESaleTextProgressBar.setProgressImageUrl(this.progressImage);
            if (this.needMiniProgress && (i = (int) (this.minProgress * 100.0d)) > 0) {
                i2 = i >= 100 ? 100 : i;
            }
            int i7 = (int) (this.progress * 100.0d);
            if (i7 >= i2) {
                i2 = i7;
            }
            int i8 = i2 < 100 ? i2 : 100;
            if (!this.animated) {
                aHESaleTextProgressBar.setProgress(i8);
            } else if (pb0.a.d()) {
                aHESaleTextProgressBar.animToProgress(i8);
            } else {
                aHESaleTextProgressBar.setProgress(i8);
            }
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848128651")) {
            iSurgeon.surgeon$dispatch("-1848128651", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
            return;
        }
        if (j == DXAEPROGRESSVIEW_MINPROGRESS) {
            this.minProgress = d;
        } else if (j == DXAEPROGRESSVIEW_PROGRESS) {
            this.progress = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246927126")) {
            iSurgeon.surgeon$dispatch("246927126", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEPROGRESSVIEW_ANIMATED) {
            this.animated = i != 0;
            return;
        }
        if (j == DXAEPROGRESSVIEW_DETAILONAPPEAR) {
            this.detailOnAppear = i != 0;
            return;
        }
        if (j == DXAEPROGRESSVIEW_NEEDMINIPROGRESS) {
            this.needMiniProgress = i != 0;
            return;
        }
        if (j == -8545652221886607999L) {
            this.progressColor = i;
            return;
        }
        if (j == DXAEPROGRESSVIEW_PROGRESSTITLECOLOR) {
            this.progressTitleColor = i;
            return;
        }
        if (j == DXAEPROGRESSVIEW_TRACKCOLOR) {
            this.trackColor = i;
        } else if (j == DXAEPROGRESSVIEW_TRACKTITLECOLOR) {
            this.trackTitleColor = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505300787")) {
            iSurgeon.surgeon$dispatch("505300787", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == DXAEPROGRESSVIEW_PROGRESSIMAGE) {
            this.progressImage = str;
            return;
        }
        if (j == DXAEPROGRESSVIEW_TITLE) {
            this.title = str;
        } else if (j == DXAEPROGRESSVIEW_TRACKIMAGE) {
            this.trackImage = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
