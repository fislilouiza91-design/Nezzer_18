package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.c0;
import okhttp3.e0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class Retrofit {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final okhttp3.f.a b;
    public final okhttp3.t c;
    public final List<h.a> d;
    public final List<c.a> e;

    @Nullable
    public final Executor f;

    public static final class a {
        public final w a;

        @Nullable
        public okhttp3.x b;

        @Nullable
        public okhttp3.t c;
        public final ArrayList d;
        public final ArrayList e;

        public a() {
            w wVar = w.c;
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.a = wVar;
        }

        public final void a(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            okhttp3.t.l.getClass();
            okhttp3.t.a aVar = new okhttp3.t.a();
            aVar.c(null, str);
            okhttp3.t tVarB = aVar.b();
            ArrayList arrayList = tVarB.g;
            if ("".equals(arrayList.get(arrayList.size() - 1))) {
                this.c = tVarB;
            } else {
                throw new IllegalArgumentException("baseUrl must end in /: " + tVarB);
            }
        }

        public final Retrofit b() {
            if (this.c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            okhttp3.x xVar = this.b;
            if (xVar == null) {
                xVar = new okhttp3.x();
            }
            okhttp3.x xVar2 = xVar;
            w wVar = this.a;
            Executor executorA = wVar.a();
            ArrayList arrayList = new ArrayList(this.e);
            l lVar = new l(executorA);
            boolean z = wVar.a;
            arrayList.addAll(z ? Arrays.asList(g.a, lVar) : Collections.singletonList(lVar));
            ArrayList arrayList2 = this.d;
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + 1 + (z ? 1 : 0));
            retrofit2.a aVar = new retrofit2.a();
            aVar.a = true;
            arrayList3.add(aVar);
            arrayList3.addAll(arrayList2);
            arrayList3.addAll(z ? Collections.singletonList(r.a) : Collections.EMPTY_LIST);
            return new Retrofit(xVar2, this.c, Collections.unmodifiableList(arrayList3), Collections.unmodifiableList(arrayList), executorA);
        }
    }

    public Retrofit(okhttp3.f.a aVar, okhttp3.t tVar, List list, List list2, @Nullable Executor executor) {
        this.b = aVar;
        this.c = tVar;
        this.d = list;
        this.e = list2;
        this.f = executor;
    }

    public final c<?, ?> a(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<c.a> list = this.e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            c<?, ?> cVarA = list.get(i).a(type, annotationArr);
            if (cVarA != null) {
                return cVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> T b(final Class<T> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<T> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.Retrofit.1
            public final w a = w.c;
            public final Object[] b = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            @Nullable
            public final Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
                a0 a0VarB;
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (objArr == null) {
                    objArr = this.b;
                }
                w wVar = this.a;
                if (wVar.a && method.isDefault()) {
                    return wVar.b(cls, obj, method, objArr);
                }
                Retrofit retrofit = Retrofit.this;
                a0 a0Var = (a0) retrofit.a.get(method);
                if (a0Var == null) {
                    synchronized (retrofit.a) {
                        try {
                            a0VarB = (a0) retrofit.a.get(method);
                            if (a0VarB == null) {
                                a0VarB = a0.b(retrofit, method);
                                retrofit.a.put(method, a0VarB);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    a0Var = a0VarB;
                }
                return a0Var.a(objArr);
            }
        });
    }

    public final <T> h<T, c0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List<h.a> list = this.d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            h<T, c0> hVarA = list.get(i).a(type);
            if (hVarA != null) {
                return hVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> h<e0, T> d(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<h.a> list = this.d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            h<e0, T> hVar = (h<e0, T>) list.get(i).b(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> h<T, String> e(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List<h.a> list = this.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            h<T, String> hVar = (h<T, String>) list.get(i).c(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        return retrofit2.a.d.a;
    }
}
