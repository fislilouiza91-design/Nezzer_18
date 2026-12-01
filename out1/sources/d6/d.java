package d6;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import b6.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d<ExposeKey, ExposeData> extends b6.d<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f12809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0106d f12810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f12811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e<ExposeKey, ExposeData> f12812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12813f;

    public static class a<ExposeKey, ExposeData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView f12814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w5.a f12815b;

        public a(@NonNull RecyclerView recyclerView) {
            this.f12814a = recyclerView;
        }

        public final d a(@NonNull e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1320117050") ? (d) iSurgeon.surgeon$dispatch("-1320117050", new Object[]{this, eVar}) : new d(this.f12814a, this.f12815b, eVar, null);
        }

        public final d b(@NonNull e eVar, @NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "612955580") ? (d) iSurgeon.surgeon$dispatch("612955580", new Object[]{this, eVar, str}) : new d(this.f12814a, this.f12815b, eVar, str);
        }

        public final a c(w5.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-623165956")) {
                return (a) iSurgeon.surgeon$dispatch("-623165956", new Object[]{this, aVar});
            }
            this.f12815b = aVar;
            return this;
        }
    }

    public interface b<ExposeKey, ExposeData> {
        void a(e<ExposeKey, ExposeData> eVar, String str, RecyclerView recyclerView, int i10);

        void b(e<ExposeKey, ExposeData> eVar, String str, RecyclerView recyclerView, int i10, int i11);
    }

    public static class c<ExposeKey, ExposeData> implements RecyclerView.OnChildAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView f12816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w5.a f12817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e<ExposeKey, ExposeData> f12818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f12819d;

        public c(RecyclerView recyclerView, w5.a aVar, e eVar, String str) {
            this.f12816a = recyclerView;
            this.f12817b = aVar;
            this.f12818c = eVar;
            this.f12819d = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-711312986")) {
                iSurgeon.surgeon$dispatch("-711312986", new Object[]{this, view});
                return;
            }
            w5.a aVar = this.f12817b;
            if (aVar != null) {
                aVar.c(this.f12818c, this.f12819d, this.f12816a, view);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-548475741")) {
                iSurgeon.surgeon$dispatch("-548475741", new Object[]{this, view});
                return;
            }
            w5.a aVar = this.f12817b;
            if (aVar != null) {
                aVar.d(this.f12818c, this.f12819d, this.f12816a, view);
            }
        }
    }

    /* JADX INFO: renamed from: d6.d$d, reason: collision with other inner class name */
    public static class C0106d<ExposeKey, ExposeData> extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w5.a f12820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<ExposeKey, ExposeData> f12821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12822c;

        public C0106d(w5.a aVar, e eVar, String str) {
            this.f12820a = aVar;
            this.f12821b = eVar;
            this.f12822c = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1848615118")) {
                iSurgeon.surgeon$dispatch("-1848615118", new Object[]{this, recyclerView, Integer.valueOf(i10)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i10);
            w5.a aVar = this.f12820a;
            if (aVar != null) {
                aVar.a(this.f12821b, this.f12822c, recyclerView, i10);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1082218669")) {
                iSurgeon.surgeon$dispatch("1082218669", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            super.onScrolled(recyclerView, i10, i11);
            w5.a aVar = this.f12820a;
            if (aVar != null) {
                aVar.b(this.f12821b, this.f12822c, recyclerView, i10, i11);
            }
        }
    }

    public d() {
        throw null;
    }

    public d(RecyclerView recyclerView, w5.a aVar, e eVar, String str) {
        super(str);
        this.f12813f = false;
        this.f12809b = recyclerView;
        this.f12812e = eVar;
        this.f12810c = new C0106d(aVar, eVar, str);
        this.f12811d = new c(recyclerView, aVar, eVar, str);
    }

    @Override // b6.d, b6.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948335623")) {
            iSurgeon.surgeon$dispatch("-948335623", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1699689420") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1699689420", new Object[]{this})).booleanValue() : this.f12813f) {
            return;
        }
        super.a();
        RecyclerView recyclerView = this.f12809b;
        recyclerView.addOnScrollListener(this.f12810c);
        recyclerView.addOnChildAttachStateChangeListener(this.f12811d);
        this.f12813f = true;
    }

    @Override // b6.d, b6.g
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846884331")) {
            iSurgeon.surgeon$dispatch("1846884331", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1699689420") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1699689420", new Object[]{this})).booleanValue() : this.f12813f) {
            super.b();
            RecyclerView recyclerView = this.f12809b;
            recyclerView.removeOnScrollListener(this.f12810c);
            recyclerView.removeOnChildAttachStateChangeListener(this.f12811d);
            this.f12813f = false;
        }
    }

    @Override // b6.g
    @NonNull
    public final e<ExposeKey, ExposeData> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1219448974") ? (e) iSurgeon.surgeon$dispatch("-1219448974", new Object[]{this}) : this.f12812e;
    }
}
