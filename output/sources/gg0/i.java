package gg0;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static <T> T a(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739815121")) {
            return (T) iSurgeon.surgeon$dispatch("1739815121", new Object[]{t7});
        }
        t7.getClass();
        return t7;
    }
}
