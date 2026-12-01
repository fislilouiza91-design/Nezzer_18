package oh1;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import javax.inject.Inject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    public final Context a;
    public final vh1.a b;
    public final vh1.a c;

    @Inject
    public h(Context context, @WallTime vh1.a aVar, @Monotonic vh1.a aVar2) {
        this.a = context;
        this.b = aVar;
        this.c = aVar2;
    }
}
