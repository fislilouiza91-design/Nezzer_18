package com.alibaba.fastjson.util;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KClassImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TypeUtils {
    public static boolean compatibleWithJavaBean = false;
    private static volatile Map<Class, String[]> kotlinIgnores = null;
    private static volatile boolean kotlinIgnores_error = false;
    private static volatile boolean kotlin_class_klass_error = false;
    private static volatile boolean kotlin_error = false;
    private static volatile Constructor kotlin_kclass_constructor = null;
    private static volatile Method kotlin_kclass_getConstructors = null;
    private static volatile Method kotlin_kfunction_getParameters = null;
    private static volatile Method kotlin_kparameter_getName = null;
    private static volatile Class kotlin_metadata = null;
    private static volatile boolean kotlin_metadata_error = false;
    private static final ConcurrentMap<String, Class<?>> mappings;
    private static boolean setAccessibleEnable = true;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(36, 0.75f, 1);
        mappings = concurrentHashMap;
        concurrentHashMap.put("byte", Byte.TYPE);
        concurrentHashMap.put("short", Short.TYPE);
        concurrentHashMap.put("int", Integer.TYPE);
        concurrentHashMap.put("long", Long.TYPE);
        concurrentHashMap.put("float", Float.TYPE);
        concurrentHashMap.put("double", Double.TYPE);
        concurrentHashMap.put("boolean", Boolean.TYPE);
        concurrentHashMap.put("char", Character.TYPE);
        concurrentHashMap.put("[byte", byte[].class);
        concurrentHashMap.put("[short", short[].class);
        concurrentHashMap.put("[int", int[].class);
        concurrentHashMap.put("[long", long[].class);
        concurrentHashMap.put("[float", float[].class);
        concurrentHashMap.put("[double", double[].class);
        concurrentHashMap.put("[boolean", boolean[].class);
        concurrentHashMap.put("[char", char[].class);
        concurrentHashMap.put("[B", byte[].class);
        concurrentHashMap.put("[S", short[].class);
        concurrentHashMap.put("[I", int[].class);
        concurrentHashMap.put("[J", long[].class);
        concurrentHashMap.put("[F", float[].class);
        concurrentHashMap.put("[D", double[].class);
        concurrentHashMap.put("[C", char[].class);
        concurrentHashMap.put("[Z", boolean[].class);
        concurrentHashMap.put("java.util.HashMap", HashMap.class);
        concurrentHashMap.put("java.util.TreeMap", TreeMap.class);
        concurrentHashMap.put("java.util.Date", Date.class);
        concurrentHashMap.put("com.alibaba.fastjson.JSONObject", JSONObject.class);
        concurrentHashMap.put("java.util.concurrent.ConcurrentHashMap", ConcurrentHashMap.class);
        concurrentHashMap.put("java.text.SimpleDateFormat", SimpleDateFormat.class);
        concurrentHashMap.put("java.lang.StackTraceElement", StackTraceElement.class);
        concurrentHashMap.put("java.lang.RuntimeException", RuntimeException.class);
    }

    public static final <T> T cast(Object obj, Class<T> cls, ParserConfig parserConfig) {
        return (T) cast(obj, cls, parserConfig, 0);
    }

    public static final BigDecimal castToBigDecimal(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger) obj);
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return new BigDecimal(string);
    }

    public static final BigInteger castToBigInteger(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return new BigInteger(string);
    }

    public static final Boolean castToBoolean(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(str) || SplashScreen.track.spmD.equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException(a.c(obj, "can not cast to int, value : "));
    }

    public static final Byte castToByte(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to byte, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    public static final byte[] castToBytes(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to int, value : "));
        }
        String str = (String) obj;
        return JSONLexer.decodeFast(str, 0, str.length());
    }

    public static final Character castToChar(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to byte, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new JSONException(a.c(obj, "can not cast to byte, value : "));
    }

    public static final Date castToDate(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        long jLongValue = obj instanceof Number ? ((Number) obj).longValue() : -1L;
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.indexOf(45) != -1) {
                if (str2.length() == JSON.DEFFAULT_DATE_FORMAT.length()) {
                    str = JSON.DEFFAULT_DATE_FORMAT;
                } else if (str2.length() == 10) {
                    str = "yyyy-MM-dd";
                } else if (str2.length() == 19) {
                    str = "yyyy-MM-dd HH:mm:ss";
                } else {
                    str = (str2.length() == 29 && str2.charAt(26) == ':' && str2.charAt(28) == '0') ? "yyyy-MM-dd'T'HH:mm:ss.SSSXXX" : "yyyy-MM-dd HH:mm:ss.SSS";
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, JSON.defaultLocale);
                simpleDateFormat.setTimeZone(JSON.defaultTimeZone);
                try {
                    return simpleDateFormat.parse(str2);
                } catch (ParseException unused) {
                    throw new JSONException("can not cast to Date, value : ".concat(str2));
                }
            }
            if (str2.length() == 0 || "null".equals(str2)) {
                return null;
            }
            jLongValue = Long.parseLong(str2);
        }
        if (jLongValue >= 0) {
            return new Date(jLongValue);
        }
        throw new JSONException(a.c(obj, "can not cast to Date, value : "));
    }

    public static final Double castToDouble(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to double, value : "));
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(string));
    }

    public static final <T> T castToEnum(Object obj, Class<T> cls, ParserConfig parserConfig) {
        try {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() == 0) {
                    return null;
                }
                return (T) Enum.valueOf(cls, str);
            }
            if (obj instanceof Number) {
                int iIntValue = ((Number) obj).intValue();
                T[] enumConstants = cls.getEnumConstants();
                if (iIntValue < enumConstants.length) {
                    return enumConstants[iIntValue];
                }
            }
            throw new JSONException("can not cast to : ".concat(cls.getName()));
        } catch (Exception e10) {
            throw new JSONException("can not cast to : ".concat(cls.getName()), e10);
        }
    }

    public static final Float castToFloat(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to float, value : "));
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string)) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(string));
    }

    public static final Integer castToInt(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to int, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str)) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    public static final <T> T castToJavaBean(Object obj, Class<T> cls) {
        return (T) cast(obj, (Class) cls, ParserConfig.global);
    }

    public static final Long castToLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            try {
                return Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                JSONLexer jSONLexer = new JSONLexer(str);
                Calendar calendar = jSONLexer.scanISO8601DateIfMatch(false) ? jSONLexer.calendar : null;
                jSONLexer.close();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        throw new JSONException(a.c(obj, "can not cast to long, value : "));
    }

    public static final Short castToShort(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            throw new JSONException(a.c(obj, "can not cast to short, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    public static final String castToString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:103:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x0248  */
    /* JADX WARN: Code duplicated, block: B:110:0x0257  */
    /* JADX WARN: Code duplicated, block: B:113:0x0265  */
    /* JADX WARN: Code duplicated, block: B:115:0x026c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0274  */
    /* JADX WARN: Code duplicated, block: B:119:0x027b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0286  */
    /* JADX WARN: Code duplicated, block: B:123:0x028a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0294  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:141:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:148:0x0300  */
    /* JADX WARN: Code duplicated, block: B:150:0x0316  */
    /* JADX WARN: Code duplicated, block: B:152:0x0320  */
    /* JADX WARN: Code duplicated, block: B:156:0x0337 A[PHI: r6 r7
      0x0337: PHI (r6v17 int) = (r6v9 int), (r6v19 int) binds: [B:144:0x02f6, B:149:0x0314] A[DONT_GENERATE, DONT_INLINE]
      0x0337: PHI (r7v28 int) = (r7v15 int), (r7v31 int) binds: [B:144:0x02f6, B:149:0x0314] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:157:0x0343  */
    /* JADX WARN: Code duplicated, block: B:159:0x0350 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0359  */
    /* JADX WARN: Code duplicated, block: B:163:0x035d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0398  */
    /* JADX WARN: Code duplicated, block: B:173:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:211:0x0453 A[PHI: r1 r6 r7
      0x0453: PHI (r1v33 java.lang.String) = (r1v26 java.lang.String), (r1v26 java.lang.String), (r1v35 java.lang.String) binds: [B:199:0x041d, B:204:0x043b, B:206:0x0441] A[DONT_GENERATE, DONT_INLINE]
      0x0453: PHI (r6v12 int) = (r6v10 int), (r6v15 int), (r6v15 int) binds: [B:199:0x041d, B:204:0x043b, B:206:0x0441] A[DONT_GENERATE, DONT_INLINE]
      0x0453: PHI (r7v18 int) = (r7v16 int), (r7v21 int), (r7v21 int) binds: [B:199:0x041d, B:204:0x043b, B:206:0x0441] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:294:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x05c9 A[LOOP:11: B:295:0x05c7->B:296:0x05c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:300:0x05e5 A[LOOP:12: B:298:0x05df->B:300:0x05e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:302:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x0294, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:294:0x05c5, please report this as an issue */
    public static List<FieldInfo> computeGetters(Class<?> cls, int i10, boolean z10, JSONType jSONType, Map<String, String> map, boolean z11, boolean z12, boolean z13, PropertyNamingStrategy propertyNamingStrategy) {
        LinkedHashMap linkedHashMap;
        String[] strArrOrders;
        boolean z14;
        Iterator it;
        int i11;
        boolean z15;
        int i12;
        int i13;
        String[] strArr;
        HashMap map2;
        Annotation[][] annotationArr;
        String[] strArr2;
        JSONField jSONField;
        Constructor<?>[] constructorArr;
        short[] sArr;
        Class<JSONField> cls2;
        int iOrdinal;
        int iOf;
        Iterator it2;
        LinkedHashMap linkedHashMap2;
        Class<? super Object> cls3;
        Field[] fieldArr;
        Class<JSONField> cls4;
        int i14;
        Map<String, String> map3;
        String strSubstring;
        Map<String, String> map4;
        JSONField jSONField2;
        char cCharAt;
        String strDecapitalize;
        Field field;
        Map<String, String> map5;
        int i15;
        JSONField jSONField3;
        boolean z16;
        PropertyNamingStrategy propertyNamingStrategy2;
        JSONField jSONField4;
        Class<JSONField> cls5;
        String strName;
        JSONField jSONField5;
        Constructor<?>[] constructorArr2;
        String[] strArr3;
        Constructor<?>[] constructorArr3;
        int i16;
        Annotation[] annotationArr2;
        LinkedHashMap linkedHashMap3;
        Class<?> cls6 = cls;
        int i17 = i10;
        JSONType jSONType2 = jSONType;
        Map<String, String> map6 = map;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        HashMap map7 = new HashMap();
        Field[] declaredFields = cls6.getDeclaredFields();
        Class<? super Object> cls7 = Object.class;
        Class<JSONField> cls8 = JSONField.class;
        if (z10) {
            linkedHashMap = linkedHashMap4;
        } else {
            boolean zIsKotlin = isKotlin(cls6);
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = cls6; superclass != null && superclass != cls7; superclass = superclass.getSuperclass()) {
                Method[] declaredMethods = superclass.getDeclaredMethods();
                int length = declaredMethods.length;
                int i18 = 0;
                while (i18 < length) {
                    Method method = declaredMethods[i18];
                    Method[] methodArr = declaredMethods;
                    int modifiers = method.getModifiers();
                    if ((modifiers & 8) == 0 && (modifiers & 2) == 0) {
                        linkedHashMap3 = linkedHashMap4;
                        if ((modifiers & 256) == 0 && (modifiers & 4) == 0 && !method.getReturnType().equals(Void.TYPE) && method.getParameterTypes().length == 0 && method.getReturnType() != ClassLoader.class && method.getDeclaringClass() != cls7) {
                            arrayList.add(method);
                        }
                    } else {
                        linkedHashMap3 = linkedHashMap4;
                    }
                    i18++;
                    declaredMethods = methodArr;
                    linkedHashMap4 = linkedHashMap3;
                }
            }
            LinkedHashMap linkedHashMap5 = linkedHashMap4;
            char c10 = 0;
            Iterator it3 = arrayList.iterator();
            Constructor<?>[] constructorArr4 = null;
            String[] strArr4 = null;
            short[] sArr2 = null;
            Annotation[][] parameterAnnotations = null;
            while (it3.hasNext()) {
                Method method2 = (Method) it3.next();
                String name = method2.getName();
                Constructor<?>[] constructorArr5 = constructorArr4;
                if (name.equals("getMetaClass")) {
                    strArr = strArr4;
                    if (method2.getReturnType().getName().equals("groovy.lang.MetaClass")) {
                    }
                    constructorArr4 = constructorArr5;
                    strArr4 = strArr;
                } else {
                    strArr = strArr4;
                }
                JSONField supperMethodAnnotation = z12 ? (JSONField) method2.getAnnotation(cls8) : null;
                if (supperMethodAnnotation == null && z12) {
                    supperMethodAnnotation = getSupperMethodAnnotation(cls6, method2);
                }
                if (zIsKotlin && isKotlinIgnore(cls6, name)) {
                    constructorArr4 = constructorArr5;
                    strArr4 = strArr;
                } else {
                    Class<? super Object> cls9 = cls7;
                    if (supperMethodAnnotation == null && zIsKotlin) {
                        if (constructorArr5 == null) {
                            Constructor<?>[] declaredConstructors = cls6.getDeclaredConstructors();
                            jSONField5 = supperMethodAnnotation;
                            map2 = map7;
                            if (declaredConstructors.length == 1) {
                                parameterAnnotations = declaredConstructors[c10].getParameterAnnotations();
                                String[] koltinConstructorParameters = getKoltinConstructorParameters(cls6);
                                if (koltinConstructorParameters != null) {
                                    strArr3 = new String[koltinConstructorParameters.length];
                                    System.arraycopy(koltinConstructorParameters, 0, strArr3, 0, koltinConstructorParameters.length);
                                    Arrays.sort(strArr3);
                                    sArr2 = new short[koltinConstructorParameters.length];
                                    for (short s10 = 0; s10 < koltinConstructorParameters.length; s10 = (short) (s10 + 1)) {
                                        sArr2[Arrays.binarySearch(strArr3, koltinConstructorParameters[s10])] = s10;
                                    }
                                } else {
                                    strArr3 = koltinConstructorParameters;
                                }
                                constructorArr2 = declaredConstructors;
                            } else {
                                constructorArr5 = declaredConstructors;
                            }
                            if (strArr3 == null && sArr2 != null && name.startsWith("get")) {
                                String strDecapitalize2 = decapitalize(name.substring(3));
                                int iBinarySearch = Arrays.binarySearch(strArr3, strDecapitalize2);
                                constructorArr3 = constructorArr2;
                                if (iBinarySearch >= 0) {
                                    i16 = iBinarySearch;
                                    break;
                                }
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= strArr3.length) {
                                        i16 = iBinarySearch;
                                        break;
                                    }
                                    if (strDecapitalize2.equalsIgnoreCase(strArr3[i19])) {
                                        i16 = i19;
                                        break;
                                    }
                                    i19++;
                                }
                                if (i16 >= 0 && (annotationArr2 = parameterAnnotations[sArr2[i16]]) != null) {
                                    int length2 = annotationArr2.length;
                                    int i20 = 0;
                                    while (true) {
                                        if (i20 < length2) {
                                            Annotation[] annotationArr3 = annotationArr2;
                                            Annotation annotation = annotationArr3[i20];
                                            strArr2 = strArr3;
                                            if (annotation instanceof JSONField) {
                                                constructorArr = constructorArr3;
                                                sArr = sArr2;
                                                annotationArr = parameterAnnotations;
                                                jSONField = (JSONField) annotation;
                                            } else {
                                                i20++;
                                                annotationArr2 = annotationArr3;
                                                strArr3 = strArr2;
                                            }
                                        }
                                        if (jSONField != null) {
                                            if (jSONField.serialize()) {
                                                cls5 = cls8;
                                                iOrdinal = jSONField.ordinal();
                                                iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                                                if (jSONField.name().length() != 0) {
                                                    strName = jSONField.name();
                                                    if (map6 == null && (strName = map6.get(strName)) == null) {
                                                        map3 = map6;
                                                        it2 = it3;
                                                        linkedHashMap2 = linkedHashMap5;
                                                        cls3 = cls9;
                                                        fieldArr = declaredFields;
                                                        c10 = 0;
                                                        cls2 = cls5;
                                                    } else {
                                                        setAccessible(cls6, method2, i17);
                                                        it2 = it3;
                                                        linkedHashMap2 = linkedHashMap5;
                                                        cls3 = cls9;
                                                        cls2 = cls5;
                                                        fieldArr = declaredFields;
                                                        c10 = 0;
                                                        linkedHashMap2.put(strName, new FieldInfo(strName, method2, null, cls6, null, iOrdinal, iOf, jSONField, null, true));
                                                        map3 = map;
                                                    }
                                                } else {
                                                    cls2 = cls5;
                                                }
                                            } else {
                                                map3 = map6;
                                                it2 = it3;
                                                linkedHashMap2 = linkedHashMap5;
                                                cls3 = cls9;
                                                fieldArr = declaredFields;
                                                c10 = 0;
                                                cls2 = cls8;
                                            }
                                            i17 = i10;
                                            cls8 = cls2;
                                            declaredFields = fieldArr;
                                            linkedHashMap5 = linkedHashMap2;
                                            constructorArr4 = constructorArr;
                                            sArr2 = sArr;
                                            map7 = map2;
                                            strArr4 = strArr2;
                                            parameterAnnotations = annotationArr;
                                            cls7 = cls3;
                                            it3 = it2;
                                            map6 = map3;
                                            jSONType2 = jSONType;
                                        } else {
                                            cls2 = cls8;
                                            iOrdinal = 0;
                                            iOf = 0;
                                        }
                                        it2 = it3;
                                        linkedHashMap2 = linkedHashMap5;
                                        cls3 = cls9;
                                        map2 = map2;
                                        fieldArr = declaredFields;
                                        c10 = 0;
                                        if (name.startsWith("get")) {
                                            if (name.length() >= 4) {
                                                if (name.equals("getClass")) {
                                                    map3 = map;
                                                } else {
                                                    cCharAt = name.charAt(3);
                                                    if (Character.isUpperCase(cCharAt)) {
                                                        if (compatibleWithJavaBean) {
                                                            strDecapitalize = decapitalize(name.substring(3));
                                                        } else {
                                                            strDecapitalize = Character.toLowerCase(name.charAt(3)) + name.substring(4);
                                                        }
                                                    } else if (cCharAt == '_') {
                                                        strDecapitalize = name.substring(4);
                                                    } else if (cCharAt == 'f') {
                                                        strDecapitalize = name.substring(3);
                                                    } else {
                                                        if (name.length() < 5 && Character.isUpperCase(name.charAt(4))) {
                                                            strDecapitalize = decapitalize(name.substring(3));
                                                        }
                                                        map3 = map;
                                                        map2 = map2;
                                                    }
                                                    if (isJSONTypeIgnore(cls6, jSONType2, strDecapitalize)) {
                                                        map3 = map;
                                                    } else {
                                                        field = getField(cls6, strDecapitalize, fieldArr, map2);
                                                        if (field != null) {
                                                            if (z12) {
                                                                jSONField4 = (JSONField) field.getAnnotation(cls2);
                                                            } else {
                                                                jSONField4 = null;
                                                            }
                                                            if (jSONField4 == null) {
                                                                cls4 = cls2;
                                                                map5 = map;
                                                                jSONField3 = jSONField4;
                                                                i15 = iOf;
                                                                z16 = false;
                                                            } else if (jSONField4.serialize()) {
                                                                iOrdinal = jSONField4.ordinal();
                                                                iOf = SerializerFeature.of(jSONField4.serialzeFeatures());
                                                                if (jSONField4.name().length() != 0) {
                                                                    strDecapitalize = jSONField4.name();
                                                                    cls4 = cls2;
                                                                    map5 = map;
                                                                    if (map == null && (strDecapitalize = map5.get(strDecapitalize)) == null) {
                                                                        map3 = map5;
                                                                        cls2 = cls4;
                                                                    } else {
                                                                        jSONField3 = jSONField4;
                                                                        i15 = iOf;
                                                                        z16 = true;
                                                                    }
                                                                } else {
                                                                    cls4 = cls2;
                                                                    map5 = map;
                                                                    jSONField3 = jSONField4;
                                                                    i15 = iOf;
                                                                    z16 = false;
                                                                }
                                                            } else {
                                                                map3 = map;
                                                            }
                                                        } else {
                                                            cls4 = cls2;
                                                            map5 = map;
                                                            i15 = iOf;
                                                            jSONField3 = null;
                                                            z16 = false;
                                                        }
                                                        if (propertyNamingStrategy != null || z16) {
                                                            propertyNamingStrategy2 = propertyNamingStrategy;
                                                        } else {
                                                            propertyNamingStrategy2 = propertyNamingStrategy;
                                                            strDecapitalize = propertyNamingStrategy2.translate(strDecapitalize);
                                                        }
                                                        if (map5 == null && (strDecapitalize = map5.get(strDecapitalize)) == null) {
                                                            map2 = map2;
                                                            map3 = map5;
                                                            cls2 = cls4;
                                                        } else {
                                                            String str = strDecapitalize;
                                                            setAccessible(cls6, method2, i10);
                                                            iOf = i15;
                                                            i14 = 3;
                                                            linkedHashMap2.put(str, new FieldInfo(str, method2, field, cls6, null, iOrdinal, iOf, jSONField, jSONField3, z13));
                                                        }
                                                    }
                                                }
                                                i17 = i10;
                                                cls8 = cls2;
                                                declaredFields = fieldArr;
                                                linkedHashMap5 = linkedHashMap2;
                                                constructorArr4 = constructorArr;
                                                sArr2 = sArr;
                                                map7 = map2;
                                                strArr4 = strArr2;
                                                parameterAnnotations = annotationArr;
                                                cls7 = cls3;
                                                it3 = it2;
                                                map6 = map3;
                                                jSONType2 = jSONType;
                                            }
                                            map3 = map;
                                            map2 = map2;
                                            i17 = i10;
                                            cls8 = cls2;
                                            declaredFields = fieldArr;
                                            linkedHashMap5 = linkedHashMap2;
                                            constructorArr4 = constructorArr;
                                            sArr2 = sArr;
                                            map7 = map2;
                                            strArr4 = strArr2;
                                            parameterAnnotations = annotationArr;
                                            cls7 = cls3;
                                            it3 = it2;
                                            map6 = map3;
                                            jSONType2 = jSONType;
                                        } else {
                                            cls4 = cls2;
                                            i14 = 3;
                                        }
                                        if (name.startsWith("is") || name.length() < i14) {
                                            map3 = map;
                                            cls2 = cls4;
                                        } else {
                                            char cCharAt2 = name.charAt(2);
                                            if (Character.isUpperCase(cCharAt2)) {
                                                strSubstring = compatibleWithJavaBean ? decapitalize(name.substring(2)) : Character.toLowerCase(name.charAt(2)) + name.substring(i14);
                                            } else if (cCharAt2 == '_') {
                                                strSubstring = name.substring(i14);
                                            } else if (cCharAt2 == 'f') {
                                                strSubstring = name.substring(2);
                                            } else {
                                                map3 = map;
                                                cls2 = cls4;
                                            }
                                            if (isJSONTypeIgnore(cls6, jSONType2, strSubstring)) {
                                                map3 = map;
                                                cls2 = cls4;
                                            } else {
                                                Field field2 = getField(cls6, strSubstring, fieldArr, map2);
                                                if (field2 == null) {
                                                    map2 = map2;
                                                    field2 = getField(cls6, name, fieldArr, map2);
                                                }
                                                if (field2 != null) {
                                                    cls2 = cls4;
                                                    jSONField2 = z12 ? (JSONField) field2.getAnnotation(cls2) : null;
                                                    if (jSONField2 == null) {
                                                        map4 = map;
                                                    } else {
                                                        if (jSONField2.serialize()) {
                                                            iOrdinal = jSONField2.ordinal();
                                                            iOf = SerializerFeature.of(jSONField2.serialzeFeatures());
                                                            if (jSONField2.name().length() != 0) {
                                                                strSubstring = jSONField2.name();
                                                                if (map != null) {
                                                                    map4 = map;
                                                                    strSubstring = map4.get(strSubstring);
                                                                    if (strSubstring == null) {
                                                                        map3 = map4;
                                                                    }
                                                                } else {
                                                                    map4 = map;
                                                                }
                                                            } else {
                                                                map4 = map;
                                                            }
                                                        } else {
                                                            map3 = map;
                                                        }
                                                        map2 = map2;
                                                    }
                                                } else {
                                                    map4 = map;
                                                    cls2 = cls4;
                                                    jSONField2 = null;
                                                }
                                                if (propertyNamingStrategy != 0) {
                                                    strSubstring = propertyNamingStrategy.translate(strSubstring);
                                                }
                                                if (map4 == null || (strSubstring = map4.get(strSubstring)) != null) {
                                                    setAccessible(cls6, field2, i10);
                                                    setAccessible(cls6, method2, i10);
                                                    map3 = map4;
                                                    map2 = map2;
                                                    linkedHashMap2.put(strSubstring, new FieldInfo(strSubstring, method2, field2, cls6, null, iOrdinal, iOf, jSONField, jSONField2, z13));
                                                } else {
                                                    map3 = map4;
                                                    map2 = map2;
                                                }
                                            }
                                        }
                                        i17 = i10;
                                        cls8 = cls2;
                                        declaredFields = fieldArr;
                                        linkedHashMap5 = linkedHashMap2;
                                        constructorArr4 = constructorArr;
                                        sArr2 = sArr;
                                        map7 = map2;
                                        strArr4 = strArr2;
                                        parameterAnnotations = annotationArr;
                                        cls7 = cls3;
                                        it3 = it2;
                                        map6 = map3;
                                        jSONType2 = jSONType;
                                    }
                                }
                            } else {
                                constructorArr3 = constructorArr2;
                            }
                            strArr2 = strArr3;
                            constructorArr = constructorArr3;
                            annotationArr = parameterAnnotations;
                            jSONField = jSONField5;
                        } else {
                            jSONField5 = supperMethodAnnotation;
                            map2 = map7;
                        }
                        constructorArr2 = constructorArr5;
                        strArr3 = strArr;
                        if (strArr3 == null) {
                            constructorArr3 = constructorArr2;
                            strArr2 = strArr3;
                            constructorArr = constructorArr3;
                            annotationArr = parameterAnnotations;
                            jSONField = jSONField5;
                        } else {
                            constructorArr3 = constructorArr2;
                            strArr2 = strArr3;
                            constructorArr = constructorArr3;
                            annotationArr = parameterAnnotations;
                            jSONField = jSONField5;
                        }
                        if (jSONField != null) {
                            if (jSONField.serialize()) {
                                map3 = map6;
                                it2 = it3;
                                linkedHashMap2 = linkedHashMap5;
                                cls3 = cls9;
                                fieldArr = declaredFields;
                                c10 = 0;
                                cls2 = cls8;
                            } else {
                                cls5 = cls8;
                                iOrdinal = jSONField.ordinal();
                                iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                                if (jSONField.name().length() != 0) {
                                    strName = jSONField.name();
                                    if (map6 == null) {
                                    }
                                    setAccessible(cls6, method2, i17);
                                    it2 = it3;
                                    linkedHashMap2 = linkedHashMap5;
                                    cls3 = cls9;
                                    cls2 = cls5;
                                    fieldArr = declaredFields;
                                    c10 = 0;
                                    linkedHashMap2.put(strName, new FieldInfo(strName, method2, null, cls6, null, iOrdinal, iOf, jSONField, null, true));
                                    map3 = map;
                                } else {
                                    cls2 = cls5;
                                }
                            }
                            i17 = i10;
                            cls8 = cls2;
                            declaredFields = fieldArr;
                            linkedHashMap5 = linkedHashMap2;
                            constructorArr4 = constructorArr;
                            sArr2 = sArr;
                            map7 = map2;
                            strArr4 = strArr2;
                            parameterAnnotations = annotationArr;
                            cls7 = cls3;
                            it3 = it2;
                            map6 = map3;
                            jSONType2 = jSONType;
                        } else {
                            cls2 = cls8;
                            iOrdinal = 0;
                            iOf = 0;
                        }
                        it2 = it3;
                        linkedHashMap2 = linkedHashMap5;
                        cls3 = cls9;
                        map2 = map2;
                        fieldArr = declaredFields;
                        c10 = 0;
                        if (name.startsWith("get")) {
                            if (name.length() >= 4) {
                                if (name.equals("getClass")) {
                                    map3 = map;
                                } else {
                                    cCharAt = name.charAt(3);
                                    if (Character.isUpperCase(cCharAt)) {
                                        if (compatibleWithJavaBean) {
                                            strDecapitalize = decapitalize(name.substring(3));
                                        } else {
                                            strDecapitalize = Character.toLowerCase(name.charAt(3)) + name.substring(4);
                                        }
                                    } else if (cCharAt == '_') {
                                        strDecapitalize = name.substring(4);
                                    } else if (cCharAt == 'f') {
                                        strDecapitalize = name.substring(3);
                                    } else if (name.length() < 5) {
                                    }
                                    if (isJSONTypeIgnore(cls6, jSONType2, strDecapitalize)) {
                                        field = getField(cls6, strDecapitalize, fieldArr, map2);
                                        if (field != null) {
                                            if (z12) {
                                                jSONField4 = (JSONField) field.getAnnotation(cls2);
                                            } else {
                                                jSONField4 = null;
                                            }
                                            if (jSONField4 == null) {
                                                cls4 = cls2;
                                                map5 = map;
                                                jSONField3 = jSONField4;
                                                i15 = iOf;
                                                z16 = false;
                                            } else if (jSONField4.serialize()) {
                                                map3 = map;
                                            } else {
                                                iOrdinal = jSONField4.ordinal();
                                                iOf = SerializerFeature.of(jSONField4.serialzeFeatures());
                                                if (jSONField4.name().length() != 0) {
                                                    strDecapitalize = jSONField4.name();
                                                    cls4 = cls2;
                                                    map5 = map;
                                                    if (map == null) {
                                                    }
                                                    jSONField3 = jSONField4;
                                                    i15 = iOf;
                                                    z16 = true;
                                                } else {
                                                    cls4 = cls2;
                                                    map5 = map;
                                                    jSONField3 = jSONField4;
                                                    i15 = iOf;
                                                    z16 = false;
                                                }
                                            }
                                        } else {
                                            cls4 = cls2;
                                            map5 = map;
                                            i15 = iOf;
                                            jSONField3 = null;
                                            z16 = false;
                                        }
                                        if (propertyNamingStrategy != null) {
                                            propertyNamingStrategy2 = propertyNamingStrategy;
                                        } else {
                                            propertyNamingStrategy2 = propertyNamingStrategy;
                                        }
                                        if (map5 == null) {
                                        }
                                        String str2 = strDecapitalize;
                                        setAccessible(cls6, method2, i10);
                                        iOf = i15;
                                        i14 = 3;
                                        linkedHashMap2.put(str2, new FieldInfo(str2, method2, field, cls6, null, iOrdinal, iOf, jSONField, jSONField3, z13));
                                    } else {
                                        map3 = map;
                                    }
                                }
                                i17 = i10;
                                cls8 = cls2;
                                declaredFields = fieldArr;
                                linkedHashMap5 = linkedHashMap2;
                                constructorArr4 = constructorArr;
                                sArr2 = sArr;
                                map7 = map2;
                                strArr4 = strArr2;
                                parameterAnnotations = annotationArr;
                                cls7 = cls3;
                                it3 = it2;
                                map6 = map3;
                                jSONType2 = jSONType;
                            }
                            map3 = map;
                            map2 = map2;
                            i17 = i10;
                            cls8 = cls2;
                            declaredFields = fieldArr;
                            linkedHashMap5 = linkedHashMap2;
                            constructorArr4 = constructorArr;
                            sArr2 = sArr;
                            map7 = map2;
                            strArr4 = strArr2;
                            parameterAnnotations = annotationArr;
                            cls7 = cls3;
                            it3 = it2;
                            map6 = map3;
                            jSONType2 = jSONType;
                        } else {
                            cls4 = cls2;
                            i14 = 3;
                        }
                        if (name.startsWith("is")) {
                            map3 = map;
                            cls2 = cls4;
                        } else {
                            map3 = map;
                            cls2 = cls4;
                        }
                        i17 = i10;
                        cls8 = cls2;
                        declaredFields = fieldArr;
                        linkedHashMap5 = linkedHashMap2;
                        constructorArr4 = constructorArr;
                        sArr2 = sArr;
                        map7 = map2;
                        strArr4 = strArr2;
                        parameterAnnotations = annotationArr;
                        cls7 = cls3;
                        it3 = it2;
                        map6 = map3;
                        jSONType2 = jSONType;
                    } else {
                        map2 = map7;
                        declaredFields = declaredFields;
                        annotationArr = parameterAnnotations;
                        strArr2 = strArr;
                        jSONField = supperMethodAnnotation;
                        constructorArr = constructorArr5;
                    }
                    sArr = sArr2;
                    if (jSONField != null) {
                        if (jSONField.serialize()) {
                            map3 = map6;
                            it2 = it3;
                            linkedHashMap2 = linkedHashMap5;
                            cls3 = cls9;
                            fieldArr = declaredFields;
                            c10 = 0;
                            cls2 = cls8;
                        } else {
                            cls5 = cls8;
                            iOrdinal = jSONField.ordinal();
                            iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                            if (jSONField.name().length() != 0) {
                                strName = jSONField.name();
                                if (map6 == null) {
                                }
                                setAccessible(cls6, method2, i17);
                                it2 = it3;
                                linkedHashMap2 = linkedHashMap5;
                                cls3 = cls9;
                                cls2 = cls5;
                                fieldArr = declaredFields;
                                c10 = 0;
                                linkedHashMap2.put(strName, new FieldInfo(strName, method2, null, cls6, null, iOrdinal, iOf, jSONField, null, true));
                                map3 = map;
                            } else {
                                cls2 = cls5;
                            }
                        }
                        i17 = i10;
                        cls8 = cls2;
                        declaredFields = fieldArr;
                        linkedHashMap5 = linkedHashMap2;
                        constructorArr4 = constructorArr;
                        sArr2 = sArr;
                        map7 = map2;
                        strArr4 = strArr2;
                        parameterAnnotations = annotationArr;
                        cls7 = cls3;
                        it3 = it2;
                        map6 = map3;
                        jSONType2 = jSONType;
                    } else {
                        cls2 = cls8;
                        iOrdinal = 0;
                        iOf = 0;
                    }
                    it2 = it3;
                    linkedHashMap2 = linkedHashMap5;
                    cls3 = cls9;
                    map2 = map2;
                    fieldArr = declaredFields;
                    c10 = 0;
                    if (name.startsWith("get")) {
                        if (name.length() >= 4) {
                            if (name.equals("getClass")) {
                                map3 = map;
                            } else {
                                cCharAt = name.charAt(3);
                                if (Character.isUpperCase(cCharAt)) {
                                    if (compatibleWithJavaBean) {
                                        strDecapitalize = decapitalize(name.substring(3));
                                    } else {
                                        strDecapitalize = Character.toLowerCase(name.charAt(3)) + name.substring(4);
                                    }
                                } else if (cCharAt == '_') {
                                    strDecapitalize = name.substring(4);
                                } else if (cCharAt == 'f') {
                                    strDecapitalize = name.substring(3);
                                } else if (name.length() < 5) {
                                }
                                if (isJSONTypeIgnore(cls6, jSONType2, strDecapitalize)) {
                                    field = getField(cls6, strDecapitalize, fieldArr, map2);
                                    if (field != null) {
                                        if (z12) {
                                            jSONField4 = (JSONField) field.getAnnotation(cls2);
                                        } else {
                                            jSONField4 = null;
                                        }
                                        if (jSONField4 == null) {
                                            cls4 = cls2;
                                            map5 = map;
                                            jSONField3 = jSONField4;
                                            i15 = iOf;
                                            z16 = false;
                                        } else if (jSONField4.serialize()) {
                                            map3 = map;
                                        } else {
                                            iOrdinal = jSONField4.ordinal();
                                            iOf = SerializerFeature.of(jSONField4.serialzeFeatures());
                                            if (jSONField4.name().length() != 0) {
                                                strDecapitalize = jSONField4.name();
                                                cls4 = cls2;
                                                map5 = map;
                                                if (map == null) {
                                                }
                                                jSONField3 = jSONField4;
                                                i15 = iOf;
                                                z16 = true;
                                            } else {
                                                cls4 = cls2;
                                                map5 = map;
                                                jSONField3 = jSONField4;
                                                i15 = iOf;
                                                z16 = false;
                                            }
                                        }
                                    } else {
                                        cls4 = cls2;
                                        map5 = map;
                                        i15 = iOf;
                                        jSONField3 = null;
                                        z16 = false;
                                    }
                                    if (propertyNamingStrategy != null) {
                                        propertyNamingStrategy2 = propertyNamingStrategy;
                                    } else {
                                        propertyNamingStrategy2 = propertyNamingStrategy;
                                    }
                                    if (map5 == null) {
                                    }
                                    String str3 = strDecapitalize;
                                    setAccessible(cls6, method2, i10);
                                    iOf = i15;
                                    i14 = 3;
                                    linkedHashMap2.put(str3, new FieldInfo(str3, method2, field, cls6, null, iOrdinal, iOf, jSONField, jSONField3, z13));
                                } else {
                                    map3 = map;
                                }
                            }
                            i17 = i10;
                            cls8 = cls2;
                            declaredFields = fieldArr;
                            linkedHashMap5 = linkedHashMap2;
                            constructorArr4 = constructorArr;
                            sArr2 = sArr;
                            map7 = map2;
                            strArr4 = strArr2;
                            parameterAnnotations = annotationArr;
                            cls7 = cls3;
                            it3 = it2;
                            map6 = map3;
                            jSONType2 = jSONType;
                        }
                        map3 = map;
                        map2 = map2;
                        i17 = i10;
                        cls8 = cls2;
                        declaredFields = fieldArr;
                        linkedHashMap5 = linkedHashMap2;
                        constructorArr4 = constructorArr;
                        sArr2 = sArr;
                        map7 = map2;
                        strArr4 = strArr2;
                        parameterAnnotations = annotationArr;
                        cls7 = cls3;
                        it3 = it2;
                        map6 = map3;
                        jSONType2 = jSONType;
                    } else {
                        cls4 = cls2;
                        i14 = 3;
                    }
                    if (name.startsWith("is")) {
                        map3 = map;
                        cls2 = cls4;
                    } else {
                        map3 = map;
                        cls2 = cls4;
                    }
                    i17 = i10;
                    cls8 = cls2;
                    declaredFields = fieldArr;
                    linkedHashMap5 = linkedHashMap2;
                    constructorArr4 = constructorArr;
                    sArr2 = sArr;
                    map7 = map2;
                    strArr4 = strArr2;
                    parameterAnnotations = annotationArr;
                    cls7 = cls3;
                    it3 = it2;
                    map6 = map3;
                    jSONType2 = jSONType;
                }
            }
            linkedHashMap = linkedHashMap5;
        }
        Field[] fieldArr2 = declaredFields;
        Class<? super Object> cls10 = cls7;
        Map<String, String> map8 = map6;
        Class<JSONField> cls11 = cls8;
        ArrayList<Field> arrayList2 = new ArrayList(fieldArr2.length);
        for (Field field3 : fieldArr2) {
            if ((field3.getModifiers() & 8) == 0 && !field3.getName().equals("this$0") && (field3.getModifiers() & 1) != 0) {
                arrayList2.add(field3);
            }
        }
        Class<? super Object> superclass2 = cls6.getSuperclass();
        while (superclass2 != null) {
            Class<? super Object> cls12 = cls10;
            if (superclass2 == cls12) {
                break;
            }
            for (Field field4 : superclass2.getDeclaredFields()) {
                if ((field4.getModifiers() & 8) == 0 && (field4.getModifiers() & 1) != 0) {
                    arrayList2.add(field4);
                }
            }
            superclass2 = superclass2.getSuperclass();
            cls10 = cls12;
        }
        for (Field field5 : arrayList2) {
            JSONField jSONField6 = z12 ? (JSONField) field5.getAnnotation(cls11) : null;
            String name2 = field5.getName();
            if (jSONField6 == null) {
                i12 = 0;
                i13 = 0;
            } else if (jSONField6.serialize()) {
                int iOrdinal2 = jSONField6.ordinal();
                int iOf2 = SerializerFeature.of(jSONField6.serialzeFeatures());
                if (jSONField6.name().length() != 0) {
                    name2 = jSONField6.name();
                }
                i13 = iOf2;
                i12 = iOrdinal2;
            }
            if (map8 == null || (name2 = map8.get(name2)) != null) {
                if (propertyNamingStrategy != null) {
                    name2 = propertyNamingStrategy.translate(name2);
                }
                String str4 = name2;
                if (!linkedHashMap.containsKey(str4)) {
                    setAccessible(cls6, field5, i10);
                    linkedHashMap.put(str4, new FieldInfo(str4, null, field5, cls6, null, i12, i13, null, jSONField6, z13));
                }
                cls6 = cls;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (jSONType != null) {
            strArrOrders = jSONType.orders();
            if (strArrOrders != null && strArrOrders.length == linkedHashMap.size()) {
                int length3 = strArrOrders.length;
                int i21 = 0;
                while (true) {
                    if (i21 >= length3) {
                        z15 = true;
                        break;
                    }
                    if (!linkedHashMap.containsKey(strArrOrders[i21])) {
                        z15 = false;
                        break;
                    }
                    i21++;
                }
                z14 = z15;
            }
            if (z14) {
                for (String str5 : strArrOrders) {
                    arrayList3.add((FieldInfo) linkedHashMap.get(str5));
                }
            } else {
                it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    arrayList3.add((FieldInfo) it.next());
                }
                if (z11) {
                    Collections.sort(arrayList3);
                }
            }
            return arrayList3;
        }
        strArrOrders = null;
        z14 = false;
        if (z14) {
            while (i11 < r2) {
                arrayList3.add((FieldInfo) linkedHashMap.get(str5));
            }
        } else {
            it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                arrayList3.add((FieldInfo) it.next());
            }
            if (z11) {
                Collections.sort(arrayList3);
            }
        }
        return arrayList3;
    }

    public static String decapitalize(String str) {
        if (str == null || str.length() == 0 || (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0)))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static Object defaultValue(Class<?> cls) {
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        return cls == Character.TYPE ? '0' : null;
    }

    public static long fnv_64_lower(String str) {
        long j10 = -3750763034362895579L;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '_' && cCharAt != '-') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                }
                j10 = (j10 ^ ((long) cCharAt)) * 1099511628211L;
            }
        }
        return j10;
    }

    public static boolean getArgument(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            Type type = typeArr[i10];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (getArgument(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i10] = new ParameterizedTypeImpl(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType());
                    z10 = true;
                }
            } else if (type instanceof TypeVariable) {
                for (int i11 = 0; i11 < typeVariableArr.length; i11++) {
                    if (type.equals(typeVariableArr[i11])) {
                        typeArr[i10] = typeArr2[i11];
                        z10 = true;
                    }
                }
            }
        }
        return z10;
    }

    public static Class<?> getClass(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getClass(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            return (Class) ((TypeVariable) type).getBounds()[0];
        }
        if (!(type instanceof WildcardType)) {
            return Object.class;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        return upperBounds.length == 1 ? getClass(upperBounds[0]) : Object.class;
    }

    public static Class<?> getClassFromMapping(String str) {
        return mappings.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    public static Type getCollectionItemType(Type type) {
        Type collectionItemType;
        if (type instanceof ParameterizedType) {
            collectionItemType = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (collectionItemType instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) collectionItemType).getUpperBounds();
                if (upperBounds.length == 1) {
                    collectionItemType = upperBounds[0];
                }
            }
        } else if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.getName().startsWith("java.")) {
                collectionItemType = null;
            } else {
                collectionItemType = getCollectionItemType(cls.getGenericSuperclass());
            }
        } else {
            collectionItemType = null;
        }
        return collectionItemType == null ? Object.class : collectionItemType;
    }

    public static Field getField(Class<?> cls, String str, Field[] fieldArr) {
        return getField(cls, str, fieldArr, null);
    }

    private static Field getField0(Class<?> cls, String str, Field[] fieldArr, Map<Class<?>, Field[]> map) {
        char cCharAt;
        char cCharAt2;
        for (Field field : fieldArr) {
            String name = field.getName();
            if (str.equals(name) || (str.length() > 2 && (cCharAt = str.charAt(0)) >= 'a' && cCharAt <= 'z' && (cCharAt2 = str.charAt(1)) >= 'A' && cCharAt2 <= 'Z' && str.equalsIgnoreCase(name))) {
                return field;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        Field[] declaredFields = map != null ? map.get(superclass) : null;
        if (declaredFields == null) {
            declaredFields = superclass.getDeclaredFields();
            if (map != null) {
                map.put(superclass, declaredFields);
            }
        }
        return getField(superclass, str, declaredFields, map);
    }

    public static Type getGenericParamType(Type type) {
        return type instanceof Class ? getGenericParamType(((Class) type).getGenericSuperclass()) : type;
    }

    public static String[] getKoltinConstructorParameters(Class cls) {
        if (kotlin_kclass_constructor == null && !kotlin_class_klass_error) {
            try {
                int i10 = KClassImpl.a;
                kotlin_kclass_constructor = KClassImpl.class.getConstructor(Class.class);
                kotlin_kclass_getConstructors = KClassImpl.class.getMethod("getConstructors", new Class[0]);
                kotlin_kfunction_getParameters = KFunction.class.getMethod("getParameters", new Class[0]);
                kotlin_kparameter_getName = KParameter.class.getMethod("getName", new Class[0]);
            } catch (Throwable unused) {
                kotlin_class_klass_error = true;
            }
        }
        if (kotlin_kclass_constructor == null || kotlin_error) {
            return null;
        }
        try {
            Iterator it = ((Iterable) kotlin_kclass_getConstructors.invoke(kotlin_kclass_constructor.newInstance(cls), new Object[0])).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) kotlin_kfunction_getParameters.invoke(next, new Object[0]);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            List list2 = (List) kotlin_kfunction_getParameters.invoke(obj, new Object[0]);
            String[] strArr = new String[list2.size()];
            for (int i11 = 0; i11 < list2.size(); i11++) {
                strArr[i11] = (String) kotlin_kparameter_getName.invoke(list2.get(i11), new Object[0]);
            }
            return strArr;
        } catch (Throwable unused2) {
            kotlin_error = true;
            return null;
        }
    }

    public static JSONField getSupperMethodAnnotation(Class<?> cls, Method method) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Method method2 : cls2.getMethods()) {
                if (method2.getName().equals(method.getName())) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes.length == parameterTypes2.length) {
                        int i10 = 0;
                        while (true) {
                            if (i10 >= parameterTypes.length) {
                                JSONField jSONField = (JSONField) method2.getAnnotation(JSONField.class);
                                if (jSONField == null) {
                                    break;
                                }
                                return jSONField;
                            }
                            if (!parameterTypes[i10].equals(parameterTypes2[i10])) {
                                break;
                            }
                            i10++;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= parameterTypes3.length) {
                            JSONField jSONField2 = (JSONField) method3.getAnnotation(JSONField.class);
                            if (jSONField2 == null) {
                                break;
                            }
                            return jSONField2;
                        }
                        if (!parameterTypes4[i11].equals(parameterTypes3[i11])) {
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        return null;
    }

    public static boolean isGenericParamType(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && isGenericParamType(genericSuperclass);
    }

    private static boolean isJSONTypeIgnore(Class<?> cls, JSONType jSONType, String str) {
        if (jSONType != null && jSONType.ignores() != null) {
            for (String str2 : jSONType.ignores()) {
                if (str.equalsIgnoreCase(str2)) {
                    return true;
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        return (superclass == Object.class || superclass == null || !isJSONTypeIgnore(superclass, (JSONType) superclass.getAnnotation(JSONType.class), str)) ? false : true;
    }

    public static boolean isKotlin(Class cls) {
        if (kotlin_metadata == null && !kotlin_metadata_error) {
            try {
                kotlin_metadata = Metadata.class;
            } catch (Throwable unused) {
                kotlin_metadata_error = true;
            }
        }
        if (kotlin_metadata == null) {
            return false;
        }
        return cls.isAnnotationPresent(kotlin_metadata);
    }

    private static boolean isKotlinIgnore(Class cls, String str) {
        String[] strArr;
        if (kotlinIgnores == null && !kotlinIgnores_error) {
            try {
                HashMap map = new HashMap();
                CharRange.a aVar = CharRange.Companion;
                map.put(CharRange.class, new String[]{"getEndInclusive", "isEmpty"});
                IntRange.a aVar2 = IntRange.Companion;
                map.put(IntRange.class, new String[]{"getEndInclusive", "isEmpty"});
                LongRange.a aVar3 = LongRange.Companion;
                map.put(LongRange.class, new String[]{"getEndInclusive", "isEmpty"});
                map.put(Class.forName("kotlin.ranges.ClosedFloatRange"), new String[]{"getEndInclusive", "isEmpty"});
                map.put(Class.forName("kotlin.ranges.ClosedDoubleRange"), new String[]{"getEndInclusive", "isEmpty"});
                kotlinIgnores = map;
            } catch (Throwable unused) {
                kotlinIgnores_error = true;
            }
        }
        return (kotlinIgnores == null || (strArr = kotlinIgnores.get(cls)) == null || Arrays.binarySearch(strArr, str) < 0) ? false : true;
    }

    public static Class<?> loadClass(String str, ClassLoader classLoader) {
        return loadClass(str, classLoader, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean setAccessible(Class<?> cls, Member member, int i10) {
        if (member != 0 && setAccessibleEnable) {
            Class<? super Object> superclass = cls.getSuperclass();
            if ((superclass == null || superclass == Object.class) && (member.getModifiers() & 1) != 0 && (i10 & 1) != 0) {
                return false;
            }
            try {
                ((AccessibleObject) member).setAccessible(true);
                return true;
            } catch (AccessControlException unused) {
                setAccessibleEnable = false;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T cast(Object obj, Class<T> cls, ParserConfig parserConfig, int i10) {
        Object obj2;
        if (obj == 0) {
            return null;
        }
        if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        }
        if (cls != obj.getClass()) {
            if (!(obj instanceof Map)) {
                int i11 = 0;
                if (cls.isArray()) {
                    if (obj instanceof Collection) {
                        Collection collection = (Collection) obj;
                        T t7 = (T) Array.newInstance(cls.getComponentType(), collection.size());
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            Array.set(t7, i11, cast(it.next(), (Class) cls.getComponentType(), parserConfig));
                            i11++;
                        }
                        return t7;
                    }
                    if (cls == byte[].class) {
                        return (T) castToBytes(obj);
                    }
                }
                if (!cls.isAssignableFrom(obj.getClass())) {
                    if (cls == Boolean.TYPE || cls == Boolean.class) {
                        return (T) castToBoolean(obj);
                    }
                    if (cls == Byte.TYPE || cls == Byte.class) {
                        return (T) castToByte(obj);
                    }
                    if ((cls == Character.TYPE || cls == Character.class) && (obj instanceof String)) {
                        String str = (String) obj;
                        if (str.length() == 1) {
                            return (T) Character.valueOf(str.charAt(0));
                        }
                    }
                    if (cls == Short.TYPE || cls == Short.class) {
                        return (T) castToShort(obj);
                    }
                    if (cls == Integer.TYPE || cls == Integer.class) {
                        return (T) castToInt(obj);
                    }
                    if (cls == Long.TYPE || cls == Long.class) {
                        return (T) castToLong(obj);
                    }
                    if (cls == Float.TYPE || cls == Float.class) {
                        return (T) castToFloat(obj);
                    }
                    if (cls == Double.TYPE || cls == Double.class) {
                        return (T) castToDouble(obj);
                    }
                    if (cls == String.class) {
                        return (T) castToString(obj);
                    }
                    if (cls == BigDecimal.class) {
                        return (T) castToBigDecimal(obj);
                    }
                    if (cls == BigInteger.class) {
                        return (T) castToBigInteger(obj);
                    }
                    if (cls == Date.class) {
                        return (T) castToDate(obj);
                    }
                    if (cls.isEnum()) {
                        return (T) castToEnum(obj, cls, parserConfig);
                    }
                    if (Calendar.class.isAssignableFrom(cls)) {
                        Date dateCastToDate = castToDate(obj);
                        if (cls == Calendar.class) {
                            obj2 = (T) Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
                        } else {
                            try {
                                obj2 = (T) ((Calendar) cls.newInstance());
                            } catch (Exception e10) {
                                throw new JSONException("can not cast to : ".concat(cls.getName()), e10);
                            }
                        }
                        ((Calendar) obj2).setTime(dateCastToDate);
                        return (T) obj2;
                    }
                    if (obj instanceof String) {
                        String str2 = (String) obj;
                        if (str2.length() == 0 || "null".equals(str2)) {
                            return null;
                        }
                        if (cls == Currency.class) {
                            return (T) Currency.getInstance(str2);
                        }
                    }
                    throw new JSONException("can not cast to : ".concat(cls.getName()));
                }
            } else if (cls != Map.class) {
                Map map = (Map) obj;
                if (cls != Object.class || map.containsKey(JSON.DEFAULT_TYPE_KEY)) {
                    return (T) castToJavaBean(map, cls, parserConfig, i10);
                }
            }
        }
        return obj;
    }

    public static final <T> T castToJavaBean(Map<String, Object> map, Class<T> cls, ParserConfig parserConfig) {
        return (T) castToJavaBean(map, cls, parserConfig, 0);
    }

    public static Field getField(Class<?> cls, String str, Field[] fieldArr, Map<Class<?>, Field[]> map) {
        Field field0 = getField0(cls, str, fieldArr, map);
        if (field0 == null) {
            field0 = getField0(cls, android.taobao.windvane.embed.a.c("_", str), fieldArr, map);
        }
        if (field0 == null) {
            field0 = getField0(cls, android.taobao.windvane.embed.a.c("m_", str), fieldArr, map);
        }
        if (field0 != null) {
            return field0;
        }
        return getField0(cls, "m" + str.substring(0, 1).toUpperCase() + str.substring(1), fieldArr, map);
    }

    public static Class<?> loadClass(String str, ClassLoader classLoader, boolean z10) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() >= 256) {
            throw new JSONException("className too long. ".concat(str));
        }
        ConcurrentMap<String, Class<?>> concurrentMap = mappings;
        Class<?> clsLoadClass = concurrentMap.get(str);
        if (clsLoadClass != null) {
            return clsLoadClass;
        }
        if (str.charAt(0) == '[') {
            return Array.newInstance(loadClass(str.substring(1), classLoader), 0).getClass();
        }
        if (str.startsWith("L") && str.endsWith(";")) {
            return loadClass(str.substring(1, str.length() - 1), classLoader);
        }
        if (classLoader != null) {
            try {
                clsLoadClass = classLoader.loadClass(str);
                if (!z10) {
                    return clsLoadClass;
                }
                concurrentMap.put(str, clsLoadClass);
                return clsLoadClass;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null && contextClassLoader != classLoader) {
                clsLoadClass = contextClassLoader.loadClass(str);
                if (z10) {
                    mappings.put(str, clsLoadClass);
                }
                return clsLoadClass;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            clsLoadClass = Class.forName(str);
            mappings.put(str, clsLoadClass);
            return clsLoadClass;
        } catch (Exception e12) {
            e12.printStackTrace();
            return clsLoadClass;
        }
    }

    public static final <T> T castToJavaBean(Map<String, Object> map, Class<T> cls, ParserConfig parserConfig, int i10) {
        JSONObject jSONObject;
        int iIntValue = 0;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                if (number != null) {
                    iIntValue = number.intValue();
                }
                return (T) new StackTraceElement(str, str2, str3, iIntValue);
            }
            Object obj = map.get(JSON.DEFAULT_TYPE_KEY);
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (parserConfig == null) {
                    parserConfig = ParserConfig.global;
                }
                Class<?> clsCheckAutoType = parserConfig.checkAutoType(str4, null, i10);
                if (clsCheckAutoType != null) {
                    if (!clsCheckAutoType.equals(cls)) {
                        return (T) castToJavaBean(map, clsCheckAutoType, parserConfig, i10);
                    }
                } else {
                    throw new ClassNotFoundException(str4 + " not found");
                }
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                    jSONObject = (JSONObject) map;
                } else {
                    jSONObject = new JSONObject(map);
                }
                if (parserConfig == null) {
                    parserConfig = ParserConfig.getGlobalInstance();
                }
                return parserConfig.getDeserializer(cls) != null ? (T) JSON.parseObject(JSON.toJSONString(jSONObject), cls) : (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, jSONObject);
            }
            if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            }
            if (parserConfig == null) {
                parserConfig = ParserConfig.global;
            }
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
            if (javaBeanDeserializer != null) {
                return (T) javaBeanDeserializer.createInstance(map, parserConfig);
            }
            throw new JSONException("can not get javaBeanDeserializer");
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T cast(Object obj, Type type, ParserConfig parserConfig) {
        if (obj == 0) {
            return null;
        }
        if (type instanceof Class) {
            return (T) cast(obj, (Class) type, parserConfig);
        }
        if (type instanceof ParameterizedType) {
            return (T) cast(obj, (ParameterizedType) type, parserConfig);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new JSONException("can not cast to : " + type);
    }

    /* JADX WARN: Type inference failed for: r8v5, types: [T, java.util.HashMap] */
    public static final <T> T cast(Object obj, ParameterizedType parameterizedType, ParserConfig parserConfig) {
        T t7;
        Type rawType = parameterizedType.getRawType();
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                if (rawType != Set.class && rawType != HashSet.class) {
                    if (rawType == TreeSet.class) {
                        t7 = (T) new TreeSet();
                    } else {
                        t7 = (T) new ArrayList();
                    }
                } else {
                    t7 = (T) new HashSet();
                }
                Iterator<T> it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    ((Collection) t7).add(cast(it.next(), type, parserConfig));
                }
                return t7;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            Type type3 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                ?? r10 = (T) new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    r10.put(cast(entry.getKey(), type2, parserConfig), cast(entry.getValue(), type3, parserConfig));
                }
                return r10;
            }
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
        }
        if (parameterizedType.getActualTypeArguments().length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return (T) cast(obj, rawType, parserConfig);
        }
        throw new JSONException("can not cast to : " + parameterizedType);
    }
}
