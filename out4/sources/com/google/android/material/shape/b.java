package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends c.g {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Matrix c;

    public b(ArrayList arrayList, Matrix matrix) {
        this.b = arrayList;
        this.c = matrix;
    }

    @Override // com.google.android.material.shape.c.g
    public final void a(Matrix matrix, nj1.a aVar, int i, Canvas canvas) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((c.g) it.next()).a(this.c, aVar, i, canvas);
        }
    }
}
