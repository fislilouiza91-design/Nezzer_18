package sk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static String a(@NotNull com.alibaba.global.verifysdk.base.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-581728289")) {
                return (String) iSurgeon.surgeon$dispatch("-581728289", new Object[]{aVar});
            }
            return null;
        }
    }

    @Nullable
    String getPage();

    @Nullable
    String getSPM_B();
}
