package ai;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile T f583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Class<T> f584b;

    public a() {
        throw null;
    }

    public static <T> T a(Class<T> cls) {
        String name = cls.getName();
        String strReplace = name.endsWith("Interface") ? name.replace("Interface", "Imp") : name.concat("Imp");
        try {
            Class<?> cls2 = Class.forName(strReplace);
            try {
                Method declaredMethod = cls2.getDeclaredMethod("getInstance", new Class[0]);
                if (declaredMethod != null) {
                    return (T) declaredMethod.invoke(null, new Object[0]);
                }
                return null;
            } catch (Exception unused) {
                System.out.println("UmbrellaServiceFetcher, error when use getInstance() -> " + strReplace + "interface name = " + name);
                try {
                    return (T) cls2.newInstance();
                } catch (Exception unused2) {
                    System.out.println("UmbrellaServiceFetcher, error when use constructor -> " + strReplace + "interface name = " + name);
                    return null;
                }
            }
        } catch (Exception unused3) {
            System.out.println("UmbrellaServiceFetcher, error when Class.forName(" + strReplace + "), interface name = " + name);
            return null;
        }
    }
}
