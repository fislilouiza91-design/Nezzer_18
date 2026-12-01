package th1;

import com.braintreepayments.api.n2;
import com.google.android.play.core.splitinstall.internal.v;
import com.google.android.play.core.splitinstall.internal.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements com.google.android.datatransport.runtime.dagger.internal.b<n> {
    public final n2 a;
    public final ev1.a<String> b;

    public o(n2 n2Var, ev1.a aVar) {
        this.a = n2Var;
        this.b = aVar;
    }

    public final Object get() {
        x xVar = new x();
        v vVar = new v();
        a aVar = e.a;
        if (aVar != null) {
            return new n(xVar, vVar, aVar, (u) this.a.get(), this.b);
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
