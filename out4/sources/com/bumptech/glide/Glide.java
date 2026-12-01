package com.bumptech.glide;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.z;
import com.bumptech.glide.manager.n;
import com.huawei.hms.framework.common.NetworkUtil;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import uf1.l;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Glide implements ComponentCallbacks2 {
    private static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
    private static final String DESTROYED_ACTIVITY_WARNING = "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).";
    private static final String TAG = "Glide";

    @GuardedBy("Glide.class")
    private static volatile Glide glide;
    private static volatile boolean isInitializing;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b arrayPool;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d bitmapPool;

    @Nullable
    @GuardedBy("this")
    private if1.b bitmapPreFiller;
    private final com.bumptech.glide.manager.c connectivityMonitorFactory;
    private final a defaultRequestOptionsFactory;
    private final Engine engine;
    private final e glideContext;
    private final gf1.i memoryCache;
    private final n requestManagerRetriever;

    @GuardedBy("managers")
    private final List<j> managers = new ArrayList();
    private MemoryCategory memoryCategory = MemoryCategory.NORMAL;

    public interface a {
        @NonNull
        com.bumptech.glide.request.g build();
    }

    public Glide(@NonNull Context context, @NonNull Engine engine, @NonNull gf1.i iVar, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.d dVar, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar, @NonNull n nVar, @NonNull com.bumptech.glide.manager.c cVar, int i, @NonNull a aVar, @NonNull Map<Class<?>, k<?, ?>> map, @NonNull List<com.bumptech.glide.request.f<Object>> list, @NonNull List<pf1.b> list2, @Nullable pf1.a aVar2, @NonNull f fVar) {
        this.engine = engine;
        this.bitmapPool = dVar;
        this.arrayPool = bVar;
        this.memoryCache = iVar;
        this.requestManagerRetriever = nVar;
        this.connectivityMonitorFactory = cVar;
        this.defaultRequestOptionsFactory = aVar;
        this.glideContext = new e(context, bVar, new g(this, list2, aVar2), new rf1.h(), aVar, map, list, engine, fVar, i);
    }

    @GuardedBy("Glide.class")
    @VisibleForTesting
    public static void checkAndInitializeGlide(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (isInitializing) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        isInitializing = true;
        try {
            initializeGlide(context, generatedAppGlideModule);
        } finally {
            isInitializing = false;
        }
    }

    @VisibleForTesting
    public static void enableHardwareBitmaps() {
        z zVarA = z.a();
        zVarA.getClass();
        m.a();
        zVarA.d.set(true);
    }

    @NonNull
    public static Glide get(@NonNull Context context) {
        if (glide == null) {
            GeneratedAppGlideModule annotationGeneratedGlideModules = getAnnotationGeneratedGlideModules(context.getApplicationContext());
            synchronized (Glide.class) {
                try {
                    if (glide == null) {
                        checkAndInitializeGlide(context, annotationGeneratedGlideModules);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return glide;
    }

    @Nullable
    private static GeneratedAppGlideModule getAnnotationGeneratedGlideModules(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            throwIncorrectGlideModule(e);
            return null;
        } catch (InstantiationException e2) {
            throwIncorrectGlideModule(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            throwIncorrectGlideModule(e3);
            return null;
        } catch (InvocationTargetException e4) {
            throwIncorrectGlideModule(e4);
            return null;
        }
    }

    @Nullable
    public static File getPhotoCacheDir(@NonNull Context context) {
        return getPhotoCacheDir(context, DEFAULT_DISK_CACHE_DIR);
    }

    @NonNull
    private static n getRetriever(@Nullable Context context) {
        l.c(context, DESTROYED_ACTIVITY_WARNING);
        return get(context).getRequestManagerRetriever();
    }

    @VisibleForTesting
    @Deprecated
    public static synchronized void init(Glide glide2) {
        try {
            if (glide != null) {
                tearDown();
            }
            glide = glide2;
        } catch (Throwable th) {
            throw th;
        }
    }

    @GuardedBy("Glide.class")
    private static void initializeGlide(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        initializeGlide(context, new c(), generatedAppGlideModule);
    }

    @VisibleForTesting
    public static synchronized boolean isInitialized() {
        return glide != null;
    }

    @VisibleForTesting
    public static void tearDown() {
        synchronized (Glide.class) {
            try {
                if (glide != null) {
                    glide.getContext().getApplicationContext().unregisterComponentCallbacks(glide);
                    glide.engine.shutdown();
                }
                glide = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void throwIncorrectGlideModule(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static j with(@NonNull Context context) {
        return getRetriever(context).c(context);
    }

    public void clearDiskCache() {
        char[] cArr = m.a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        this.engine.clearDiskCache();
    }

    public void clearMemory() {
        m.a();
        this.memoryCache.clearMemory();
        this.bitmapPool.clearMemory();
        this.arrayPool.clearMemory();
    }

    @NonNull
    public com.bumptech.glide.load.engine.bitmap_recycle.b getArrayPool() {
        return this.arrayPool;
    }

    @NonNull
    public com.bumptech.glide.load.engine.bitmap_recycle.d getBitmapPool() {
        return this.bitmapPool;
    }

    public com.bumptech.glide.manager.c getConnectivityMonitorFactory() {
        return this.connectivityMonitorFactory;
    }

    @NonNull
    public Context getContext() {
        return this.glideContext.getBaseContext();
    }

    @NonNull
    public e getGlideContext() {
        return this.glideContext;
    }

    @NonNull
    public Registry getRegistry() {
        return this.glideContext.a();
    }

    @NonNull
    public n getRequestManagerRetriever() {
        return this.requestManagerRetriever;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        clearMemory();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        trimMemory(i);
    }

    public synchronized void preFillBitmapPool(@NonNull if1.d.a... aVarArr) {
        try {
            if (this.bitmapPreFiller == null) {
                this.bitmapPreFiller = new if1.b(this.memoryCache, this.bitmapPool, (DecodeFormat) this.defaultRequestOptionsFactory.build().n.b(u.f));
            }
            this.bitmapPreFiller.a(aVarArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void registerRequestManager(j jVar) {
        synchronized (this.managers) {
            try {
                if (this.managers.contains(jVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.managers.add(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean removeFromManagers(@NonNull rf1.j<?> jVar) {
        synchronized (this.managers) {
            try {
                Iterator<j> it = this.managers.iterator();
                while (it.hasNext()) {
                    if (it.next().w(jVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public MemoryCategory setMemoryCategory(@NonNull MemoryCategory memoryCategory) {
        m.a();
        this.memoryCache.setSizeMultiplier(memoryCategory.getMultiplier());
        this.bitmapPool.setSizeMultiplier(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.memoryCategory;
        this.memoryCategory = memoryCategory;
        return memoryCategory2;
    }

    public void trimMemory(int i) {
        m.a();
        synchronized (this.managers) {
            try {
                Iterator<j> it = this.managers.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.memoryCache.a(i);
        this.bitmapPool.a(i);
        this.arrayPool.a(i);
    }

    public void unregisterRequestManager(j jVar) {
        synchronized (this.managers) {
            try {
                if (!this.managers.contains(jVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.managers.remove(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static File getPhotoCacheDir(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    @GuardedBy("Glide.class")
    private static void initializeGlide(@NonNull Context context, @NonNull c cVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.c();
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(pf1.d.a(str));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                pf1.b bVar = (pf1.b) it.next();
                if (setD.contains(bVar.getClass())) {
                    if (Log.isLoggable(TAG, 3)) {
                        bVar.toString();
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable(TAG, 3)) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((pf1.b) it2.next()).getClass().toString();
            }
        }
        cVar.n = generatedAppGlideModule != null ? generatedAppGlideModule.e() : null;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((pf1.b) it3.next()).a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, cVar);
        }
        if (cVar.g == null) {
            int i = hf1.a.c;
            hf1.a.ThreadFactoryC0077a threadFactoryC0077a = new hf1.a.ThreadFactoryC0077a();
            int iF = hf1.a.f();
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Name must be non-null and non-empty, but given: ", "source"));
            }
            cVar.g = new hf1.a(new ThreadPoolExecutor(iF, iF, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new hf1.a.b(threadFactoryC0077a, "source", false)));
        }
        if (cVar.h == null) {
            int i2 = hf1.a.c;
            hf1.a.ThreadFactoryC0077a threadFactoryC0077a2 = new hf1.a.ThreadFactoryC0077a();
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Name must be non-null and non-empty, but given: ", "disk-cache"));
            }
            cVar.h = new hf1.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new hf1.a.b(threadFactoryC0077a2, "disk-cache", true)));
        }
        if (cVar.o == null) {
            int i3 = hf1.a.f() >= 4 ? 2 : 1;
            hf1.a.ThreadFactoryC0077a threadFactoryC0077a3 = new hf1.a.ThreadFactoryC0077a();
            if (TextUtils.isEmpty(AKPopConfig.TAK_ABILITY_SHOW_POP_ANIMATION)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            cVar.o = new hf1.a(new ThreadPoolExecutor(i3, i3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new hf1.a.b(threadFactoryC0077a3, AKPopConfig.TAK_ABILITY_SHOW_POP_ANIMATION, true)));
        }
        if (cVar.j == null) {
            cVar.j = new gf1.j(new gf1.j.a(applicationContext));
        }
        if (cVar.k == null) {
            cVar.k = new com.bumptech.glide.manager.e();
        }
        if (cVar.d == null) {
            int i4 = cVar.j.a;
            if (i4 > 0) {
                cVar.d = new com.bumptech.glide.load.engine.bitmap_recycle.k(i4);
            } else {
                cVar.d = new com.bumptech.glide.load.engine.bitmap_recycle.e();
            }
        }
        if (cVar.e == null) {
            cVar.e = new com.bumptech.glide.load.engine.bitmap_recycle.i(cVar.j.c);
        }
        if (cVar.f == null) {
            cVar.f = new gf1.h(cVar.j.b);
        }
        if (cVar.i == null) {
            cVar.i = new gf1.g(new gf1.f(applicationContext));
        }
        if (cVar.c == null) {
            cVar.c = new Engine(cVar.f, cVar.i, cVar.h, cVar.g, new hf1.a(new ThreadPoolExecutor(0, NetworkUtil.UNAVAILABLE, hf1.a.b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new hf1.a.b(new hf1.a.ThreadFactoryC0077a(), "source-unlimited", false))), cVar.o, cVar.p);
        }
        List<com.bumptech.glide.request.f<Object>> list2 = cVar.q;
        if (list2 == null) {
            cVar.q = Collections.EMPTY_LIST;
        } else {
            cVar.q = Collections.unmodifiableList(list2);
        }
        f.a aVar = cVar.b;
        aVar.getClass();
        Glide glide2 = new Glide(applicationContext, cVar.c, cVar.f, cVar.d, cVar.e, new n(cVar.n), cVar.k, cVar.l, cVar.m, cVar.a, cVar.q, arrayList, generatedAppGlideModule, new f(aVar));
        applicationContext.registerComponentCallbacks(glide2);
        glide = glide2;
    }

    @NonNull
    @Deprecated
    public static j with(@NonNull Activity activity) {
        return with(activity.getApplicationContext());
    }

    @NonNull
    public static j with(@NonNull FragmentActivity fragmentActivity) {
        return getRetriever(fragmentActivity).e(fragmentActivity);
    }

    @NonNull
    public static j with(@NonNull Fragment fragment) {
        return getRetriever(fragment.getContext()).d(fragment);
    }

    @VisibleForTesting
    public static void init(@NonNull Context context, @NonNull c cVar) {
        GeneratedAppGlideModule annotationGeneratedGlideModules = getAnnotationGeneratedGlideModules(context);
        synchronized (Glide.class) {
            try {
                if (glide != null) {
                    tearDown();
                }
                initializeGlide(context, cVar, annotationGeneratedGlideModules);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    @Deprecated
    public static j with(@NonNull android.app.Fragment fragment) {
        Activity activity = fragment.getActivity();
        l.c(activity, DESTROYED_ACTIVITY_WARNING);
        return with(activity.getApplicationContext());
    }

    @NonNull
    public static j with(@NonNull View view) {
        n retriever = getRetriever(view.getContext());
        retriever.getClass();
        char[] cArr = m.a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return retriever.c(view.getContext().getApplicationContext());
        }
        l.c(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityA = n.a(view.getContext());
        if (activityA == null) {
            return retriever.c(view.getContext().getApplicationContext());
        }
        if (activityA instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityA;
            androidx.collection.a<View, Fragment> aVar = retriever.c;
            aVar.clear();
            n.b(fragmentActivity.getSupportFragmentManager().c.f(), aVar);
            View viewFindViewById = fragmentActivity.findViewById(R.id.content);
            Fragment fragment = null;
            while (!view.equals(viewFindViewById) && (fragment = (Fragment) aVar.get(view)) == null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            aVar.clear();
            return fragment != null ? retriever.d(fragment) : retriever.e(fragmentActivity);
        }
        return retriever.c(view.getContext().getApplicationContext());
    }
}
