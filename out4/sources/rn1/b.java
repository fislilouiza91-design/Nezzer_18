package rn1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Animatable f;

    @Override // rn1.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711479217")) {
            iSurgeon.surgeon$dispatch("1711479217", new Object[]{this});
        } else {
            super.a();
            k(null);
        }
    }

    public final void c(Object obj) {
        Drawable drawable = (Drawable) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870407856")) {
            iSurgeon.surgeon$dispatch("870407856", new Object[]{this, drawable});
        } else {
            k(drawable);
        }
    }

    @Override // rn1.a
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938371508")) {
            iSurgeon.surgeon$dispatch("1938371508", new Object[]{this});
        } else {
            super.d();
            k(null);
        }
    }

    public final void k(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269587507")) {
            iSurgeon.surgeon$dispatch("1269587507", new Object[]{this, drawable});
            return;
        }
        on1.c cVar = this.c;
        if (drawable == 0) {
            g(this);
            cVar.setDrawable(new ColorDrawable(0));
            boolean z = this.e;
            this.e = false;
            h(0, 0);
            this.e = z;
        } else {
            cVar.setDrawable(drawable);
            f(this);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "75848721")) {
            iSurgeon2.surgeon$dispatch("75848721", new Object[]{this, drawable});
            return;
        }
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            this.f = animatable;
            animatable.start();
        } else {
            Animatable animatable2 = this.f;
            if (animatable2 != null) {
                animatable2.stop();
                this.f = null;
            }
        }
    }
}
