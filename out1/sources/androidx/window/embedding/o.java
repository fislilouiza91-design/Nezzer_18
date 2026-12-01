package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static volatile o f3704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ReentrantLock f3705c = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f3706a;

    public static final class a {
        @JvmStatic
        @NotNull
        public static o a() {
            if (o.f3704b == null) {
                ReentrantLock reentrantLock = o.f3705c;
                reentrantLock.lock();
                try {
                    if (o.f3704b == null) {
                        o.f3704b = new o();
                    }
                    kotlin.l lVar = kotlin.l.a;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            o oVar = o.f3704b;
            kotlin.jvm.internal.i.c(oVar);
            return oVar;
        }
    }

    public o() {
        m mVar = m.f3697d;
        if (m.f3697d == null) {
            ReentrantLock reentrantLock = m.f3698e;
            reentrantLock.lock();
            try {
                if (m.f3697d == null) {
                    m.f3697d = new m(m.a.a());
                }
                kotlin.l lVar = kotlin.l.a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        m mVar2 = m.f3697d;
        kotlin.jvm.internal.i.c(mVar2);
        this.f3706a = mVar2;
        EmptySet emptySet = EmptySet.INSTANCE;
    }

    public final void a(@NotNull SplitRule splitRule) throws NoSuchMethodException, ClassNotFoundException {
        m mVar = this.f3706a;
        mVar.getClass();
        CopyOnWriteArraySet<l> copyOnWriteArraySet = mVar.f3701c;
        if (copyOnWriteArraySet.contains(splitRule)) {
            return;
        }
        copyOnWriteArraySet.add(splitRule);
        j jVar = mVar.f3699a;
        if (jVar != null) {
            jVar.b(copyOnWriteArraySet);
        }
    }
}
