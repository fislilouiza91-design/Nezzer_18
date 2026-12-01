package k90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.floors.rcmd.RcmdProvider;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.y;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @Nullable
    public final lt.d a(@NotNull IDMComponent iDMComponent, @Nullable String str) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937430354")) {
            return (lt.d) iSurgeon.surgeon$dispatch("-937430354", new Object[]{this, str, iDMComponent});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1561753557")) {
            aVar = (a) iSurgeon2.surgeon$dispatch("-1561753557", new Object[]{this, str});
        } else if (str != null) {
            synchronized (this.a) {
                List list = (List) this.a.get(str);
                aVar = list != null ? (a) y.J(0, list) : null;
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.a(iDMComponent);
        }
        return null;
    }

    public final void b(@NotNull RcmdProvider.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677588968")) {
            iSurgeon.surgeon$dispatch("-1677588968", new Object[]{this, aVar});
            return;
        }
        synchronized (this.a) {
            try {
                for (String str : aVar.b()) {
                    LinkedHashMap linkedHashMap = this.a;
                    Object arrayList = linkedHashMap.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(str, arrayList);
                    }
                    ((List) arrayList).add(0, aVar);
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
