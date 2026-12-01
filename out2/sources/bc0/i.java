package bc0;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();
    public static final boolean b;

    static {
        y51.c cVarB;
        IAppConfig iAppConfigA;
        boolean z = true;
        if (!Log.isLoggable("enableDXLog", 2) && ((cVarB = y51.c.b()) == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug())) {
            z = false;
        }
        b = z;
    }

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "289411816")) {
            iSurgeon.surgeon$dispatch("289411816", new Object[]{this, "AEDXEventHandler", aVar});
        } else if (b) {
            System.out.println((Object) ("AEDXEventHandler : " + ((String) aVar.invoke())));
        }
    }
}
