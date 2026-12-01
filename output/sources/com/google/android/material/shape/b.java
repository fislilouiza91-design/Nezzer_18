package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f45726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f45727c;

    public b(ArrayList arrayList, Matrix matrix) {
        this.f45726b = arrayList;
        this.f45727c = matrix;
    }

    @Override // com.google.android.material.shape.c.g
    public final void a(Matrix matrix, nj1.a aVar, int i12, Canvas canvas) {
        Iterator it = this.f45726b.iterator();
        while (it.hasNext()) {
            ((c.g) it.next()).a(this.f45727c, aVar, i12, canvas);
        }
    }
}
