package a6;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b6.c;
import b6.f;
import b6.g;
import b6.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d6.d;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<ExposeKey, ExposeData> extends c<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f46b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a<ExposeKey, ExposeData>.b f47c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f48d;

    /* JADX INFO: renamed from: a6.a$a, reason: collision with other inner class name */
    public static class C0000a<ExposeKey, ExposeData> extends c.a<ExposeKey, ExposeData, b6.b.a<ExposeData>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RecyclerView f49e;

        public C0000a(@NonNull RecyclerView recyclerView, @NonNull w5.a aVar) {
            super(new d.a(recyclerView).c(aVar), new d6.b());
            this.f49e = recyclerView;
        }

        @Override // b6.c.a
        @NonNull
        public final f<ExposeKey, ExposeData> b(@NonNull h<ExposeKey, ExposeData> hVar, @NonNull Collection<g<ExposeKey, ExposeData>> collection) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1223341192") ? (f) iSurgeon.surgeon$dispatch("1223341192", new Object[]{this, hVar, collection}) : new a(this.f49e, hVar);
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1273697102")) {
                iSurgeon.surgeon$dispatch("1273697102", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            Iterator it = aVar.f48d.iterator();
            while (it.hasNext()) {
                aVar.f4483a.b((String) it.next());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "80739403")) {
                iSurgeon.surgeon$dispatch("80739403", new Object[]{this, view});
            } else {
                a.this.f4483a.c();
            }
        }
    }

    public a(RecyclerView recyclerView, h<ExposeKey, ExposeData> hVar) {
        super(hVar);
        this.f48d = new HashSet();
        this.f46b = recyclerView;
    }

    @Override // b6.f
    public final void start(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872497037")) {
            iSurgeon.surgeon$dispatch("-1872497037", new Object[]{this, str});
            return;
        }
        HashSet hashSet = this.f48d;
        h<ExposeKey, ExposeData> hVar = this.f4483a;
        if (str == null) {
            Iterator<g<ExposeKey, ExposeData>> it = hVar.e().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().key());
            }
        } else {
            hashSet.add(str);
        }
        if (this.f47c == null) {
            a<ExposeKey, ExposeData>.b bVar = new b();
            this.f47c = bVar;
            this.f46b.addOnAttachStateChangeListener(bVar);
        } else if (str == null) {
            hVar.f();
        } else {
            hVar.b(str);
        }
    }

    @Override // b6.f
    public final void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984172125")) {
            iSurgeon.surgeon$dispatch("1984172125", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-854934297")) {
            iSurgeon2.surgeon$dispatch("-854934297", new Object[]{this, null});
            return;
        }
        super.g();
        HashSet hashSet = this.f48d;
        hashSet.clear();
        if (this.f47c == null || !hashSet.isEmpty()) {
            return;
        }
        this.f46b.removeOnAttachStateChangeListener(this.f47c);
    }
}
