package com.bumptech.glide.manager;

import android.view.View;
import android.view.ViewTreeObserver;
import com.bumptech.glide.load.resource.bitmap.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f41788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f41789b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f41790a;

        public a(g gVar) {
            this.f41790a = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z zVarA = z.a();
            zVarA.getClass();
            uf1.m.a();
            zVarA.f41783d.set(true);
            g.this.f41789b.f41793b = true;
            View view = g.this.f41788a;
            view.getViewTreeObserver().removeOnDrawListener(this.f41790a);
            g.this.f41789b.f41792a.clear();
        }
    }

    public g(h hVar, View view) {
        this.f41789b = hVar;
        this.f41788a = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        uf1.m.j(new a(this));
    }
}
