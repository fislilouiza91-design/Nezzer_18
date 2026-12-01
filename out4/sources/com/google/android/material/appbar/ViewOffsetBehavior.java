package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public g a;
    public int b;

    public ViewOffsetBehavior() {
        this.b = 0;
    }

    public void A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        coordinatorLayout.onLayoutChild(v, i);
    }

    public boolean B(int i) {
        g gVar = this.a;
        if (gVar != null) {
            return gVar.b(i);
        }
        this.b = i;
        return false;
    }

    public boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        A(coordinatorLayout, v, i);
        if (this.a == null) {
            this.a = new g(v);
        }
        g gVar = this.a;
        View view = gVar.a;
        gVar.b = view.getTop();
        gVar.c = view.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        this.a.b(i2);
        this.b = 0;
        return true;
    }

    public int y() {
        g gVar = this.a;
        if (gVar != null) {
            return gVar.d;
        }
        return 0;
    }

    public int z() {
        return y();
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }
}
