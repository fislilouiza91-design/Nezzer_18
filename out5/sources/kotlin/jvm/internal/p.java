package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kv1.u;
import kv1.v;
import kv1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p {
    public static Collection a(Object obj) {
        if ((obj instanceof lv1.a) && !(obj instanceof lv1.b)) {
            i(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            i.k(e, p.class.getName());
            throw e;
        }
    }

    public static List b(List list) {
        if ((list instanceof lv1.a) && !(list instanceof lv1.c)) {
            i(list, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return list;
        } catch (ClassCastException e) {
            i.k(e, p.class.getName());
            throw e;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof lv1.a) && !(obj instanceof lv1.d)) {
            i(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            i.k(e, p.class.getName());
            throw e;
        }
    }

    public static Set d(Object obj) {
        if ((obj instanceof lv1.a) && !(obj instanceof lv1.e)) {
            i(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            i.k(e, p.class.getName());
            throw e;
        }
    }

    public static Object e(int i, Object obj) {
        if (obj == null || f(i, obj)) {
            return obj;
        }
        i(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static boolean f(int i, Object obj) {
        int arity;
        if (obj instanceof kotlin.c) {
            if (obj instanceof g) {
                arity = ((g) obj).getArity();
            } else if (obj instanceof kv1.a) {
                arity = 0;
            } else if (obj instanceof kv1.l) {
                arity = 1;
            } else if (obj instanceof kv1.p) {
                arity = 2;
            } else if (obj instanceof kv1.q) {
                arity = 3;
            } else if (obj instanceof kv1.r) {
                arity = 4;
            } else if (obj instanceof kv1.s) {
                arity = 5;
            } else if (obj instanceof kv1.t) {
                arity = 6;
            } else if (obj instanceof u) {
                arity = 7;
            } else if (obj instanceof v) {
                arity = 8;
            } else if (obj instanceof w) {
                arity = 9;
            } else if (obj instanceof kv1.b) {
                arity = 10;
            } else if (obj instanceof kv1.c) {
                arity = 11;
            } else if (obj instanceof kv1.d) {
                arity = 12;
            } else if (obj instanceof kv1.e) {
                arity = 13;
            } else if (obj instanceof kv1.f) {
                arity = 14;
            } else if (obj instanceof kv1.g) {
                arity = 15;
            } else if (obj instanceof kv1.h) {
                arity = 16;
            } else if (obj instanceof kv1.i) {
                arity = 17;
            } else if (obj instanceof kv1.j) {
                arity = 18;
            } else if (obj instanceof kv1.k) {
                arity = 19;
            } else if (obj instanceof kv1.m) {
                arity = 20;
            } else if (obj instanceof kv1.n) {
                arity = 21;
            } else {
                arity = obj instanceof kv1.o ? 22 : -1;
            }
            if (arity == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof lv1.a) || (obj instanceof lv1.c);
        }
        return false;
    }

    public static boolean h(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof lv1.a) || (obj instanceof lv1.d);
        }
        return false;
    }

    public static void i(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(com.aliexpress.framework.base.a.a(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        i.k(classCastException, p.class.getName());
        throw classCastException;
    }
}
