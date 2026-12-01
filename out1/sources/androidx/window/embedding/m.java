package androidx.window.embedding;

import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.core.PredicateAdapter;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.SplitInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class m implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static volatile m f3697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ReentrantLock f3698e = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("globalLock")
    @VisibleForTesting
    @Nullable
    public final j f3699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<c> f3700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArraySet<l> f3701c;

    public static final class a {
        public static j a() {
            ClassLoader classLoader;
            try {
                Integer numB = j.a.b();
                if (numB != null && numB.intValue() >= 1 && j.a.c() && (classLoader = g.class.getClassLoader()) != null) {
                    return new j(j.a.a(), new f(new PredicateAdapter(classLoader)), new ConsumerAdapter(classLoader));
                }
                return null;
            } catch (Throwable th2) {
                th2.toString();
                return null;
            }
        }
    }

    public final class b implements k {
        public b() {
        }

        @Override // androidx.window.embedding.k
        public final void a(@NotNull ArrayList arrayList) {
            for (c cVar : m.this.f3700b) {
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    p pVar = (p) it.next();
                    pVar.getClass();
                    kotlin.jvm.internal.i.f((Object) null, "activity");
                    androidx.window.embedding.c cVar2 = pVar.f3707a;
                    kotlin.jvm.internal.i.f((Object) null, "activity");
                    cVar2.f3691a.contains(null);
                    throw null;
                }
                if (!arrayList2.equals(cVar.f3703a)) {
                    cVar.f3703a = arrayList2;
                    throw null;
                }
            }
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public ArrayList f3703a;
    }

    @VisibleForTesting
    public m(@Nullable final j jVar) throws IllegalAccessException, InvocationTargetException {
        this.f3699a = jVar;
        final b bVar = new b();
        this.f3700b = new CopyOnWriteArrayList<>();
        if (jVar != null) {
            ActivityEmbeddingComponent activityEmbeddingComponent = jVar.f3694a;
            kotlin.reflect.d orCreateKotlinClass = kotlin.jvm.internal.l.a.getOrCreateKotlinClass(List.class);
            kv1.l<List<?>, kotlin.l> lVar = new kv1.l<List<?>, kotlin.l>() { // from class: androidx.window.embedding.EmbeddingCompat$setEmbeddingCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List<?>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull List<?> list) {
                    kotlin.jvm.internal.i.f(list, "values");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof SplitInfo) {
                            arrayList.add(obj);
                        }
                    }
                    k kVar = bVar;
                    f fVar = jVar.f3695b;
                    kVar.a(f.b(arrayList));
                }
            };
            ConsumerAdapter consumerAdapter = jVar.f3696c;
            kotlin.jvm.internal.i.f(orCreateKotlinClass, "clazz");
            activityEmbeddingComponent.getClass().getMethod("setSplitInfoCallback", consumerAdapter.b()).invoke(activityEmbeddingComponent, consumerAdapter.a(orCreateKotlinClass, lVar));
        }
        this.f3701c = new CopyOnWriteArraySet<>();
    }
}
