package com.taobao.message.kit.network;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.message.kit.util.IMPreconditions;
import com.taobao.message.kit.util.IMTypes;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IMTypeToken<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final int hashCode;
    final Class<? super T> rawType;
    final Type type;

    public IMTypeToken() {
        Type superclassTypeParameter = getSuperclassTypeParameter(getClass());
        this.type = superclassTypeParameter;
        this.rawType = (Class<? super T>) IMTypes.getRawType(superclassTypeParameter);
        this.hashCode = superclassTypeParameter.hashCode();
    }

    private static AssertionError buildUnexpectedTypeError(Type type, Class<?>... clsArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064440616")) {
            return (AssertionError) iSurgeon.surgeon$dispatch("2064440616", new Object[]{type, clsArr});
        }
        StringBuilder sb2 = new StringBuilder("Unexpected type. Expected one of: ");
        for (Class<?> cls : clsArr) {
            sb2.append(cls.getName());
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        sb2.append("but got: ");
        sb2.append(type.getClass().getName());
        sb2.append(", for type token: ");
        sb2.append(type.toString());
        sb2.append('.');
        return new AssertionError(sb2.toString());
    }

    public static IMTypeToken<?> get(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1385054345") ? (IMTypeToken) iSurgeon.surgeon$dispatch("-1385054345", new Object[]{type}) : new IMTypeToken<>(type);
    }

    public static IMTypeToken<?> getArray(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2130910328") ? (IMTypeToken) iSurgeon.surgeon$dispatch("2130910328", new Object[]{type}) : new IMTypeToken<>(IMTypes.arrayOf(type));
    }

    public static IMTypeToken<?> getParameterized(Type type, Type... typeArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "235674754") ? (IMTypeToken) iSurgeon.surgeon$dispatch("235674754", new Object[]{type, typeArr}) : new IMTypeToken<>(IMTypes.newParameterizedTypeWithOwner(null, type, typeArr));
    }

    public static Type getSuperclassTypeParameter(Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708375545")) {
            return (Type) iSurgeon.surgeon$dispatch("-1708375545", new Object[]{cls});
        }
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return IMTypes.canonicalize(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    private static boolean matches(Type type, Type type2, Map<String, Type> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786889361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-786889361", new Object[]{type, type2, map})).booleanValue();
        }
        return type2.equals(type) || ((type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName())));
    }

    private static boolean typeEquals(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1556257767")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1556257767", new Object[]{parameterizedType, parameterizedType2, map})).booleanValue();
        }
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i12 = 0; i12 < actualTypeArguments.length; i12++) {
            if (!matches(actualTypeArguments[i12], actualTypeArguments2[i12], map)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644221092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-644221092", new Object[]{this, obj})).booleanValue();
        }
        return (obj instanceof IMTypeToken) && IMTypes.equals(this.type, ((IMTypeToken) obj).type);
    }

    public final Class<? super T> getRawType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1238979452") ? (Class) iSurgeon.surgeon$dispatch("1238979452", new Object[]{this}) : this.rawType;
    }

    public final Type getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "497542662") ? (Type) iSurgeon.surgeon$dispatch("497542662", new Object[]{this}) : this.type;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1364730643") ? ((Integer) iSurgeon.surgeon$dispatch("1364730643", new Object[]{this})).intValue() : this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "904825571") ? ((Boolean) iSurgeon.surgeon$dispatch("904825571", new Object[]{this, cls})).booleanValue() : isAssignableFrom((Type) cls);
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1679308463") ? (String) iSurgeon.surgeon$dispatch("-1679308463", new Object[]{this}) : IMTypes.typeToString(this.type);
    }

    public static <T> IMTypeToken<T> get(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-972327173") ? (IMTypeToken) iSurgeon.surgeon$dispatch("-972327173", new Object[]{cls}) : new IMTypeToken<>(cls);
    }

    @Deprecated
    public boolean isAssignableFrom(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521050769")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1521050769", new Object[]{this, type})).booleanValue();
        }
        if (type == null) {
            return false;
        }
        if (this.type.equals(type)) {
            return true;
        }
        Type type2 = this.type;
        if (type2 instanceof Class) {
            return this.rawType.isAssignableFrom(IMTypes.getRawType(type));
        }
        if (type2 instanceof ParameterizedType) {
            return isAssignableFrom(type, (ParameterizedType) type2, new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.rawType.isAssignableFrom(IMTypes.getRawType(type)) && isAssignableFrom(type, (GenericArrayType) this.type);
        }
        throw buildUnexpectedTypeError(type2, Class.class, ParameterizedType.class, GenericArrayType.class);
    }

    public IMTypeToken(Type type) {
        Type typeCanonicalize = IMTypes.canonicalize((Type) IMPreconditions.checkNotNull(type));
        this.type = typeCanonicalize;
        this.rawType = (Class<? super T>) IMTypes.getRawType(typeCanonicalize);
        this.hashCode = typeCanonicalize.hashCode();
    }

    @Deprecated
    public boolean isAssignableFrom(IMTypeToken<?> iMTypeToken) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1050737963") ? ((Boolean) iSurgeon.surgeon$dispatch("1050737963", new Object[]{this, iMTypeToken})).booleanValue() : isAssignableFrom(iMTypeToken.getType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static boolean isAssignableFrom(Type type, GenericArrayType genericArrayType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712598050")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-712598050", new Object[]{type, genericArrayType})).booleanValue();
        }
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (!(genericComponentType instanceof ParameterizedType)) {
            return true;
        }
        if (type instanceof GenericArrayType) {
            type = ((GenericArrayType) type).getGenericComponentType();
        } else if (type instanceof Class) {
            type = (Class) type;
            while (type.isArray()) {
                type = type.getComponentType();
            }
        }
        return isAssignableFrom(type, (ParameterizedType) genericComponentType, new HashMap());
    }

    private static boolean isAssignableFrom(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203694014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1203694014", new Object[]{type, parameterizedType, map})).booleanValue();
        }
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> rawType = IMTypes.getRawType(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<?>>[] typeParameters = rawType.getTypeParameters();
            for (int i12 = 0; i12 < actualTypeArguments.length; i12++) {
                Type type2 = actualTypeArguments[i12];
                TypeVariable<Class<?>> typeVariable = typeParameters[i12];
                while (type2 instanceof TypeVariable) {
                    type2 = map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (typeEquals(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : rawType.getGenericInterfaces()) {
            if (isAssignableFrom(type3, parameterizedType, new HashMap(map))) {
                return true;
            }
        }
        return isAssignableFrom(rawType.getGenericSuperclass(), parameterizedType, new HashMap(map));
    }
}
