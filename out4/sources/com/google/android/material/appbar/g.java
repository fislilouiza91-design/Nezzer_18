package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    public final View a;
    public int b;
    public int c;
    public int d;

    public g(View view) {
        this.a = view;
    }

    public final void a() {
        int i = this.d;
        View view = this.a;
        ViewCompat.j(i - (view.getTop() - this.b), view);
        ViewCompat.i(0 - (view.getLeft() - this.c), view);
    }

    public final boolean b(int i) {
        if (this.d == i) {
            return false;
        }
        this.d = i;
        a();
        return true;
    }
}
