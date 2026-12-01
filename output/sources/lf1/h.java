package lf1;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h<T extends Drawable> implements s<T>, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f60727a;

    public h(T t7) {
        uf1.l.c(t7, "Argument must not be null");
        this.f60727a = t7;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Object get() {
        T t7 = this.f60727a;
        Drawable.ConstantState constantState = t7.getConstantState();
        return constantState == null ? t7 : constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        T t7 = this.f60727a;
        if (t7 instanceof BitmapDrawable) {
            ((BitmapDrawable) t7).getBitmap().prepareToDraw();
        } else if (t7 instanceof nf1.c) {
            ((nf1.c) t7).getFirstFrame().prepareToDraw();
        }
    }
}
