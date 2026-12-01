package lp;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements qr.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    @Override // qr.b
    @NotNull
    public final qr.a a(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047202182")) {
            return (qr.a) iSurgeon.surgeon$dispatch("-1047202182", new Object[]{this, str});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        Uri uri = Uri.parse(str);
        i.e(uri, "parse(url)");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1248018401")) {
            return (qr.a) iSurgeon2.surgeon$dispatch("1248018401", new Object[]{this, uri});
        }
        a.C0159a c0159a = a.b;
        String strA = c0159a.a(uri);
        if (this.a.containsKey(strA)) {
            obj = this.a.get(strA);
        } else {
            synchronized (b.class) {
                try {
                    if (this.a.containsKey(strA)) {
                        obj = this.a.get(strA);
                        l lVar = l.a;
                    } else {
                        a aVar = new a();
                        AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(c0159a.a(uri));
                        if (aVFSCacheCacheForModule != null) {
                            aVar.a = aVFSCacheCacheForModule.getSQLiteCache();
                        }
                        this.a.put(strA, aVar);
                        obj = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        i.c(obj);
        return (qr.a) obj;
    }
}
