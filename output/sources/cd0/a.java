package cd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.taobao.application.common.Apm;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Apm.OnApmEventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f6649a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f6650b;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1363123667") ? ((Integer) iSurgeon.surgeon$dispatch("1363123667", new Object[]{this})).intValue() : f6650b;
    }

    @Override // com.taobao.application.common.IApmEventListener
    public final void onEvent(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51166064")) {
            iSurgeon.surgeon$dispatch("-51166064", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 == 1) {
            f6650b = -1;
            l.a("AEApmEventListener", kotlin.jvm.internal.i.l(-1, "FOREGROUND_2_BACKGROUND, currentState: "), new Object[0]);
        } else {
            if (i12 != 2) {
                return;
            }
            f6650b = 1;
            l.a("AEApmEventListener", kotlin.jvm.internal.i.l(1, "BACKGROUND_2_FOREGROUND, currentState: "), new Object[0]);
        }
    }
}
