package p1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f15211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f15212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f15213d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i10 = this.f15210a;
        Drawable.ConstantState constantState = this.f15211b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @NonNull
    public final Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @NonNull
    public final Drawable newDrawable(@Nullable Resources resources) {
        h hVar = new h();
        hVar.f15206d = this;
        Drawable.ConstantState constantState = this.f15211b;
        if (constantState != null) {
            hVar.b(constantState.newDrawable(resources));
        }
        if (h.f15209h == null) {
            try {
                h.f15209h = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception unused) {
            }
        }
        return hVar;
    }
}
