package uz0;

import aj1.j;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545927937")) {
            iSurgeon.surgeon$dispatch("545927937", new Object[]{str, exc});
            return;
        }
        HashMap map = new HashMap();
        q.d(exc, new StringBuilder(), "", map, "errorMsg");
        j.g(str, map);
    }

    public static void b(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049835632")) {
            iSurgeon.surgeon$dispatch("1049835632", new Object[]{str, th2});
            return;
        }
        HashMap map = new HashMap();
        androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
        j.g(str, map);
    }
}
