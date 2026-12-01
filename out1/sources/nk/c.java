package nk;

import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull c cVar, @Nullable String str, @Nullable NavToolbarData navToolbarData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "470157089")) {
                iSurgeon.surgeon$dispatch("470157089", new Object[]{cVar, str, navToolbarData});
            }
        }
    }

    boolean isCloseIconEnable();

    void setBackIcon(boolean z10, @Nullable kv1.a<Boolean> aVar);

    void setBarTitle(@Nullable String str, @Nullable NavToolbarData navToolbarData);

    void setCloseIcon(boolean z10, @Nullable kv1.a<Boolean> aVar);

    void setImgTitle(@Nullable String str, @Nullable NavToolbarData navToolbarData);
}
