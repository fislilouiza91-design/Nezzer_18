package n5;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // n5.f
    public final Object a(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226556518")) {
            return iSurgeon.surgeon$dispatch("-1226556518", new Object[]{this, obj});
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            return JSON.parseObject((String) obj);
        } catch (Exception unused) {
            return null;
        }
    }
}
