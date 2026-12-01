package f70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lf70/a;", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935768805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1935768805", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Nullable
    public final Class<?> getResultType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1410587470") ? (Class) iSurgeon.surgeon$dispatch("-1410587470", new Object[]{this}) : String.class;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067373235")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1067373235", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
