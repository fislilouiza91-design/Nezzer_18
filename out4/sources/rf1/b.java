package rf1;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class b<Z> implements j<Z> {
    public com.bumptech.glide.request.d a;

    @Override // rf1.j
    @Nullable
    public com.bumptech.glide.request.d g() {
        return this.a;
    }

    @Override // rf1.j
    public void i(@Nullable com.bumptech.glide.request.d dVar) {
        this.a = dVar;
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    @Override // rf1.j
    public void h(@Nullable Drawable drawable) {
    }
}
