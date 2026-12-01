package lj1;

import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextPaint f61185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f61186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f61187c;

    public e(d dVar, TextPaint textPaint, f fVar) {
        this.f61187c = dVar;
        this.f61185a = textPaint;
        this.f61186b = fVar;
    }

    @Override // lj1.f
    public final void a(int i12) {
        this.f61186b.a(i12);
    }

    @Override // lj1.f
    public final void b(@NonNull Typeface typeface, boolean z12) {
        this.f61187c.g(this.f61185a, typeface);
        this.f61186b.b(typeface, z12);
    }
}
