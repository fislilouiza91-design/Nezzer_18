package com.bumptech.glide.manager;

import android.view.View;
import android.view.ViewTreeObserver;
import com.bumptech.glide.load.resource.bitmap.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ h b;

    public class a implements Runnable {
        public final /* synthetic */ g a;

        public a(g gVar) {
            this.a = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z zVarA = z.a();
            zVarA.getClass();
            uf1.m.a();
            zVarA.d.set(true);
            g.this.b.b = true;
            View view = g.this.a;
            view.getViewTreeObserver().removeOnDrawListener(this.a);
            g.this.b.a.clear();
        }
    }

    public g(h hVar, View view) {
        this.b = hVar;
        this.a = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        uf1.m.j(new a(this));
    }
}
