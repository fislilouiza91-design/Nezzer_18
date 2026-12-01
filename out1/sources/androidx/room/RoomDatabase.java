package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.fragment.app.h0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class RoomDatabase {
    private static final String DB_IMPL_SUFFIX = "_Impl";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;

    @Nullable
    private androidx.room.a mAutoCloser;

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    protected List<b> mCallbacks;

    @Deprecated
    protected volatile o2.b mDatabase;
    private o2.c mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = h0.a();
    private final h mInvalidationTracker = createInvalidationTracker();
    private final Map<Class<?>, Object> mTypeConverters = new HashMap();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Map<Class<? extends m2.a>, m2.a> mAutoMigrationSpecs = new HashMap();

    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean isLowRamDevice(@NonNull ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        public JournalMode resolve(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || isLowRamDevice(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class a<T extends RoomDatabase> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f3272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f3274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList<b> f3275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Executor f3276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Executor f3277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public o2.c.InterfaceC0169c f3278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3279h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final JournalMode f3280i = JournalMode.AUTOMATIC;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f3281j = true;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f3282k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final c f3283l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public HashSet f3284m;

        public a(@NonNull Context context, @NonNull Class<T> cls, @Nullable String str) {
            this.f3274c = context;
            this.f3272a = cls;
            this.f3273b = str;
            c cVar = new c();
            cVar.f3285a = new HashMap<>();
            this.f3283l = cVar;
        }

        @NonNull
        public final void a(@NonNull m2.b... bVarArr) {
            if (this.f3284m == null) {
                this.f3284m = new HashSet();
            }
            for (m2.b bVar : bVarArr) {
                this.f3284m.add(Integer.valueOf(bVar.startVersion));
                this.f3284m.add(Integer.valueOf(bVar.endVersion));
            }
            this.f3283l.a(bVarArr);
        }

        @NonNull
        @SuppressLint({"RestrictedApi"})
        public final T b() {
            Executor executor;
            String str;
            Context context = this.f3274c;
            if (context == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            Class<T> cls = this.f3272a;
            Executor executor2 = this.f3276e;
            if (executor2 == null && this.f3277f == null) {
                f1.b bVar = f1.c.f13252d;
                this.f3277f = bVar;
                this.f3276e = bVar;
            } else if (executor2 != null && this.f3277f == null) {
                this.f3277f = executor2;
            } else if (executor2 == null && (executor = this.f3277f) != null) {
                this.f3276e = executor;
            }
            o2.c.InterfaceC0169c cVar = this.f3278g;
            if (cVar == null) {
                cVar = new p2.c();
            }
            androidx.room.c cVar2 = new androidx.room.c(context, this.f3273b, cVar, this.f3283l, this.f3275d, this.f3279h, this.f3280i.resolve(context), this.f3276e, this.f3277f, this.f3281j, this.f3282k);
            String name = cls.getPackage().getName();
            String canonicalName = cls.getCanonicalName();
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String str2 = canonicalName.replace('.', '_') + RoomDatabase.DB_IMPL_SUFFIX;
            try {
                if (name.isEmpty()) {
                    str = str2;
                } else {
                    str = name + "." + str2;
                }
                T t7 = (T) Class.forName(str, true, cls.getClassLoader()).newInstance();
                t7.init(cVar2);
                return t7;
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("cannot find implementation for " + cls.getCanonicalName() + ". " + str2 + " does not exist");
            } catch (IllegalAccessException unused2) {
                throw new RuntimeException("Cannot access the constructor" + cls.getCanonicalName());
            } catch (InstantiationException unused3) {
                throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap<Integer, TreeMap<Integer, m2.b>> f3285a;

        public final void a(@NonNull m2.b... bVarArr) {
            for (m2.b bVar : bVarArr) {
                int i10 = bVar.startVersion;
                int i11 = bVar.endVersion;
                HashMap<Integer, TreeMap<Integer, m2.b>> map = this.f3285a;
                TreeMap<Integer, m2.b> treeMap = map.get(Integer.valueOf(i10));
                if (treeMap == null) {
                    treeMap = new TreeMap<>();
                    map.put(Integer.valueOf(i10), treeMap);
                }
                m2.b bVar2 = treeMap.get(Integer.valueOf(i11));
                if (bVar2 != null) {
                    bVar2.toString();
                    bVar.toString();
                }
                treeMap.put(Integer.valueOf(i11), bVar);
            }
        }
    }

    private void internalBeginTransaction() {
        assertNotMainThread();
        o2.b bVarY = this.mOpenHelper.Y();
        this.mInvalidationTracker.e(bVarY);
        if (bVarY.e0()) {
            bVarY.t();
        } else {
            bVarY.a();
        }
    }

    private void internalEndTransaction() {
        this.mOpenHelper.Y().g();
        if (inTransaction()) {
            return;
        }
        h hVar = this.mInvalidationTracker;
        if (hVar.f3306e.compareAndSet(false, true)) {
            hVar.f3305d.getQueryExecutor().execute(hVar.f3312k);
        }
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private /* synthetic */ Object lambda$beginTransaction$0(o2.b bVar) {
        internalBeginTransaction();
        return null;
    }

    private /* synthetic */ Object lambda$endTransaction$1(o2.b bVar) {
        internalEndTransaction();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private <T> T unwrapOpenHelper(Class<T> cls, o2.c cVar) {
        if (cls.isInstance(cVar)) {
            return cVar;
        }
        if (cVar instanceof d) {
            return (T) unwrapOpenHelper(cls, ((d) cVar).getDelegate());
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && isMainThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.mSuspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        internalBeginTransaction();
    }

    @WorkerThread
    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            writeLock.lock();
            try {
                this.mInvalidationTracker.getClass();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public o2.f compileStatement(@NonNull String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.Y().j(str);
    }

    @NonNull
    public abstract h createInvalidationTracker();

    @NonNull
    public abstract o2.c createOpenHelper(androidx.room.c cVar);

    @Deprecated
    public void endTransaction() {
        internalEndTransaction();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public List<m2.b> getAutoMigrations(@NonNull Map<Class<? extends m2.a>, m2.a> map) {
        return Collections.EMPTY_LIST;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    @NonNull
    public h getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    @NonNull
    public o2.c getOpenHelper() {
        return this.mOpenHelper;
    }

    @NonNull
    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Set<Class<? extends m2.a>> getRequiredAutoMigrationSpecs() {
        return Collections.EMPTY_SET;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Collections.EMPTY_MAP;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    @NonNull
    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    @Nullable
    public <T> T getTypeConverter(@NonNull Class<T> cls) {
        return (T) this.mTypeConverters.get(cls);
    }

    public boolean inTransaction() {
        return this.mOpenHelper.Y().c0();
    }

    @CallSuper
    public void init(@NonNull androidx.room.c cVar) {
        List<m2.a> list;
        this.mOpenHelper = createOpenHelper(cVar);
        Set<Class<? extends m2.a>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        for (Class<? extends m2.a> cls : requiredAutoMigrationSpecs) {
            int size = cVar.f3292g.size() - 1;
            while (true) {
                list = cVar.f3292g;
                if (size < 0) {
                    size = -1;
                    break;
                } else {
                    if (cls.isAssignableFrom(list.get(size).getClass())) {
                        bitSet.set(size);
                        break;
                    }
                    size--;
                }
            }
            if (size < 0) {
                throw new IllegalArgumentException("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.");
            }
            this.mAutoMigrationSpecs.put(cls, list.get(size));
        }
        for (int size2 = cVar.f3292g.size() - 1; size2 >= 0; size2--) {
            if (!bitSet.get(size2)) {
                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
            }
        }
        for (m2.b bVar : getAutoMigrations(this.mAutoMigrationSpecs)) {
            c cVar2 = cVar.f3289d;
            if (!Collections.unmodifiableMap(cVar2.f3285a).containsKey(Integer.valueOf(bVar.startVersion))) {
                cVar2.a(bVar);
            }
        }
        if (((androidx.room.b) unwrapOpenHelper(androidx.room.b.class, this.mOpenHelper)) != null) {
            this.mInvalidationTracker.getClass();
            throw null;
        }
        boolean z10 = cVar.f3294i == JournalMode.WRITE_AHEAD_LOGGING;
        this.mOpenHelper.setWriteAheadLoggingEnabled(z10);
        this.mCallbacks = cVar.f3290e;
        this.mQueryExecutor = cVar.f3295j;
        this.mTransactionExecutor = new p(cVar.f3296k);
        this.mAllowMainThreadQueries = cVar.f3293h;
        this.mWriteAheadLoggingEnabled = z10;
        Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
        BitSet bitSet2 = new BitSet();
        Iterator<Map.Entry<Class<?>, List<Class<?>>>> it = requiredTypeConverters.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            List<Object> list2 = cVar.f3291f;
            if (!zHasNext) {
                for (int size3 = list2.size() - 1; size3 >= 0; size3--) {
                    if (!bitSet2.get(size3)) {
                        throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                }
                return;
            }
            Map.Entry<Class<?>, List<Class<?>>> next = it.next();
            Class<?> key = next.getKey();
            for (Class<?> cls2 : next.getValue()) {
                int size4 = list2.size() - 1;
                while (true) {
                    if (size4 < 0) {
                        size4 = -1;
                        break;
                    } else {
                        if (cls2.isAssignableFrom(list2.get(size4).getClass())) {
                            bitSet2.set(size4);
                            break;
                        }
                        size4--;
                    }
                }
                if (size4 < 0) {
                    throw new IllegalArgumentException("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                }
                this.mTypeConverters.put(cls2, list2.get(size4));
            }
        }
    }

    public void internalInitInvalidationTracker(@NonNull o2.b bVar) {
        h hVar = this.mInvalidationTracker;
        synchronized (hVar) {
            try {
                if (hVar.f3307f) {
                    return;
                }
                bVar.b("PRAGMA temp_store = MEMORY;");
                bVar.b("PRAGMA recursive_triggers='ON';");
                bVar.b("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                hVar.e(bVar);
                hVar.f3308g = bVar.j("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                hVar.f3307f = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isOpen() {
        o2.b bVar = this.mDatabase;
        return bVar != null && bVar.isOpen();
    }

    @NonNull
    public Cursor query(@NonNull String str, @Nullable Object[] objArr) {
        return this.mOpenHelper.Y().l(new o2.a(str, objArr));
    }

    public void runInTransaction(@NonNull Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.Y().e();
    }

    @NonNull
    public Cursor query(@NonNull o2.e eVar) {
        return query(eVar, (CancellationSignal) null);
    }

    @NonNull
    public Cursor query(@NonNull o2.e eVar, @Nullable CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return this.mOpenHelper.Y().I(eVar, cancellationSignal);
        }
        return this.mOpenHelper.Y().l(eVar);
    }

    public <V> V runInTransaction(@NonNull Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V vCall = callable.call();
                setTransactionSuccessful();
                endTransaction();
                return vCall;
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception e11) {
                throw e11;
            }
        } catch (Throwable th2) {
            endTransaction();
            throw th2;
        }
    }

    public static abstract class b {
        public void onCreate(@NonNull o2.b bVar) {
        }

        public void onDestructiveMigration(@NonNull o2.b bVar) {
        }

        public void onOpen(@NonNull o2.b bVar) {
        }
    }
}
