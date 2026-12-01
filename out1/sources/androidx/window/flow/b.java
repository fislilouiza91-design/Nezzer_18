package androidx.window.flow;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.reflect.d;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f3719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConsumerAdapter f3720b;

    public b(@NotNull ClassLoader classLoader, @NotNull ConsumerAdapter consumerAdapter) {
        this.f3719a = classLoader;
        this.f3720b = consumerAdapter;
    }

    public static final boolean a(b bVar, Method method) {
        bVar.getClass();
        return Modifier.isPublic(method.getModifiers());
    }

    public static boolean c(a aVar) {
        try {
            return ((Boolean) aVar.invoke()).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    @Nullable
    public final WindowLayoutComponent b() {
        if (!c(new a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m93invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f3719a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                i.e(clsLoadClass, "loader.loadClass(\"androi…indowExtensionsProvider\")");
                boolean z10 = false;
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", new Class[0]);
                Class<?> clsLoadClass2 = this.this$0.f3719a.loadClass("androidx.window.extensions.WindowExtensions");
                i.e(clsLoadClass2, "loader.loadClass(\"androi…nsions.WindowExtensions\")");
                b bVar = this.this$0;
                i.e(declaredMethod, "getWindowExtensionsMethod");
                bVar.getClass();
                if (declaredMethod.getReturnType().equals(clsLoadClass2) && b.a(this.this$0, declaredMethod)) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }) || !c(new a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m91invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f3719a.loadClass("androidx.window.extensions.WindowExtensions");
                i.e(clsLoadClass, "loader.loadClass(\"androi…nsions.WindowExtensions\")");
                boolean z10 = false;
                Method method = clsLoadClass.getMethod("getWindowLayoutComponent", new Class[0]);
                Class<?> clsLoadClass2 = this.this$0.f3719a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.e(clsLoadClass2, "loader.loadClass(\"androi…t.WindowLayoutComponent\")");
                b bVar = this.this$0;
                i.e(method, "getWindowLayoutComponentMethod");
                if (b.a(bVar, method)) {
                    this.this$0.getClass();
                    if (method.getReturnType().equals(clsLoadClass2)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            }
        }) || !c(new a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0056  */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m92invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsB;
                boolean z10;
                try {
                    clsB = this.this$0.f3720b.b();
                } catch (ClassNotFoundException unused) {
                    clsB = null;
                }
                if (clsB == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass = this.this$0.f3719a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.e(clsLoadClass, "loader.loadClass(\"androi…t.WindowLayoutComponent\")");
                Method method = clsLoadClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
                Method method2 = clsLoadClass.getMethod("removeWindowLayoutInfoListener", clsB);
                b bVar = this.this$0;
                i.e(method, "addListenerMethod");
                if (b.a(bVar, method)) {
                    b bVar2 = this.this$0;
                    i.e(method2, "removeListenerMethod");
                    z10 = b.a(bVar2, method2);
                }
                return Boolean.valueOf(z10);
            }
        }) || !c(new a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m90invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f3719a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                i.e(clsLoadClass, "loader.loadClass(\"androi…s.layout.FoldingFeature\")");
                boolean z10 = false;
                Method method = clsLoadClass.getMethod("getBounds", new Class[0]);
                Method method2 = clsLoadClass.getMethod("getType", new Class[0]);
                Method method3 = clsLoadClass.getMethod("getState", new Class[0]);
                b bVar = this.this$0;
                i.e(method, "getBoundsMethod");
                m mVar = l.a;
                d orCreateKotlinClass = mVar.getOrCreateKotlinClass(Rect.class);
                bVar.getClass();
                if (method.getReturnType().equals(jv1.a.b(orCreateKotlinClass)) && b.a(this.this$0, method)) {
                    b bVar2 = this.this$0;
                    i.e(method2, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    d orCreateKotlinClass2 = mVar.getOrCreateKotlinClass(cls);
                    bVar2.getClass();
                    if (method2.getReturnType().equals(jv1.a.b(orCreateKotlinClass2)) && b.a(this.this$0, method2)) {
                        b bVar3 = this.this$0;
                        i.e(method3, "getStateMethod");
                        d orCreateKotlinClass3 = mVar.getOrCreateKotlinClass(cls);
                        bVar3.getClass();
                        if (method3.getReturnType().equals(jv1.a.b(orCreateKotlinClass3)) && b.a(this.this$0, method3)) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
            }
        })) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
