package com.alibaba.fastjson.parser;

import androidx.p002lifecycle.r0;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
class JavaBeanInfo {
    final Constructor<?> creatorConstructor;
    public final String[] creatorConstructorParameters;
    final Constructor<?> defaultConstructor;
    final int defaultConstructorParameterSize;
    final Method factoryMethod;
    final FieldInfo[] fields;
    final JSONType jsonType;
    boolean ordered = false;
    public final int parserFeatures;
    final FieldInfo[] sortedFields;
    final boolean supportBeanToArray;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Constructor<?> constructor, Constructor<?> constructor2, Method method, FieldInfo[] fieldInfoArr, FieldInfo[] fieldInfoArr2, JSONType jSONType, String[] strArr) {
        int i10;
        boolean z10;
        int length = 0;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.fields = fieldInfoArr;
        this.jsonType = jSONType;
        if (strArr == null || strArr.length != fieldInfoArr.length) {
            this.creatorConstructorParameters = strArr;
        } else {
            this.creatorConstructorParameters = null;
        }
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            this.typeName = strTypeName.length() <= 0 ? cls.getName() : strTypeName;
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() > 0 ? strTypeKey : null;
            i10 = 0;
            for (Feature feature : jSONType.parseFeatures()) {
                i10 |= feature.mask;
            }
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            i10 = 0;
        }
        this.parserFeatures = i10;
        if (jSONType != null) {
            Feature[] features = jSONType.parseFeatures();
            z10 = false;
            for (Feature feature2 : features) {
                if (feature2 == Feature.SupportArrayToBean) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
        }
        this.supportBeanToArray = z10;
        FieldInfo[] fieldInfoArrComputeSortedFields = computeSortedFields(fieldInfoArr, fieldInfoArr2);
        this.sortedFields = Arrays.equals(fieldInfoArr, fieldInfoArrComputeSortedFields) ? fieldInfoArr : fieldInfoArrComputeSortedFields;
        if (constructor != null) {
            length = constructor.getParameterTypes().length;
        } else if (method != null) {
            length = method.getParameterTypes().length;
        }
        this.defaultConstructorParameterSize = length;
    }

    public static boolean addField(List<FieldInfo> list, FieldInfo fieldInfo, boolean z10) {
        if (!z10) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                FieldInfo fieldInfo2 = list.get(i10);
                if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                    return false;
                }
            }
        }
        list.add(fieldInfo);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x0410  */
    /* JADX WARN: Code duplicated, block: B:221:0x04a4 A[PHI: r14 r20 r22 r23 r26 r29 r30 r31 r32 r33
      0x04a4: PHI (r14v25 java.util.HashMap) = (r8v9 java.util.HashMap), (r8v9 java.util.HashMap), (r8v9 java.util.HashMap), (r14v28 java.util.HashMap) binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r20v21 java.lang.reflect.Field[]) = 
      (r13v16 java.lang.reflect.Field[])
      (r13v16 java.lang.reflect.Field[])
      (r13v16 java.lang.reflect.Field[])
      (r20v25 java.lang.reflect.Field[])
     binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r22v16 int) = (r5v54 int), (r5v54 int), (r5v54 int), (r22v21 int) binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r23v17 int) = (r23v15 int), (r23v15 int), (r23v15 int), (r23v19 int) binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r26v12 java.lang.reflect.Constructor<?>) = 
      (r0v67 java.lang.reflect.Constructor<?>)
      (r0v67 java.lang.reflect.Constructor<?>)
      (r0v67 java.lang.reflect.Constructor<?>)
      (r26v14 java.lang.reflect.Constructor<?>)
     binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r29v6 java.lang.reflect.Method) = 
      (r14v15 java.lang.reflect.Method)
      (r14v15 java.lang.reflect.Method)
      (r14v15 java.lang.reflect.Method)
      (r29v8 java.lang.reflect.Method)
     binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r30v6 java.lang.Class<? super ?>) = 
      (r23v13 java.lang.Class<? super ?>)
      (r23v13 java.lang.Class<? super ?>)
      (r23v13 java.lang.Class<? super ?>)
      (r30v8 java.lang.Class<? super ?>)
     binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r31v6 java.lang.reflect.Method[]) = 
      (r25v14 java.lang.reflect.Method[])
      (r25v14 java.lang.reflect.Method[])
      (r25v14 java.lang.reflect.Method[])
      (r31v8 java.lang.reflect.Method[])
     binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r32v4 java.lang.Class) = (r28v17 java.lang.Class), (r28v18 java.lang.Class), (r28v19 java.lang.Class), (r32v6 java.lang.Class) binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04a4: PHI (r33v2 java.lang.Class<com.alibaba.fastjson.annotation.JSONField>) = 
      (r9v28 java.lang.Class<com.alibaba.fastjson.annotation.JSONField>)
      (r9v28 java.lang.Class<com.alibaba.fastjson.annotation.JSONField>)
      (r9v28 java.lang.Class<com.alibaba.fastjson.annotation.JSONField>)
      (r33v4 java.lang.Class<com.alibaba.fastjson.annotation.JSONField>)
     binds: [B:227:0x04ea, B:243:0x053b, B:245:0x0545, B:220:0x0470] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:270:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:281:0x0637  */
    /* JADX WARN: Code duplicated, block: B:300:0x067a  */
    /* JADX WARN: Code duplicated, block: B:361:0x07a5  */
    /* JADX WARN: Instruction removed from duplicated block: B:361:0x07a5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static JavaBeanInfo build(Class<?> cls, int i10, Type type, boolean z10, boolean z11, boolean z12, boolean z13, PropertyNamingStrategy propertyNamingStrategy) {
        Constructor<?> constructor;
        Method method;
        boolean z14;
        int i11;
        Method[] methodArr;
        Class<?> cls2;
        Constructor<?> constructor2;
        Field[] fieldArr;
        Constructor<?> constructor3;
        Class<JSONField> cls3;
        Method[] methodArr2;
        Constructor<?> constructor4;
        Class<? super Object> cls4;
        Method method2;
        Class cls5;
        Class<JSONField> cls6;
        Class<?>[] clsArr;
        int i12;
        JSONField jSONField;
        Class<JSONField> cls7;
        int i13;
        int i14;
        Constructor<?>[] constructorArr;
        Class cls8;
        JSONField jSONField2;
        JSONField jSONField3;
        Method[] methodArr3;
        Class cls9;
        Class<Collection> cls10;
        Class<Map> cls11;
        int i15;
        String strName;
        int i16;
        int i17;
        Class cls12;
        Class<?> returnType;
        int i18;
        int i19;
        int i20;
        int i21;
        char c10;
        String strDecapitalize;
        Class<JSONField> cls13;
        int iOf;
        int iOrdinal;
        Class cls14;
        Constructor<?> declaredConstructor;
        Class<?> cls15 = cls;
        int i22 = i10;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Constructor<?>[] declaredConstructors = cls15.getDeclaredConstructors();
        boolean zIsKotlin = TypeUtils.isKotlin(cls15);
        int i23 = i22 & 1024;
        if (i23 == 0 && (declaredConstructors.length == 1 || !zIsKotlin)) {
            try {
                declaredConstructor = cls15.getDeclaredConstructor(new Class[0]);
            } catch (Exception unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null || !cls15.isMemberClass() || (i22 & 8) != 0) {
                constructor = declaredConstructor;
                break;
            }
            int length = declaredConstructors.length;
            int i24 = 0;
            while (true) {
                if (i24 >= length) {
                    constructor = declaredConstructor;
                    break;
                }
                Constructor<?> constructor5 = declaredConstructors[i24];
                Class<?>[] parameterTypes = constructor5.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls15.getDeclaringClass())) {
                    constructor = constructor5;
                    break;
                }
                i24++;
            }
        } else {
            constructor = null;
        }
        Class<? super Object> cls16 = Object.class;
        if (z10) {
            z14 = zIsKotlin;
            i11 = i23;
            method = null;
            methodArr = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            Class<?> superclass = cls15;
            method = null;
            while (superclass != null && superclass != cls16) {
                Method[] declaredMethods = superclass.getDeclaredMethods();
                boolean z15 = zIsKotlin;
                int length2 = declaredMethods.length;
                int i25 = i23;
                int i26 = 0;
                while (i26 < length2) {
                    int i27 = length2;
                    Method method3 = declaredMethods[i26];
                    int i28 = i26;
                    int modifiers = method3.getModifiers();
                    if ((modifiers & 8) == 0) {
                        if ((modifiers & 2) == 0) {
                            cls2 = superclass;
                            if ((modifiers & 256) == 0 && (modifiers & 4) == 0) {
                                arrayList2.add(method3);
                            }
                        }
                        i26 = i28 + 1;
                        length2 = i27;
                        superclass = cls2;
                    } else if (method3.isAnnotationPresent(JSONCreator.class)) {
                        if (method != null) {
                            throw new JSONException("multi-json creator");
                        }
                        method = method3;
                    }
                    cls2 = superclass;
                    i26 = i28 + 1;
                    length2 = i27;
                    superclass = cls2;
                }
                superclass = superclass.getSuperclass();
                zIsKotlin = z15;
                i23 = i25;
            }
            z14 = zIsKotlin;
            i11 = i23;
            Method[] methodArr4 = new Method[arrayList2.size()];
            arrayList2.toArray(methodArr4);
            methodArr = methodArr4;
        }
        Field[] declaredFields = cls15.getDeclaredFields();
        boolean z16 = cls15.isInterface() || i11 != 0;
        Class<JSONField> cls17 = JSONField.class;
        String[] strArr = null;
        if (constructor == null || z16) {
            boolean z17 = z16;
            int length3 = declaredConstructors.length;
            Class cls18 = JSONType.class;
            int i29 = 0;
            while (true) {
                if (i29 >= length3) {
                    constructor2 = null;
                    break;
                }
                int i30 = length3;
                constructor2 = declaredConstructors[i29];
                if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                    break;
                }
                i29++;
                length3 = i30;
            }
            String str = "illegal json creator";
            if (constructor2 != null) {
                TypeUtils.setAccessible(cls15, constructor2, i22);
                Class<?>[] parameterTypes2 = constructor2.getParameterTypes();
                Type[] genericParameterTypes = z13 ? constructor2.getGenericParameterTypes() : parameterTypes2;
                Annotation[][] parameterAnnotations = constructor2.getParameterAnnotations();
                constructor3 = constructor2;
                int i31 = 0;
                while (i31 < parameterTypes2.length) {
                    Annotation[] annotationArr = parameterAnnotations[i31];
                    Class<?>[] clsArr2 = parameterTypes2;
                    int length4 = annotationArr.length;
                    int i32 = 0;
                    while (true) {
                        if (i32 >= length4) {
                            jSONField3 = null;
                            break;
                        }
                        int i33 = length4;
                        Annotation annotation = annotationArr[i32];
                        int i34 = i32;
                        if (annotation instanceof JSONField) {
                            jSONField3 = (JSONField) annotation;
                            break;
                        }
                        i32 = i34 + 1;
                        length4 = i33;
                    }
                    if (jSONField3 == null) {
                        throw new JSONException(str);
                    }
                    String str2 = str;
                    Class<?> cls19 = clsArr2[i31];
                    Type type2 = genericParameterTypes[i31];
                    JSONField jSONField4 = jSONField3;
                    Field field = TypeUtils.getField(cls15, jSONField4.name(), declaredFields, map);
                    if (field != null) {
                        TypeUtils.setAccessible(cls15, field, i22);
                    }
                    Class<?> cls20 = cls15;
                    cls15 = cls20;
                    addField(arrayList, new FieldInfo(jSONField4.name(), cls20, cls19, type2, field, jSONField4.ordinal(), SerializerFeature.of(jSONField4.serialzeFeatures())), z10);
                    i31++;
                    method = method;
                    declaredFields = declaredFields;
                    str = str2;
                    parameterTypes2 = clsArr2;
                    cls16 = cls16;
                    constructor = constructor;
                    cls17 = cls17;
                    cls18 = cls18;
                    methodArr = methodArr;
                }
                fieldArr = declaredFields;
                cls3 = cls17;
                methodArr2 = methodArr;
                constructor4 = constructor;
                Class cls21 = cls18;
                cls4 = cls16;
                Method method4 = method;
                int size = arrayList.size();
                FieldInfo[] fieldInfoArr = new FieldInfo[size];
                arrayList.toArray(fieldInfoArr);
                FieldInfo[] fieldInfoArr2 = new FieldInfo[size];
                System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, size);
                Arrays.sort(fieldInfoArr2);
                if (z11) {
                }
                String[] strArr2 = new String[size];
                for (int i35 = 0; i35 < size; i35++) {
                    strArr2[i35] = fieldInfoArr[i35].name;
                }
                strArr = strArr2;
                cls8 = cls21;
                method2 = method4;
            } else {
                fieldArr = declaredFields;
                constructor3 = constructor2;
                cls3 = cls17;
                methodArr2 = methodArr;
                constructor4 = constructor;
                Class cls22 = cls18;
                cls4 = cls16;
                Method method5 = method;
                if (method5 != null) {
                    TypeUtils.setAccessible(cls15, method5, i22);
                    Class<?>[] parameterTypes3 = method5.getParameterTypes();
                    if (parameterTypes3.length > 0) {
                        Type[] genericParameterTypes2 = z13 ? method5.getGenericParameterTypes() : parameterTypes3;
                        Annotation[][] parameterAnnotations2 = method5.getParameterAnnotations();
                        int i36 = 0;
                        while (i36 < parameterTypes3.length) {
                            Annotation[] annotationArr2 = parameterAnnotations2[i36];
                            int length5 = annotationArr2.length;
                            int i37 = 0;
                            while (true) {
                                if (i37 >= length5) {
                                    jSONField2 = null;
                                    break;
                                }
                                Annotation annotation2 = annotationArr2[i37];
                                if (annotation2 instanceof JSONField) {
                                    jSONField2 = (JSONField) annotation2;
                                    break;
                                }
                                i37++;
                            }
                            if (jSONField2 == null) {
                                throw new JSONException("illegal json creator");
                            }
                            JSONField jSONField5 = jSONField2;
                            Class<?> cls23 = cls15;
                            cls15 = cls23;
                            addField(arrayList, new FieldInfo(jSONField5.name(), cls23, parameterTypes3[i36], genericParameterTypes2[i36], TypeUtils.getField(cls15, jSONField2.name(), fieldArr, map), jSONField5.ordinal(), SerializerFeature.of(jSONField5.serialzeFeatures())), z10);
                            i36++;
                            parameterTypes3 = parameterTypes3;
                        }
                        int size2 = arrayList.size();
                        FieldInfo[] fieldInfoArr3 = new FieldInfo[size2];
                        arrayList.toArray(fieldInfoArr3);
                        FieldInfo[] fieldInfoArr4 = new FieldInfo[size2];
                        System.arraycopy(fieldInfoArr3, 0, fieldInfoArr4, 0, size2);
                        Arrays.sort(fieldInfoArr4);
                        return new JavaBeanInfo(cls15, null, null, method5, fieldInfoArr3, Arrays.equals(fieldInfoArr3, fieldInfoArr4) ? fieldInfoArr3 : fieldInfoArr4, z11 ? (JSONType) cls15.getAnnotation(cls22) : null, null);
                    }
                    method2 = method5;
                } else {
                    method2 = method5;
                    if (!z17) {
                        if (!z14 || declaredConstructors.length <= 0) {
                            throw new JSONException(r0.a(cls15, "default constructor not found. "));
                        }
                        String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls15);
                        if (koltinConstructorParameters == null) {
                            throw new JSONException(r0.a(cls15, "default constructor not found. "));
                        }
                        int length6 = declaredConstructors.length;
                        Constructor<?> constructor6 = constructor3;
                        int i38 = 0;
                        while (i38 < length6) {
                            Constructor<?> constructor7 = declaredConstructors[i38];
                            Class<?>[] parameterTypes4 = constructor7.getParameterTypes();
                            if (parameterTypes4.length > 0) {
                                constructorArr = declaredConstructors;
                                if (parameterTypes4[parameterTypes4.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker")) {
                                }
                                i38++;
                                declaredConstructors = constructorArr;
                            } else {
                                constructorArr = declaredConstructors;
                            }
                            if (constructor6 == null || constructor6.getParameterTypes().length < parameterTypes4.length) {
                                constructor6 = constructor7;
                            }
                            i38++;
                            declaredConstructors = constructorArr;
                        }
                        constructor6.setAccessible(true);
                        TypeUtils.setAccessible(cls15, constructor6, i22);
                        Class<?>[] parameterTypes5 = constructor6.getParameterTypes();
                        Type[] genericParameterTypes3 = z13 ? constructor6.getGenericParameterTypes() : parameterTypes5;
                        Annotation[][] parameterAnnotations3 = constructor6.getParameterAnnotations();
                        int i39 = 0;
                        Class cls24 = cls22;
                        while (i39 < parameterTypes5.length) {
                            String str3 = koltinConstructorParameters[i39];
                            Annotation[] annotationArr3 = parameterAnnotations3[i39];
                            int length7 = annotationArr3.length;
                            int i40 = 0;
                            while (true) {
                                clsArr = parameterTypes5;
                                if (i40 >= length7) {
                                    i12 = i39;
                                    jSONField = null;
                                    break;
                                }
                                Annotation annotation3 = annotationArr3[i40];
                                i12 = i39;
                                if (annotation3 instanceof JSONField) {
                                    jSONField = (JSONField) annotation3;
                                    break;
                                }
                                i40++;
                                parameterTypes5 = clsArr;
                                i39 = i12;
                            }
                            Class<?> cls25 = clsArr[i12];
                            Type type3 = genericParameterTypes3[i12];
                            Field field2 = TypeUtils.getField(cls15, str3, fieldArr, map);
                            if (field2 == null || jSONField != null) {
                                cls7 = cls3;
                            } else {
                                cls7 = cls3;
                                jSONField = (JSONField) field2.getAnnotation(cls7);
                            }
                            if (jSONField != null) {
                                int iOrdinal2 = jSONField.ordinal();
                                int iOf2 = SerializerFeature.of(jSONField.serialzeFeatures());
                                String strName2 = jSONField.name();
                                if (strName2.length() != 0) {
                                    str3 = strName2;
                                }
                                i13 = iOrdinal2;
                                i14 = iOf2;
                            } else {
                                i13 = 0;
                                i14 = 0;
                            }
                            cls15 = cls;
                            addField(arrayList, new FieldInfo(str3, cls, cls25, type3, field2, i13, i14), z10);
                            i39 = i12 + 1;
                            cls3 = cls7;
                            parameterTypes5 = clsArr;
                            constructor6 = constructor6;
                            cls24 = cls24;
                        }
                        constructor3 = constructor6;
                        cls5 = cls24;
                        cls6 = cls3;
                        int size3 = arrayList.size();
                        FieldInfo[] fieldInfoArr5 = new FieldInfo[size3];
                        arrayList.toArray(fieldInfoArr5);
                        FieldInfo[] fieldInfoArr6 = new FieldInfo[size3];
                        System.arraycopy(fieldInfoArr5, 0, fieldInfoArr6, 0, size3);
                        Arrays.sort(fieldInfoArr6);
                        String[] strArr3 = new String[size3];
                        for (int i41 = 0; i41 < size3; i41++) {
                            strArr3[i41] = fieldInfoArr5[i41].name;
                        }
                        strArr = strArr3;
                    }
                }
                cls8 = cls22;
            }
            cls6 = cls3;
            cls5 = cls8;
        } else {
            fieldArr = declaredFields;
            cls5 = JSONType.class;
            methodArr2 = methodArr;
            cls4 = cls16;
            constructor4 = constructor;
            constructor3 = null;
            cls6 = cls17;
            method2 = method;
        }
        Constructor<?> constructor8 = constructor4;
        if (constructor4 != null) {
            TypeUtils.setAccessible(cls15, constructor8, i22);
        }
        if (z10) {
            methodArr3 = methodArr2;
            cls9 = cls5;
        } else {
            Method[] methodArr5 = methodArr2;
            int length8 = methodArr5.length;
            int i42 = 0;
            while (i42 < length8) {
                Method[] methodArr6 = methodArr5;
                Method method6 = methodArr6[i42];
                String name = method6.getName();
                if (name.length() >= 4 && ((returnType = method6.getReturnType()) == Void.TYPE || returnType == method6.getDeclaringClass())) {
                    cls12 = cls5;
                    cls12 = cls5;
                    if (method6.getParameterTypes().length == 1) {
                        JSONField supperMethodAnnotation = z12 ? (JSONField) method6.getAnnotation(cls6) : null;
                        if (supperMethodAnnotation == null && z12) {
                            supperMethodAnnotation = TypeUtils.getSupperMethodAnnotation(cls15, method6);
                        }
                        if (supperMethodAnnotation == null) {
                            i18 = i42;
                            i19 = 0;
                            i20 = 0;
                            i21 = 3;
                            c10 = 0;
                        } else if (supperMethodAnnotation.deserialize()) {
                            int i43 = i42;
                            int iOrdinal3 = supperMethodAnnotation.ordinal();
                            int iOf3 = SerializerFeature.of(supperMethodAnnotation.serialzeFeatures());
                            if (supperMethodAnnotation.name().length() != 0) {
                                HashMap map2 = map;
                                JSONField jSONField6 = supperMethodAnnotation;
                                constructor8 = constructor8;
                                method2 = method2;
                                map = map2;
                                cls4 = cls4;
                                methodArr6 = methodArr6;
                                cls6 = cls6;
                                cls14 = cls12;
                                length8 = length8;
                                fieldArr = fieldArr;
                                i18 = i43;
                                addField(arrayList, new FieldInfo(jSONField6.name(), method6, null, cls15, type, iOrdinal3, iOf3, jSONField6, null, z13), z10);
                                TypeUtils.setAccessible(cls15, method6, i22);
                            } else {
                                i18 = i43;
                                i19 = iOf3;
                                i20 = iOrdinal3;
                                c10 = 0;
                                i21 = 3;
                            }
                            cls14 = cls12;
                            cls14 = cls12;
                            cls14 = cls12;
                            map = map;
                            fieldArr = fieldArr;
                            cls13 = cls6;
                            cls12 = cls14;
                        } else {
                            cls12 = cls5;
                            cls12 = cls5;
                            constructor8 = constructor8;
                            length8 = length8;
                            method2 = method2;
                            cls4 = cls4;
                            methodArr6 = methodArr6;
                            cls12 = cls12;
                            i18 = i42;
                            map = map;
                            cls13 = cls6;
                        }
                        JSONField jSONField7 = supperMethodAnnotation;
                        cls14 = cls12;
                        if (name.startsWith("set")) {
                            char cCharAt = name.charAt(i21);
                            if (Character.isUpperCase(cCharAt)) {
                                strDecapitalize = TypeUtils.compatibleWithJavaBean ? TypeUtils.decapitalize(name.substring(i21)) : Character.toLowerCase(name.charAt(i21)) + name.substring(4);
                            } else if (cCharAt == '_') {
                                strDecapitalize = name.substring(4);
                            } else if (cCharAt == 'f') {
                                strDecapitalize = name.substring(i21);
                            } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                cls14 = cls12;
                                cls14 = cls12;
                                cls14 = cls12;
                                map = map;
                                fieldArr = fieldArr;
                                cls13 = cls6;
                                cls12 = cls14;
                            } else {
                                cls14 = cls12;
                                cls14 = cls12;
                                strDecapitalize = TypeUtils.decapitalize(name.substring(i21));
                            }
                            Field[] fieldArr2 = fieldArr;
                            Field field3 = TypeUtils.getField(cls15, strDecapitalize, fieldArr2, map);
                            if (field3 == null && method6.getParameterTypes()[c10] == Boolean.TYPE) {
                                field3 = TypeUtils.getField(cls15, "is" + Character.toUpperCase(strDecapitalize.charAt(0)) + strDecapitalize.substring(1), fieldArr2, map);
                            }
                            if (field3 != null) {
                                Class<JSONField> cls26 = cls6;
                                JSONField jSONField8 = z12 ? (JSONField) field3.getAnnotation(cls26) : null;
                                if (jSONField8 != null) {
                                    iOrdinal = jSONField8.ordinal();
                                    iOf = SerializerFeature.of(jSONField8.serialzeFeatures());
                                    if (jSONField8.name().length() != 0) {
                                        fieldArr = fieldArr2;
                                        map = map;
                                        cls13 = cls26;
                                        addField(arrayList, new FieldInfo(jSONField8.name(), method6, field3, cls15, type, iOrdinal, iOf, jSONField7, jSONField8, z13), z10);
                                        cls15 = cls;
                                    } else {
                                        fieldArr = fieldArr2;
                                        map = map;
                                        cls13 = cls26;
                                        if (jSONField7 == null) {
                                            jSONField7 = jSONField8;
                                        }
                                        if (propertyNamingStrategy != null) {
                                            strDecapitalize = propertyNamingStrategy.translate(strDecapitalize);
                                        }
                                        cls15 = cls;
                                        addField(arrayList, new FieldInfo(strDecapitalize, method6, null, cls15, type, iOrdinal, iOf, jSONField7, null, z13), z10);
                                        TypeUtils.setAccessible(cls15, method6, i22);
                                        cls12 = cls12;
                                    }
                                } else {
                                    cls13 = cls26;
                                }
                            } else {
                                cls13 = cls6;
                            }
                            fieldArr = fieldArr2;
                            iOf = i19;
                            iOrdinal = i20;
                            if (propertyNamingStrategy != null) {
                                strDecapitalize = propertyNamingStrategy.translate(strDecapitalize);
                            }
                            cls15 = cls;
                            addField(arrayList, new FieldInfo(strDecapitalize, method6, null, cls15, type, iOrdinal, iOf, jSONField7, null, z13), z10);
                            TypeUtils.setAccessible(cls15, method6, i22);
                            cls12 = cls12;
                        } else {
                            cls14 = cls12;
                            cls14 = cls12;
                            cls14 = cls12;
                            map = map;
                            fieldArr = fieldArr;
                            cls13 = cls6;
                            cls12 = cls14;
                        }
                    } else {
                        cls12 = cls5;
                        cls12 = cls5;
                        constructor8 = constructor8;
                        length8 = length8;
                        method2 = method2;
                        cls4 = cls4;
                        methodArr6 = methodArr6;
                        cls12 = cls12;
                        i18 = i42;
                        map = map;
                        cls13 = cls6;
                    }
                } else {
                    cls12 = cls5;
                    cls12 = cls5;
                    constructor8 = constructor8;
                    length8 = length8;
                    method2 = method2;
                    cls4 = cls4;
                    methodArr6 = methodArr6;
                    cls12 = cls12;
                    i18 = i42;
                    map = map;
                    cls13 = cls6;
                }
                i42 = i18 + 1;
                cls6 = cls13;
                length8 = length8;
                map = map;
                constructor8 = constructor8;
                method2 = method2;
                cls4 = cls4;
                methodArr5 = methodArr6;
                cls12 = cls12;
            }
            cls12 = cls5;
            methodArr3 = methodArr5;
            cls9 = cls12;
        }
        Constructor<?> constructor9 = constructor8;
        Method method7 = method2;
        Class<? super Object> cls27 = cls4;
        Class cls28 = cls9;
        Class<JSONField> cls29 = cls6;
        ArrayList arrayList3 = new ArrayList(fieldArr.length);
        int length9 = fieldArr.length;
        int i44 = 0;
        while (true) {
            cls10 = Collection.class;
            cls11 = Map.class;
            if (i44 >= length9) {
                break;
            }
            Field field4 = fieldArr[i44];
            int modifiers2 = field4.getModifiers();
            if ((modifiers2 & 8) == 0) {
                if ((modifiers2 & 16) != 0) {
                    Class<?> type4 = field4.getType();
                    if (cls11.isAssignableFrom(type4) || cls10.isAssignableFrom(type4)) {
                    }
                }
                if ((field4.getModifiers() & 1) != 0) {
                    arrayList3.add(field4);
                }
            }
            i44++;
        }
        Class<? super Object> superclass2 = cls15.getSuperclass();
        while (superclass2 != null) {
            Class<? super Object> cls30 = cls27;
            if (superclass2 == cls30) {
                break;
            }
            for (Field field5 : superclass2.getDeclaredFields()) {
                int modifiers3 = field5.getModifiers();
                if ((modifiers3 & 8) == 0) {
                    if ((modifiers3 & 16) != 0) {
                        Class<?> type5 = field5.getType();
                        if (cls11.isAssignableFrom(type5) || cls10.isAssignableFrom(type5)) {
                        }
                    }
                    if ((modifiers3 & 1) != 0) {
                        arrayList3.add(field5);
                    }
                }
            }
            superclass2 = superclass2.getSuperclass();
            cls27 = cls30;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            Field field6 = (Field) it.next();
            String name2 = field6.getName();
            int size4 = arrayList.size();
            boolean z18 = false;
            for (int i45 = 0; i45 < size4; i45++) {
                if (((FieldInfo) arrayList.get(i45)).name.equals(name2)) {
                    z18 = true;
                }
            }
            if (!z18) {
                JSONField jSONField9 = z12 ? (JSONField) field6.getAnnotation(cls29) : null;
                if (jSONField9 != null) {
                    int iOrdinal4 = jSONField9.ordinal();
                    int iOf4 = SerializerFeature.of(jSONField9.serialzeFeatures());
                    if (jSONField9.name().length() != 0) {
                        name2 = jSONField9.name();
                    }
                    i17 = iOf4;
                    i16 = iOrdinal4;
                } else {
                    i16 = 0;
                    i17 = 0;
                }
                if (propertyNamingStrategy != 0) {
                    name2 = propertyNamingStrategy.translate(name2);
                }
                TypeUtils.setAccessible(cls15, field6, i22);
                addField(arrayList, new FieldInfo(name2, null, field6, cls15, type, i16, i17, null, jSONField9, z13), z10);
                cls15 = cls;
                cls11 = cls11;
                cls10 = cls10;
                it = it;
                i22 = i10;
            }
        }
        Class<Collection> cls31 = cls10;
        Class<Map> cls32 = cls11;
        if (!z10) {
            Method[] methodArr7 = methodArr3;
            int length10 = methodArr7.length;
            int i46 = 0;
            while (i46 < length10) {
                int i47 = i46;
                Method method8 = methodArr7[i47];
                String name3 = method8.getName();
                if (name3.length() < 4) {
                    methodArr7 = methodArr7;
                    length10 = length10;
                    i15 = i47;
                } else if (name3.startsWith("get") && Character.isUpperCase(name3.charAt(3))) {
                    if (method8.getParameterTypes().length == 0) {
                        Class<?> returnType2 = method8.getReturnType();
                        if (cls31.isAssignableFrom(returnType2) || cls32.isAssignableFrom(returnType2)) {
                            JSONField jSONField10 = z12 ? (JSONField) method8.getAnnotation(cls29) : null;
                            if (jSONField10 != null) {
                                strName = jSONField10.name();
                                if (strName.length() <= 0) {
                                    strName = Character.toLowerCase(name3.charAt(3)) + name3.substring(4);
                                }
                            } else {
                                strName = Character.toLowerCase(name3.charAt(3)) + name3.substring(4);
                            }
                            i15 = i47;
                            addField(arrayList, new FieldInfo(strName, method8, null, cls, type, 0, 0, jSONField10, null, z13), z10);
                            TypeUtils.setAccessible(cls, method8, i10);
                        }
                    }
                    methodArr7 = methodArr7;
                    length10 = length10;
                    i15 = i47;
                } else {
                    i15 = i47;
                }
                i46 = i15 + 1;
                length10 = length10;
                methodArr7 = methodArr7;
            }
        }
        int size5 = arrayList.size();
        FieldInfo[] fieldInfoArr7 = new FieldInfo[size5];
        arrayList.toArray(fieldInfoArr7);
        FieldInfo[] fieldInfoArr8 = new FieldInfo[size5];
        System.arraycopy(fieldInfoArr7, 0, fieldInfoArr8, 0, size5);
        Arrays.sort(fieldInfoArr8);
        return new JavaBeanInfo(cls, constructor9, constructor3, method7, fieldInfoArr7, fieldInfoArr8, z11 ? (JSONType) cls.getAnnotation(cls28) : null, strArr);
    }

    private FieldInfo[] computeSortedFields(FieldInfo[] fieldInfoArr, FieldInfo[] fieldInfoArr2) {
        String[] strArrOrders;
        JSONType jSONType = this.jsonType;
        if (jSONType != null && (strArrOrders = jSONType.orders()) != null && strArrOrders.length != 0) {
            for (String str : strArrOrders) {
                for (FieldInfo fieldInfo : fieldInfoArr2) {
                    if (fieldInfo.name.equals(str)) {
                    }
                }
                return fieldInfoArr2;
            }
            if (strArrOrders.length == fieldInfoArr.length) {
                for (int i10 = 0; i10 < strArrOrders.length; i10++) {
                    if (!fieldInfoArr2[i10].name.equals(strArrOrders[i10])) {
                        FieldInfo[] fieldInfoArr3 = new FieldInfo[fieldInfoArr2.length];
                        for (int i11 = 0; i11 < strArrOrders.length; i11++) {
                            for (int i12 = 0; i12 < fieldInfoArr2.length; i12++) {
                                if (fieldInfoArr2[i12].name.equals(strArrOrders[i11])) {
                                    fieldInfoArr3[i11] = fieldInfoArr2[i12];
                                    break;
                                }
                            }
                        }
                        this.ordered = true;
                        return fieldInfoArr3;
                    }
                }
            } else {
                int length = fieldInfoArr2.length;
                FieldInfo[] fieldInfoArr4 = new FieldInfo[length];
                for (int i13 = 0; i13 < strArrOrders.length; i13++) {
                    for (int i14 = 0; i14 < fieldInfoArr2.length; i14++) {
                        if (fieldInfoArr2[i14].name.equals(strArrOrders[i13])) {
                            fieldInfoArr4[i13] = fieldInfoArr2[i14];
                            break;
                        }
                    }
                }
                int length2 = strArrOrders.length;
                for (int i15 = 0; i15 < fieldInfoArr2.length; i15++) {
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length || i16 >= length2) {
                            fieldInfoArr4[length2] = fieldInfoArr2[i15];
                            length2++;
                            break;
                        }
                        if (fieldInfoArr4[i15].equals(fieldInfoArr2[i16])) {
                            break;
                        }
                        i16++;
                    }
                }
                this.ordered = true;
            }
        }
        return fieldInfoArr2;
    }
}
