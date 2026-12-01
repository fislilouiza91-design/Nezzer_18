package com.alibaba.aliexpresshd.home.manager;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f0 extends xq0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f8224a;

    public f0(h0 h0Var) {
        this.f8224a = h0Var;
    }

    public final void c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "677232873")) {
            iSurgeon.surgeon$dispatch("677232873", new Object[]{this, obj});
            return;
        }
        if (obj instanceof Drawable) {
            o40.h hVar = o40.h.a;
            String strC0 = o40.j.a.c0();
            boolean zC = hVar.c();
            h0 h0Var = this.f8224a;
            if (zC) {
                StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
                sbB.append(kotlin.jvm.internal.i.l(Boolean.valueOf(h0Var.K()), "loadGif isInteractive = false,load drawable ， isPlayGifAnimation = "));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(Boolean.valueOf(h0Var.K()), "loadGif isInteractive = false,load drawable ， isPlayGifAnimation = "));
                }
            }
            if (h0Var.K()) {
                return;
            }
            RemoteImageView remoteImageView = h0Var.M;
            if (remoteImageView != null) {
                remoteImageView.setImageDrawable((Drawable) obj);
            }
            h0Var.n0((Drawable) obj);
        }
    }

    @NotNull
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319123476") ? (Context) iSurgeon.surgeon$dispatch("-1319123476", new Object[]{this}) : this.f8224a.v0();
    }
}
