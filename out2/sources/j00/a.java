package j00;

import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.n1;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.r1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a<S, E> extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final StateFlowImpl a;

    @NotNull
    public final n1 b;

    @NotNull
    public final q1 c;

    @NotNull
    public final q1 d;

    public a(S s) {
        StateFlowImpl stateFlowImplA = x1.a(s);
        this.a = stateFlowImplA;
        this.b = new n1(stateFlowImplA);
        q1 q1VarA = r1.a(1, 5);
        this.c = q1VarA;
        this.d = q1VarA;
    }

    @NotNull
    public final p1<l> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "148966013") ? (p1) iSurgeon.surgeon$dispatch("148966013", new Object[]{this}) : this.d;
    }

    @NotNull
    public final w1<S> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1365420876") ? (w1) iSurgeon.surgeon$dispatch("-1365420876", new Object[]{this}) : this.b;
    }

    public final void P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860594469")) {
            iSurgeon.surgeon$dispatch("-860594469", new Object[]{this});
        } else {
            this.c.a(l.a);
        }
    }

    public final void S0(@NotNull kv1.l<? super S, ? extends S> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741182556")) {
            iSurgeon.surgeon$dispatch("-1741182556", new Object[]{this, lVar});
            return;
        }
        i.f(lVar, "reducer");
        StateFlowImpl stateFlowImpl = this.a;
        stateFlowImpl.setValue(lVar.invoke(stateFlowImpl.getValue()));
    }
}
