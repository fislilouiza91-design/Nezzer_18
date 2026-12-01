package aa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.taobao.accs.common.ThreadPoolExecutorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static volatile boolean a = false;

    public static void a(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133820015")) {
            iSurgeon.surgeon$dispatch("-133820015", new Object[]{aEApp});
        } else {
            ThreadPoolExecutorFactory.execute(new a(aEApp));
        }
    }
}
