package com.ahe.android.hybridengine.widget.flex;

import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5765a = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5766b = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5767c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5768d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f5773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f5774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5775k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f5776l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5777m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5778n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5779o;

    public final void a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85733722")) {
            iSurgeon.surgeon$dispatch("-85733722", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.f5776l == null) {
            this.f5776l = new ArrayList();
        }
        this.f5776l.add(Integer.valueOf(i10));
    }

    public final List<Integer> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064083500") ? (List) iSurgeon.surgeon$dispatch("-1064083500", new Object[]{this}) : this.f5776l;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773152007") ? ((Integer) iSurgeon.surgeon$dispatch("-1773152007", new Object[]{this})).intValue() : this.f5771g - this.f5772h;
    }

    public final double d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1371476564") ? ((Double) iSurgeon.surgeon$dispatch("-1371476564", new Object[]{this})).doubleValue() : this.f5773i;
    }

    public final double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1863546634") ? ((Double) iSurgeon.surgeon$dispatch("-1863546634", new Object[]{this})).doubleValue() : this.f5774j;
    }

    public final void f(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681273988")) {
            iSurgeon.surgeon$dispatch("-1681273988", new Object[]{this, aHEWidgetNode, 0, 0, 0, 0});
            return;
        }
        this.f5765a = Math.min(this.f5765a, aHEWidgetNode.getLeft() - aHEWidgetNode.getMarginLeft());
        this.f5766b = Math.min(this.f5766b, aHEWidgetNode.getTop() - aHEWidgetNode.getMarginTop());
        this.f5767c = Math.max(this.f5767c, aHEWidgetNode.getMarginRight() + aHEWidgetNode.getRight());
        this.f5768d = Math.max(this.f5768d, aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getBottom());
    }
}
