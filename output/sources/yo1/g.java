package yo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f74756a;

    @Override // yo1.c
    public final boolean a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588934616")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("588934616", new Object[]{this, message})).booleanValue();
        }
        long j12 = this.f74756a;
        return j12 <= 0 || message.getSendTime() <= 0 || TimeStamp.getCurrentTimeStamp() - message.getSendTime() <= j12;
    }
}
