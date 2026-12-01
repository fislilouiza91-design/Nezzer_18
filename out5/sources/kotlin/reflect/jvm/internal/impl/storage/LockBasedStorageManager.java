package kotlin.reflect.jvm.internal.impl.storage;

import aq0.a0;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.loader.file.FileLoader;
import dw1.t0;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LockBasedStorageManager implements n {
    public static final String d = w.V(LockBasedStorageManager.class.getCanonicalName(), ".", "");
    public static final a e = new a("NO_LOCKS", kotlin.reflect.jvm.internal.impl.storage.c.a);
    public final kotlin.reflect.jvm.internal.impl.storage.k a;
    public final d.a b;
    public final String c;

    public enum NotValue {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    public static class a extends LockBasedStorageManager {
        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager
        @NotNull
        public final l h(Object obj, @NotNull String str) {
            return new l(null, true);
        }
    }

    public static class b<K, V> extends c<K, V> implements kotlin.reflect.jvm.internal.impl.storage.a<K, V> {
        public static /* synthetic */ void a(int i) {
            String str = i != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i != 3 ? 3 : 2];
            if (i == 1) {
                objArr[0] = "map";
            } else if (i == 2) {
                objArr[0] = "computation";
            } else if (i != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i == 3) {
                throw new IllegalStateException(str2);
            }
        }
    }

    public static class c<K, V> extends j<e<K, V>, V> {
    }

    public interface d {
        public static final a a = new a();

        public static class a implements d {
        }
    }

    public static class e<K, V> {
        public final kotlin.reflect.jvm.internal.impl.name.c a;
        public final kv1.a<? extends V> b;

        public e(kotlin.reflect.jvm.internal.impl.name.c cVar, kv1.a aVar) {
            this.a = cVar;
            this.b = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && e.class == obj.getClass() && this.a.equals(((e) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public static class f<T> implements kotlin.reflect.jvm.internal.impl.storage.j<T> {
        public final LockBasedStorageManager a;
        public final kv1.a<? extends T> b;

        @Nullable
        public volatile Object c;

        public f(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull kv1.a<? extends T> aVar) {
            if (lockBasedStorageManager == null) {
                a(0);
                throw null;
            }
            this.c = NotValue.NOT_COMPUTED;
            this.a = lockBasedStorageManager;
            this.b = aVar;
        }

        public static /* synthetic */ void a(int i) {
            String str = (i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i == 2 || i == 3) ? 2 : 3];
            if (i == 1) {
                objArr[0] = "computable";
            } else if (i == 2 || i == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i == 2) {
                objArr[1] = "recursionDetected";
            } else if (i != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i != 2 && i != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public final boolean b() {
            return (this.c == NotValue.NOT_COMPUTED || this.c == NotValue.COMPUTING) ? false : true;
        }

        public void c(T t) {
        }

        @NotNull
        public l<T> d(boolean z) {
            l<T> lVarH = this.a.h(null, "in a lazy value");
            if (lVarH != null) {
                return lVarH;
            }
            a(2);
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0038 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0045 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        @Override // kv1.a
        public T invoke() throws Throwable {
            l<T> lVarD;
            T t = (T) this.c;
            if (!(t instanceof NotValue)) {
                WrappedValues.a(t);
                return t;
            }
            this.a.a.lock();
            try {
                T tInvoke = (T) this.c;
                if (tInvoke instanceof NotValue) {
                    NotValue notValue = NotValue.COMPUTING;
                    if (tInvoke == notValue) {
                        this.c = NotValue.RECURSION_WAS_DETECTED;
                        l<T> lVarD2 = d(true);
                        if (!lVarD2.b) {
                            tInvoke = lVarD2.a;
                        } else if (tInvoke == NotValue.RECURSION_WAS_DETECTED) {
                            lVarD = d(false);
                            if (lVarD.b) {
                                this.c = notValue;
                                try {
                                    tInvoke = this.b.invoke();
                                    c(tInvoke);
                                    this.c = tInvoke;
                                } catch (Throwable th) {
                                    if (xw1.c.a(th)) {
                                        this.c = NotValue.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.c == NotValue.COMPUTING) {
                                        this.c = new WrappedValues.b(th);
                                    }
                                    this.a.b.getClass();
                                    throw th;
                                }
                            } else {
                                tInvoke = lVarD.a;
                            }
                        } else {
                            this.c = notValue;
                            tInvoke = this.b.invoke();
                            c(tInvoke);
                            this.c = tInvoke;
                        }
                    } else if (tInvoke == NotValue.RECURSION_WAS_DETECTED) {
                        lVarD = d(false);
                        if (lVarD.b) {
                            tInvoke = lVarD.a;
                        } else {
                            this.c = notValue;
                            tInvoke = this.b.invoke();
                            c(tInvoke);
                            this.c = tInvoke;
                        }
                    } else {
                        this.c = notValue;
                        tInvoke = this.b.invoke();
                        c(tInvoke);
                        this.c = tInvoke;
                    }
                } else {
                    WrappedValues.a(tInvoke);
                }
                this.a.a.unlock();
                return tInvoke;
            } catch (Throwable th2) {
                this.a.a.unlock();
                throw th2;
            }
        }
    }

    public static abstract class g<T> extends f<T> {

        @Nullable
        public volatile kotlin.reflect.jvm.internal.impl.storage.l<T> d;

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f
        public final void c(T t) {
            this.d = new kotlin.reflect.jvm.internal.impl.storage.l<>(t);
            try {
                kotlin.reflect.jvm.internal.impl.storage.e eVar = (kotlin.reflect.jvm.internal.impl.storage.e) this;
                if (t == null) {
                    kotlin.reflect.jvm.internal.impl.storage.e.a(2);
                    throw null;
                }
                eVar.e.invoke(t);
                this.d = null;
            } catch (Throwable th) {
                this.d = null;
                throw th;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f, kv1.a
        public T invoke() {
            kotlin.reflect.jvm.internal.impl.storage.l<T> lVar = this.d;
            if (lVar == null || lVar.b != Thread.currentThread()) {
                return (T) super.invoke();
            }
            if (lVar.b == Thread.currentThread()) {
                return lVar.a;
            }
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
    }

    public static class h<T> extends f<T> implements kotlin.reflect.jvm.internal.impl.storage.i<T> {
        public static /* synthetic */ void a(int i) {
            String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i != 2 ? 3 : 2];
            if (i == 1) {
                objArr[0] = "computable";
            } else if (i != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f, kv1.a
        @NotNull
        public final T invoke() {
            T t = (T) super.invoke();
            if (t != null) {
                return t;
            }
            a(2);
            throw null;
        }
    }

    public static abstract class i<T> extends g<T> implements kotlin.reflect.jvm.internal.impl.storage.i<T> {
        public static /* synthetic */ void a(int i) {
            String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i != 2 ? 3 : 2];
            if (i == 1) {
                objArr[0] = "computable";
            } else if (i != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g, kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f, kv1.a
        @NotNull
        public final T invoke() {
            T t = (T) super.invoke();
            if (t != null) {
                return t;
            }
            a(2);
            throw null;
        }
    }

    public static class j<K, V> implements kotlin.reflect.jvm.internal.impl.storage.h<K, V> {
        public final LockBasedStorageManager a;
        public final ConcurrentHashMap b;
        public final kv1.l<? super K, ? extends V> c;

        public j(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentHashMap concurrentHashMap, @NotNull kv1.l lVar) {
            if (lockBasedStorageManager == null) {
                a(0);
                throw null;
            }
            this.a = lockBasedStorageManager;
            this.b = concurrentHashMap;
            this.c = lVar;
        }

        public static /* synthetic */ void a(int i) {
            String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
            if (i == 1) {
                objArr[0] = "map";
            } else if (i == 2) {
                objArr[0] = "compute";
            } else if (i == 3 || i == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i == 3) {
                objArr[1] = "recursionDetected";
            } else if (i != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i != 3 && i != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i != 3 && i != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public final AssertionError b(K k, Object obj) {
            AssertionError assertionError = new AssertionError("Inconsistent key detected. " + NotValue.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k + " under " + this.a);
            LockBasedStorageManager.i(assertionError);
            return assertionError;
        }

        public final boolean c(kotlin.reflect.jvm.internal.impl.name.c cVar) {
            Object obj = this.b.get(cVar);
            return (obj == null || obj == NotValue.COMPUTING) ? false : true;
        }

        @NotNull
        public final AssertionError d(K k, Object obj) {
            AssertionError assertionError = new AssertionError("Race condition detected on input " + k + ". Old value is " + obj + " under " + this.a);
            LockBasedStorageManager.i(assertionError);
            return assertionError;
        }

        public final AssertionError e(K k, Throwable th) {
            AssertionError assertionError = new AssertionError("Unable to remove " + k + " under " + this.a, th);
            LockBasedStorageManager.i(assertionError);
            return assertionError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kv1.l
        @Nullable
        public V invoke(K k) throws Throwable {
            Object obj;
            ConcurrentHashMap concurrentHashMap = this.b;
            V v = (V) concurrentHashMap.get(k);
            Object obj2 = WrappedValues.a;
            RuntimeException runtimeException = (V) null;
            if (v != null && v != NotValue.COMPUTING) {
                WrappedValues.a(v);
                if (v == obj2) {
                    return null;
                }
                return v;
            }
            LockBasedStorageManager lockBasedStorageManager = this.a;
            kotlin.reflect.jvm.internal.impl.storage.k kVar = lockBasedStorageManager.a;
            kotlin.reflect.jvm.internal.impl.storage.k kVar2 = lockBasedStorageManager.a;
            kVar.lock();
            try {
                Object obj3 = concurrentHashMap.get(k);
                NotValue notValue = NotValue.COMPUTING;
                if (obj3 == notValue) {
                    obj3 = NotValue.RECURSION_WAS_DETECTED;
                    l lVarH = lockBasedStorageManager.h(k, "");
                    if (lVarH == null) {
                        a(3);
                        throw null;
                    }
                    if (!lVarH.b) {
                        V v2 = (V) lVarH.a;
                        kVar2.unlock();
                        return v2;
                    }
                }
                if (obj3 == NotValue.RECURSION_WAS_DETECTED) {
                    l lVarH2 = lockBasedStorageManager.h(k, "");
                    if (lVarH2 == null) {
                        a(3);
                        throw null;
                    }
                    if (!lVarH2.b) {
                        V v3 = (V) lVarH2.a;
                        kVar2.unlock();
                        return v3;
                    }
                }
                if (obj3 != null) {
                    WrappedValues.a(obj3);
                    if (obj3 != obj2) {
                        obj = runtimeException;
                        obj = (V) obj3;
                    }
                    obj = runtimeException;
                    kVar2.unlock();
                    return (V) obj;
                }
                try {
                    concurrentHashMap.put(k, notValue);
                    V vInvoke = this.c.invoke(k);
                    if (vInvoke != null) {
                        obj2 = vInvoke;
                    }
                    Object objPut = concurrentHashMap.put(k, obj2);
                    if (objPut == notValue) {
                        kVar2.unlock();
                        return vInvoke;
                    }
                    runtimeException = (V) d(k, objPut);
                    throw runtimeException;
                } catch (Throwable th) {
                    if (xw1.c.a(th)) {
                        try {
                            Object objRemove = concurrentHashMap.remove(k);
                            if (objRemove != NotValue.COMPUTING) {
                                throw b(k, objRemove);
                            }
                            throw th;
                        } catch (Throwable th2) {
                            throw e(k, th2);
                        }
                    }
                    d.a aVar = lockBasedStorageManager.b;
                    if (th != runtimeException) {
                        Object objPut2 = concurrentHashMap.put(k, new WrappedValues.b(th));
                        if (objPut2 != NotValue.COMPUTING) {
                            throw d(k, objPut2);
                        }
                        aVar.getClass();
                        throw th;
                    }
                    try {
                        concurrentHashMap.remove(k);
                        aVar.getClass();
                        throw th;
                    } catch (Throwable th3) {
                        throw e(k, th3);
                    }
                }
                kVar2.unlock();
                throw th;
            } catch (Throwable th4) {
                kVar2.unlock();
                throw th4;
            }
        }
    }

    public static class k<K, V> extends j<K, V> implements kotlin.reflect.jvm.internal.impl.storage.g<K, V> {
        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.j, kv1.l
        @NotNull
        public final V invoke(K k) {
            V v = (V) super.invoke(k);
            if (v != null) {
                return v;
            }
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull", "invoke"));
        }
    }

    public static class l<T> {
        public final T a;
        public final boolean b;

        public l(T t, boolean z) {
            this.a = t;
            this.b = z;
        }

        public final String toString() {
            return this.b ? "FALL_THROUGH" : String.valueOf(this.a);
        }
    }

    public LockBasedStorageManager() {
        throw null;
    }

    public LockBasedStorageManager(String str) {
        this(str, new kotlin.reflect.jvm.internal.impl.storage.b(0));
    }

    @NotNull
    public static void i(@NotNull AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i2 = 0;
        while (i2 < length) {
            if (!stackTrace[i2].getClassName().startsWith(d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i2, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i2++;
        }
        i2 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i2, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.e a(@NotNull kotlin.reflect.jvm.internal.impl.types.g gVar, @NotNull t0 t0Var) {
        return new kotlin.reflect.jvm.internal.impl.storage.e(this, gVar, t0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final h b(@NotNull kv1.a aVar) {
        return new h(this, aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.n
    @NotNull
    public final f c(@NotNull kv1.a aVar) {
        return new f(this, aVar);
    }

    @NotNull
    public final b d() {
        return new b(this, new ConcurrentHashMap(3, 1.0f, 2), new kotlin.reflect.jvm.internal.impl.storage.f());
    }

    @NotNull
    public final k e(@NotNull kv1.l lVar) {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    @NotNull
    public final j f(@NotNull kv1.l lVar) {
        return new j(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.d g(@NotNull kv1.a aVar, @NotNull EmptyList emptyList) {
        if (emptyList != null) {
            return new kotlin.reflect.jvm.internal.impl.storage.d(this, aVar, emptyList);
        }
        Object[] objArr = new Object[3];
        switch (27) {
            case 8:
                objArr[0] = "exceptionHandlingStrategy";
                break;
            case 9:
            case 11:
            case 14:
            case 16:
            case 19:
            case 21:
                objArr[0] = "compute";
                break;
            case 10:
            case 13:
            case 20:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            case 12:
            case 17:
            case 25:
            case 27:
                objArr[0] = "onRecursiveCall";
                break;
            case 15:
            case 18:
            case 22:
                objArr[0] = "map";
                break;
            case 23:
            case 24:
            case 26:
            case 28:
            case 30:
            case 31:
            case 32:
            case 34:
                objArr[0] = "computable";
                break;
            case 29:
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[0] = "postCompute";
                break;
            case 35:
                objArr[0] = "source";
                break;
            case FileLoader.LOCAL_RES /* 36 */:
                objArr[0] = "throwable";
                break;
            default:
                objArr[0] = "debugText";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        switch (27) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case FileLoader.LOCAL_RES /* 36 */:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @NotNull
    public l h(Object obj, @NotNull String str) {
        StringBuilder sb = new StringBuilder("Recursion detected ");
        sb.append(str);
        sb.append(obj == null ? "" : com.alibaba.fastjson.serializer.a.c(obj, "on input: "));
        sb.append(" under ");
        sb.append(this);
        AssertionError assertionError = new AssertionError(sb.toString());
        i(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return a0.b(sb, this.c, ")");
    }

    public LockBasedStorageManager(@NotNull String str, @NotNull kotlin.reflect.jvm.internal.impl.storage.k kVar) {
        d.a aVar = d.a;
        this.a = kVar;
        this.b = aVar;
        this.c = str;
    }
}
