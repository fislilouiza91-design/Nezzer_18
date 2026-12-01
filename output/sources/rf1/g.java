package rf1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class g<Z> extends k<ImageView, Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Animatable f67402f;

    public abstract void a(@Nullable Z z12);

    @Override // rf1.j
    public final void d(@NonNull Z z12, @Nullable sf1.f<? super Z> fVar) {
        if (fVar != null && fVar.a(z12, this)) {
            if (!(z12 instanceof Animatable)) {
                this.f67402f = null;
                return;
            }
            Animatable animatable = (Animatable) z12;
            this.f67402f = animatable;
            animatable.start();
            return;
        }
        a(z12);
        if (!(z12 instanceof Animatable)) {
            this.f67402f = null;
            return;
        }
        Animatable animatable2 = (Animatable) z12;
        this.f67402f = animatable2;
        animatable2.start();
    }

    @Override // rf1.j
    public final void f(@Nullable Drawable drawable) {
        a(null);
        this.f67402f = null;
        this.f67405b.setImageDrawable(drawable);
    }

    @Override // rf1.k, rf1.b, rf1.j
    public void h(@Nullable Drawable drawable) {
        super.h(drawable);
        Animatable animatable = this.f67402f;
        if (animatable != null) {
            animatable.stop();
        }
        a(null);
        this.f67402f = null;
        this.f67405b.setImageDrawable(drawable);
    }

    @Override // rf1.j
    public final void j(@Nullable Drawable drawable) {
        a(null);
        this.f67402f = null;
        this.f67405b.setImageDrawable(drawable);
    }

    @Override // rf1.b, com.bumptech.glide.manager.k
    public void onStart() {
        Animatable animatable = this.f67402f;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // rf1.b, com.bumptech.glide.manager.k
    public void onStop() {
        Animatable animatable = this.f67402f;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
