package y6;

import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17120a = new ArrayList();

    public final void a(Path path) {
        ArrayList arrayList = this.f17120a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s sVar = (s) arrayList.get(size);
            PathMeasure pathMeasure = d7.i.f12838a;
            if (sVar != null && !sVar.f17231a) {
                d7.i.a(path, ((z6.c) sVar.f17234d).k() / 100.0f, ((z6.c) sVar.f17235e).k() / 100.0f, ((z6.c) sVar.f17236f).k() / 360.0f);
            }
        }
    }
}
