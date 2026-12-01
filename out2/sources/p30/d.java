package p30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.config.model.HouyiTriggerInfo;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final d b = new d();
    public static ArrayList a = new ArrayList();

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774961021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1774961021", new Object[]{this, str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        synchronized (this) {
            if (a.isEmpty()) {
                return false;
            }
            for (HouyiTriggerInfo houyiTriggerInfo : a) {
                if (x.f(houyiTriggerInfo.getActivityUuid()) && str.equals(houyiTriggerInfo.getActivityUuid())) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void b(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801499666")) {
            iSurgeon.surgeon$dispatch("-801499666", new Object[]{this, arrayList});
            return;
        }
        synchronized (this) {
            if (arrayList != null) {
                try {
                    if (arrayList.isEmpty()) {
                        arrayList = new ArrayList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                arrayList = new ArrayList();
            }
            a = arrayList;
            l lVar = l.a;
        }
    }
}
