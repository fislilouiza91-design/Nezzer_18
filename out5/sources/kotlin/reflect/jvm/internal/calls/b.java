package kotlin.reflect.jvm.internal.calls;

import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.Map;
import kotlin.collections.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.a {
    public final Class a;
    public final Map b;

    public b(Class cls, Map map) {
        this.a = cls;
        this.b = map;
    }

    @Override // kv1.a
    public final Object invoke() {
        StringBuilder sb = new StringBuilder();
        sb.append(OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
        sb.append(this.a.getCanonicalName());
        y.M(this.b.entrySet(), sb, ", ", "(", ")", c.a, 48);
        return sb.toString();
    }
}
