package l6;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f14562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m6.e f14563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m6.d f14564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f14566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f14567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public JSONArray f14569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f14570i;

    public c(@NonNull RecyclerView recyclerView, @NonNull d dVar) {
        this.f14562a = recyclerView;
        this.f14564c = dVar.i();
        this.f14563b = dVar.j();
        this.f14565d = dVar.e();
        this.f14570i = new a(recyclerView, dVar);
    }

    public final void a() {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148470937")) {
            iSurgeon.surgeon$dispatch("148470937", new Object[]{this});
        } else if (this.f14568g && (bVar = this.f14567f) != null) {
            bVar.a();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1957058492")) {
            iSurgeon.surgeon$dispatch("1957058492", new Object[]{this});
            return;
        }
        if (this.f14568g) {
            return;
        }
        this.f14568g = true;
        a aVar = this.f14570i;
        if (aVar != null) {
            aVar.g();
        }
        m6.d dVar = this.f14564c;
        if (dVar != null) {
            b bVar = new b(this.f14562a, dVar, this.f14563b, this.f14565d);
            this.f14567f = bVar;
            e eVar = new e(bVar);
            this.f14566e = eVar;
            RecyclerView recyclerView = this.f14562a;
            recyclerView.addOnScrollListener(eVar);
            recyclerView.addOnChildAttachStateChangeListener(this.f14567f);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457311150")) {
            iSurgeon.surgeon$dispatch("457311150", new Object[]{this});
            return;
        }
        if (this.f14568g) {
            this.f14568g = false;
            b bVar = this.f14567f;
            RecyclerView recyclerView = this.f14562a;
            if (bVar != null) {
                bVar.b();
                recyclerView.removeOnChildAttachStateChangeListener(this.f14567f);
            }
            e eVar = this.f14566e;
            if (eVar != null) {
                recyclerView.removeOnScrollListener(eVar);
            }
            if (this.f14569h != null) {
                this.f14569h = null;
            }
            a aVar = this.f14570i;
            if (aVar != null) {
                aVar.h();
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413277845")) {
            iSurgeon.surgeon$dispatch("-1413277845", new Object[]{this});
            return;
        }
        a aVar = this.f14570i;
        if (aVar != null) {
            aVar.i();
        }
    }

    public final void e() {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876558785")) {
            iSurgeon.surgeon$dispatch("876558785", new Object[]{this});
        } else if (this.f14568g && (bVar = this.f14567f) != null) {
            bVar.d();
        }
    }

    public final JSONArray f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2102385808") ? (JSONArray) iSurgeon.surgeon$dispatch("-2102385808", new Object[]{this}) : this.f14569h;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715039322")) {
            iSurgeon.surgeon$dispatch("1715039322", new Object[]{this});
            return;
        }
        a aVar = this.f14570i;
        if (aVar != null) {
            aVar.e();
        }
    }

    public final void h() {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245198185")) {
            iSurgeon.surgeon$dispatch("-1245198185", new Object[]{this});
        } else if (this.f14568g && (bVar = this.f14567f) != null) {
            bVar.e();
        }
    }

    public final void i(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1901228886")) {
            iSurgeon.surgeon$dispatch("-1901228886", new Object[]{this, jSONArray});
        } else {
            this.f14569h = jSONArray;
        }
    }
}
