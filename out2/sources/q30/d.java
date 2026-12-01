package q30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final d a = new d();
    }

    public static d m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-486631306") ? (d) iSurgeon.surgeon$dispatch("-486631306", new Object[0]) : a.a;
    }

    @Override // q30.f
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507912514") ? ((Boolean) iSurgeon.surgeon$dispatch("-1507912514", new Object[]{this})).booleanValue() : y20.a.X().i0();
    }

    @Override // q30.f
    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261077102")) {
            iSurgeon.surgeon$dispatch("-1261077102", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @Override // q30.f
    public final List<BaseConfigItem> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-788481568") ? (List) iSurgeon.surgeon$dispatch("-788481568", new Object[]{this}) : y20.a.X().N();
    }

    @Override // q30.f
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-850293798") ? ((Boolean) iSurgeon.surgeon$dispatch("-850293798", new Object[]{this})).booleanValue() : y20.a.X().j0();
    }

    @Override // q30.f
    public final List<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1120563838") ? (List) iSurgeon.surgeon$dispatch("-1120563838", new Object[]{this}) : y20.a.X().L();
    }

    @Override // q30.f
    public final void f(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060627180")) {
            iSurgeon.surgeon$dispatch("1060627180", new Object[]{this, list});
        }
    }

    @Override // q30.f
    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060038522")) {
            iSurgeon.surgeon$dispatch("-1060038522", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    @Override // q30.f
    public final List<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-131644481") ? (List) iSurgeon.surgeon$dispatch("-131644481", new Object[]{this}) : y20.a.X().K();
    }

    @Override // q30.f
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1941287894") ? (String) iSurgeon.surgeon$dispatch("-1941287894", new Object[]{this}) : y20.a.X().J();
    }

    @Override // q30.f
    public final void j(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002428397")) {
            iSurgeon.surgeon$dispatch("2002428397", new Object[]{this, list});
        }
    }

    @Override // q30.f
    public final void k(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1410699402")) {
            iSurgeon.surgeon$dispatch("1410699402", new Object[]{this, list});
        }
    }

    @Override // q30.f
    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222177292")) {
            iSurgeon.surgeon$dispatch("-1222177292", new Object[]{this, str});
        }
    }
}
