package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f43074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f43075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f43076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f43077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f43078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f43079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f43080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f43081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f43082m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f43084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f43085p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43070a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43071b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43072c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43073d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f43083n = new ArrayList();

    public final int a() {
        return this.f43077h - this.f43078i;
    }

    public final void b(View view, int i12, int i13, int i14, int i15) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f43070a = Math.min(this.f43070a, (view.getLeft() - flexItem.getMarginLeft()) - i12);
        this.f43071b = Math.min(this.f43071b, (view.getTop() - flexItem.getMarginTop()) - i13);
        this.f43072c = Math.max(this.f43072c, view.getRight() + flexItem.getMarginRight() + i14);
        this.f43073d = Math.max(this.f43073d, view.getBottom() + flexItem.getMarginBottom() + i15);
    }
}
