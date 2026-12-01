package di0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final View a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877890150")) {
            return (View) iSurgeon.surgeon$dispatch("1877890150", new Object[]{null});
        }
        i.f(null, "<this>");
        throw null;
    }
}
