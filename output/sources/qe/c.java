package qe;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f66401b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f66402a = new HashMap();

    public static c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "769678843") ? (c) iSurgeon.surgeon$dispatch("769678843", new Object[0]) : f66401b;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029346700")) {
            iSurgeon.surgeon$dispatch("-1029346700", new Object[]{this});
        } else {
            this.f66402a.clear();
        }
    }

    public final Drawable b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2046043910") ? (Drawable) iSurgeon.surgeon$dispatch("2046043910", new Object[]{this, str}) : (Drawable) this.f66402a.get(str);
    }

    public final void d(String str, Drawable drawable) throws NullPointerException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752773823")) {
            iSurgeon.surgeon$dispatch("752773823", new Object[]{this, str, drawable});
        } else {
            if (drawable == null) {
                throw new NullPointerException("bitmap can't be null");
            }
            this.f66402a.put(str, drawable);
        }
    }
}
