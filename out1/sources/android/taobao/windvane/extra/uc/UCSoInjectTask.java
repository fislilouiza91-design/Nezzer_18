package android.taobao.windvane.extra.uc;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class UCSoInjectTask implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void init(Application application, HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203678857")) {
            iSurgeon.surgeon$dispatch("203678857", new Object[]{this, application, map});
        }
    }
}
