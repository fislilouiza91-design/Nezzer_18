package ye;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.cache.preFetch.PainterUrl;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import ef1.f;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ModelLoader<d, InputStream> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f17306c = Log.isLoggable("Painter", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f17308b = new ArrayList();

    public static class a implements ModelLoaderFactory<d, InputStream> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f17309a;

        public final ModelLoader<d, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2097723266") ? (ModelLoader) iSurgeon.surgeon$dispatch("-2097723266", new Object[]{this, multiModelLoaderFactory}) : new c(this.f17309a);
        }

        public final void teardown() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "160662183")) {
                iSurgeon.surgeon$dispatch("160662183", new Object[]{this});
            }
        }
    }

    public c(Context context) {
        this.f17307a = context;
    }

    @Nullable
    public final ModelLoader.LoadData buildLoadData(Object obj, int i10, int i11, f fVar) {
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463988275")) {
            return (ModelLoader.LoadData) iSurgeon.surgeon$dispatch("-463988275", new Object[]{this, dVar, Integer.valueOf(i10), Integer.valueOf(i11), fVar});
        }
        if (ph0.c.c && Process.getThreadPriority(0) != 0) {
            Process.setThreadPriority(0);
        }
        PainterUrl painterUrl = new PainterUrl(dVar.f17310a.f13188n, com.alibaba.fastjson.serializer.b.c(dVar.f17312c, CodeInputView.EMPTY_TEXT, new StringBuilder()));
        if (f17306c) {
            painterUrl.toStringUrl();
        }
        return new ModelLoader.LoadData(painterUrl, this.f17308b, new b(painterUrl, dVar, this.f17307a));
    }

    public final boolean handles(Object obj) {
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115583124")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1115583124", new Object[]{this, dVar})).booleanValue();
        }
        return true;
    }
}
