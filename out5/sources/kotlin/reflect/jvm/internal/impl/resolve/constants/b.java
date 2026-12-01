package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class b extends g<List<? extends g<?>>> {

    @NotNull
    public final kv1.l<kotlin.reflect.jvm.internal.impl.descriptors.z, e0> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends g<?>> value, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.descriptors.z, ? extends e0> lVar) {
        super(value);
        kotlin.jvm.internal.i.f(value, "value");
        this.b = lVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final e0 a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z module) {
        kotlin.jvm.internal.i.f(module, "module");
        e0 e0VarInvoke = this.b.invoke(module);
        if (!qv1.l.y(e0VarInvoke) && !qv1.l.F(e0VarInvoke) && !qv1.l.B(e0VarInvoke, qv1.n.a.W.a) && !qv1.l.B(e0VarInvoke, qv1.n.a.X.a) && !qv1.l.B(e0VarInvoke, qv1.n.a.Y.a)) {
            qv1.l.B(e0VarInvoke, qv1.n.a.Z.a);
        }
        return e0VarInvoke;
    }
}
