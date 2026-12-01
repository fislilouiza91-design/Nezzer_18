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
    public final HashMap<String, i> a = new HashMap<>();
    public final String b;

    public c(String str) {
        this.b = str;
    }

    public final HashMap<String, i> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "855640102") ? (HashMap) iSurgeon.surgeon$dispatch("855640102", new Object[]{this}) : this.a;
    }

    public final void b(String str, String str2, ArrayList arrayList, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164780708")) {
            iSurgeon.surgeon$dispatch("-164780708", new Object[]{this, str, str2, arrayList, Boolean.valueOf(z)});
            return;
        }
        HashMap<String, i> map = this.a;
        if (map.get(str) != null) {
            map.get(str).d(str2, arrayList, z);
        }
    }

    public final void c(int i, String str, String str2, String str3, Map map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037163220")) {
            iSurgeon.surgeon$dispatch("-1037163220", new Object[]{this, str, str2, str3, Integer.valueOf(i), map, Boolean.valueOf(z)});
            return;
        }
        HashMap<String, i> map2 = this.a;
        if (map2.get(str) != null) {
            map2.get(str).b(i, str3, map, z);
            return;
        }
        i iVar = new i();
        iVar.g(str2);
        iVar.b(i, str3, map, z);
        map2.put(str, iVar);
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832346310")) {
            iSurgeon.surgeon$dispatch("1832346310", new Object[]{this, str});
            return;
        }
        HashMap<String, i> map = this.a;
        for (String str2 : map.keySet()) {
            map.get(str2).e(str, this.b, str2, null);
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
        this.a.put(str, iVar);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759839287")) {
            iSurgeon.surgeon$dispatch("-759839287", new Object[]{this});
            return;
        }
        Iterator<i> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }
}
