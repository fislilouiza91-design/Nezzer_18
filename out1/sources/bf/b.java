package bf;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.DataSource;
import sf1.c;
import sf1.e;
import sf1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a extends c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4540a;

        public a(int i10) {
            this.f4540a = i10;
        }

        public final c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "992885110") ? (c) iSurgeon.surgeon$dispatch("992885110", new Object[]{this}) : new b(this.f4540a);
        }
    }

    public final f<Drawable> a(DataSource dataSource, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59469166")) {
            return (f) iSurgeon.surgeon$dispatch("-59469166", new Object[]{this, dataSource, Boolean.valueOf(z10)});
        }
        return dataSource == DataSource.REMOTE ? super.a(dataSource, z10) : e.a;
    }
}
