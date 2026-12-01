package androidx.fragment.app;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.h<ClassLoader, androidx.collection.h<String, Class<?>>> f2718a = new androidx.collection.h<>();

    @NonNull
    public static Class<?> b(@NonNull ClassLoader classLoader, @NonNull String str) throws ClassNotFoundException {
        androidx.collection.h<ClassLoader, androidx.collection.h<String, Class<?>>> hVar = f2718a;
        androidx.collection.h<String, Class<?>> hVar2 = hVar.get(classLoader);
        if (hVar2 == null) {
            hVar2 = new androidx.collection.h<>();
            hVar.put(classLoader, hVar2);
        }
        Class<?> cls = hVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        hVar2.put(str, cls2);
        return cls2;
    }

    @NonNull
    public static Class<? extends Fragment> c(@NonNull ClassLoader classLoader, @NonNull String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e10) {
            throw new Fragment.InstantiationException(android.taobao.windvane.extra.uc.i.b("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new Fragment.InstantiationException(android.taobao.windvane.extra.uc.i.b("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    @NonNull
    public Fragment a(@NonNull String str) {
        throw null;
    }
}
