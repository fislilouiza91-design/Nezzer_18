package com.taobao.message.kit.util;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class IMTypes {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    static final Type[] EMPTY_TYPE_ARRAY = new Type[0];

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public GenericArrayTypeImpl(Type type) {
            this.componentType = IMTypes.canonicalize(type);
        }

        public boolean equals(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1605097408")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1605097408", new Object[]{this, obj})).booleanValue();
            }
            return (obj instanceof GenericArrayType) && IMTypes.equals(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1830200944") ? (Type) iSurgeon.surgeon$dispatch("1830200944", new Object[]{this}) : this.componentType;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1622711287") ? ((Integer) iSurgeon.surgeon$dispatch("1622711287", new Object[]{this})).intValue() : this.componentType.hashCode();
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1401703187")) {
                return (String) iSurgeon.surgeon$dispatch("-1401703187", new Object[]{this});
            }
            return IMTypes.typeToString(this.componentType) + "[]";
        }
    }

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z12 = true;
                boolean z13 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z13) {
                    z12 = false;
                }
                IMPreconditions.checkArgument(z12);
            }
            this.ownerType = type == null ? null : IMTypes.canonicalize(type);
            this.rawType = IMTypes.canonicalize(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.typeArguments = typeArr2;
            int length = typeArr2.length;
            for (int i12 = 0; i12 < length; i12++) {
                IMPreconditions.checkNotNull(this.typeArguments[i12]);
                IMTypes.checkNotPrimitive(this.typeArguments[i12]);
                Type[] typeArr3 = this.typeArguments;
                typeArr3[i12] = IMTypes.canonicalize(typeArr3[i12]);
            }
        }

        public boolean equals(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1897387547")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1897387547", new Object[]{this, obj})).booleanValue();
            }
            return (obj instanceof ParameterizedType) && IMTypes.equals(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "318176054") ? (Type[]) iSurgeon.surgeon$dispatch("318176054", new Object[]{this}) : (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1123630398") ? (Type) iSurgeon.surgeon$dispatch("-1123630398", new Object[]{this}) : this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1507566921") ? (Type) iSurgeon.surgeon$dispatch("-1507566921", new Object[]{this}) : this.rawType;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2081513426") ? ((Integer) iSurgeon.surgeon$dispatch("2081513426", new Object[]{this})).intValue() : (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ IMTypes.hashCodeOrZero(this.ownerType);
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-198851982")) {
                return (String) iSurgeon.surgeon$dispatch("-198851982", new Object[]{this});
            }
            int length = this.typeArguments.length;
            if (length == 0) {
                return IMTypes.typeToString(this.rawType);
            }
            StringBuilder sb2 = new StringBuilder((length + 1) * 30);
            sb2.append(IMTypes.typeToString(this.rawType));
            sb2.append("<");
            sb2.append(IMTypes.typeToString(this.typeArguments[0]));
            for (int i12 = 1; i12 < length; i12++) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(IMTypes.typeToString(this.typeArguments[i12]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    public static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            IMPreconditions.checkArgument(typeArr2.length <= 1);
            IMPreconditions.checkArgument(typeArr.length == 1);
            if (typeArr2.length != 1) {
                IMPreconditions.checkNotNull(typeArr[0]);
                IMTypes.checkNotPrimitive(typeArr[0]);
                this.lowerBound = null;
                this.upperBound = IMTypes.canonicalize(typeArr[0]);
                return;
            }
            IMPreconditions.checkNotNull(typeArr2[0]);
            IMTypes.checkNotPrimitive(typeArr2[0]);
            IMPreconditions.checkArgument(typeArr[0] == Object.class);
            this.lowerBound = IMTypes.canonicalize(typeArr2[0]);
            this.upperBound = Object.class;
        }

        public boolean equals(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-939852888")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-939852888", new Object[]{this, obj})).booleanValue();
            }
            return (obj instanceof WildcardType) && IMTypes.equals(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-68357317")) {
                return (Type[]) iSurgeon.surgeon$dispatch("-68357317", new Object[]{this});
            }
            Type type = this.lowerBound;
            return type != null ? new Type[]{type} : IMTypes.EMPTY_TYPE_ARRAY;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1304542650") ? (Type[]) iSurgeon.surgeon$dispatch("1304542650", new Object[]{this}) : new Type[]{this.upperBound};
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1862483807")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1862483807", new Object[]{this})).intValue();
            }
            Type type = this.lowerBound;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041007749")) {
                return (String) iSurgeon.surgeon$dispatch("2041007749", new Object[]{this});
            }
            if (this.lowerBound != null) {
                return "? super " + IMTypes.typeToString(this.lowerBound);
            }
            if (this.upperBound == Object.class) {
                return WVUtils.URL_DATA_CHAR;
            }
            return "? extends " + IMTypes.typeToString(this.upperBound);
        }
    }

    private IMTypes() {
        throw new UnsupportedOperationException();
    }

    public static GenericArrayType arrayOf(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "502553251") ? (GenericArrayType) iSurgeon.surgeon$dispatch("502553251", new Object[]{type}) : new GenericArrayTypeImpl(type);
    }

    public static Type canonicalize(Type type) {
        Type genericArrayTypeImpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941753325")) {
            return (Type) iSurgeon.surgeon$dispatch("1941753325", new Object[]{type});
        }
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                genericArrayTypeImpl = cls;
                genericArrayTypeImpl = new GenericArrayTypeImpl(canonicalize(cls.getComponentType()));
            }
            genericArrayTypeImpl = cls;
            return genericArrayTypeImpl;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new ParameterizedTypeImpl(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new GenericArrayTypeImpl(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new WildcardTypeImpl(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void checkNotPrimitive(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748482836")) {
            iSurgeon.surgeon$dispatch("748482836", new Object[]{type});
        } else {
            IMPreconditions.checkArgument(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
        }
    }

    private static Class<?> declaringClassOf(TypeVariable<?> typeVariable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988696833")) {
            return (Class) iSurgeon.surgeon$dispatch("988696833", new Object[]{typeVariable});
        }
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static boolean equal(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799817175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1799817175", new Object[]{obj, obj2})).booleanValue();
        }
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean equals(Type type, Type type2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745194636")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1745194636", new Object[]{type, type2})).booleanValue();
        }
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return equal(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return equals(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type getArrayComponentType(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199518249")) {
            return (Type) iSurgeon.surgeon$dispatch("1199518249", new Object[]{type});
        }
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static Type getCollectionElementType(Type type, Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615902014")) {
            return (Type) iSurgeon.surgeon$dispatch("1615902014", new Object[]{type, cls});
        }
        Type supertype = getSupertype(type, cls, Collection.class);
        if (supertype instanceof WildcardType) {
            supertype = ((WildcardType) supertype).getUpperBounds()[0];
        }
        return supertype instanceof ParameterizedType ? ((ParameterizedType) supertype).getActualTypeArguments()[0] : Object.class;
    }

    public static Type getGenericSupertype(Type type, Class<?> cls, Class<?> cls2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094722857")) {
            return (Type) iSurgeon.surgeon$dispatch("2094722857", new Object[]{type, cls, cls2});
        }
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i12 = 0; i12 < length; i12++) {
                Class<?> cls3 = interfaces[i12];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i12];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return getGenericSupertype(cls.getGenericInterfaces()[i12], interfaces[i12], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return getGenericSupertype(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Type[] getMapKeyAndValueTypes(Type type, Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829724447")) {
            return (Type[]) iSurgeon.surgeon$dispatch("829724447", new Object[]{type, cls});
        }
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type supertype = getSupertype(type, cls, Map.class);
        return supertype instanceof ParameterizedType ? ((ParameterizedType) supertype).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    public static Class<?> getRawType(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-114953703")) {
            return (Class) iSurgeon.surgeon$dispatch("-114953703", new Object[]{type});
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            IMPreconditions.checkArgument(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return getRawType(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static Type getSupertype(Type type, Class<?> cls, Class<?> cls2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336374636")) {
            return (Type) iSurgeon.surgeon$dispatch("336374636", new Object[]{type, cls, cls2});
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        IMPreconditions.checkArgument(cls2.isAssignableFrom(cls));
        return resolve(type, cls, getGenericSupertype(type, cls, cls2));
    }

    public static int hashCodeOrZero(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310456590")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-310456590", new Object[]{obj})).intValue();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    private static int indexOf(Object[] objArr, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683920888")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1683920888", new Object[]{objArr, obj})).intValue();
        }
        int length = objArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (obj.equals(objArr[i12])) {
                return i12;
            }
        }
        throw new NoSuchElementException();
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type type, Type type2, Type... typeArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-595011741") ? (ParameterizedType) iSurgeon.surgeon$dispatch("-595011741", new Object[]{type, type2, typeArr}) : new ParameterizedTypeImpl(type, type2, typeArr);
    }

    public static Type resolve(Type type, Class<?> cls, Type type2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231562051") ? (Type) iSurgeon.surgeon$dispatch("-231562051", new Object[]{type, cls, type2}) : resolve(type, cls, type2, new HashMap());
    }

    public static Type resolveTypeVariable(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859237539")) {
            return (Type) iSurgeon.surgeon$dispatch("859237539", new Object[]{type, cls, typeVariable});
        }
        Class<?> clsDeclaringClassOf = declaringClassOf(typeVariable);
        if (clsDeclaringClassOf != null) {
            Type genericSupertype = getGenericSupertype(type, cls, clsDeclaringClassOf);
            if (genericSupertype instanceof ParameterizedType) {
                return ((ParameterizedType) genericSupertype).getActualTypeArguments()[indexOf(clsDeclaringClassOf.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    public static WildcardType subtypeOf(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031201580")) {
            return (WildcardType) iSurgeon.surgeon$dispatch("1031201580", new Object[]{type});
        }
        return new WildcardTypeImpl(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, EMPTY_TYPE_ARRAY);
    }

    public static WildcardType supertypeOf(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700844185")) {
            return (WildcardType) iSurgeon.surgeon$dispatch("-700844185", new Object[]{type});
        }
        return new WildcardTypeImpl(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    public static String typeToString(Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344235822")) {
            return (String) iSurgeon.surgeon$dispatch("344235822", new Object[]{type});
        }
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0 A[EDGE_INSN: B:53:0x00e0->B:63:0x00f9 BREAK  A[LOOP:0: B:7:0x0021->B:71:?]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2 A[EDGE_INSN: B:60:0x00f2->B:63:0x00f9 BREAK  A[LOOP:0: B:7:0x0021->B:71:?]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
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
    private static Type resolve(Type type, Class<?> cls, Type type2, Map<TypeVariable<?>, Type> map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeResolve;
        Type typeResolve2;
        Type typeResolve3;
        boolean z12;
        Type[] actualTypeArguments;
        int length;
        Type typeNewParameterizedTypeWithOwner;
        Type typeResolve4;
        Type genericComponentType;
        Type typeResolve5;
        TypeVariable<?> typeVariable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937489320")) {
            return (Type) iSurgeon.surgeon$dispatch("937489320", new Object[]{type, cls, type2, map});
        }
        TypeVariable<?> typeVariable2 = null;
        do {
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length == 1) {
                                    break;
                                }
                                typeResolve = resolve(type, cls, upperBounds[0], map);
                                if (typeResolve != upperBounds[0]) {
                                    break;
                                }
                                type2 = subtypeOf(typeResolve);
                                break;
                            }
                            typeResolve2 = resolve(type, cls, lowerBounds[0], map);
                            if (typeResolve2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = supertypeOf(typeResolve2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeResolve3 = resolve(type, cls, ownerType, map);
                        z12 = !equal(typeResolve3, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            typeResolve4 = resolve(type, cls, actualTypeArguments[i12], map);
                            if (equal(typeResolve4, actualTypeArguments[i12])) {
                                if (!z12) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z12 = true;
                                }
                                actualTypeArguments[i12] = typeResolve4;
                            }
                        }
                        if (z12) {
                            break;
                        }
                        typeNewParameterizedTypeWithOwner = newParameterizedTypeWithOwner(typeResolve3, type2.getRawType(), actualTypeArguments);
                        type2 = typeNewParameterizedTypeWithOwner;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeResolve5 = resolve(type, cls, genericComponentType, map);
                    if (equal(genericComponentType, typeResolve5)) {
                        typeNewParameterizedTypeWithOwner = arrayOf(typeResolve5);
                        type2 = typeNewParameterizedTypeWithOwner;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length == 1) {
                                    break;
                                }
                                typeResolve = resolve(type, cls, upperBounds[0], map);
                                if (typeResolve != upperBounds[0]) {
                                    break;
                                }
                                type2 = subtypeOf(typeResolve);
                                break;
                            }
                            typeResolve2 = resolve(type, cls, lowerBounds[0], map);
                            if (typeResolve2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = supertypeOf(typeResolve2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeResolve3 = resolve(type, cls, ownerType2, map);
                        z12 = !equal(typeResolve3, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i12 < length) {
                            typeResolve4 = resolve(type, cls, actualTypeArguments[i12], map);
                            if (equal(typeResolve4, actualTypeArguments[i12])) {
                                if (!z12) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z12 = true;
                                }
                                actualTypeArguments[i12] = typeResolve4;
                            }
                        }
                        if (z12) {
                            break;
                        }
                        typeNewParameterizedTypeWithOwner = newParameterizedTypeWithOwner(typeResolve3, type2.getRawType(), actualTypeArguments);
                        type2 = typeNewParameterizedTypeWithOwner;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeResolve5 = resolve(type, cls, genericComponentType, map);
                    if (equal(genericComponentType, typeResolve5)) {
                        break;
                    }
                    typeNewParameterizedTypeWithOwner = arrayOf(typeResolve5);
                    type2 = typeNewParameterizedTypeWithOwner;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeResolve6 = resolve(type, cls, componentType, map);
                if (!equal(componentType, typeResolve6)) {
                    typeNewParameterizedTypeWithOwner = arrayOf(typeResolve6);
                    type2 = typeNewParameterizedTypeWithOwner;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            type2 = resolveTypeVariable(type, cls, typeVariable);
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }
}
