package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z1 extends b2 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // com.google.android.gms.internal.auth.b2
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) s3.d(obj, j);
        if (list instanceof y1) {
            objUnmodifiableList = ((y1) list).zze();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof s2) && (list instanceof v1)) {
                v1 v1Var = (v1) list;
                if (v1Var.zzc()) {
                    v1Var.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        s3.j(j, obj, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.auth.b2
    public final void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listZzd;
        List list3 = (List) s3.d(obj2, j);
        int size = list3.size();
        List list4 = (List) s3.d(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof y1) {
                listZzd = new x1(size);
            } else {
                listZzd = ((list4 instanceof s2) && (list4 instanceof v1)) ? ((v1) list4).zzd(size) : new ArrayList(size);
            }
            s3.j(j, obj, listZzd);
            list2 = listZzd;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                s3.j(j, obj, arrayList);
                list = arrayList;
            } else if (list4 instanceof n3) {
                x1 x1Var = new x1(list4.size() + size);
                x1Var.addAll(x1Var.b.size(), (n3) list4);
                s3.j(j, obj, x1Var);
                list = x1Var;
            } else if ((list4 instanceof s2) && (list4 instanceof v1)) {
                v1 v1Var = (v1) list4;
                if (!v1Var.zzc()) {
                    list2 = list4;
                    list2 = list4;
                    list2 = list4;
                    v1 v1VarZzd = v1Var.zzd(list4.size() + size);
                    s3.j(j, obj, v1VarZzd);
                    list2 = v1VarZzd;
                }
            }
            list2 = list;
        }
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        s3.j(j, obj, list3);
    }
}
