package p1;

import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(21)
public final class c extends d {
    @Override // p1.d
    public final void a(int i12, int i13, int i14, Rect rect, Rect rect2) {
        Gravity.apply(i12, i13, i14, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(@NonNull Outline outline) {
        b();
        outline.setRoundRect(this.f65385h, getCornerRadius());
    }

    @Override // p1.d
    public final void setMipMap(boolean z12) {
        Bitmap bitmap = this.f65378a;
        if (bitmap != null) {
            bitmap.setHasMipMap(z12);
            invalidateSelf();
        }
    }
}
