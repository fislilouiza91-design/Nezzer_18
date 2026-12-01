package qn1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import sf1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Animatable h;

    @Override // rf1.j
    public final void d(@NonNull Drawable drawable, @Nullable f<? super Drawable> fVar) {
        Drawable drawable2 = drawable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238470401")) {
            iSurgeon.surgeon$dispatch("-238470401", new Object[]{this, drawable2, fVar});
        } else {
            o(drawable2);
        }
    }

    @Override // rf1.j
    public final void j(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782795366")) {
            iSurgeon.surgeon$dispatch("-782795366", new Object[]{this, drawable});
        } else {
            o(drawable);
        }
    }

    @Override // qn1.a
    public final void k(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-506581641")) {
            iSurgeon.surgeon$dispatch("-506581641", new Object[]{this, drawable});
        } else {
            o(drawable);
        }
    }

    @Override // qn1.a
    public final void l(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889301017")) {
            iSurgeon.surgeon$dispatch("-1889301017", new Object[]{this, drawable});
        } else {
            o(drawable);
        }
    }

    public final void o(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812731113")) {
            iSurgeon.surgeon$dispatch("1812731113", new Object[]{this, drawable});
            return;
        }
        on1.c cVar = this.c;
        if (drawable == 0) {
            e(this);
            cVar.setDrawable(new ColorDrawable(0));
            boolean z = this.g;
            this.g = false;
            m(0, 0);
            this.g = z;
        } else {
            cVar.setDrawable(drawable);
            a(this);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1949156025")) {
            iSurgeon2.surgeon$dispatch("-1949156025", new Object[]{this, drawable});
        } else {
            if (!(drawable instanceof Animatable)) {
                this.h = null;
                return;
            }
            Animatable animatable = (Animatable) drawable;
            this.h = animatable;
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201778769")) {
            iSurgeon.surgeon$dispatch("-1201778769", new Object[]{this});
            return;
        }
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272896297")) {
            iSurgeon.surgeon$dispatch("-1272896297", new Object[]{this});
            return;
        }
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
