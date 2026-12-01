package v5;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b6.f;
import com.ahe.android.hybridengine.videoc.AHEVideoControlConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;
import java.util.Iterator;
import java.util.WeakHashMap;
import w5.c;
import y5.e;
import y5.g;
import y5.i;
import y5.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHEVideoControlConfig<c> f16581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f16582b = new WeakHashMap();

    public a(@NonNull AHEVideoControlConfig<c> aHEVideoControlConfig) {
        this.f16581a = aHEVideoControlConfig;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666426769")) {
            iSurgeon.surgeon$dispatch("-666426769", new Object[]{this});
            return;
        }
        WeakHashMap weakHashMap = this.f16582b;
        Iterator it = weakHashMap.values().iterator();
        while (it.hasNext()) {
            ((f) ((Pair) it.next()).first).stop();
        }
        weakHashMap.clear();
    }

    public final void b(@NonNull RecyclerView recyclerView, @NonNull AHEVideoControlConfig<c> aHEVideoControlConfig, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459086792")) {
            iSurgeon.surgeon$dispatch("-1459086792", new Object[]{this, recyclerView, aHEVideoControlConfig, str});
            return;
        }
        WeakHashMap weakHashMap = this.f16582b;
        if (weakHashMap.containsKey(recyclerView)) {
            return;
        }
        if (str != null) {
            if (aHEVideoControlConfig == this.f16581a) {
                aHEVideoControlConfig = AHEVideoControlConfig.h();
            }
            aHEVideoControlConfig.s(str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-39235284")) {
            iSurgeon2.surgeon$dispatch("-39235284", new Object[]{this, recyclerView, aHEVideoControlConfig});
            return;
        }
        y5.f fVar = new y5.f(aHEVideoControlConfig.l());
        Comparator<c> comparatorM = aHEVideoControlConfig.m();
        if (comparatorM == null) {
            comparatorM = new g();
        }
        e eVar = new e(new j(fVar, comparatorM, aHEVideoControlConfig.k() == 1, aHEVideoControlConfig.q()), new i(aHEVideoControlConfig.i()));
        a6.a.C0000a c0000a = new a6.a.C0000a(recyclerView, new w5.a(eVar, aHEVideoControlConfig.p(), aHEVideoControlConfig.o(), aHEVideoControlConfig.r()));
        Iterator<String> it = eVar.g().iterator();
        while (it.hasNext()) {
            c0000a.c(new w5.b(eVar, aHEVideoControlConfig.n(), aHEVideoControlConfig.r()), aHEVideoControlConfig.j(), it.next());
        }
        weakHashMap.put(recyclerView, new Pair(c0000a.a(), eVar));
    }

    public final void c(@NonNull RecyclerView recyclerView, @Nullable String str) {
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859449818")) {
            iSurgeon.surgeon$dispatch("859449818", new Object[]{this, recyclerView, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1216406118")) {
            fVar = (f) iSurgeon2.surgeon$dispatch("1216406118", new Object[]{this, recyclerView});
        } else {
            Pair pair = (Pair) this.f16582b.get(recyclerView);
            fVar = pair == null ? null : (f) pair.first;
        }
        if (fVar == null) {
            return;
        }
        fVar.start(str);
    }
}
