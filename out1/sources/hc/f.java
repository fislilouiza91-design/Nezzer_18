package hc;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.Pack;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends b61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public GdmOceanNetScene f13749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.aliexpress.service.task.task.async.a f13750h;

    public f(int i10) {
        ((b61.a) this).b = b61.c.s;
        ((b61.a) this).e = true;
        ((b61.a) this).a = i10;
    }

    public static f d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-393103714") ? (f) iSurgeon.surgeon$dispatch("-393103714", new Object[0]) : new f(-1);
    }

    public static f e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-182533497") ? (f) iSurgeon.surgeon$dispatch("-182533497", new Object[]{Integer.valueOf(i10)}) : new f(i10);
    }

    public e f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798967145")) {
            return (e) iSurgeon.surgeon$dispatch("798967145", new Object[]{this});
        }
        e eVar = new e(((b61.a) this).a, this.f13750h, this.f13749g, ((b61.a) this).c, ((b61.a) this).d);
        eVar.k(((b61.a) this).b);
        if (((b61.a) this).f != null) {
            eVar.m().putAll(((b61.a) this).f);
        }
        eVar.s(((b61.a) this).e);
        return eVar;
    }

    public final f g(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-737552157") ? (f) iSurgeon.surgeon$dispatch("-737552157", new Object[]{this, bVar}) : h(bVar, false);
    }

    public final f h(b61.b bVar, boolean z10) {
        com.aliexpress.service.task.task.async.a taskManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415514701")) {
            return (f) iSurgeon.surgeon$dispatch("-415514701", new Object[]{this, bVar, Boolean.valueOf(z10)});
        }
        a(bVar, z10);
        if ((bVar instanceof c61.a) && (taskManager = ((c61.a) bVar).getTaskManager()) != null) {
            l(taskManager);
        }
        return this;
    }

    public final f i(Pack<String> pack) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652527532")) {
            return (f) iSurgeon.surgeon$dispatch("1652527532", new Object[]{this, pack});
        }
        b(pack);
        return this;
    }

    public final f j(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146225903")) {
            return (f) iSurgeon.surgeon$dispatch("-1146225903", new Object[]{this, Boolean.valueOf(z10)});
        }
        c(z10);
        return this;
    }

    public final f k(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896016530")) {
            return (f) iSurgeon.surgeon$dispatch("1896016530", new Object[]{this, gdmOceanNetScene});
        }
        this.f13749g = gdmOceanNetScene;
        return this;
    }

    public final f l(com.aliexpress.service.task.task.async.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52777582")) {
            return (f) iSurgeon.surgeon$dispatch("52777582", new Object[]{this, aVar});
        }
        this.f13750h = aVar;
        return this;
    }
}
