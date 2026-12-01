package b6;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c<ExposeKey, ExposeData> implements f<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h<ExposeKey, ExposeData> f4483a;

    public static abstract class a<ExposeKey, ExposeData, CacheDataType> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d6.d.a f4484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f4485b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d6.b f4486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d6.c f4487d;

        public a(@NonNull d6.d.a aVar, @Nullable d6.b bVar) {
            this.f4484a = aVar;
            this.f4486c = bVar;
        }

        @NonNull
        public final f<ExposeKey, ExposeData> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1608263274")) {
                return (f) iSurgeon.surgeon$dispatch("1608263274", new Object[]{this});
            }
            if (this.f4487d == null) {
                this.f4487d = new d6.c();
            }
            for (Pair pair : this.f4485b) {
                Object obj = pair.second;
                d6.d.a aVar = this.f4484a;
                this.f4487d.g(obj != null ? aVar.b((e) pair.first, (String) obj) : aVar.a((e) pair.first));
            }
            d6.c cVar = this.f4487d;
            if (cVar == null) {
                cVar = new d6.c();
            }
            return b(cVar, this.f4487d.e());
        }

        @NonNull
        public abstract f<ExposeKey, ExposeData> b(@NonNull h<ExposeKey, ExposeData> hVar, @NonNull Collection<g<ExposeKey, ExposeData>> collection);

        public final void c(@NonNull c6.a aVar, long j10, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2101978758")) {
                return;
            }
            d6.b bVar = this.f4486c;
            if (bVar != null) {
                e<ExposeKey, ExposeData> eVarA = bVar.a(aVar, j10);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1225282606")) {
                } else {
                    this.f4485b.add(new Pair(eVarA, str));
                }
            }
        }
    }

    public c(h<ExposeKey, ExposeData> hVar) {
        this.f4483a = hVar;
    }

    @Override // b6.f
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623417866")) {
            iSurgeon.surgeon$dispatch("623417866", new Object[]{this});
            return;
        }
        Iterator<g<ExposeKey, ExposeData>> it = this.f4483a.e().iterator();
        while (it.hasNext()) {
            it.next().c().a();
        }
    }

    @Override // b6.h
    public final void b(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134698427")) {
            iSurgeon.surgeon$dispatch("134698427", new Object[]{this, str});
        } else {
            this.f4483a.b(str);
        }
    }

    @Override // b6.h
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625859924")) {
            iSurgeon.surgeon$dispatch("625859924", new Object[]{this});
        } else {
            this.f4483a.c();
        }
    }

    @Override // b6.f
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142541044")) {
            iSurgeon.surgeon$dispatch("-2142541044", new Object[]{this});
            return;
        }
        for (g<ExposeKey, ExposeData> gVar : this.f4483a.e()) {
            gVar.c().h(gVar.key());
        }
    }

    @Override // b6.h
    public final Collection<g<ExposeKey, ExposeData>> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "404456422") ? (Collection) iSurgeon.surgeon$dispatch("404456422", new Object[]{this}) : this.f4483a.e();
    }

    @Override // b6.h
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1892223439")) {
            iSurgeon.surgeon$dispatch("-1892223439", new Object[]{this});
        } else {
            this.f4483a.f();
        }
    }

    public void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935741418")) {
            iSurgeon.surgeon$dispatch("935741418", new Object[]{this, null});
        } else {
            c();
        }
    }
}
