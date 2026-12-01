package ft;

import android.os.Handler;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends Handler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.os.Handler
    public final void handleMessage(@NotNull Message message) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628997135")) {
            iSurgeon.surgeon$dispatch("1628997135", new Object[]{this, message});
            return;
        }
        i.f(message, "msg");
        super.handleMessage(message);
        try {
            int i = message.arg1;
            if (i == 1 || i != 2) {
                lVar = l.a;
            } else {
                Object obj2 = message.obj;
                ArrayList arrayList = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
                if (arrayList == null) {
                    lVar = null;
                } else {
                    arrayList.clear();
                    lVar = l.a;
                }
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
