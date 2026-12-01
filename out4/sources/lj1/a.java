package lj1;

import android.graphics.Typeface;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a extends f {
    public final Typeface a;
    public final InterfaceC0098a b;
    public boolean c;

    /* JADX INFO: renamed from: lj1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0098a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0098a interfaceC0098a, Typeface typeface) {
        this.a = typeface;
        this.b = interfaceC0098a;
    }

    @Override // lj1.f
    public final void a(int i) {
        if (this.c) {
            return;
        }
        this.b.a(this.a);
    }

    @Override // lj1.f
    public final void b(Typeface typeface, boolean z) {
        if (this.c) {
            return;
        }
        this.b.a(typeface);
    }
}
