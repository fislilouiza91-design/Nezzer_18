package tg1;

import com.facebook.appevents.internal.i;
import com.facebook.appevents.ml.ModelManager;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements i.a {
    public final /* synthetic */ ModelManager.a a;
    public final /* synthetic */ b b;

    public /* synthetic */ d(ModelManager.a aVar, b bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    @Override // com.facebook.appevents.internal.i.a
    public final void a(File file) {
        ModelManager.a aVar = this.a;
        kotlin.jvm.internal.i.f(aVar, "$slave");
        kotlin.jvm.internal.i.f(file, MonitorCacheEvent.CACHE_FILE);
        aVar.g = this.b;
        aVar.f = file;
        Runnable runnable = aVar.h;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }
}
