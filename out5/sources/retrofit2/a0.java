package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a0<T> {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static m b(Retrofit retrofit, Method method) throws CloneNotSupportedException {
        Type genericReturnType;
        boolean z;
        u<?> uVar;
        int i;
        u<?>[] uVarArr;
        int i2;
        int i3;
        String str;
        u<?> oVar;
        u<?> gVar;
        u<?> tVar;
        u<?> bVar;
        u<?> cVar;
        u<?> kVar;
        int i4 = -1;
        int i5 = 0;
        y.a aVar = new y.a(retrofit, method);
        Annotation[] annotationArr = aVar.c;
        int length = annotationArr.length;
        int i6 = 0;
        while (true) {
            Method method2 = aVar.b;
            String str2 = "HEAD";
            if (i6 >= length) {
                if (aVar.n == null) {
                    throw b0.i(method2, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!aVar.o) {
                    if (aVar.q) {
                        throw b0.i(method2, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (aVar.p) {
                        throw b0.i(method2, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = aVar.d;
                int length2 = annotationArr2.length;
                aVar.v = new u[length2];
                int i7 = length2 - 1;
                int i8 = 0;
                while (i8 < length2) {
                    u<?>[] uVarArr2 = aVar.v;
                    Type type = aVar.e[i8];
                    Annotation[] annotationArr3 = annotationArr2[i8];
                    boolean z2 = i8 == i7;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        uVar = null;
                        while (i5 < length3) {
                            Annotation annotation = annotationArr3[i5];
                            int i9 = length3;
                            Annotation[][] annotationArr4 = annotationArr2;
                            if (annotation instanceof Url) {
                                aVar.c(i8, type);
                                if (aVar.m) {
                                    throw b0.j(method2, i8, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (aVar.i) {
                                    throw b0.j(method2, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (aVar.j) {
                                    throw b0.j(method2, i8, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (aVar.k) {
                                    throw b0.j(method2, i8, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (aVar.l) {
                                    throw b0.j(method2, i8, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (aVar.r != null) {
                                    throw b0.j(method2, i8, "@Url cannot be used with @%s URL", aVar.n);
                                }
                                aVar.m = true;
                                if (type != okhttp3.t.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw b0.j(method2, i8, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                oVar = new u.n(method2, i8);
                                i = i5;
                                i2 = length2;
                                i3 = i7;
                                str = str2;
                                uVarArr = uVarArr2;
                            } else {
                                i = i5;
                                boolean z3 = annotation instanceof Path;
                                Retrofit retrofit3 = aVar.a;
                                if (z3) {
                                    aVar.c(i8, type);
                                    if (aVar.j) {
                                        throw b0.j(method2, i8, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (aVar.k) {
                                        throw b0.j(method2, i8, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (aVar.l) {
                                        throw b0.j(method2, i8, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (aVar.m) {
                                        throw b0.j(method2, i8, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (aVar.r == null) {
                                        throw b0.j(method2, i8, "@Path can only be used with relative url on @%s", aVar.n);
                                    }
                                    aVar.i = true;
                                    Path path = (Path) annotation;
                                    u<?>[] uVarArr3 = uVarArr2;
                                    String strValue = path.value();
                                    if (!y.a.y.matcher(strValue).matches()) {
                                        throw b0.j(method2, i8, "@Path parameter name must match %s. Found: %s", y.a.x.pattern(), strValue);
                                    }
                                    if (!aVar.u.contains(strValue)) {
                                        throw b0.j(method2, i8, "URL \"%s\" does not contain \"{%s}\".", aVar.r, strValue);
                                    }
                                    Type type2 = type;
                                    h<T, String> hVarE = retrofit3.e(type2, annotationArr3);
                                    String str3 = str2;
                                    uVarArr = uVarArr3;
                                    u.i iVar = new u.i(method2, i8, strValue, hVarE, path.encoded());
                                    type = type2;
                                    str = str3;
                                    annotationArr3 = annotationArr3;
                                    i2 = length2;
                                    i3 = i7;
                                    oVar = iVar;
                                } else {
                                    uVarArr = uVarArr2;
                                    String str4 = str2;
                                    i2 = length2;
                                    i3 = i7;
                                    if (annotation instanceof Query) {
                                        aVar.c(i8, type);
                                        Query query = (Query) annotation;
                                        String strValue2 = query.value();
                                        boolean zEncoded = query.encoded();
                                        Class<?> clsE = b0.e(type);
                                        aVar.j = true;
                                        if (Iterable.class.isAssignableFrom(clsE)) {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw b0.j(method2, i8, clsE.getSimpleName() + " must include generic type (e.g., " + clsE.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            oVar = new s(new u.j(strValue2, retrofit3.e(b0.d(0, (ParameterizedType) type), annotationArr3), zEncoded));
                                        } else if (clsE.isArray()) {
                                            oVar = new t(new u.j(strValue2, retrofit3.e(y.a.a(clsE.getComponentType()), annotationArr3), zEncoded));
                                        } else {
                                            kVar = new u.j<>(strValue2, retrofit3.e(type, annotationArr3), zEncoded);
                                            oVar = kVar;
                                        }
                                        str = str4;
                                    } else if (annotation instanceof QueryName) {
                                        aVar.c(i8, type);
                                        boolean zEncoded2 = ((QueryName) annotation).encoded();
                                        Class<?> clsE2 = b0.e(type);
                                        aVar.k = true;
                                        if (!Iterable.class.isAssignableFrom(clsE2)) {
                                            oVar = clsE2.isArray() ? new t(new u.l(retrofit3.e(y.a.a(clsE2.getComponentType()), annotationArr3), zEncoded2)) : new u.l(retrofit3.e(type, annotationArr3), zEncoded2);
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw b0.j(method2, i8, clsE2.getSimpleName() + " must include generic type (e.g., " + clsE2.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            oVar = new s(new u.l(retrofit3.e(b0.d(0, (ParameterizedType) type), annotationArr3), zEncoded2));
                                        }
                                        str = str4;
                                    } else if (annotation instanceof QueryMap) {
                                        aVar.c(i8, type);
                                        Class<?> clsE3 = b0.e(type);
                                        aVar.l = true;
                                        if (!Map.class.isAssignableFrom(clsE3)) {
                                            throw b0.j(method2, i8, "@QueryMap parameter type must be Map.", new Object[0]);
                                        }
                                        Type typeF = b0.f(type, clsE3);
                                        if (!(typeF instanceof ParameterizedType)) {
                                            throw b0.j(method2, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                        }
                                        ParameterizedType parameterizedType = (ParameterizedType) typeF;
                                        Type typeD = b0.d(0, parameterizedType);
                                        if (String.class != typeD) {
                                            throw b0.j(method2, i8, "@QueryMap keys must be of type String: " + typeD, new Object[0]);
                                        }
                                        kVar = new u.k<>(method2, i8, retrofit3.e(b0.d(1, parameterizedType), annotationArr3), ((QueryMap) annotation).encoded());
                                        oVar = kVar;
                                        str = str4;
                                    } else {
                                        str = str4;
                                        if (annotation instanceof Header) {
                                            aVar.c(i8, type);
                                            String strValue3 = ((Header) annotation).value();
                                            Class<?> clsE4 = b0.e(type);
                                            if (Iterable.class.isAssignableFrom(clsE4)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw b0.j(method2, i8, clsE4.getSimpleName() + " must include generic type (e.g., " + clsE4.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                oVar = new s(new u.d(strValue3, retrofit3.e(b0.d(0, (ParameterizedType) type), annotationArr3)));
                                            } else if (clsE4.isArray()) {
                                                oVar = new t(new u.d(strValue3, retrofit3.e(y.a.a(clsE4.getComponentType()), annotationArr3)));
                                            } else {
                                                gVar = new u.d<>(strValue3, retrofit3.e(type, annotationArr3));
                                                oVar = gVar;
                                            }
                                        } else if (annotation instanceof HeaderMap) {
                                            if (type == okhttp3.s.class) {
                                                oVar = new u.f(method2, i8);
                                            } else {
                                                aVar.c(i8, type);
                                                Class<?> clsE5 = b0.e(type);
                                                if (!Map.class.isAssignableFrom(clsE5)) {
                                                    throw b0.j(method2, i8, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeF2 = b0.f(type, clsE5);
                                                if (!(typeF2 instanceof ParameterizedType)) {
                                                    throw b0.j(method2, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType2 = (ParameterizedType) typeF2;
                                                Type typeD2 = b0.d(0, parameterizedType2);
                                                if (String.class != typeD2) {
                                                    throw b0.j(method2, i8, "@HeaderMap keys must be of type String: " + typeD2, new Object[0]);
                                                }
                                                cVar = new u.e<>(method2, i8, retrofit3.e(b0.d(1, parameterizedType2), annotationArr3));
                                                oVar = cVar;
                                            }
                                        } else if (annotation instanceof Field) {
                                            aVar.c(i8, type);
                                            if (!aVar.p) {
                                                throw b0.j(method2, i8, "@Field parameters can only be used with form encoding.", new Object[0]);
                                            }
                                            Field field = (Field) annotation;
                                            String strValue4 = field.value();
                                            boolean zEncoded3 = field.encoded();
                                            aVar.f = true;
                                            Class<?> clsE6 = b0.e(type);
                                            if (Iterable.class.isAssignableFrom(clsE6)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw b0.j(method2, i8, clsE6.getSimpleName() + " must include generic type (e.g., " + clsE6.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                oVar = new s(new u.b(strValue4, retrofit3.e(b0.d(0, (ParameterizedType) type), annotationArr3), zEncoded3));
                                            } else if (clsE6.isArray()) {
                                                oVar = new t(new u.b(strValue4, retrofit3.e(y.a.a(clsE6.getComponentType()), annotationArr3), zEncoded3));
                                            } else {
                                                bVar = new u.b<>(strValue4, retrofit3.e(type, annotationArr3), zEncoded3);
                                                oVar = bVar;
                                            }
                                        } else if (annotation instanceof FieldMap) {
                                            aVar.c(i8, type);
                                            if (!aVar.p) {
                                                throw b0.j(method2, i8, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                            }
                                            Class<?> clsE7 = b0.e(type);
                                            if (!Map.class.isAssignableFrom(clsE7)) {
                                                throw b0.j(method2, i8, "@FieldMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeF3 = b0.f(type, clsE7);
                                            if (!(typeF3 instanceof ParameterizedType)) {
                                                throw b0.j(method2, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType3 = (ParameterizedType) typeF3;
                                            Type typeD3 = b0.d(0, parameterizedType3);
                                            if (String.class != typeD3) {
                                                throw b0.j(method2, i8, "@FieldMap keys must be of type String: " + typeD3, new Object[0]);
                                            }
                                            h<T, String> hVarE2 = retrofit3.e(b0.d(1, parameterizedType3), annotationArr3);
                                            aVar.f = true;
                                            cVar = new u.c<>(method2, i8, hVarE2, ((FieldMap) annotation).encoded());
                                            oVar = cVar;
                                        } else if (annotation instanceof Part) {
                                            aVar.c(i8, type);
                                            if (!aVar.q) {
                                                throw b0.j(method2, i8, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                            Part part = (Part) annotation;
                                            aVar.g = true;
                                            String strValue5 = part.value();
                                            Class<?> clsE8 = b0.e(type);
                                            if (strValue5.isEmpty()) {
                                                boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsE8);
                                                bVar = u.m.a;
                                                if (zIsAssignableFrom) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw b0.j(method2, i8, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    if (!okhttp3.w.c.class.isAssignableFrom(b0.e(b0.d(0, (ParameterizedType) type)))) {
                                                        throw b0.j(method2, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    oVar = new s(bVar);
                                                } else if (!clsE8.isArray()) {
                                                    if (!okhttp3.w.c.class.isAssignableFrom(clsE8)) {
                                                        throw b0.j(method2, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    oVar = bVar;
                                                } else {
                                                    if (!okhttp3.w.c.class.isAssignableFrom(clsE8.getComponentType())) {
                                                        throw b0.j(method2, i8, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    oVar = new t(bVar);
                                                }
                                            } else {
                                                String[] strArr = {"Content-Disposition", android.taobao.windvane.extra.uc.i.b("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", part.encoding()};
                                                okhttp3.s.b.getClass();
                                                okhttp3.s sVarC = okhttp3.s.b.c(strArr);
                                                if (Iterable.class.isAssignableFrom(clsE8)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw b0.j(method2, i8, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    Type typeD4 = b0.d(0, (ParameterizedType) type);
                                                    if (okhttp3.w.c.class.isAssignableFrom(b0.e(typeD4))) {
                                                        throw b0.j(method2, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    tVar = new s(new u.g(method2, i8, sVarC, retrofit3.c(typeD4, annotationArr3, annotationArr)));
                                                } else if (clsE8.isArray()) {
                                                    Class<?> clsA = y.a.a(clsE8.getComponentType());
                                                    if (okhttp3.w.c.class.isAssignableFrom(clsA)) {
                                                        throw b0.j(method2, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    tVar = new t(new u.g(method2, i8, sVarC, retrofit3.c(clsA, annotationArr3, annotationArr)));
                                                } else {
                                                    if (okhttp3.w.c.class.isAssignableFrom(clsE8)) {
                                                        throw b0.j(method2, i8, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                    gVar = new u.g<>(method2, i8, sVarC, retrofit3.c(type, annotationArr3, annotationArr));
                                                    oVar = gVar;
                                                }
                                                oVar = tVar;
                                            }
                                        } else if (annotation instanceof PartMap) {
                                            aVar.c(i8, type);
                                            if (!aVar.q) {
                                                throw b0.j(method2, i8, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                            aVar.g = true;
                                            Class<?> clsE9 = b0.e(type);
                                            if (!Map.class.isAssignableFrom(clsE9)) {
                                                throw b0.j(method2, i8, "@PartMap parameter type must be Map.", new Object[0]);
                                            }
                                            Type typeF4 = b0.f(type, clsE9);
                                            if (!(typeF4 instanceof ParameterizedType)) {
                                                throw b0.j(method2, i8, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                            ParameterizedType parameterizedType4 = (ParameterizedType) typeF4;
                                            Type typeD5 = b0.d(0, parameterizedType4);
                                            if (String.class != typeD5) {
                                                throw b0.j(method2, i8, "@PartMap keys must be of type String: " + typeD5, new Object[0]);
                                            }
                                            Type typeD6 = b0.d(1, parameterizedType4);
                                            if (okhttp3.w.c.class.isAssignableFrom(b0.e(typeD6))) {
                                                throw b0.j(method2, i8, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                            }
                                            oVar = new u.h<>(method2, i8, retrofit3.c(typeD6, annotationArr3, annotationArr), ((PartMap) annotation).encoding());
                                        } else if (annotation instanceof Body) {
                                            aVar.c(i8, type);
                                            if (aVar.p || aVar.q) {
                                                throw b0.j(method2, i8, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                            }
                                            if (aVar.h) {
                                                throw b0.j(method2, i8, "Multiple @Body method annotations found.", new Object[0]);
                                            }
                                            try {
                                                h<T, c0> hVarC = retrofit3.c(type, annotationArr3, annotationArr);
                                                aVar.h = true;
                                                oVar = new u.a<>(method2, i8, hVarC);
                                            } catch (RuntimeException e) {
                                                throw b0.k(method2, e, i8, "Unable to create @Body converter for %s", type);
                                            }
                                        } else if (annotation instanceof Tag) {
                                            aVar.c(i8, type);
                                            Class<?> clsE10 = b0.e(type);
                                            for (int i10 = i8 - 1; i10 >= 0; i10--) {
                                                u<?> uVar2 = aVar.v[i10];
                                                if ((uVar2 instanceof u.o) && ((u.o) uVar2).a.equals(clsE10)) {
                                                    throw b0.j(method2, i8, "@Tag type " + clsE10.getName() + " is duplicate of parameter #" + (i10 + 1) + " and would always overwrite its value.", new Object[0]);
                                                }
                                            }
                                            oVar = new u.o<>(clsE10);
                                        } else {
                                            oVar = null;
                                        }
                                    }
                                }
                            }
                            if (oVar != null) {
                                if (uVar != null) {
                                    throw b0.j(method2, i8, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                uVar = oVar;
                            }
                            i5 = i + 1;
                            uVarArr2 = uVarArr;
                            length3 = i9;
                            annotationArr2 = annotationArr4;
                            length2 = i2;
                            i7 = i3;
                            str2 = str;
                        }
                    } else {
                        uVar = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i11 = length2;
                    int i12 = i7;
                    String str5 = str2;
                    u<?>[] uVarArr4 = uVarArr2;
                    if (uVar == null) {
                        if (z2) {
                            try {
                                if (b0.e(type) == kotlin.coroutines.e.class) {
                                    aVar.w = true;
                                    uVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw b0.j(method2, i8, "No Retrofit annotation found.", new Object[0]);
                    }
                    uVarArr4[i8] = uVar;
                    i8++;
                    annotationArr2 = annotationArr5;
                    length2 = i11;
                    i7 = i12;
                    str2 = str5;
                    i5 = 0;
                }
                String str6 = str2;
                if (aVar.r == null && !aVar.m) {
                    throw b0.i(method2, null, "Missing either @%s URL or @Url parameter.", aVar.n);
                }
                boolean z4 = aVar.p;
                if (!z4 && !aVar.q && !aVar.o && aVar.h) {
                    throw b0.i(method2, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z4 && !aVar.f) {
                    throw b0.i(method2, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (aVar.q && !aVar.g) {
                    throw b0.i(method2, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                y yVar = new y(aVar);
                Type genericReturnType2 = method.getGenericReturnType();
                if (b0.g(genericReturnType2)) {
                    throw b0.i(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw b0.i(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z5 = yVar.k;
                if (z5) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeD7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeD7 instanceof WildcardType) {
                        typeD7 = ((WildcardType) typeD7).getLowerBounds()[0];
                    }
                    if (b0.e(typeD7) == z.class && (typeD7 instanceof ParameterizedType)) {
                        typeD7 = b0.d(0, (ParameterizedType) typeD7);
                        z = true;
                    } else {
                        z = false;
                    }
                    genericReturnType = new b0.b(null, b.class, typeD7);
                    annotations = SkipCallbackExecutorImpl.ensurePresent(annotations);
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                }
                try {
                    c<?, ?> cVarA = retrofit.a(genericReturnType, annotations);
                    Type typeA = cVarA.a();
                    if (typeA == d0.class) {
                        throw b0.i(method, null, "'" + b0.e(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeA == z.class) {
                        throw b0.i(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (yVar.c.equals(str6) && !Void.class.equals(typeA)) {
                        throw b0.i(method, null, "HEAD method must use Void as response type.", new Object[0]);
                    }
                    try {
                        h<e0, T> hVarD = retrofit.d(typeA, method.getAnnotations());
                        okhttp3.f.a aVar2 = retrofit.b;
                        if (z5) {
                            return z ? new m.c(yVar, aVar2, hVarD, cVarA) : new m.b(yVar, aVar2, hVarD, cVarA);
                        }
                        return new m.a(yVar, aVar2, hVarD, cVarA);
                    } catch (RuntimeException e2) {
                        throw b0.i(method, e2, "Unable to create converter for %s", typeA);
                    }
                } catch (RuntimeException e3) {
                    throw b0.i(method, e3, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr[i6];
            if (annotation2 instanceof DELETE) {
                aVar.b("DELETE", ((DELETE) annotation2).value(), false);
            } else if (annotation2 instanceof GET) {
                aVar.b("GET", ((GET) annotation2).value(), false);
            } else if (annotation2 instanceof HEAD) {
                aVar.b("HEAD", ((HEAD) annotation2).value(), false);
            } else if (annotation2 instanceof PATCH) {
                aVar.b("PATCH", ((PATCH) annotation2).value(), true);
            } else if (annotation2 instanceof POST) {
                aVar.b("POST", ((POST) annotation2).value(), true);
            } else if (annotation2 instanceof PUT) {
                aVar.b("PUT", ((PUT) annotation2).value(), true);
            } else if (annotation2 instanceof OPTIONS) {
                aVar.b("OPTIONS", ((OPTIONS) annotation2).value(), false);
            } else {
                if (annotation2 instanceof HTTP) {
                    HTTP http = (HTTP) annotation2;
                    aVar.b(http.method(), http.path(), http.hasBody());
                } else if (annotation2 instanceof Headers) {
                    String[] strArrValue = ((Headers) annotation2).value();
                    if (strArrValue.length == 0) {
                        throw b0.i(method2, null, "@Headers annotation is empty.", new Object[0]);
                    }
                    okhttp3.s.a aVar3 = new okhttp3.s.a();
                    int length4 = strArrValue.length;
                    int i13 = 0;
                    while (i13 < length4) {
                        String str7 = strArrValue[i13];
                        int iIndexOf = str7.indexOf(58);
                        if (iIndexOf == i4 || iIndexOf == 0 || iIndexOf == str7.length() - 1) {
                            throw b0.i(method2, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str7);
                        }
                        String strSubstring = str7.substring(0, iIndexOf);
                        String strTrim = str7.substring(iIndexOf + 1).trim();
                        if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                            try {
                                okhttp3.v.f.getClass();
                                aVar.t = okhttp3.v.a.a(strTrim);
                            } catch (IllegalArgumentException e4) {
                                throw b0.i(method2, e4, "Malformed content type: %s", strTrim);
                            }
                        } else {
                            aVar3.a(strSubstring, strTrim);
                        }
                        i13++;
                        i4 = -1;
                    }
                    aVar.s = aVar3.d();
                } else if (annotation2 instanceof Multipart) {
                    if (aVar.p) {
                        throw b0.i(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                    }
                    aVar.q = true;
                } else if (!(annotation2 instanceof FormUrlEncoded)) {
                    continue;
                } else {
                    if (aVar.q) {
                        throw b0.i(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                    }
                    aVar.p = true;
                }
                i6++;
                i4 = -1;
            }
            i6++;
            i4 = -1;
        }
    }

    @Nullable
    public abstract T a(Object[] objArr);
}
