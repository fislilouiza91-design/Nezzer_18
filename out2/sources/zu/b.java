package zu;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @Override // zu.a
    public final void a(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967996926")) {
            iSurgeon.surgeon$dispatch("-967996926", new Object[]{this, context});
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("safeMode.json");
        arrayList.add("safeMode_fake.json");
        com.aliexpress.android.aeflash.utils.c.b(arrayList, new File(context.getApplicationInfo().dataDir));
    }
}
