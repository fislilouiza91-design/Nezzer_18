package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public final /* synthetic */ e<Object, Object> a;
    public final /* synthetic */ HashMap<y, List<Object>> b;
    public final /* synthetic */ v c;

    public final class a extends b {
        public a(y yVar) {
            super(yVar);
        }

        public final j c(int i, kotlin.reflect.jvm.internal.impl.name.b bVar, vv1.b bVar2) {
            y yVar = new y(this.a.a + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + i);
            d dVar = d.this;
            List<Object> arrayList = dVar.b.get(yVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                dVar.b.put(yVar, arrayList);
            }
            return dVar.a.q(bVar, bVar2, arrayList);
        }
    }

    public class b implements v.c {
        public final y a;
        public final ArrayList<Object> b = new ArrayList<>();

        public b(y yVar) {
            this.a = yVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.c
        public final void a() {
            ArrayList<Object> arrayList = this.b;
            if (arrayList.isEmpty()) {
                return;
            }
            d.this.b.put(this.a, arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.c
        public final v.a b(kotlin.reflect.jvm.internal.impl.name.b bVar, vv1.b bVar2) {
            return d.this.a.q(bVar, bVar2, this.b);
        }
    }

    public d(e eVar, HashMap map, v vVar, HashMap map2) {
        this.a = eVar;
        this.b = map;
        this.c = vVar;
    }

    public final a a(kotlin.reflect.jvm.internal.impl.name.f name, String str) {
        kotlin.jvm.internal.i.f(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        return new a(new y(strB.concat(str)));
    }
}
