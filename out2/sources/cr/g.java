package cr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CopyOnWriteArrayList<a> a = new CopyOnWriteArrayList<>();

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final Runnable b;

        public a(@NotNull String str, @NotNull Runnable runnable) {
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            this.a = str;
            this.b = runnable;
        }

        @NotNull
        public final Runnable a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1870551475") ? (Runnable) iSurgeon.surgeon$dispatch("1870551475", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1291093547") ? (String) iSurgeon.surgeon$dispatch("1291093547", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1859463697")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1859463697", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1197045850") ? ((Integer) iSurgeon.surgeon$dispatch("-1197045850", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-697123554")) {
                return (String) iSurgeon.surgeon$dispatch("-697123554", new Object[]{this});
            }
            return "PrefetchTask(url=" + this.a + ", task=" + this.b + ')';
        }
    }

    public static final class b implements d.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // cr.d.a
        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "433053151")) {
                iSurgeon.surgeon$dispatch("433053151", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            g gVar = g.this;
            gVar.b.set(true);
            gVar.a();
        }
    }

    public g() {
        d dVar = d.a;
        dVar.b();
        dVar.d(new b());
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039721147")) {
            iSurgeon.surgeon$dispatch("2039721147", new Object[]{this});
            return;
        }
        com.aliexpress.adc.utils.d.A("PrefetchScheduler execute");
        CopyOnWriteArrayList<a> copyOnWriteArrayList = this.a;
        if (!copyOnWriteArrayList.isEmpty() && this.b.get()) {
            for (a aVar : copyOnWriteArrayList) {
                com.aliexpress.adc.utils.d.z("execute task: " + aVar.b());
                TaskUtil.h(aVar.a(), "PrefetchScheduler");
            }
            copyOnWriteArrayList.clear();
        }
    }

    public final void b(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196492246")) {
            iSurgeon.surgeon$dispatch("196492246", new Object[]{this, aVar});
        } else {
            this.a.add(aVar);
            a();
        }
    }
}
