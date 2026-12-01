package xj1;

import com.google.android.play.core.splitinstall.g0;
import com.google.android.play.core.splitinstall.internal.m0;
import com.google.android.play.core.splitinstall.internal.o0;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements o0 {
    public final com.etao.feimagesearch.result.l a;
    public final o0 b;
    public final o0 c;
    public final com.google.android.play.core.splitinstall.j d;

    public o(com.etao.feimagesearch.result.l lVar, o0 o0Var, o0 o0Var2, com.google.android.play.core.splitinstall.j jVar) {
        this.a = lVar;
        this.b = o0Var;
        this.c = o0Var2;
        this.d = jVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    public final Object zza() {
        return new a(((com.google.android.play.core.splitinstall.i) this.a.a).a, (File) this.b.zza(), (g0) this.c.zza(), m0.a(this.d));
    }
}
