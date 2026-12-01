package el1;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public final List<com.google.firebase.components.a<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (com.google.firebase.components.a<?> aVar : componentRegistrar.getComponents()) {
            String str = aVar.f46356a;
            if (str != null) {
                a aVar2 = new a(str, aVar);
                aVar = new com.google.firebase.components.a<>(str, aVar.f46357b, aVar.f46358c, aVar.f46359d, aVar.f46360e, aVar2, aVar.f46362g);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }
}
