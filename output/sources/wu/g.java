package wu;

import android.graphics.Color;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final int a(int i12, @Nullable String str) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749289516")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1749289516", new Object[]{str, Integer.valueOf(i12)})).intValue();
        }
        try {
            objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        Integer num = (Integer) objM197constructorimpl;
        return num != null ? num.intValue() : i12;
    }
}
