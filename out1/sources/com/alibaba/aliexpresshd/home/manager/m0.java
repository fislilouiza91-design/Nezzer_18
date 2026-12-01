package com.alibaba.aliexpresshd.home.manager;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m0 implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f8266a;

    public static final class a extends t2.c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ o0 f8267b;

        public a(o0 o0Var) {
            this.f8267b = o0Var;
        }

        @Override // t2.c.a
        public final void a(@Nullable Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-504150554")) {
                iSurgeon.surgeon$dispatch("-504150554", new Object[]{this, drawable});
            } else {
                o0 o0Var = this.f8267b;
                o0Var.y0(o0Var.S, o0Var.T, o0Var.w0());
            }
        }
    }

    public m0(o0 o0Var) {
        this.f8266a = o0Var;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018732313")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2018732313", new Object[]{this, imageView, obj})).booleanValue();
        }
        o0 o0Var = this.f8266a;
        if (o0Var.z() != -1) {
            nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
            if (cVar != null) {
                cVar.setLoopCount(1);
            }
        }
        nf1.c cVar2 = obj instanceof nf1.c ? (nf1.c) obj : null;
        if (cVar2 != null) {
            cVar2.b(new a(o0Var));
        }
        RemoteImageView remoteImageView = o0Var.N;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = o0Var.M;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        RichFloorCountDownView richFloorCountDownView = o0Var.J;
        if (richFloorCountDownView != null) {
            richFloorCountDownView.setVisibility(8);
        }
        x40.f.d.m("choiceTabGifTimeStamp", pm0.b.c());
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836320323")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1836320323", new Object[]{this, imageView})).booleanValue();
        }
        o0 o0Var = this.f8266a;
        o0Var.y0(o0Var.S, o0Var.T, o0Var.w0());
        return false;
    }
}
