package com.google.android.material.floatingactionbutton;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ h a;

    public j(h hVar) {
        this.a = hVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        h hVar = this.a;
        float rotation = hVar.x.getRotation();
        if (hVar.q == rotation) {
            return true;
        }
        hVar.q = rotation;
        hVar.o();
        return true;
    }
}
