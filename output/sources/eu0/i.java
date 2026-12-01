package eu0;

import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423028729")) {
            iSurgeon.surgeon$dispatch("-1423028729", new Object[]{str, exc});
            return;
        }
        HashMap map = new HashMap();
        q.d(exc, new StringBuilder(), "", map, "errorMsg");
        aj1.j.g(str, map);
    }

    public static void b(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919121034")) {
            iSurgeon.surgeon$dispatch("-919121034", new Object[]{str, th2});
            return;
        }
        HashMap map = new HashMap();
        androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
        aj1.j.g(str, map);
    }
}
