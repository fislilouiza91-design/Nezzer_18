package com.alibaba.felin.core.progress;

import aj.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f11980c;

    public a(b bVar) {
        this.f11980c = bVar;
    }

    @Override // aj.i
    public final void a() {
        b bVar = this.f11980c;
        bVar.f11986d.removeListener(this);
        if (!this.f602a || this.f603b) {
            return;
        }
        bVar.f11993k = 0.0f;
        CircularProgressDrawable circularProgressDrawable = bVar.f11998p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
        bVar.f11998p.stop();
    }
}
