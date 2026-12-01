package yo1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // yo1.c
    public final boolean a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524951840") ? ((Boolean) iSurgeon.surgeon$dispatch("524951840", new Object[]{this, message})).booleanValue() : !message.isCMD();
    }
}
