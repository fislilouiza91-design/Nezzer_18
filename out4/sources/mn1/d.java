package mn1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements a.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ a a;

    public d(a aVar) {
        this.a = aVar;
    }

    @Override // mn1.a.g
    public final void a(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447899373")) {
            iSurgeon.surgeon$dispatch("447899373", new Object[]{this, exc});
            return;
        }
        this.a.e();
        MessageLog.d("AHEMsgCardTemplateManager", "Orange Config list download fail: " + exc.getMessage());
    }

    @Override // mn1.a.g
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979879459")) {
            iSurgeon.surgeon$dispatch("-1979879459", new Object[]{this});
        } else {
            this.a.e();
            MessageLog.d("AHEMsgCardTemplateManager", "Orange Config list download cancel, the template list in memory is already up to date");
        }
    }

    @Override // mn1.a.g
    public final void c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608354347")) {
            iSurgeon.surgeon$dispatch("-1608354347", new Object[]{this, map});
        } else {
            this.a.f(map);
            MessageLog.d("AHEMsgCardTemplateManager", "Orange Config list download success");
        }
    }
}
