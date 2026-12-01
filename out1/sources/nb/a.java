package nb;

import com.alibaba.aliexpress.android.search.recommend.net.RcmdRequester;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f14883d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public RcmdRequester f14884e;

    @NotNull
    public final List<List<n>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-609813690") ? (List) iSurgeon.surgeon$dispatch("-609813690", new Object[]{this}) : this.f14883d;
    }

    @NotNull
    public final List<n> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414580331")) {
            return (List) iSurgeon.surgeon$dispatch("-1414580331", new Object[]{this});
        }
        ArrayList arrayList = this.f14883d;
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        if (arrayList.size() == 1) {
            return (List) arrayList.get(0);
        }
        return arrayList.size() > 1 ? (List) arrayList.get(1) : new ArrayList();
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-910010146") ? ((Integer) iSurgeon.surgeon$dispatch("-910010146", new Object[]{this})).intValue() : this.f14880a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "292994632") ? ((Integer) iSurgeon.surgeon$dispatch("292994632", new Object[]{this})).intValue() : this.f14882c;
    }

    @Nullable
    public final RcmdRequester e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1425614766") ? (RcmdRequester) iSurgeon.surgeon$dispatch("-1425614766", new Object[]{this}) : this.f14884e;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-626529945") ? ((Boolean) iSurgeon.surgeon$dispatch("-626529945", new Object[]{this})).booleanValue() : this.f14881b;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827962139")) {
            iSurgeon.surgeon$dispatch("-827962139", new Object[]{this});
            return;
        }
        this.f14883d.clear();
        this.f14880a = 0;
        this.f14881b = false;
        this.f14882c = 0;
    }

    public final void h(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666349692")) {
            iSurgeon.surgeon$dispatch("-1666349692", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f14880a = i10;
        }
    }

    public final void i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403681370")) {
            iSurgeon.surgeon$dispatch("1403681370", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f14882c = i10;
        }
    }

    public final void j(@NotNull RcmdRequester rcmdRequester) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615963412")) {
            iSurgeon.surgeon$dispatch("615963412", new Object[]{this, rcmdRequester});
        } else {
            this.f14884e = rcmdRequester;
        }
    }

    public final void k(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102720427")) {
            iSurgeon.surgeon$dispatch("2102720427", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f14881b = z10;
        }
    }

    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70722926")) {
            iSurgeon.surgeon$dispatch("70722926", new Object[]{this, Integer.valueOf(i10)});
        }
    }
}
