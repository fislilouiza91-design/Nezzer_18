package lj1;

import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends f {
    public final /* synthetic */ TextPaint a;
    public final /* synthetic */ f b;
    public final /* synthetic */ d c;

    public e(d dVar, TextPaint textPaint, f fVar) {
        this.c = dVar;
        this.a = textPaint;
        this.b = fVar;
    }

    @Override // lj1.f
    public final void a(int i) {
        this.b.a(i);
    }

    @Override // lj1.f
    public final void b(@NonNull Typeface typeface, boolean z) {
        this.c.g(this.a, typeface);
        this.b.b(typeface, z);
    }
}
