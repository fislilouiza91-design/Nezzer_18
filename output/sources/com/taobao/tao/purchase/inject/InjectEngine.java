package com.taobao.tao.purchase.inject;

import android.util.LruCache;
import android.util.Pair;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InjectEngine {
    private static final String TAG = "InjectEngine";
    private static final Map<String, InjectBinding> nameMap = new HashMap();
    private static final Map<Class, InjectBinding> classMap = new HashMap();
    private static final HashSet<String> tokenSet = new HashSet<>();
    private static final LruCache<String, Pair<Field[], Field[]>> fieldsCache = new LruCache<>(8);

    public static void bind(Class... clsArr) {
        if (clsArr == null || clsArr.length == 0) {
            return;
        }
        for (Class cls : clsArr) {
            Implementation implementation = (Implementation) cls.getAnnotation(Implementation.class);
            if (implementation != null) {
                InjectBinding injectBinding = new InjectBinding();
                injectBinding.implementation = cls;
                injectBinding.singleton = implementation.singleton();
                for (Class<?> cls2 : cls.getInterfaces()) {
                    if (Definition.class.isAssignableFrom(cls2)) {
                        classMap.put(cls2, injectBinding);
                    }
                }
                for (String str : implementation.value()) {
                    injectBinding.name = str;
                    nameMap.put(str, injectBinding);
                }
                if (implementation.injectType() == InjectType.STATIC) {
                    for (Class cls3 : implementation.target()) {
                        injectStatics(cls3);
                    }
                }
            }
        }
    }

    private static Class getActualType(Field field) {
        return (Class) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
    }

    public static Object getInjectObjectByClass(Class cls) {
        InjectBinding injectBinding = classMap.get(cls);
        if (injectBinding == null) {
            return null;
        }
        try {
            return injectBinding.getInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object getInjectObjectByName(String str) {
        InjectBinding injectBinding = nameMap.get(str);
        if (injectBinding == null) {
            return null;
        }
        try {
            return injectBinding.getInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void inject(Object obj) {
        Field[] fieldArr;
        Field[] fieldArr2;
        Field[] fields;
        String name = obj.getClass().getName();
        String name2 = obj.getClass().getName();
        Pair<Field[], Field[]> pair = fieldsCache.get(name2);
        if (pair == null) {
            TraversalPolicy traversalPolicy = TraversalPolicy.DEFAULT;
            FieldTraversal fieldTraversal = (FieldTraversal) obj.getClass().getAnnotation(FieldTraversal.class);
            if (fieldTraversal != null) {
                TraversalPolicy traversalPolicyValue = fieldTraversal.value();
                TraversalPolicy traversalPolicy2 = TraversalPolicy.DECLARED;
                if (traversalPolicyValue == traversalPolicy2) {
                    traversalPolicy = traversalPolicy2;
                }
            }
            if (traversalPolicy == TraversalPolicy.DECLARED) {
                ArrayList arrayList = new ArrayList();
                for (Class<?> superclass = obj.getClass(); superclass.isAnnotationPresent(FieldTraversal.class); superclass = superclass.getSuperclass()) {
                    Collections.addAll(arrayList, superclass.getDeclaredFields());
                }
                fields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
            } else {
                fields = obj.getClass().getFields();
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Field field : fields) {
                if (((ExternalInject) field.getAnnotation(ExternalInject.class)) != null) {
                    if (field.getType().equals(Lazy.class)) {
                        arrayList2.add(field);
                    } else {
                        arrayList3.add(field);
                    }
                }
            }
            fieldArr2 = (Field[]) arrayList2.toArray(new Field[arrayList2.size()]);
            fieldArr = (Field[]) arrayList3.toArray(new Field[arrayList3.size()]);
            LruCache<String, Pair<Field[], Field[]>> lruCache = fieldsCache;
            synchronized (lruCache) {
                try {
                    if (lruCache.get(name2) == null) {
                        lruCache.put(name, new Pair<>(fieldArr2, fieldArr));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            Field[] fieldArr3 = (Field[]) pair.first;
            fieldArr = (Field[]) pair.second;
            fieldArr2 = fieldArr3;
        }
        for (Field field2 : fieldArr2) {
            try {
                String strValue = ((ExternalInject) field2.getAnnotation(ExternalInject.class)).value();
                field2.setAccessible(true);
                if (strValue.isEmpty()) {
                    field2.set(obj, new Lazy(getActualType(field2)));
                } else {
                    field2.set(obj, new Lazy(strValue));
                }
            } catch (Exception unused) {
            }
        }
        for (Field field3 : fieldArr) {
            ExternalInject externalInject = (ExternalInject) field3.getAnnotation(ExternalInject.class);
            Object injectObjectByClass = externalInject.value().isEmpty() ? getInjectObjectByClass(field3.getType()) : getInjectObjectByName(externalInject.value());
            if (injectObjectByClass != null) {
                try {
                    field3.setAccessible(true);
                    field3.set(obj, injectObjectByClass);
                } catch (IllegalAccessException unused2) {
                }
            }
        }
    }

    private static void injectStatics(Class cls) {
        for (Field field : cls.getFields()) {
            ExternalInject externalInject = (ExternalInject) field.getAnnotation(ExternalInject.class);
            if (externalInject != null) {
                try {
                    field.set(null, externalInject.value().isEmpty() ? getInjectObjectByClass(field.getType()) : getInjectObjectByName(externalInject.value()));
                } catch (Exception unused) {
                }
            }
        }
    }

    public static synchronized void join(String str, Class... clsArr) {
        HashSet<String> hashSet = tokenSet;
        if (!hashSet.contains(str)) {
            hashSet.add(str);
            bind(clsArr);
        }
    }
}
