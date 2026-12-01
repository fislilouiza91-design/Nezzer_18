package l6;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements c6.a<Integer, WeakReference<View>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f14552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b6.f<Integer, WeakReference<View>> f14553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet<String> f14554c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f14555d;

    /* JADX INFO: renamed from: l6.a$a, reason: collision with other inner class name */
    public class C0154a extends w5.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0154a() {
            super(null, false, false, false);
        }

        @Override // w5.a, d6.d.b
        public final void a(b6.e<Integer, WeakReference<View>> eVar, String str, RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1258894696")) {
                iSurgeon.surgeon$dispatch("1258894696", new Object[]{this, eVar, str, recyclerView, Integer.valueOf(i10)});
            }
        }

        @Override // w5.a, d6.d.b
        public final void b(b6.e<Integer, WeakReference<View>> eVar, String str, RecyclerView recyclerView, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-882335158")) {
                iSurgeon.surgeon$dispatch("-882335158", new Object[]{this, eVar, str, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                a.this.f();
            }
        }
    }

    public a(RecyclerView recyclerView, d dVar) {
        this.f14552a = dVar;
        this.f14555d = recyclerView;
        a6.a.C0000a c0000a = new a6.a.C0000a(recyclerView, new C0154a());
        c0000a.c(this, dVar.e(), "recyclerLayoutExpose" + recyclerView.hashCode());
        this.f14553b = c0000a.a();
    }

    @Override // c6.a
    public final boolean a(String str, Object obj, Object obj2, Map map) {
        View viewFindViewByPosition;
        Integer num = (Integer) obj;
        WeakReference weakReference = (WeakReference) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333217334")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("333217334", new Object[]{this, num, weakReference, str, map})).booleanValue();
        }
        d dVar = this.f14552a;
        if (dVar != null && dVar.f() != null) {
            HashSet<String> hashSet = this.f14554c;
            if (!hashSet.contains(String.valueOf(num)) && (viewFindViewByPosition = this.f14555d.getLayoutManager().findViewByPosition(num.intValue())) != null && dVar.j() != null) {
                boolean zB = f.b(viewFindViewByPosition, dVar.j().a());
                if (zB) {
                    hashSet.add(String.valueOf(num));
                }
                return zB;
            }
        }
        return false;
    }

    @Override // c6.a
    public final void b(Object obj, Object obj2, String str) {
        Integer num = (Integer) obj;
        WeakReference weakReference = (WeakReference) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241102185")) {
            iSurgeon.surgeon$dispatch("1241102185", new Object[]{this, num, weakReference, str});
            return;
        }
        d dVar = this.f14552a;
        if (dVar == null || dVar.g() == null) {
            return;
        }
        dVar.g().a(num.intValue());
    }

    @Override // c6.a
    public final boolean c(Object obj, Object obj2, String str) {
        Integer num = (Integer) obj;
        WeakReference weakReference = (WeakReference) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "392274862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("392274862", new Object[]{this, num, weakReference, str})).booleanValue();
        }
        d dVar = this.f14552a;
        if (dVar == null || dVar.h() == null) {
            return false;
        }
        return dVar.h().a(num.intValue());
    }

    @Override // c6.a
    public final void d(Object obj, Integer num, String str) {
        WeakReference weakReference = (WeakReference) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104665455")) {
            iSurgeon.surgeon$dispatch("-2104665455", new Object[]{this, num, weakReference, str});
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1371452172")) {
            iSurgeon.surgeon$dispatch("1371452172", new Object[]{this});
        } else {
            this.f14554c.clear();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529116103")) {
            iSurgeon.surgeon$dispatch("529116103", new Object[]{this});
            return;
        }
        b6.f<Integer, WeakReference<View>> fVar = this.f14553b;
        if (fVar == null) {
            return;
        }
        fVar.a();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116628221")) {
            iSurgeon.surgeon$dispatch("-1116628221", new Object[]{this});
            return;
        }
        b6.f<Integer, WeakReference<View>> fVar = this.f14553b;
        if (fVar == null) {
            return;
        }
        fVar.f();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131602173")) {
            iSurgeon.surgeon$dispatch("-1131602173", new Object[]{this});
            return;
        }
        b6.f<Integer, WeakReference<View>> fVar = this.f14553b;
        if (fVar == null) {
            return;
        }
        fVar.c();
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722745225")) {
            iSurgeon.surgeon$dispatch("1722745225", new Object[]{this});
            return;
        }
        b6.f<Integer, WeakReference<View>> fVar = this.f14553b;
        if (fVar == null) {
            return;
        }
        fVar.a();
        fVar.d();
    }
}
