package d80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.alibaba.global.payment.ui.widgets.f a;

    @NotNull
    public final ArrayList b = new ArrayList();

    @NotNull
    public final ArrayList c = new ArrayList();

    public final void a(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651006126")) {
            iSurgeon.surgeon$dispatch("-651006126", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((e80.b) it.next()).G0(aVar)) {
                return;
            }
        }
        Iterator it2 = this.c.iterator();
        while (it2.hasNext() && !((e80.b) it2.next()).G0(aVar)) {
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1491172695")) {
            iSurgeon.surgeon$dispatch("-1491172695", new Object[]{this});
            return;
        }
        this.a = null;
        this.b.clear();
        this.c.clear();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392054206")) {
            iSurgeon.surgeon$dispatch("-1392054206", new Object[]{this});
        } else {
            this.b.clear();
        }
    }

    public final void d(@NotNull e80.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410299922")) {
            iSurgeon.surgeon$dispatch("410299922", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "event");
        com.alibaba.global.payment.ui.widgets.f fVar = this.a;
        if (fVar != null) {
            PlaceOrderViewModel.N0((PlaceOrderViewModel) fVar.a, cVar);
        }
    }

    public final void e(@NotNull e80.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914946200")) {
            iSurgeon.surgeon$dispatch("914946200", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "handler");
        ArrayList arrayList = this.c;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    public final void f(@NotNull com.aliexpress.android.placeorder.viewmodel.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009922436")) {
            iSurgeon.surgeon$dispatch("-1009922436", new Object[]{this, iVar});
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.contains(iVar)) {
            return;
        }
        arrayList.add(iVar);
    }

    public final void g(@NotNull com.alibaba.global.payment.ui.widgets.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097059512")) {
            iSurgeon.surgeon$dispatch("2097059512", new Object[]{this, fVar});
        } else {
            this.a = fVar;
        }
    }

    public final void h(@NotNull e80.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182918513")) {
            iSurgeon.surgeon$dispatch("182918513", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "handler");
        ArrayList arrayList = this.c;
        if (arrayList.contains(bVar)) {
            arrayList.remove(bVar);
        }
    }
}
