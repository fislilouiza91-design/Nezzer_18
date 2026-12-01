package lj1;

import android.graphics.Typeface;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f61166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0746a f61167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f61168c;

    /* JADX INFO: renamed from: lj1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0746a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0746a interfaceC0746a, Typeface typeface) {
        this.f61166a = typeface;
        this.f61167b = interfaceC0746a;
    }

    @Override // lj1.f
    public final void a(int i12) {
        if (this.f61168c) {
            return;
        }
        this.f61167b.a(this.f61166a);
    }

    @Override // lj1.f
    public final void b(Typeface typeface, boolean z12) {
        if (this.f61168c) {
            return;
        }
        this.f61167b.a(typeface);
    }
}
