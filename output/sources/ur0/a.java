package ur0;

import com.aliexpress.module.launcher.perf.CpuPerfUtil;
import java.io.File;
import java.util.Comparator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ConcurrentHashMap concurrentHashMap = CpuPerfUtil.f32226d;
        return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
    }
}
