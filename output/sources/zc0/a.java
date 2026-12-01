package zc0;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TxVideoPlayerControllerView f75307a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TxVideoPlayerControllerView txVideoPlayerControllerView) {
        super(8000L, 8000L);
        this.f75307a = txVideoPlayerControllerView;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35903736")) {
            iSurgeon.surgeon$dispatch("35903736", new Object[]{this});
        } else {
            this.f75307a.d(false);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961732266")) {
            iSurgeon.surgeon$dispatch("-1961732266", new Object[]{this, Long.valueOf(j12)});
        }
    }
}
