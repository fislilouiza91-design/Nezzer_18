package io.reactivex.internal.functions;

import yu1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: io.reactivex.internal.functions.a$a, reason: collision with other inner class name */
    public static final class C0638a implements d<Object, Object> {
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void c(int i12, String str) {
        if (i12 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i12);
    }
}
