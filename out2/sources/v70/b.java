package v70;

import android.content.Context;
import android.widget.Toast;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@NotNull String str, @Nullable AHERuntimeContext aHERuntimeContext) {
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255576357")) {
            iSurgeon.surgeon$dispatch("-1255576357", new Object[]{aHERuntimeContext, str});
            return;
        }
        i.f(str, "message");
        if (str.length() == 0) {
            return;
        }
        Context context = (aHERuntimeContext == null || (aHERootViewT = aHERuntimeContext.T()) == null) ? null : aHERootViewT.getContext();
        if (context == null) {
            return;
        }
        Toast.makeText(context, str, 0).show();
    }
}
