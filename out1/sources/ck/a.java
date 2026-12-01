package ck;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gk.c;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap<String, c> f4742a;

    public final c a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519648287")) {
            return (c) iSurgeon.surgeon$dispatch("-1519648287", new Object[]{this, str});
        }
        if (str != null && !str.startsWith("native$")) {
            str = "native$".concat(str);
        }
        return this.f4742a.get(str.toLowerCase());
    }

    public final void b(String str, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1260281376")) {
            iSurgeon.surgeon$dispatch("-1260281376", new Object[]{this, str, cVar});
        } else {
            this.f4742a.put(str.toLowerCase(), cVar);
        }
    }
}
