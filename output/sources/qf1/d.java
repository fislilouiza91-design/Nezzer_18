package qf1;

import androidx.annotation.NonNull;
import ef1.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66448a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f66449b = new HashMap();

    public static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f66450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f66451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g<T, R> f66452c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, g<T, R> gVar) {
            this.f66450a = cls;
            this.f66451b = cls2;
            this.f66452c = gVar;
        }
    }

    @NonNull
    public final synchronized List<a<?, ?>> a(@NonNull String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f66448a.contains(str)) {
                this.f66448a.add(str);
            }
            arrayList = (List) this.f66449b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f66449b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final synchronized ArrayList b(@NonNull Class cls, @NonNull Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f66448a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f66449b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if ((aVar.f66450a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f66451b)) && !arrayList.contains(aVar.f66451b)) {
                        arrayList.add(aVar.f66451b);
                    }
                }
            }
        }
        return arrayList;
    }
}
