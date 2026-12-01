package androidx.p002lifecycle;

import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.annotation.RestrictTo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HashMap f2887a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashMap f2888b = new HashMap();

    public static n a(Constructor constructor, w wVar) {
        try {
            Object objNewInstance = constructor.newInstance(wVar);
            i.e(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return (n) objNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    public static int b(Class cls) {
        Constructor declaredConstructor;
        Class<?>[] interfaces;
        int i10 = 1;
        HashMap map = f2887a;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r6 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r6 != null ? r6.getName() : CodeInputView.EMPTY_TEXT;
                i.e(name, "fullPackage");
                if (name.length() != 0) {
                    i.e(canonicalName, WVPluginManager.KEY_NAME);
                    canonicalName = canonicalName.substring(name.length() + 1);
                    i.e(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                i.e(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String strConcat = t.p(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    strConcat = name + '.' + strConcat;
                }
                declaredConstructor = Class.forName(strConcat).getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException(e10);
            }
            HashMap map2 = f2888b;
            if (declaredConstructor != null) {
                map2.put(cls, q.b(declaredConstructor));
            } else if (!ClassesInfoCache.sInstance.hasLifecycleMethods(cls)) {
                Class superclass = cls.getSuperclass();
                if (superclass == null || !w.class.isAssignableFrom(superclass)) {
                    interfaces = cls.getInterfaces();
                    i.e(interfaces, "klass.interfaces");
                    for (Class<?> cls2 : interfaces) {
                        if (cls2 == null && w.class.isAssignableFrom(cls2)) {
                            i.e(cls2, "intrface");
                            if (b(cls2) != 1) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj = map2.get(cls2);
                                i.c(obj);
                                arrayList.addAll((Collection) obj);
                            }
                        }
                    }
                    if (arrayList != null) {
                        map2.put(cls, arrayList);
                    }
                } else {
                    i.e(superclass, "superclass");
                    if (b(superclass) != 1) {
                        Object obj2 = map2.get(superclass);
                        i.c(obj2);
                        arrayList = new ArrayList((Collection) obj2);
                        interfaces = cls.getInterfaces();
                        i.e(interfaces, "klass.interfaces");
                        while (i < r8) {
                            if (cls2 == null) {
                            }
                        }
                        if (arrayList != null) {
                            map2.put(cls, arrayList);
                        }
                    }
                }
            }
            i10 = 2;
        }
        map.put(cls, Integer.valueOf(i10));
        return i10;
    }
}
