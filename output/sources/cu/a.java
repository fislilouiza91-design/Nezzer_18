package cu;

import java.util.Collections;
import java.util.Map;
import xj1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    public d j() {
        xj1.b bVar = (xj1.b) this;
        Map map = bVar.f73136b;
        if (map == null) {
            throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        if (mapUnmodifiableMap == null) {
            throw new NullPointerException("Null splitInstallErrorCodeByModule");
        }
        bVar.f73136b = mapUnmodifiableMap;
        xj1.b bVar2 = (xj1.b) this;
        if (bVar2.f73136b != null) {
            return new d(bVar2.f73135a, bVar2.f73136b);
        }
        throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
    }
}
