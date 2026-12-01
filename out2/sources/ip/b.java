package ip;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements mr.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // mr.a
    public final void loge(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "725116822")) {
            iSurgeon.surgeon$dispatch("725116822", new Object[]{this, str, str2});
            return;
        }
        RVLLevel rVLLevel = RVLLevel.Error;
        i.c(str);
        RVLLog.log(rVLLevel, str, str2);
    }

    @Override // mr.a
    public final void logi(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018497774")) {
            iSurgeon.surgeon$dispatch("-2018497774", new Object[]{this, str, str2});
            return;
        }
        RVLLevel rVLLevel = RVLLevel.Info;
        i.c(str);
        RVLLog.log(rVLLevel, str, str2);
    }
}
