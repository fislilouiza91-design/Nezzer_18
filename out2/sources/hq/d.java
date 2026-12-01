package hq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String g;

    @Override // hq.a
    public final void e() {
        Object obj;
        String str = this.g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200942824")) {
            iSurgeon.surgeon$dispatch("1200942824", new Object[]{this});
            return;
        }
        try {
            com.aliexpress.adc.utils.d.w("[NonComboResourceTask]: start download: " + str);
            String strH = or.c.h(6, str, null);
            if (strH == null || strH.length() == 0) {
                com.aliexpress.adc.utils.d.w("[NonComboResourceTask]: downLoad fail: " + str);
                d();
            } else {
                com.aliexpress.adc.utils.d.w("[NonComboResourceTask]: download success: " + str);
                h(str, strH);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("UPRManager", String.valueOf(th2), new Object[0]);
        }
    }
}
