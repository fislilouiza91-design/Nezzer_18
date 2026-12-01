package uh;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Boolean f70678a;

    public static ArrayList a(int i12, List list) {
        List listSubList;
        ArrayList arrayList = new ArrayList();
        int size = list.size() % i12;
        int size2 = list.size() / i12;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            if (size > 0) {
                listSubList = list.subList((i14 * size2) + i13, ((i14 + 1) * size2) + i13 + 1);
                size--;
                i13++;
            } else {
                listSubList = list.subList((i14 * size2) + i13, ((i14 + 1) * size2) + i13);
            }
            arrayList.add(listSubList);
        }
        return arrayList;
    }

    public static boolean b() {
        if (f70678a != null) {
            return f70678a.booleanValue();
        }
        try {
            f70678a = Boolean.valueOf((f.f70680h.getApplicationInfo().flags & 2) != 0);
        } catch (Exception unused) {
            f70678a = Boolean.FALSE;
        }
        return f70678a.booleanValue();
    }

    @Nullable
    public static String c(Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            sb2.append(obj);
        }
        return sb2.toString();
    }
}
