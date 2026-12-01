package zn0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f75588a = new e();

    public final void a(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684447293")) {
            iSurgeon.surgeon$dispatch("-1684447293", new Object[]{this, view});
        } else if (view != null) {
            if (com.aliexpress.service.utils.a.p(view.getContext())) {
                view.setRotation(180.0f);
            } else {
                view.setRotation(0.0f);
            }
        }
    }
}
