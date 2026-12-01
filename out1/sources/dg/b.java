package dg;

import com.alibaba.aliexpresshd.push.pojo.EdmDialogInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends va0.a<EdmDialogInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super(cg.a.f4723d);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "188383676")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("188383676", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304610290")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("304610290", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
