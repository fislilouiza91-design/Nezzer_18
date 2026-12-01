package p90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final lt.d a(@Nullable JSONObject jSONObject, @Nullable List list) {
        lt.d dVar;
        List list2;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439410914")) {
            return (lt.d) iSurgeon.surgeon$dispatch("1439410914", new Object[]{this, list, jSONObject});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "655535413")) {
            dVar = (lt.d) iSurgeon2.surgeon$dispatch("655535413", new Object[]{this, list});
        } else if (list == null || (list2 = (List) y.I(list)) == null) {
            dVar = null;
        } else {
            Iterator it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!w.u(((lt.d) next).getFloorName(), "tracking_list", false));
            dVar = (lt.d) next;
        }
        if (dVar == null) {
            return null;
        }
        dVar.getData().writeBackData(jSONObject, false);
        return dVar;
    }
}
