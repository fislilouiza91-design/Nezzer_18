package j4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.l0;
import com.ahe.android.hybridengine.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o5.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d<T> implements i4.a<T>, Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f14190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j6.b f14191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AHERenderOptions f14192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f14193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<i4.c> f14194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f14195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14196g;

    public d(u uVar, @Nullable AHERenderOptions aHERenderOptions, l0 l0Var, @Nullable a aVar, j6.b bVar, @NonNull ArrayList arrayList) {
        AHERenderOptions aHERenderOptionsA;
        this.f14190a = l0Var;
        this.f14191b = bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682282656")) {
            aHERenderOptionsA = (AHERenderOptions) iSurgeon.surgeon$dispatch("-682282656", new Object[]{this, aHERenderOptions});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            AHERenderOptions.a aVarI = InstrumentAPI.support(iSurgeon2, "1231872609") ? (AHERenderOptions.a) iSurgeon2.surgeon$dispatch("1231872609", new Object[]{this}) : new AHERenderOptions.a().h(1).i(4);
            if (aHERenderOptions != null) {
                aVarI.b(aHERenderOptions.a()).i(aHERenderOptions.h()).c(aHERenderOptions.b()).k(aHERenderOptions.j()).f(aHERenderOptions.c()).g(aHERenderOptions.d()).j(aHERenderOptions.i()).e(aHERenderOptions.l()).h(aHERenderOptions.f());
            }
            aHERenderOptionsA = aVarI.a();
        }
        this.f14192c = aHERenderOptionsA;
        this.f14193d = arrayList;
        this.f14195f = aVar;
        this.f14196g = true;
    }

    public static AHERenderOptions f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-6220768") ? (AHERenderOptions) iSurgeon.surgeon$dispatch("-6220768", new Object[0]) : new AHERenderOptions.a().h(1).i(4).a();
    }

    @Override // i4.a
    public final void a(AHERuntimeContext aHERuntimeContext, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502298595")) {
            iSurgeon.surgeon$dispatch("1502298595", new Object[]{this, aHERuntimeContext, th2});
        } else {
            i();
        }
    }

    @Override // i4.a
    public final void b(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218433536")) {
            iSurgeon.surgeon$dispatch("1218433536", new Object[]{this, t7});
        } else {
            i();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915135626")) {
            iSurgeon.surgeon$dispatch("-915135626", new Object[]{this});
            return;
        }
        a aVar = this.f14195f;
        if (aVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (i4.c cVar : this.f14194e) {
            AHERuntimeContext aHERuntimeContextA = cVar.a();
            if (aHERuntimeContextA != null) {
                if (cVar.f13892e || this.f14192c.k()) {
                    arrayList.add(aHERuntimeContextA);
                } else if (cVar.f13893f) {
                    arrayList2.add(aHERuntimeContextA);
                }
            }
        }
        aVar.a(arrayList, arrayList2);
    }

    public final i4.a<T> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659964672")) {
            return (i4.a) iSurgeon.surgeon$dispatch("-659964672", new Object[]{this});
        }
        if (!this.f14196g || this.f14195f == null) {
            return null;
        }
        return this;
    }

    public abstract List<i4.c> e(AHERenderOptions aHERenderOptions);

    public final void g(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770889898")) {
            iSurgeon.surgeon$dispatch("770889898", new Object[]{this, runnable});
            return;
        }
        AHERenderOptions aHERenderOptions = this.f14192c;
        if (aHERenderOptions.f() == 1) {
            s5.c.j(new g(2, runnable));
        } else if (aHERenderOptions.f() == 2) {
            s5.c.i(new g(2, runnable));
        }
    }

    public final void h() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014443243")) {
            iSurgeon.surgeon$dispatch("-1014443243", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1577060358");
        AHERenderOptions aHERenderOptions = this.f14192c;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1577060358", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = aHERenderOptions.f() == 1 || aHERenderOptions.f() == 2;
        }
        if (zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            List<i4.c> listE = InstrumentAPI.support(iSurgeon3, "1249831281") ? (List) iSurgeon3.surgeon$dispatch("1249831281", new Object[]{this}) : e(aHERenderOptions);
            this.f14194e = listE;
            if (listE == null || listE.isEmpty()) {
                return;
            }
            if (!this.f14196g) {
                g(this);
                return;
            }
            Iterator<i4.c> it = this.f14194e.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
        }
    }

    public final void i() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494369771")) {
            iSurgeon.surgeon$dispatch("-494369771", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-733720784")) {
            List<i4.c> list = this.f14194e;
            if (list != null) {
                Iterator<i4.c> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zBooleanValue = true;
                        break;
                    }
                    i4.c next = it.next();
                    if (!next.f13892e && !next.f13893f && !this.f14192c.k()) {
                        break;
                    }
                }
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-733720784", new Object[]{this})).booleanValue();
        }
        if (zBooleanValue) {
            c();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155961063")) {
            iSurgeon.surgeon$dispatch("1155961063", new Object[]{this});
            return;
        }
        for (i4.c cVar : this.f14194e) {
            if (this.f14192c.k()) {
                break;
            } else {
                cVar.run();
            }
        }
        c();
    }
}
