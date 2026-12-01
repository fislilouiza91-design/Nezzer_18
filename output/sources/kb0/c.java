package kb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, i> f57643a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57644b;

    public c(String str) {
        this.f57644b = str;
    }

    public final HashMap<String, i> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "855640102") ? (HashMap) iSurgeon.surgeon$dispatch("855640102", new Object[]{this}) : this.f57643a;
    }

    public final void b(String str, String str2, ArrayList arrayList, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164780708")) {
            iSurgeon.surgeon$dispatch("-164780708", new Object[]{this, str, str2, arrayList, Boolean.valueOf(z12)});
            return;
        }
        HashMap<String, i> map = this.f57643a;
        if (map.get(str) != null) {
            map.get(str).d(str2, arrayList, z12);
        }
    }

    public final void c(int i12, String str, String str2, String str3, Map map, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037163220")) {
            iSurgeon.surgeon$dispatch("-1037163220", new Object[]{this, str, str2, str3, Integer.valueOf(i12), map, Boolean.valueOf(z12)});
            return;
        }
        HashMap<String, i> map2 = this.f57643a;
        if (map2.get(str) != null) {
            map2.get(str).b(i12, str3, map, z12);
            return;
        }
        i iVar = new i();
        iVar.g(str2);
        iVar.b(i12, str3, map, z12);
        map2.put(str, iVar);
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832346310")) {
            iSurgeon.surgeon$dispatch("1832346310", new Object[]{this, str});
            return;
        }
        HashMap<String, i> map = this.f57643a;
        for (String str2 : map.keySet()) {
            map.get(str2).e(str, this.f57644b, str2, null);
        }
    }

    public final void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011288584")) {
            iSurgeon.surgeon$dispatch("-2011288584", new Object[]{this, str, str2});
            return;
        }
        i iVar = new i();
        iVar.g(str2);
        this.f57643a.put(str, iVar);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759839287")) {
            iSurgeon.surgeon$dispatch("-759839287", new Object[]{this});
            return;
        }
        Iterator<i> it = this.f57643a.values().iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }
}
