package com.facebook.appevents.iap;

import android.content.Context;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import sg1.f;
import sg1.j;
import sg1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class InAppPurchaseBillingClientWrapper {

    @Nullable
    public static InAppPurchaseBillingClientWrapper u;

    @NotNull
    public final Context a;

    @NotNull
    public final Object b;

    @NotNull
    public final Class<?> c;

    @NotNull
    public final Class<?> d;

    @NotNull
    public final Class<?> e;

    @NotNull
    public final Class<?> f;

    @NotNull
    public final Class<?> g;

    @NotNull
    public final Class<?> h;

    @NotNull
    public final Class<?> i;

    @NotNull
    public final Method j;

    @NotNull
    public final Method k;

    @NotNull
    public final Method l;

    @NotNull
    public final Method m;

    @NotNull
    public final Method n;

    @NotNull
    public final Method o;

    @NotNull
    public final Method p;

    @NotNull
    public final j q;

    @NotNull
    public final CopyOnWriteArraySet r;

    @NotNull
    public static final a s = new a();

    @NotNull
    public static final AtomicBoolean t = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean v = new AtomicBoolean(false);

    @NotNull
    public static final ConcurrentHashMap w = new ConcurrentHashMap();

    @NotNull
    public static final ConcurrentHashMap x = new ConcurrentHashMap();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapper$BillingClientStateListenerWrapper;", "Ljava/lang/reflect/InvocationHandler;", "<init>", "()V", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class BillingClientStateListenerWrapper implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            if (!dh1.a.b(this)) {
                try {
                    i.f(obj, "proxy");
                    i.f(method, "m");
                    if (i.a(method.getName(), "onBillingSetupFinished")) {
                        a aVar = InAppPurchaseBillingClientWrapper.s;
                        a.c().set(true);
                        return null;
                    }
                    String name = method.getName();
                    i.e(name, "m.name");
                    if (t.l(name, "onBillingServiceDisconnected", false)) {
                        a aVar2 = InAppPurchaseBillingClientWrapper.s;
                        a.c().set(false);
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                    return null;
                }
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapper$PurchaseHistoryResponseListenerWrapper;", "Ljava/lang/reflect/InvocationHandler;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class PurchaseHistoryResponseListenerWrapper implements InvocationHandler {

        @NotNull
        public final f a;
        public final /* synthetic */ InAppPurchaseBillingClientWrapper b;

        public PurchaseHistoryResponseListenerWrapper(@NotNull InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper, f fVar) {
            i.f(inAppPurchaseBillingClientWrapper, "this$0");
            this.b = inAppPurchaseBillingClientWrapper;
            this.a = fVar;
        }

        public final void a(List<?> list) {
            Class<?> cls;
            Method method;
            Context context;
            if (dh1.a.b(this)) {
                return;
            }
            try {
                for (Object obj : list) {
                    try {
                        int i = k.a;
                        a aVar = InAppPurchaseBillingClientWrapper.s;
                        boolean zB = dh1.a.b(InAppPurchaseBillingClientWrapper.class);
                        InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper = this.b;
                        CopyOnWriteArraySet copyOnWriteArraySet = null;
                        if (zB) {
                            cls = null;
                        } else {
                            try {
                                cls = inAppPurchaseBillingClientWrapper.g;
                            } catch (Throwable th) {
                                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
                                cls = null;
                            }
                        }
                        a aVar2 = InAppPurchaseBillingClientWrapper.s;
                        if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                            method = null;
                        } else {
                            try {
                                method = inAppPurchaseBillingClientWrapper.n;
                            } catch (Throwable th2) {
                                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th2);
                                method = null;
                            }
                        }
                        Object objD = k.d(cls, obj, method, new Object[0]);
                        String str = objD instanceof String ? (String) objD : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            a aVar3 = InAppPurchaseBillingClientWrapper.s;
                            if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                                context = null;
                            } else {
                                try {
                                    context = inAppPurchaseBillingClientWrapper.a;
                                } catch (Throwable th3) {
                                    dh1.a.a(InAppPurchaseBillingClientWrapper.class, th3);
                                    context = null;
                                }
                            }
                            jSONObject.put("packageName", context.getPackageName());
                            if (jSONObject.has("productId")) {
                                String string = jSONObject.getString("productId");
                                a aVar4 = InAppPurchaseBillingClientWrapper.s;
                                if (!dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                                    try {
                                        copyOnWriteArraySet = inAppPurchaseBillingClientWrapper.r;
                                    } catch (Throwable th4) {
                                        dh1.a.a(InAppPurchaseBillingClientWrapper.class, th4);
                                    }
                                }
                                copyOnWriteArraySet.add(string);
                                a aVar5 = InAppPurchaseBillingClientWrapper.s;
                                ConcurrentHashMap concurrentHashMapB = a.b();
                                i.e(string, "skuID");
                                concurrentHashMapB.put(string, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.a.run();
            } catch (Throwable th5) {
                dh1.a.a(this, th5);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            if (!dh1.a.b(this)) {
                try {
                    i.f(obj, "proxy");
                    i.f(method, "method");
                    if (i.a(method.getName(), "onPurchaseHistoryResponse")) {
                        Object obj2 = objArr == null ? null : objArr[1];
                        if (obj2 != null && (obj2 instanceof List)) {
                            a((List) obj2);
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                    return null;
                }
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapper$PurchasesUpdatedListenerWrapper;", "Ljava/lang/reflect/InvocationHandler;", "<init>", "()V", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PurchasesUpdatedListenerWrapper implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            if (dh1.a.b(this)) {
                return null;
            }
            try {
                i.f(obj, "proxy");
                i.f(method, "m");
                return null;
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapper$SkuDetailsResponseListenerWrapper;", "Ljava/lang/reflect/InvocationHandler;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class SkuDetailsResponseListenerWrapper implements InvocationHandler {

        @NotNull
        public final Runnable a;
        public final /* synthetic */ InAppPurchaseBillingClientWrapper b;

        public SkuDetailsResponseListenerWrapper(@NotNull InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper, Runnable runnable) {
            i.f(inAppPurchaseBillingClientWrapper, "this$0");
            this.b = inAppPurchaseBillingClientWrapper;
            this.a = runnable;
        }

        public final void a(@NotNull List<?> list) {
            Class<?> cls;
            Method method;
            if (dh1.a.b(this)) {
                return;
            }
            try {
                for (Object obj : list) {
                    try {
                        int i = k.a;
                        a aVar = InAppPurchaseBillingClientWrapper.s;
                        boolean zB = dh1.a.b(InAppPurchaseBillingClientWrapper.class);
                        ConcurrentHashMap concurrentHashMap = null;
                        InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper = this.b;
                        if (zB) {
                            cls = null;
                        } else {
                            try {
                                cls = inAppPurchaseBillingClientWrapper.f;
                            } catch (Throwable th) {
                                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
                                cls = null;
                            }
                        }
                        a aVar2 = InAppPurchaseBillingClientWrapper.s;
                        if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                            method = null;
                        } else {
                            try {
                                method = inAppPurchaseBillingClientWrapper.m;
                            } catch (Throwable th2) {
                                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th2);
                                method = null;
                            }
                        }
                        Object objD = k.d(cls, obj, method, new Object[0]);
                        String str = objD instanceof String ? (String) objD : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("productId")) {
                                String string = jSONObject.getString("productId");
                                a aVar3 = InAppPurchaseBillingClientWrapper.s;
                                if (!dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                                    try {
                                        concurrentHashMap = InAppPurchaseBillingClientWrapper.x;
                                    } catch (Throwable th3) {
                                        dh1.a.a(InAppPurchaseBillingClientWrapper.class, th3);
                                    }
                                }
                                i.e(string, "skuID");
                                concurrentHashMap.put(string, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.a.run();
            } catch (Throwable th4) {
                dh1.a.a(this, th4);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public final Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            if (!dh1.a.b(this)) {
                try {
                    i.f(obj, "proxy");
                    i.f(method, "m");
                    if (i.a(method.getName(), "onSkuDetailsResponse")) {
                        Object obj2 = objArr == null ? null : objArr[1];
                        if (obj2 != null && (obj2 instanceof List)) {
                            a((List) obj2);
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                    return null;
                }
            }
            return null;
        }
    }

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:13:0x002a  */
        /* JADX WARN: Code duplicated, block: B:92:0x01aa  */
        public static void a(Context context) {
            AtomicBoolean atomicBoolean;
            AtomicBoolean atomicBoolean2;
            j jVar;
            Class<?> cls;
            Object obj;
            Object objD;
            j jVar2 = j.g;
            Object objD2 = null;
            if (dh1.a.b(j.class)) {
                atomicBoolean = null;
            } else {
                try {
                    atomicBoolean = j.h;
                } catch (Throwable th) {
                    dh1.a.a(j.class, th);
                    atomicBoolean = null;
                }
            }
            if (!atomicBoolean.get()) {
                Class<?> clsA = k.a("com.android.billingclient.api.SkuDetailsParams");
                Class<?> clsA2 = k.a("com.android.billingclient.api.SkuDetailsParams$Builder");
                if (clsA != null && clsA2 != null) {
                    Method methodC = k.c(clsA, "newBuilder", new Class[0]);
                    Method methodC2 = k.c(clsA2, "setType", String.class);
                    Method methodC3 = k.c(clsA2, "setSkusList", List.class);
                    Method methodC4 = k.c(clsA2, "build", new Class[0]);
                    if (methodC != null && methodC2 != null && methodC3 != null && methodC4 != null) {
                        j jVar3 = new j(clsA, clsA2, methodC, methodC2, methodC3, methodC4);
                        if (!dh1.a.b(j.class)) {
                            try {
                                j.g = jVar3;
                            } catch (Throwable th2) {
                                dh1.a.a(j.class, th2);
                            }
                        }
                    }
                }
                if (dh1.a.b(j.class)) {
                    atomicBoolean2 = null;
                } else {
                    try {
                        atomicBoolean2 = j.h;
                    } catch (Throwable th3) {
                        dh1.a.a(j.class, th3);
                        atomicBoolean2 = null;
                    }
                }
                atomicBoolean2.set(true);
                if (dh1.a.b(j.class)) {
                    jVar = null;
                } else {
                    try {
                        jVar = j.g;
                    } catch (Throwable th4) {
                        dh1.a.a(j.class, th4);
                        jVar = null;
                    }
                }
            } else if (dh1.a.b(j.class)) {
                jVar = null;
            } else {
                try {
                    jVar = j.g;
                } catch (Throwable th5) {
                    dh1.a.a(j.class, th5);
                    jVar = null;
                }
            }
            j jVar4 = jVar;
            if (jVar4 == null) {
                return;
            }
            Class<?> clsA3 = k.a("com.android.billingclient.api.BillingClient");
            Class<?> clsA4 = k.a("com.android.billingclient.api.Purchase");
            Class<?> clsA5 = k.a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class<?> clsA6 = k.a("com.android.billingclient.api.SkuDetails");
            Class<?> clsA7 = k.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class<?> clsA8 = k.a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class<?> clsA9 = k.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsA3 == null || clsA5 == null || clsA4 == null || clsA6 == null || clsA8 == null || clsA7 == null || clsA9 == null) {
                return;
            }
            Method methodC5 = k.c(clsA3, "queryPurchases", String.class);
            Method methodC6 = k.c(clsA5, "getPurchasesList", new Class[0]);
            Method methodC7 = k.c(clsA4, "getOriginalJson", new Class[0]);
            Method methodC8 = k.c(clsA6, "getOriginalJson", new Class[0]);
            Method methodC9 = k.c(clsA7, "getOriginalJson", new Class[0]);
            if (dh1.a.b(jVar4)) {
                cls = null;
            } else {
                try {
                    cls = jVar4.a;
                } catch (Throwable th6) {
                    dh1.a.a(jVar4, th6);
                    cls = null;
                }
            }
            Method methodC10 = k.c(clsA3, "querySkuDetailsAsync", cls, clsA8);
            Method methodC11 = k.c(clsA3, "queryPurchaseHistoryAsync", String.class, clsA9);
            if (methodC5 == null || methodC6 == null || methodC7 == null || methodC8 == null || methodC9 == null || methodC10 == null || methodC11 == null) {
                return;
            }
            Class<?> clsA10 = k.a("com.android.billingclient.api.BillingClient$Builder");
            Class<?> clsA11 = k.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsA10 == null || clsA11 == null) {
                obj = null;
            } else {
                Method methodC12 = k.c(clsA3, "newBuilder", Context.class);
                Method methodC13 = k.c(clsA10, "enablePendingPurchases", new Class[0]);
                Method methodC14 = k.c(clsA10, "setListener", clsA11);
                Method methodC15 = k.c(clsA10, "build", new Class[0]);
                if (methodC12 == null || methodC13 == null || methodC14 == null || methodC15 == null) {
                    obj = null;
                } else {
                    Object objD3 = k.d(clsA3, null, methodC12, context);
                    if (objD3 != null) {
                        Object objD4 = k.d(clsA10, objD3, methodC14, Proxy.newProxyInstance(clsA11.getClassLoader(), new Class[]{clsA11}, new PurchasesUpdatedListenerWrapper()));
                        if (objD4 == null || (objD = k.d(clsA10, objD4, methodC13, new Object[0])) == null) {
                            obj = null;
                        } else {
                            objD2 = k.d(clsA10, objD, methodC15, new Object[0]);
                        }
                    }
                    obj = objD2;
                }
            }
            if (obj == null) {
                return;
            }
            InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapper = new InAppPurchaseBillingClientWrapper(context, obj, clsA3, clsA5, clsA4, clsA6, clsA7, clsA8, clsA9, methodC5, methodC6, methodC7, methodC8, methodC9, methodC10, methodC11, jVar4);
            if (!dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                try {
                    InAppPurchaseBillingClientWrapper.u = inAppPurchaseBillingClientWrapper;
                } catch (Throwable th7) {
                    dh1.a.a(InAppPurchaseBillingClientWrapper.class, th7);
                }
            }
            InAppPurchaseBillingClientWrapper inAppPurchaseBillingClientWrapperA = InAppPurchaseBillingClientWrapper.a();
            if (inAppPurchaseBillingClientWrapperA == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
            }
            if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                return;
            }
            try {
                inAppPurchaseBillingClientWrapperA.e();
            } catch (Throwable th8) {
                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th8);
            }
        }

        @NotNull
        public static ConcurrentHashMap b() {
            if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                return null;
            }
            try {
                return InAppPurchaseBillingClientWrapper.w;
            } catch (Throwable th) {
                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
                return null;
            }
        }

        @NotNull
        public static AtomicBoolean c() {
            if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
                return null;
            }
            try {
                return InAppPurchaseBillingClientWrapper.v;
            } catch (Throwable th) {
                dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
                return null;
            }
        }
    }

    public InAppPurchaseBillingClientWrapper() {
        throw null;
    }

    public InAppPurchaseBillingClientWrapper(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, j jVar) {
        this.a = context;
        this.b = obj;
        this.c = cls;
        this.d = cls2;
        this.e = cls3;
        this.f = cls4;
        this.g = cls5;
        this.h = cls6;
        this.i = cls7;
        this.j = method;
        this.k = method2;
        this.l = method3;
        this.m = method4;
        this.n = method5;
        this.o = method6;
        this.p = method7;
        this.q = jVar;
        this.r = new CopyOnWriteArraySet();
    }

    public static final /* synthetic */ InAppPurchaseBillingClientWrapper a() {
        if (dh1.a.b(InAppPurchaseBillingClientWrapper.class)) {
            return null;
        }
        try {
            return u;
        } catch (Throwable th) {
            dh1.a.a(InAppPurchaseBillingClientWrapper.class, th);
            return null;
        }
    }

    public final void b(@NotNull com.aliexpress.module.launcher.biz.task.j jVar) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            int i = k.a;
            Object objD = k.d(this.d, k.d(this.c, this.b, this.j, "inapp"), this.k, new Object[0]);
            List list = objD instanceof List ? (List) objD : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    int i2 = k.a;
                    Object objD2 = k.d(this.e, obj, this.l, new Object[0]);
                    String str = objD2 instanceof String ? (String) objD2 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("productId")) {
                            String string = jSONObject.getString("productId");
                            arrayList.add(string);
                            ConcurrentHashMap concurrentHashMap = w;
                            i.e(string, "skuID");
                            concurrentHashMap.put(string, jSONObject);
                        }
                    }
                }
                d(arrayList, jVar);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void c(@NotNull com.aliexpress.module.launcher.biz.task.i iVar) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            f fVar = new f(this, iVar);
            Class<?> cls = this.i;
            if (!dh1.a.b(this)) {
                try {
                    Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new PurchaseHistoryResponseListenerWrapper(this, fVar));
                    int i = k.a;
                    k.d(this.c, this.b, this.p, "inapp", objNewProxyInstance);
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void d(ArrayList arrayList, Runnable runnable) {
        Class<?> cls = this.h;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new SkuDetailsResponseListenerWrapper(this, runnable));
            Object objA = this.q.a(arrayList);
            int i = k.a;
            k.d(this.c, this.b, this.o, objA, objNewProxyInstance);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void e() {
        Method methodC;
        Class<?> cls = this.c;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Class<?> clsA = k.a("com.android.billingclient.api.BillingClientStateListener");
            if (clsA == null || (methodC = k.c(cls, "startConnection", clsA)) == null) {
                return;
            }
            k.d(cls, this.b, methodC, Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new BillingClientStateListenerWrapper()));
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
