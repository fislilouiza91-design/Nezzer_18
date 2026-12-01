package lk;

import android.view.Window;
import androidx.annotation.RequiresApi;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f14628a = new i();

    public final void a(@NotNull Window window) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023819037")) {
            iSurgeon.surgeon$dispatch("1023819037", new Object[]{this, window});
        } else {
            window.getAttributes().layoutInDisplayCutoutMode = 3;
        }
    }
}
