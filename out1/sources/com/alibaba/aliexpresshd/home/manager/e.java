package com.alibaba.aliexpresshd.home.manager;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f8217a;

    public static final class a extends t2.c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f8218b;

        public a(f fVar) {
            this.f8218b = fVar;
        }

        @Override // t2.c.a
        public final void a(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-31149675")) {
                iSurgeon.surgeon$dispatch("-31149675", new Object[]{this, drawable});
            } else {
                this.f8218b.g0(false);
            }
        }
    }

    public e(f fVar) {
        this.f8217a = fVar;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016770648")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2016770648", new Object[]{this, imageView, obj})).booleanValue();
        }
        f fVar = this.f8217a;
        if (fVar.z() != -1) {
            nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
            if (cVar != null) {
                cVar.setLoopCount(1);
            }
        }
        fVar.A0(obj instanceof Drawable ? (Drawable) obj : null);
        nf1.c cVar2 = obj instanceof nf1.c ? (nf1.c) obj : null;
        if (cVar2 != null) {
            cVar2.b(new a(fVar));
        }
        x40.f.d.m("choiceTabGifTimeStamp", pm0.b.c());
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865203250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1865203250", new Object[]{this, imageView})).booleanValue();
        }
        return false;
    }
}
