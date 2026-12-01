package zu;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final List<String> b = r.g(new String[]{"weex", "weex_js_service_cache_dir", "weex_modules_cache", "weex_qjs_bin_cache", "weexcache"});

    @Override // zu.a
    public final void a(@NotNull Context context) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286892274")) {
            iSurgeon.surgeon$dispatch("-286892274", new Object[]{this, context});
            return;
        }
        File cacheDir = context.getCacheDir();
        if (cacheDir == null || (fileArrListFiles = cacheDir.listFiles()) == null) {
            return;
        }
        ArrayList<File> arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (b.contains(file.getName())) {
                arrayList.add(file);
            }
        }
        for (File file2 : arrayList) {
            i.e(file2, "it");
            com.aliexpress.android.aeflash.utils.c.b(null, file2);
        }
    }
}
