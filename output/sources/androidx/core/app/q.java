package androidx.core.app;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q {
    public static StringBuilder a(int i12, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i12);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder b(String str, char c12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(c12);
        return sb2;
    }

    public static kotlin.reflect.n c(Class cls, String str, String str2, int i12, kotlin.jvm.internal.m mVar) {
        return mVar.property1(new PropertyReference1Impl(cls, str, str2, i12));
    }

    public static void d(Exception exc, StringBuilder sb2, String str, HashMap map, String str2) {
        sb2.append(exc.getMessage());
        sb2.append(str);
        map.put(str2, sb2.toString());
    }

    public static void e(String str, String str2, String str3, String str4, ArrayList arrayList) {
        arrayList.add(str);
        arrayList.add(str2);
        arrayList.add(str3);
        arrayList.add(str4);
    }
}
