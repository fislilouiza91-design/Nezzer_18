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
    public final RecyclerView f50904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0487d f50905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f50906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e<ExposeKey, ExposeData> f50907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f50908f;

    public static class a<ExposeKey, ExposeData> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView f50909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w5.a f50910b;

        public a(@NonNull RecyclerView recyclerView) {
            this.f50909a = recyclerView;
        }

        public final d a(@NonNull e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1320117050") ? (d) iSurgeon.surgeon$dispatch("-1320117050", new Object[]{this, eVar}) : new d(this.f50909a, this.f50910b, eVar, null);
        }

        public final d b(@NonNull e eVar, @NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "612955580") ? (d) iSurgeon.surgeon$dispatch("612955580", new Object[]{this, eVar, str}) : new d(this.f50909a, this.f50910b, eVar, str);
        }

        public final a c(w5.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-623165956")) {
                return (a) iSurgeon.surgeon$dispatch("-623165956", new Object[]{this, aVar});
            }
            this.f50910b = aVar;
            return this;
        }
    }

    public interface b<ExposeKey, ExposeData> {
        void a(e<ExposeKey, ExposeData> eVar, String str, RecyclerView recyclerView, int i12);

        void b(e<ExposeKey, ExposeData> eVar, String str, RecyclerView recyclerView, int i12, int i13);
    }

    public static class c<ExposeKey, ExposeData> implements RecyclerView.OnChildAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView f50911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w5.a f50912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e<ExposeKey, ExposeData> f50913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f50914d;

        public c(RecyclerView recyclerView, w5.a aVar, e eVar, String str) {
            this.f50911a = recyclerView;
            this.f50912b = aVar;
            this.f50913c = eVar;
            this.f50914d = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewAttachedToWindow(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-711312986")) {
                iSurgeon.surgeon$dispatch("-711312986", new Object[]{this, view});
                return;
            }
            w5.a aVar = this.f50912b;
            if (aVar != null) {
                aVar.c(this.f50913c, this.f50914d, this.f50911a, view);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public final void onChildViewDetachedFromWindow(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-548475741")) {
                iSurgeon.surgeon$dispatch("-548475741", new Object[]{this, view});
                return;
            }
            w5.a aVar = this.f50912b;
            if (aVar != null) {
                aVar.d(this.f50913c, this.f50914d, this.f50911a, view);
            }
        }
    }

    /* JADX INFO: renamed from: d6.d$d, reason: collision with other inner class name */
    public static class C0487d<ExposeKey, ExposeData> extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w5.a f50915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<ExposeKey, ExposeData> f50916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f50917c;

        public C0487d(w5.a aVar, e eVar, String str) {
            this.f50915a = aVar;
            this.f50916b = eVar;
            this.f50917c = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1848615118")) {
                iSurgeon.surgeon$dispatch("-1848615118", new Object[]{this, recyclerView, Integer.valueOf(i12)});
                return;
            }
            super.onScrollStateChanged(recyclerView, i12);
            w5.a aVar = this.f50915a;
            if (aVar != null) {
                aVar.a(this.f50916b, this.f50917c, recyclerView, i12);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1082218669")) {
                iSurgeon.surgeon$dispatch("1082218669", new Object[]{this, recyclerView, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            super.onScrolled(recyclerView, i12, i13);
            w5.a aVar = this.f50915a;
            if (aVar != null) {
                aVar.b(this.f50916b, this.f50917c, recyclerView, i12, i13);
            }
        }
    }

    public d() {
        throw null;
    }

    public d(RecyclerView recyclerView, w5.a aVar, e eVar, String str) {
        super(str);
        this.f50908f = false;
        this.f50904b = recyclerView;
        this.f50907e = eVar;
        this.f50905c = new C0487d(aVar, eVar, str);
        this.f50906d = new c(recyclerView, aVar, eVar, str);
    }

    @Override // b6.d, b6.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948335623")) {
            iSurgeon.surgeon$dispatch("-948335623", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1699689420") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1699689420", new Object[]{this})).booleanValue() : this.f50908f) {
            return;
        }
        super.a();
        RecyclerView recyclerView = this.f50904b;
        recyclerView.addOnScrollListener(this.f50905c);
        recyclerView.addOnChildAttachStateChangeListener(this.f50906d);
        this.f50908f = true;
    }

    @Override // b6.d, b6.g
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846884331")) {
            iSurgeon.surgeon$dispatch("1846884331", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1699689420") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1699689420", new Object[]{this})).booleanValue() : this.f50908f) {
            super.b();
            RecyclerView recyclerView = this.f50904b;
            recyclerView.removeOnScrollListener(this.f50905c);
            recyclerView.removeOnChildAttachStateChangeListener(this.f50906d);
            this.f50908f = false;
        }
    }

    @Override // b6.g
    @NonNull
    public final e<ExposeKey, ExposeData> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1219448974") ? (e) iSurgeon.surgeon$dispatch("-1219448974", new Object[]{this}) : this.f50907e;
    }
}
