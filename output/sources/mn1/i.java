package mn1;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class i extends BaseMsgRunnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Handler f62063a;

    public i(@NonNull Handler handler) {
        this.f62063a = handler;
    }

    public final void a(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "370510469")) {
            iSurgeon.surgeon$dispatch("370510469", new Object[]{this, runnable});
        } else {
            this.f62063a.post(runnable);
        }
    }
}
