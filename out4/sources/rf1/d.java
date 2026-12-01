package rf1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.SingleRequest;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d<T> implements j<T> {
    public final int a;
    public final int b;

    @Nullable
    public com.bumptech.glide.request.d c;

    public d(int i) {
        if (!m.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.a = Integer.MIN_VALUE;
        this.b = Integer.MIN_VALUE;
    }

    @Override // rf1.j
    public final void c(@NonNull SingleRequest singleRequest) {
        singleRequest.b(this.a, this.b);
    }

    @Override // rf1.j
    @Nullable
    public final com.bumptech.glide.request.d g() {
        return this.c;
    }

    @Override // rf1.j
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        this.c = dVar;
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public final void onStop() {
    }

    @Override // rf1.j
    public final void e(@NonNull i iVar) {
    }

    @Override // rf1.j
    public final void f(@Nullable Drawable drawable) {
    }

    @Override // rf1.j
    public void j(@Nullable Drawable drawable) {
    }
}
