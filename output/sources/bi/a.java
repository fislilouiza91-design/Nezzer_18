package bi;

import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.m;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5945a = new HashMap();

    public static a a(@Nullable Object obj) {
        a aVar = new a();
        if (!m.a("scene") && obj != null) {
            aVar.f5945a.put("scene", obj);
        }
        return aVar;
    }

    public final void b(@Nullable String str, @Nullable Object obj) {
        if (m.a(str) || obj == null) {
            return;
        }
        this.f5945a.put(str, obj);
    }
}
