package wt;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpresshd.push.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.view.ParentRecyclerView;
import com.aliexpress.android.aesearch.category.page.q;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ParentRecyclerView a;
    public int b;

    @NotNull
    public final b c = new b(this);

    @NotNull
    public final a d = new a(this);
    public int e;
    public long f;
    public boolean g;

    public final class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ i a;

        public a(i iVar) {
            kotlin.jvm.internal.i.f(iVar, "this$0");
            this.a = iVar;
        }

        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1225034322")) {
                iSurgeon.surgeon$dispatch("-1225034322", new Object[]{this, recyclerView, Integer.valueOf(i)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            i iVar = this.a;
            if (i == 0) {
                i.e(iVar);
            } else {
                if (i != 1) {
                    return;
                }
                iVar.c.i(System.currentTimeMillis());
                iVar.k(1);
            }
        }

        public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-606615887")) {
                iSurgeon.surgeon$dispatch("-606615887", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
                return;
            }
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            i iVar = this.a;
            if (!iVar.h() || i.d(iVar) || i2 <= 0) {
                return;
            }
            iVar.j(i2);
        }
    }

    public final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a;
        public long b;
        public int c;
        public long d;
        public final /* synthetic */ i e;

        public b(i iVar) {
            kotlin.jvm.internal.i.f(iVar, "this$0");
            this.e = iVar;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1655622383")) {
                iSurgeon.surgeon$dispatch("1655622383", new Object[]{this});
                return;
            }
            this.a = 0L;
            this.b = 0L;
            this.c = 0;
        }

        @NotNull
        public final b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-504404016")) {
                return (b) iSurgeon.surgeon$dispatch("-504404016", new Object[]{this});
            }
            b bVar = new b(this.e);
            bVar.g(c());
            bVar.i(e());
            bVar.j(f());
            return bVar;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-77613168") ? ((Long) iSurgeon.surgeon$dispatch("-77613168", new Object[]{this})).longValue() : this.b;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-273258023") ? ((Long) iSurgeon.surgeon$dispatch("-273258023", new Object[]{this})).longValue() : this.d;
        }

        public final long e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1702340201") ? ((Long) iSurgeon.surgeon$dispatch("1702340201", new Object[]{this})).longValue() : this.a;
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1250682270") ? ((Integer) iSurgeon.surgeon$dispatch("1250682270", new Object[]{this})).intValue() : this.c;
        }

        public final void g(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "117253660")) {
                iSurgeon.surgeon$dispatch("117253660", new Object[]{this, Long.valueOf(j)});
            } else {
                this.b = j;
            }
        }

        public final void h(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "962258315")) {
                iSurgeon.surgeon$dispatch("962258315", new Object[]{this, Long.valueOf(j)});
            } else {
                this.d = j;
            }
        }

        public final void i(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-598473373")) {
                iSurgeon.surgeon$dispatch("-598473373", new Object[]{this, Long.valueOf(j)});
            } else {
                this.a = j;
            }
        }

        public final void j(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-494448852")) {
                iSurgeon.surgeon$dispatch("-494448852", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.c = i;
            }
        }
    }

    public i(@NotNull ParentRecyclerView parentRecyclerView) {
        this.a = parentRecyclerView;
    }

    public static l b(i iVar, b bVar, d61.f.e eVar) {
        String page;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113805984")) {
            return (l) iSurgeon.surgeon$dispatch("113805984", new Object[]{iVar, bVar, eVar});
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        kotlin.jvm.internal.i.f(bVar, "$newInfo");
        Context context = iVar.a.getContext();
        ke.f fVar = context instanceof ke.f ? (ke.f) context : null;
        String str = InitSecurityBridge.BLANK_STRING;
        if (fVar != null && (page = fVar.getPage()) != null) {
            str = page;
        }
        ke.i.u("AncScrollMonitor", i0.k(new Pair[]{new Pair("bizType", str), new Pair("eventType", "normal_scroll"), new Pair("duration", String.valueOf(bVar.c() - bVar.e())), new Pair("distance", String.valueOf(Math.abs(bVar.f()))), new Pair("direction", bVar.f() > 0 ? "1" : "0")}));
        return l.a;
    }

    public static l c(i iVar, d61.f.e eVar) {
        String page;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052224734")) {
            return (l) iSurgeon.surgeon$dispatch("-2052224734", new Object[]{iVar, eVar});
        }
        kotlin.jvm.internal.i.f(iVar, "this$0");
        Context context = iVar.a.getContext();
        ke.f fVar = context instanceof ke.f ? (ke.f) context : null;
        String str = InitSecurityBridge.BLANK_STRING;
        if (fVar != null && (page = fVar.getPage()) != null) {
            str = page;
        }
        ke.i.u("AncScrollMonitor", i0.k(new Pair[]{new Pair("bizType", str), new Pair("eventType", "start_scroll"), new Pair("interval", String.valueOf(iVar.c.d()))}));
        return l.a;
    }

    public static final boolean d(i iVar) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641847310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("641847310", new Object[]{iVar})).booleanValue();
        }
        return iVar.e != 0;
    }

    public static final void e(i iVar) {
        iVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960294156")) {
            iSurgeon.surgeon$dispatch("-1960294156", new Object[]{iVar});
        } else if (iVar.e == 0) {
            iVar.l();
        }
    }

    @NotNull
    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "231067249") ? (a) iSurgeon.surgeon$dispatch("231067249", new Object[]{this}) : this.d;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667002230")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1667002230", new Object[]{this})).booleanValue();
        }
        return 0.001d >= Math.random();
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-188716376")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-188716376", new Object[]{this})).booleanValue();
        }
        return this.b != 0;
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486129900")) {
            iSurgeon.surgeon$dispatch("1486129900", new Object[]{this});
        } else if (this.f == 0) {
            this.f = System.currentTimeMillis();
        }
    }

    public final void j(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623561132")) {
            iSurgeon.surgeon$dispatch("623561132", new Object[]{this, Integer.valueOf(i)});
        } else if (h()) {
            b bVar = this.c;
            bVar.j(bVar.f() + i);
        }
    }

    public final void k(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798483139")) {
            iSurgeon.surgeon$dispatch("1798483139", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.b = i;
        b bVar = this.c;
        if (bVar.d() != 0 || this.f == 0) {
            return;
        }
        bVar.h(System.currentTimeMillis() - this.f);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1644028963")) {
            iSurgeon2.surgeon$dispatch("1644028963", new Object[]{this});
        } else {
            if (bVar.d() <= 0 || this.g) {
                return;
            }
            if (g()) {
                d61.e.b().b(new p(this, 5));
            }
            this.g = true;
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058680087")) {
            iSurgeon.surgeon$dispatch("-1058680087", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = this.c;
        bVar.g(jCurrentTimeMillis);
        if (bVar.f() == 0) {
            return;
        }
        if (g()) {
            d61.e.b().b(new q(this, bVar.b()));
        }
        bVar.a();
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494955976")) {
            iSurgeon.surgeon$dispatch("-494955976", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            l();
        } else if (this.b == 0) {
            this.c.i(System.currentTimeMillis());
        }
        this.e = i;
        k(i);
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412856089")) {
            iSurgeon.surgeon$dispatch("-1412856089", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (h()) {
            b bVar = this.c;
            bVar.j(bVar.f() + i2);
        }
    }
}
