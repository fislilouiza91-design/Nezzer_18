package oh1;

import android.content.Context;
import com.google.android.play.core.splitinstall.internal.v;
import com.google.android.play.core.splitinstall.internal.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements com.google.android.datatransport.runtime.dagger.internal.b<h> {
    public final com.google.android.datatransport.runtime.dagger.internal.c a;

    public i(com.google.android.datatransport.runtime.dagger.internal.c cVar) {
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object get() {
        return new h((Context) this.a.a, new x(), new v());
    }
}
