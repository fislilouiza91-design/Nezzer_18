package lk;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.core.view.g2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f14625a = new e();

    public final void a(@NotNull com.alibaba.global.payment.ui.edge.b bVar, @NotNull com.alibaba.global.payment.ui.edge.b bVar2, @NotNull Window window, @NotNull View view, boolean z10, boolean z11) {
        g2.e bVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220182258")) {
            iSurgeon.surgeon$dispatch("1220182258", new Object[]{this, bVar, bVar2, window, view, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        window.setStatusBarColor(bVar.d(z10));
        window.setNavigationBarColor(bVar2.d(z11));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            bVar3 = new g2.d(window);
        } else if (i10 >= 26) {
            bVar3 = new g2.c(window, view);
        } else {
            bVar3 = i10 >= 23 ? new g2.b(window, view) : new g2.a(window, view);
        }
        bVar3.b(!z10);
        bVar3.a(!z11);
    }
}
