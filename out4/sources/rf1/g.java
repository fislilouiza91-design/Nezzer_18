package rf1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class g<Z> extends k<ImageView, Z> {

    @Nullable
    public Animatable f;

    public abstract void a(@Nullable Z z);

    @Override // rf1.j
    public final void d(@NonNull Z z, @Nullable sf1.f<? super Z> fVar) {
        if (fVar != null && fVar.a(z, this)) {
            if (!(z instanceof Animatable)) {
                this.f = null;
                return;
            }
            Animatable animatable = (Animatable) z;
            this.f = animatable;
            animatable.start();
            return;
        }
        a(z);
        if (!(z instanceof Animatable)) {
            this.f = null;
            return;
        }
        Animatable animatable2 = (Animatable) z;
        this.f = animatable2;
        animatable2.start();
    }

    @Override // rf1.j
    public final void f(@Nullable Drawable drawable) {
        a(null);
        this.f = null;
        this.b.setImageDrawable(drawable);
    }

    @Override // rf1.k, rf1.b, rf1.j
    public void h(@Nullable Drawable drawable) {
        super.h(drawable);
        Animatable animatable = this.f;
        if (animatable != null) {
            animatable.stop();
        }
        a(null);
        this.f = null;
        this.b.setImageDrawable(drawable);
    }

    @Override // rf1.j
    public final void j(@Nullable Drawable drawable) {
        a(null);
        this.f = null;
        this.b.setImageDrawable(drawable);
    }

    @Override // rf1.b, com.bumptech.glide.manager.k
    public void onStart() {
        Animatable animatable = this.f;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // rf1.b, com.bumptech.glide.manager.k
    public void onStop() {
        Animatable animatable = this.f;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
