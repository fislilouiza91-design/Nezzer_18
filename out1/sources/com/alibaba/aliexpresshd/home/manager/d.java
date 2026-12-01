package com.alibaba.aliexpresshd.home.manager;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends xq0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f8216a;

    public d(f fVar) {
        this.f8216a = fVar;
    }

    public final void c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084709730")) {
            iSurgeon.surgeon$dispatch("-2084709730", new Object[]{this, obj});
            return;
        }
        if (obj instanceof Drawable) {
            f fVar = this.f8216a;
            if (fVar.K()) {
                return;
            }
            RemoteImageView remoteImageViewW0 = fVar.w0();
            if (remoteImageViewW0 != null) {
                remoteImageViewW0.setImageDrawable((Drawable) obj);
            }
            fVar.n0((Drawable) obj);
        }
    }

    @NotNull
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1342469463") ? (Context) iSurgeon.surgeon$dispatch("1342469463", new Object[]{this}) : this.f8216a.v0();
    }
}
