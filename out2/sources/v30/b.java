package v30;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.android.search.core.pop.feedback.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActionBean;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final HashMap<String, a> b;

    static {
        HashMap<String, a> map = new HashMap<>();
        b = map;
        map.put("toast", new d());
        map.put("notification", new c());
    }

    public static void a(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-923713018")) {
            iSurgeon.surgeon$dispatch("-923713018", new Object[]{list});
            return;
        }
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActionBean actionBean = (ActionBean) it.next();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "621802352")) {
                iSurgeon2.surgeon$dispatch("621802352", new Object[]{a, actionBean});
            } else {
                a aVar = b.get(actionBean.actionType);
                if (aVar != null) {
                    aVar.a(actionBean);
                }
            }
        }
    }

    public final void b(@Nullable List<? extends ActionBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11502153")) {
            iSurgeon.surgeon$dispatch("-11502153", new Object[]{this, list});
        } else {
            new Handler(Looper.getMainLooper()).post(new h(list, 4));
        }
    }
}
