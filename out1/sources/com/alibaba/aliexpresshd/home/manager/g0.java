package com.alibaba.aliexpresshd.home.manager;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g0 implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f8225a;

    public static final class a extends t2.c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h0 f8226b;

        public a(h0 h0Var) {
            this.f8226b = h0Var;
        }

        @Override // t2.c.a
        public final void a(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1371420714")) {
                iSurgeon.surgeon$dispatch("1371420714", new Object[]{this, drawable});
                return;
            }
            h0 h0Var = this.f8226b;
            RemoteImageView remoteImageView = h0Var.M;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            h0Var.g0(false);
            h0Var.y0();
        }
    }

    public g0(h0 h0Var) {
        this.f8225a = h0Var;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097906141")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1097906141", new Object[]{this, imageView, obj})).booleanValue();
        }
        h0 h0Var = this.f8225a;
        if (h0Var.z() != -1) {
            nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
            if (cVar != null) {
                cVar.setLoopCount(1);
            }
        }
        h0Var.Q = obj instanceof Drawable ? (Drawable) obj : null;
        nf1.c cVar2 = obj instanceof nf1.c ? (nf1.c) obj : null;
        if (cVar2 != null) {
            cVar2.b(new a(h0Var));
        }
        RemoteImageView remoteImageView = h0Var.M;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = h0Var.L;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        x40.f.d.m("choiceTabGifTimeStamp", pm0.b.c());
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732347783")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1732347783", new Object[]{this, imageView})).booleanValue();
        }
        return false;
    }
}
