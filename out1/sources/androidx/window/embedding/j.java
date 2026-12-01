package androidx.window.embedding;

import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import java.lang.reflect.Proxy;
import java.util.concurrent.CopyOnWriteArraySet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@ExperimentalWindowApi
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ActivityEmbeddingComponent f3694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f3695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ConsumerAdapter f3696c;

    public static final class a {
        @NotNull
        public static ActivityEmbeddingComponent a() {
            if (!c()) {
                Object objNewProxyInstance = Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new i());
                if (objNewProxyInstance != null) {
                    return (ActivityEmbeddingComponent) objNewProxyInstance;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.window.extensions.embedding.ActivityEmbeddingComponent");
            }
            ActivityEmbeddingComponent activityEmbeddingComponent = WindowExtensionsProvider.getWindowExtensions().getActivityEmbeddingComponent();
            if (activityEmbeddingComponent != null) {
                return activityEmbeddingComponent;
            }
            Object objNewProxyInstance2 = Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new h());
            if (objNewProxyInstance2 != null) {
                return (ActivityEmbeddingComponent) objNewProxyInstance2;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        }

        @Nullable
        public static Integer b() {
            try {
                return Integer.valueOf(WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel());
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }

        public static boolean c() {
            try {
                return WindowExtensionsProvider.getWindowExtensions().getActivityEmbeddingComponent() != null;
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return false;
            }
        }
    }

    public j(@NotNull ActivityEmbeddingComponent activityEmbeddingComponent, @NotNull f fVar, @NotNull ConsumerAdapter consumerAdapter) {
        this.f3694a = activityEmbeddingComponent;
        this.f3695b = fVar;
        this.f3696c = consumerAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(@NotNull MainActivity mainActivity) {
        return this.f3694a.isActivityEmbedded(mainActivity);
    }

    public final void b(@NotNull CopyOnWriteArraySet copyOnWriteArraySet) throws NoSuchMethodException, ClassNotFoundException {
        kotlin.jvm.internal.i.f(copyOnWriteArraySet, "rules");
        this.f3694a.setEmbeddingRules(this.f3695b.c(copyOnWriteArraySet));
    }
}
