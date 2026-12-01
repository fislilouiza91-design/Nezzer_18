package hu1;

import com.uploader.export.UploaderGlobal;
import java.lang.reflect.Constructor;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {
    public static final ConcurrentHashMap<Integer, e> a = new ConcurrentHashMap<>();

    public static e a() throws RuntimeException {
        d dVar;
        ConcurrentHashMap<Integer, e> concurrentHashMap = a;
        e eVar = concurrentHashMap.get(0);
        if (eVar != null) {
            return eVar;
        }
        synchronized (i.class) {
            e eVar2 = concurrentHashMap.get(0);
            if (eVar2 != null) {
                return eVar2;
            }
            try {
                Constructor declaredConstructor = iu1.a.class.getDeclaredConstructor(Integer.TYPE);
                declaredConstructor.setAccessible(true);
                e eVar3 = (e) declaredConstructor.newInstance(0);
                concurrentHashMap.put(0, eVar3);
                if (!eVar3.isInitialized() && (dVar = UploaderGlobal.e.get(0)) != null) {
                    eVar3.a(UploaderGlobal.d(), dVar);
                }
                return eVar3;
            } catch (Throwable th) {
                throw new RuntimeException("<aus> UploaderCreator " + th.toString());
            }
        }
    }
}
