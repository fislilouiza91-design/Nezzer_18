package retrofit2;

import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements c<Object, b<?>> {
    public final /* synthetic */ Type a;
    public final /* synthetic */ Executor b;

    public i(Type type, Executor executor) {
        this.a = type;
        this.b = executor;
    }

    @Override // retrofit2.c
    public final Type a() {
        return this.a;
    }

    @Override // retrofit2.c
    public final Object b(q qVar) {
        Executor executor = this.b;
        return executor == null ? qVar : new l.a(executor, qVar);
    }
}
