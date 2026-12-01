package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements xw1.b.c {
    public static final a a = new a();

    @Override // xw1.b.c
    public final Iterable a(Object obj) {
        int i = DescriptorUtilsKt.a;
        Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.a> collectionK = ((f1) obj).k();
        ArrayList arrayList = new ArrayList(s.m(collectionK));
        Iterator<T> it = collectionK.iterator();
        while (it.hasNext()) {
            arrayList.add(((f1) it.next()).z0());
        }
        return arrayList;
    }
}
