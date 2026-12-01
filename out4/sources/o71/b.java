package o71;

import aj1.j;
import androidx.appcompat.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637739810")) {
            iSurgeon.surgeon$dispatch("-1637739810", new Object[]{str, str2});
            return;
        }
        HashMap mapB = k.b("methodName", str);
        if (str2 == null) {
            str2 = "";
        }
        mapB.put("msg", str2);
        j.d("AEGTrafficEventReporter", str, mapB);
    }
}
