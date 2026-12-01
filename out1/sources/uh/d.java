package uh;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Boolean f16517a;

    public static ArrayList a(int i10, List list) {
        List listSubList;
        ArrayList arrayList = new ArrayList();
        int size = list.size() % i10;
        int size2 = list.size() / i10;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (size > 0) {
                listSubList = list.subList((i12 * size2) + i11, ((i12 + 1) * size2) + i11 + 1);
                size--;
                i11++;
            } else {
                listSubList = list.subList((i12 * size2) + i11, ((i12 + 1) * size2) + i11);
            }
            arrayList.add(listSubList);
        }
        return arrayList;
    }

    public static boolean b() {
        if (f16517a != null) {
            return f16517a.booleanValue();
        }
        try {
            f16517a = Boolean.valueOf((f.f16519h.getApplicationInfo().flags & 2) != 0);
        } catch (Exception unused) {
            f16517a = Boolean.FALSE;
        }
        return f16517a.booleanValue();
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
