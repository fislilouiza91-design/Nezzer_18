package y5;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e<VideoData, Video> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final j f17098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final i f17099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f17100c;

    public e(@NonNull j jVar, @NonNull i iVar) {
        this.f17098a = jVar;
        this.f17099b = iVar;
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041795823")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2041795823", new Object[0])).booleanValue();
        }
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public final void a(@NonNull String str, @NonNull w5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369833419")) {
            iSurgeon.surgeon$dispatch("-1369833419", new Object[]{this, cVar, str});
            return;
        }
        try {
            if (!f()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1824741237")) {
                    iSurgeon2.surgeon$dispatch("1824741237", new Object[]{this, cVar, str});
                    return;
                } else {
                    e().post(new c(this, cVar, str));
                    return;
                }
            }
            Collection collectionA = this.f17098a.a(str, cVar);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "746710889")) {
                iSurgeon3.surgeon$dispatch("746710889", new Object[]{this, collectionA, str});
            } else {
                h(collectionA, str, true);
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public final void b(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726752021")) {
            iSurgeon.surgeon$dispatch("1726752021", new Object[]{this, str});
            return;
        }
        try {
            if (f()) {
                Iterator<z5.a> it = this.f17098a.b(str).iterator();
                while (it.hasNext()) {
                    this.f17099b.c(this, it.next(), str);
                }
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-715084810")) {
                    iSurgeon2.surgeon$dispatch("-715084810", new Object[]{this, str});
                } else {
                    e().post(new b(this, str));
                }
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public final void c(@NonNull String str, @NonNull w5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800347322")) {
            iSurgeon.surgeon$dispatch("-1800347322", new Object[]{this, cVar, str});
        } else {
            d(cVar, str, true);
        }
    }

    public final void d(@NonNull w5.c cVar, @NonNull String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23853646")) {
            iSurgeon.surgeon$dispatch("23853646", new Object[]{this, cVar, str, Boolean.valueOf(z10)});
            return;
        }
        try {
            if (f()) {
                h(this.f17098a.e(str, cVar), str, z10);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1394227334")) {
                iSurgeon2.surgeon$dispatch("1394227334", new Object[]{this, cVar, str});
            } else {
                e().post(new d(this, cVar, str));
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public final Handler e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150773127")) {
            return (Handler) iSurgeon.surgeon$dispatch("150773127", new Object[]{this});
        }
        if (this.f17100c == null) {
            this.f17100c = new Handler(Looper.getMainLooper());
        }
        return this.f17100c;
    }

    public final Collection<String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1372209556") ? (Collection) iSurgeon.surgeon$dispatch("1372209556", new Object[]{this}) : this.f17098a.m();
    }

    public final void h(Collection<Video> collection, String str, boolean z10) {
        List<z5.a> listD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673246859")) {
            iSurgeon.surgeon$dispatch("1673246859", new Object[]{this, collection, str, Boolean.valueOf(z10)});
            return;
        }
        j jVar = this.f17098a;
        i iVar = this.f17099b;
        if (collection != null) {
            for (Video video : collection) {
                if (iVar.a(video) && !jVar.c(video, str)) {
                    iVar.c(this, video, str);
                }
            }
        }
        if (z10 && (listD = jVar.d(str)) != null) {
            Iterator<z5.a> it = listD.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                iVar.b(this, next, str);
                while (iVar.d() > 0 && (next = jVar.k(next, str)) != null && !iVar.a(next)) {
                    iVar.b(this, next, str);
                }
            }
        }
    }
}
