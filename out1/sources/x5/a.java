package x5;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import w5.c;
import y5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<VideoData, Video> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f16867a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f16868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Comparator<VideoData> f16869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16871e;

    public a(f fVar, Comparator<VideoData> comparator, boolean z10, boolean z11) {
        this.f16868b = fVar;
        this.f16869c = comparator;
        this.f16870d = z10;
        this.f16871e = z11;
    }

    public final Collection a(@NonNull String str, @NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49246667")) {
            return (Collection) iSurgeon.surgeon$dispatch("-49246667", new Object[]{this, str, cVar});
        }
        Pair pair = (Pair) this.f16867a.get(str);
        return l(str, g(pair != null ? (List) pair.first : new ArrayList(), cVar));
    }

    public final List<Video> b(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838394382")) {
            return (List) iSurgeon.surgeon$dispatch("838394382", new Object[]{this, str});
        }
        ArrayList arrayList = new ArrayList();
        Pair pair = (Pair) this.f16867a.remove(str);
        if (pair != null) {
            arrayList.addAll(((b) pair.second).h());
        }
        return arrayList;
    }

    public final boolean c(@NonNull Object obj, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443294821")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("443294821", new Object[]{this, str, obj})).booleanValue();
        }
        b<Video> bVarF = f(str);
        return bVarF != null && bVarF.indexOf(obj) > -1;
    }

    @Nullable
    public final List<Video> d(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744405580")) {
            return (List) iSurgeon.surgeon$dispatch("744405580", new Object[]{this, str});
        }
        b<Video> bVarF = f(str);
        if (bVarF == null) {
            return null;
        }
        return bVarF.peek();
    }

    public final Collection e(@NonNull String str, @NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453553596")) {
            return (Collection) iSurgeon.surgeon$dispatch("-453553596", new Object[]{this, str, cVar});
        }
        Pair pair = (Pair) this.f16867a.get(str);
        return l(str, i(pair != null ? (List) pair.first : new ArrayList(), cVar));
    }

    public final b<Video> f(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263330863")) {
            return (b) iSurgeon.surgeon$dispatch("263330863", new Object[]{this, str});
        }
        Pair pair = (Pair) this.f16867a.get(str);
        if (pair == null) {
            return null;
        }
        return (b) pair.second;
    }

    public abstract List g(List list, c cVar);

    @NonNull
    public abstract b<Video> h();

    public abstract List i(List list, c cVar);

    public abstract List<Video> j(@NonNull VideoData videodata, @NonNull List<VideoData> list, @NonNull b<Video> bVar);

    public final Object k(@NonNull Object obj, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383971710")) {
            return iSurgeon.surgeon$dispatch("-383971710", new Object[]{this, str, obj});
        }
        b<Video> bVarF = f(str);
        if (bVarF == null) {
            return null;
        }
        Video videoB = bVarF.b(obj);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1357320468")) {
            return iSurgeon2.surgeon$dispatch("1357320468", new Object[]{this, obj, videoB, bVarF});
        }
        if (!bVarF.contains(obj)) {
            return null;
        }
        if (!this.f16871e || videoB != null || bVarF.isEmpty()) {
            return videoB;
        }
        bVarF.c();
        bVarF.f(0);
        return bVarF.get(0);
    }

    public final Collection<Video> l(@NonNull String str, @NonNull List<VideoData> list) {
        b<Video> bVarH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104440273")) {
            return (Collection) iSurgeon.surgeon$dispatch("-2104440273", new Object[]{this, str, list});
        }
        HashMap map = this.f16867a;
        Pair pair = (Pair) map.get(str);
        List<VideoData> arrayList = pair != null ? (List) pair.first : new ArrayList<>();
        b<Video> bVar = pair != null ? (b) pair.second : null;
        if (list.size() > 1) {
            Collections.sort(list, this.f16869c);
        }
        if (!n(arrayList, list)) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "837000297")) {
            bVarH = (b) iSurgeon2.surgeon$dispatch("837000297", new Object[]{this, str, list, arrayList, bVar});
        } else {
            bVarH = h();
            for (int i10 = 0; i10 < list.size(); i10++) {
                VideoData videodata = list.get(i10);
                List listJ = (bVar == null || arrayList.isEmpty()) ? null : j(videodata, arrayList, bVar);
                if (listJ == null || listJ.isEmpty()) {
                    listJ = this.f16868b.c(videodata, str);
                }
                if (listJ != null && !listJ.isEmpty()) {
                    if (this.f16870d) {
                        Collections.reverse(listJ);
                    }
                    bVarH.g(i10, listJ);
                }
            }
        }
        map.put(str, new Pair(list, bVarH));
        bVarH.reset();
        if (bVar == null) {
            bVarH.f(0);
            return null;
        }
        List<Video> listPeek = bVar.peek();
        if (listPeek.isEmpty() && !bVar.isEmpty()) {
            bVarH.f(Math.max(0, bVarH.indexOf(bVar.get(bVar.size() - 1)) + 1));
            Iterator<Video> it = bVar.e().iterator();
            while (it.hasNext()) {
                bVarH.a(it.next());
            }
        }
        Iterator<Video> it2 = listPeek.iterator();
        while (it2.hasNext()) {
            bVarH.f(Math.max(0, bVarH.indexOf(it2.next())));
        }
        if (listPeek.isEmpty()) {
            bVarH.f(0);
        }
        return bVar.h();
    }

    public final Collection<String> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "472210363") ? (Collection) iSurgeon.surgeon$dispatch("472210363", new Object[]{this}) : this.f16868b.d();
    }

    public abstract boolean n(@NonNull List<VideoData> list, @NonNull List<VideoData> list2);
}
