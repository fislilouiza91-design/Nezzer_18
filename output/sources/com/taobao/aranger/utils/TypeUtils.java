package com.taobao.aranger.utils;

import aa0.z0;
import android.content.ComponentName;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.app.q;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.annotation.type.ServiceName;
import com.taobao.aranger.core.ipc.provider.ARangerProvider;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import com.taobao.ju.track.impl.TrackImpl;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class TypeUtils {
    private TypeUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean arrayContainsAnnotation(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        if (annotationArr != null && cls != null) {
            for (Annotation annotation : annotationArr) {
                if (cls.isInstance(annotation)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String basicNameConvert(String str) {
        str.getClass();
        switch (str) {
            case "java.lang.Integer":
                return "int";
            case "java.lang.Float":
                return "float";
            case "java.lang.Short":
                return "short";
            case "java.lang.Character":
                return "char";
            case "java.lang.Boolean":
                return "boolean";
            case "java.lang.Byte":
                return "byte";
            case "java.lang.Long":
                return "long";
            case "java.lang.Double":
                return "double";
            default:
                return str;
        }
    }

    private static boolean classAssignable(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        int length = clsArr2.length;
        for (int i12 = 0; i12 < length; i12++) {
            Class<?> cls = clsArr2[i12];
            if (cls != null && !classMatch(clsArr[i12], cls) && !clsArr[i12].isAssignableFrom(clsArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    public static boolean classMatch(Class<?> cls, Class<?> cls2) {
        return cls == cls2 || primitiveMatch(cls, cls2) || primitiveMatch(cls2, cls);
    }

    public static void convertObjectToArray(String str, Object obj, Object obj2) {
        str.getClass();
        switch (str) {
            case "[B":
                byte[] bArr = (byte[]) obj2;
                if (bArr != null) {
                    byte[] bArr2 = (byte[]) obj;
                    System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
                    break;
                }
                break;
            case "[C":
                char[] cArr = (char[]) obj2;
                if (cArr != null) {
                    char[] cArr2 = (char[]) obj;
                    System.arraycopy(cArr, 0, cArr2, 0, cArr2.length);
                    break;
                }
                break;
            case "[D":
                double[] dArr = (double[]) obj2;
                if (dArr != null) {
                    double[] dArr2 = (double[]) obj;
                    System.arraycopy(dArr, 0, dArr2, 0, dArr2.length);
                    break;
                }
                break;
            case "[F":
                float[] fArr = (float[]) obj2;
                if (fArr != null) {
                    float[] fArr2 = (float[]) obj;
                    System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                    break;
                }
                break;
            case "[I":
                int[] iArr = (int[]) obj2;
                if (iArr != null) {
                    int[] iArr2 = (int[]) obj;
                    System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
                    break;
                }
                break;
            case "[J":
                long[] jArr = (long[]) obj2;
                if (jArr != null) {
                    long[] jArr2 = (long[]) obj;
                    System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
                    break;
                }
                break;
            case "[S":
                short[] sArr = (short[]) obj2;
                if (sArr != null) {
                    short[] sArr2 = (short[]) obj;
                    System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
                    break;
                }
                break;
            case "[Z":
                boolean[] zArr = (boolean[]) obj2;
                if (zArr != null) {
                    boolean[] zArr2 = (boolean[]) obj;
                    System.arraycopy(zArr, 0, zArr2, 0, zArr2.length);
                    break;
                }
                break;
            default:
                Object[] objArr = (Object[]) obj2;
                if (objArr != null) {
                    Object[] objArr2 = (Object[]) obj;
                    System.arraycopy(objArr, 0, objArr2, 0, objArr2.length);
                    break;
                }
                break;
        }
    }

    public static String getClassId(Class<?> cls) {
        return cls.getName();
    }

    public static Constructor<?> getConstructor(Class<?> cls, Class<?>[] clsArr) throws IPCException {
        String constructorId = getConstructorId(cls, clsArr);
        Constructor constructor = TypeCenter.getInstance().getConstructor(constructorId);
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor2 : cls.getConstructors()) {
            if (classAssignable(constructor2.getParameterTypes(), clsArr)) {
                if (constructor != null) {
                    throw new IPCException(15, cls.getName().concat(" has too many constructors whose  parameter types match the required types."));
                }
                TypeCenter.getInstance().registerConstructor(constructorId, constructor2);
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        throw new IPCException(16, "The class " + cls.getName() + " do not have a constructor whose  parameter types match the required types.");
    }

    private static String getConstructorId(Class cls, Class[] clsArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cls.getSimpleName());
        sb2.append('(');
        return z0.b(sb2, getMethodParameters((Class<?>[]) clsArr), ')');
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) throws IPCException {
        Method method = null;
        for (Method method2 : cls.getDeclaredMethods()) {
            if (method2.getName().equals(str) && classAssignable(method2.getParameterTypes(), clsArr)) {
                if (method != null) {
                    StringBuilder sbA = androidx.appcompat.view.a.a("there are more than one method named ", str, " of the class ");
                    sbA.append(cls.getName());
                    sbA.append(" matching the parameters!");
                    throw new IPCException(14, sbA.toString());
                }
                method2.setAccessible(true);
                method = method2;
            }
        }
        if (method == null) {
            return null;
        }
        if (method.getReturnType() == cls2) {
            return method;
        }
        StringBuilder sbA2 = androidx.appcompat.view.a.a("the method named ", str, " of the class ");
        sbA2.append(cls.getName());
        sbA2.append(" matches the parameter types but not the return type. The return type is ");
        sbA2.append(method.getReturnType().getName());
        sbA2.append(" but the required type is ");
        sbA2.append(cls2.getName());
        sbA2.append(". The method in the local interface must exactly match the method in the remote class.");
        throw new IPCException(17, sbA2.toString());
    }

    public static Method getMethodForGettingInstance(Class<?> cls, String str, Class<?>[] clsArr) throws IPCException {
        Method method = null;
        for (Method method2 : cls.getDeclaredMethods()) {
            String name = method2.getName();
            if (((str.equals("") && name.equals("getInstance")) || (!str.equals("") && name.equals(str))) && classAssignable(method2.getParameterTypes(), clsArr)) {
                if (method != null) {
                    StringBuilder sbA = androidx.appcompat.view.a.a("when getting instance, there are more than one method named ", str, " of the class ");
                    sbA.append(cls.getName());
                    sbA.append(" matching the parameters!");
                    throw new IPCException(35, sbA.toString());
                }
                method2.setAccessible(true);
                method = method2;
            }
        }
        if (method == null) {
            StringBuilder sbA2 = androidx.appcompat.view.a.a("when getting instance, the method named ", str, " of the class ");
            sbA2.append(cls.getName());
            sbA2.append(" is not found. The class must have a method for getting instance.");
            throw new IPCException(37, sbA2.toString());
        }
        if (method.getReturnType() == cls) {
            return method;
        }
        StringBuilder sbA3 = androidx.appcompat.view.a.a("when getting instance, the method named ", str, " of the class ");
        sbA3.append(cls.getName());
        sbA3.append(" matches the parameter types but not the return type. The return type is ");
        sbA3.append(method.getReturnType().getName());
        sbA3.append(" but the required type is ");
        sbA3.append(cls.getName());
        sbA3.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
        throw new IPCException(36, sbA3.toString());
    }

    @Keep
    public static String getMethodId(String str, ParameterWrapper[] parameterWrapperArr) {
        return z0.b(q.b(str, '('), getMethodParameters(parameterWrapperArr), ')');
    }

    private static String getMethodParameters(ParameterWrapper[] parameterWrapperArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = parameterWrapperArr.length;
        if (length == 0) {
            return sb2.toString();
        }
        sb2.append(basicNameConvert(parameterWrapperArr[0].getName()));
        for (int i12 = 1; i12 < length; i12++) {
            sb2.append(",");
            sb2.append(basicNameConvert(parameterWrapperArr[i12].getName()));
        }
        return sb2.toString();
    }

    public static int getObjectArraySize(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "[B":
                return ((byte[]) obj).length;
            case "[C":
                return ((char[]) obj).length;
            case "[D":
                return ((double[]) obj).length;
            case "[F":
                return ((float[]) obj).length;
            case "[I":
                return ((int[]) obj).length;
            case "[J":
                return ((long[]) obj).length;
            case "[S":
                return ((short[]) obj).length;
            case "[Z":
                return ((boolean[]) obj).length;
            default:
                return ((Object[]) obj).length;
        }
    }

    public static String getValidateServiceName(String str, Class<?> cls) throws IPCException {
        if (!cls.isInterface()) {
            throw new IPCException(20, "only interfaces can be passed as the parameters.");
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        ServiceName serviceName = (ServiceName) cls.getAnnotation(ServiceName.class);
        if (serviceName == null || TextUtils.isEmpty(serviceName.value())) {
            throw new IPCException(20, "the interfaces must have ServiceName annotation.");
        }
        return serviceName.value();
    }

    public static boolean isVoid(Class<?> cls) {
        Class<?> cls2 = Void.TYPE;
        return cls == cls2 || cls.equals(cls2) || "void".equals(cls.getName());
    }

    private static boolean primitiveMatch(Class cls, Class cls2) {
        if (cls == Boolean.class && cls2 == Boolean.TYPE) {
            return true;
        }
        if (cls == Byte.class && cls2 == Byte.TYPE) {
            return true;
        }
        if (cls == Character.class && cls2 == Character.TYPE) {
            return true;
        }
        if (cls == Short.class && cls2 == Short.TYPE) {
            return true;
        }
        if (cls == Integer.class && cls2 == Integer.TYPE) {
            return true;
        }
        if (cls == Long.class && cls2 == Long.TYPE) {
            return true;
        }
        if (cls == Float.class && cls2 == Float.TYPE) {
            return true;
        }
        if (cls == Double.class && cls2 == Double.TYPE) {
            return true;
        }
        return cls == Void.class && cls2 == Void.TYPE;
    }

    public static void validateComponentName(ComponentName componentName) throws IPCException {
        if (TextUtils.isEmpty(componentName.getClassName()) || TextUtils.isEmpty(componentName.getPackageName())) {
            throw new IPCException(28, "the package name or provider class name in component is null!");
        }
        if (ARanger.getContext().getPackageName().equals(componentName.getPackageName())) {
            try {
                if (!ARangerProvider.class.isAssignableFrom(Class.forName(componentName.getClassName()))) {
                    throw new IPCException(20, "Only class extends ARangerProvider can be passed as the parameters.");
                }
            } catch (ClassNotFoundException unused) {
                throw new IPCException(20, "The " + componentName.getClassName() + " class not found, please check the provider class name.");
            }
        }
    }

    private static String getMethodParameters(Class<?>[] clsArr) {
        StringBuilder sb2 = new StringBuilder();
        int length = clsArr.length;
        if (length == 0) {
            return sb2.toString();
        }
        sb2.append(basicNameConvert(getClassId(clsArr[0])));
        for (int i12 = 1; i12 < length; i12++) {
            sb2.append(",");
            sb2.append(basicNameConvert(getClassId(clsArr[i12])));
        }
        return sb2.toString();
    }
}
