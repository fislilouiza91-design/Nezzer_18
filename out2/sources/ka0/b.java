package ka0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lka0/b;", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "library_release"}, k = 1, mv = {1, 4, 0})
public final class b extends va0.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809893951")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("809893951", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
