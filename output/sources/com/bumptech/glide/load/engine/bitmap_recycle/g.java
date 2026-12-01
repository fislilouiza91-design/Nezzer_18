package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f41532a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f41533b = new HashMap();

    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f41534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f41535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<K, V> f41536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a<K, V> f41537d;

        public a() {
            this(null);
        }

        public a(l lVar) {
            this.f41537d = this;
            this.f41536c = this;
            this.f41534a = lVar;
        }
    }

    @Nullable
    public final V a(K k12) {
        a aVar;
        HashMap map = this.f41533b;
        a aVar2 = (a) map.get(k12);
        if (aVar2 == null) {
            a aVar3 = new a(k12);
            map.put(k12, aVar3);
            aVar = aVar3;
        } else {
            k12.offer();
            aVar = aVar2;
        }
        a<K, V> aVar4 = aVar.f41537d;
        aVar4.f41536c = aVar.f41536c;
        aVar.f41536c.f41537d = aVar4;
        a<K, V> aVar5 = this.f41532a;
        aVar.f41537d = aVar5;
        a<K, V> aVar6 = aVar5.f41536c;
        aVar.f41536c = aVar6;
        aVar6.f41537d = aVar;
        aVar.f41537d.f41536c = aVar;
        ArrayList arrayList = aVar.f41535b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return (V) aVar.f41535b.remove(size - 1);
        }
        return null;
    }

    public final void b(K k12, V v12) {
        HashMap map = this.f41533b;
        a aVar = (a) map.get(k12);
        if (aVar == null) {
            aVar = new a(k12);
            aVar.f41536c = aVar;
            aVar.f41537d = aVar;
            a<K, V> aVar2 = this.f41532a;
            aVar.f41537d = aVar2.f41537d;
            aVar.f41536c = aVar2;
            aVar2.f41537d = aVar;
            aVar.f41537d.f41536c = aVar;
            map.put(k12, aVar);
        } else {
            k12.offer();
        }
        if (aVar.f41535b == null) {
            aVar.f41535b = new ArrayList();
        }
        aVar.f41535b.add(v12);
    }

    @Nullable
    public final V c() {
        a<K, V> aVar = this.f41532a;
        a aVar2 = aVar.f41537d;
        while (true) {
            V v12 = null;
            if (aVar2.equals(aVar)) {
                return null;
            }
            ArrayList arrayList = aVar2.f41535b;
            int size = arrayList != null ? arrayList.size() : 0;
            if (size > 0) {
                v12 = (V) aVar2.f41535b.remove(size - 1);
            }
            if (v12 != null) {
                return v12;
            }
            a<K, V> aVar3 = aVar2.f41537d;
            aVar3.f41536c = aVar2.f41536c;
            aVar2.f41536c.f41537d = aVar3;
            HashMap map = this.f41533b;
            l lVar = aVar2.f41534a;
            map.remove(lVar);
            lVar.offer();
            aVar2 = aVar2.f41537d;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f41532a;
        a aVar2 = aVar.f41536c;
        boolean z12 = false;
        while (!aVar2.equals(aVar)) {
            sb2.append('{');
            sb2.append(aVar2.f41534a);
            sb2.append(':');
            ArrayList arrayList = aVar2.f41535b;
            sb2.append(arrayList != null ? arrayList.size() : 0);
            sb2.append("}, ");
            aVar2 = aVar2.f41536c;
            z12 = true;
        }
        if (z12) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
