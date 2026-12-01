package com.alibaba.felin.core.progress;

import aj.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f9871c;

    public a(b bVar) {
        this.f9871c = bVar;
    }

    @Override // aj.i
    public final void a() {
        b bVar = this.f9871c;
        bVar.f9877d.removeListener(this);
        if (!this.f142a || this.f143b) {
            return;
        }
        bVar.f9884k = 0.0f;
        CircularProgressDrawable circularProgressDrawable = bVar.f9889p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
        bVar.f9889p.stop();
    }
}
