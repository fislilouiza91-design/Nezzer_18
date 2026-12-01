package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
public class k1 extends n1 implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60101c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(@Nullable i1 i1Var) {
        super(true);
        boolean z12 = true;
        S(i1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n1.f60107b;
        o oVar = (o) atomicReferenceFieldUpdater.get(this);
        p pVar = oVar instanceof p ? (p) oVar : null;
        if (pVar == null) {
            z12 = false;
            break;
        }
        n1 n1VarI = pVar.i();
        while (!n1VarI.M()) {
            o oVar2 = (o) atomicReferenceFieldUpdater.get(n1VarI);
            p pVar2 = oVar2 instanceof p ? (p) oVar2 : null;
            if (pVar2 == null) {
                z12 = false;
                break;
            }
            n1VarI = pVar2.i();
        }
        this.f60101c = z12;
    }

    @Override // kotlinx.coroutines.n1
    public final boolean M() {
        return this.f60101c;
    }

    @Override // kotlinx.coroutines.n1
    public final boolean N() {
        return true;
    }
}
