package lu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.y;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Object a = new Object();

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a(@NotNull String str, @Nullable Map<String, ? extends Object> map) {
        List listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503568407")) {
            iSurgeon.surgeon$dispatch("1503568407", new Object[]{this, str, map});
            return;
        }
        synchronized (this.a) {
            List list = (List) this.b.get(str);
            if (list == null || (listI0 = y.i0(list)) == null) {
                return;
            }
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                ((l) it.next()).invoke(map);
            }
        }
    }

    public final void b(@NotNull String str, @NotNull l<? super Map<String, ? extends Object>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694522415")) {
            iSurgeon.surgeon$dispatch("-1694522415", new Object[]{this, str, lVar});
            return;
        }
        synchronized (this.a) {
            try {
                LinkedHashMap linkedHashMap = this.b;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
