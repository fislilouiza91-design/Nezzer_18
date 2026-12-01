package dp0;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull Context context, @Nullable String str, @Nullable Integer num, @Nullable Bundle bundle, @Nullable Integer num2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301171482")) {
            iSurgeon.surgeon$dispatch("-301171482", new Object[]{this, context, str, num, bundle, num2});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        Nav navC = (num == null || !(context instanceof Activity)) ? Nav.d(context).C(bundle) : Nav.d(context).C(bundle).c(num.intValue());
        if (num2 != null) {
            navC.D(num2.intValue());
        } else {
            navC.z(str);
        }
    }
}
