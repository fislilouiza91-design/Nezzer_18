package rf1;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.SingleRequest;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.bumptech.glide.request.d f67394c;

    public d(int i12) {
        if (!m.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f67392a = Integer.MIN_VALUE;
        this.f67393b = Integer.MIN_VALUE;
    }

    @Override // rf1.j
    public final void c(@NonNull SingleRequest singleRequest) {
        singleRequest.b(this.f67392a, this.f67393b);
    }

    @Override // rf1.j
    @Nullable
    public final com.bumptech.glide.request.d g() {
        return this.f67394c;
    }

    @Override // rf1.j
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        this.f67394c = dVar;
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
