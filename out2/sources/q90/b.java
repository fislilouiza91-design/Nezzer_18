package q90;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.j;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d o;

    @NotNull
    public final p90.d p;

    @NotNull
    public final e0<h> q;
    public boolean r;

    @NotNull
    public final d0<String> s;

    public b(d dVar) {
        p90.d dVar2 = new p90.d();
        e0 e0Var = new e0();
        e0Var.m(dVar);
        super(e0Var);
        this.o = dVar;
        this.p = dVar2;
        this.q = new e0<>();
        final d0<String> d0Var = new d0<>();
        d0Var.n(o1(), new f0() { // from class: q90.a
            public final void onChanged(Object obj) {
                b.p1(d0Var, this, (List) obj);
            }
        });
        this.s = d0Var;
    }

    public static void p1(d0 d0Var, b bVar, List list) {
        IAncItemModel iAncItemModel;
        Object next;
        lt.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893748803")) {
            iSurgeon.surgeon$dispatch("1893748803", new Object[]{d0Var, bVar, list});
            return;
        }
        i.f(bVar, "this$0");
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    IAncItemModel iAncItemModel2 = (IAncItemModel) next;
                    dVar = iAncItemModel2 instanceof lt.d ? (lt.d) iAncItemModel2 : null;
                }
            } while (!i.a(dVar != null ? dVar.getFloorName() : null, "shipping_tracking_more_to_love"));
            iAncItemModel = (IAncItemModel) next;
        } else {
            iAncItemModel = null;
        }
        lt.d dVar2 = iAncItemModel instanceof lt.d ? (lt.d) iAncItemModel : null;
        if (dVar2 != null) {
            d0Var.m(bVar.p.a(dVar2.getData()));
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.j, com.aliexpress.anc.core.container.vm.o
    public final LiveData getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1420241153") ? (e0) iSurgeon.surgeon$dispatch("-1420241153", new Object[]{this}) : this.q;
    }

    public final void q1(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724730669")) {
            iSurgeon.surgeon$dispatch("-724730669", new Object[]{this, jSONObject});
        } else {
            this.o.N(jSONObject);
        }
    }

    public final void r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845872994")) {
            iSurgeon.surgeon$dispatch("-1845872994", new Object[]{this});
            return;
        }
        if (this.r) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1424146432")) {
                iSurgeon2.surgeon$dispatch("1424146432", new Object[]{this});
            } else {
                this.o.R();
            }
        }
        this.r = false;
    }

    @NotNull
    public final d0<String> s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2097586594") ? (d0) iSurgeon.surgeon$dispatch("-2097586594", new Object[]{this}) : this.s;
    }

    @NotNull
    public final d t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "337671376") ? (d) iSurgeon.surgeon$dispatch("337671376", new Object[]{this}) : this.o;
    }

    public final void u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973865501")) {
            iSurgeon.surgeon$dispatch("-973865501", new Object[]{this});
        } else {
            this.r = true;
        }
    }

    public final void v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301196961")) {
            iSurgeon.surgeon$dispatch("1301196961", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1424146432")) {
            iSurgeon2.surgeon$dispatch("1424146432", new Object[]{this});
        } else {
            this.o.R();
        }
    }

    public final void x1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1577689594")) {
            iSurgeon.surgeon$dispatch("1577689594", new Object[]{this, str});
        } else {
            this.o.S(str);
        }
    }
}
