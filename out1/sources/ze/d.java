package ze;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements gf1.a.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public gf1.a f17449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f17451c = new a();

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final File a(Context context, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1498818711")) {
                return (File) iSurgeon.surgeon$dispatch("1498818711", new Object[]{this, context, str});
            }
            File cacheDir = context.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return new File(cacheDir, str);
        }
    }

    public d(Context context) {
        this.f17450b = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102676783")) {
            iSurgeon.surgeon$dispatch("2102676783", new Object[]{this});
        } else if (this.f17449a == null) {
            this.f17449a = a(true);
        }
    }

    public final gf1.a a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507894687")) {
            return (gf1.a) iSurgeon.surgeon$dispatch("507894687", new Object[]{this, Boolean.valueOf(z10)});
        }
        a aVar = this.f17451c;
        Context context = this.f17450b;
        return b.c(new c(aVar.a(context, "image_manager_disk_cache"), ph0.c.a().longValue()), new c(aVar.a(context, "image_manager_disk_cache_sub"), ph0.c.f), new c(aVar.a(context, "image_manager_disk_cache_gif"), ph0.c.e().longValue()), z10);
    }

    public final gf1.a build() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133683982")) {
            return (gf1.a) iSurgeon.surgeon$dispatch("2133683982", new Object[]{this});
        }
        if (this.f17449a == null) {
            this.f17449a = a(false);
        }
        return this.f17449a;
    }
}
