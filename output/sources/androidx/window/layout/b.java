package androidx.window.layout;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f4247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConsumerAdapter f4248b;

    public b(@NotNull ClassLoader classLoader, @NotNull ConsumerAdapter consumerAdapter) {
        this.f4247a = classLoader;
        this.f4248b = consumerAdapter;
    }

    public static final boolean a(b bVar, Method method) {
        bVar.getClass();
        return Modifier.isPublic(method.getModifiers());
    }

    public static boolean c(kv1.a aVar) {
        try {
            return ((Boolean) aVar.invoke()).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    @Nullable
    public final WindowLayoutComponent b() {
        if (!c(new kv1.a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f4247a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                i.e(clsLoadClass, "loader.loadClass(\"androi…indowExtensionsProvider\")");
                boolean z12 = false;
                Method getWindowExtensionsMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", new Class[0]);
                Class<?> clsLoadClass2 = this.this$0.f4247a.loadClass("androidx.window.extensions.WindowExtensions");
                i.e(clsLoadClass2, "loader.loadClass(\"androi…nsions.WindowExtensions\")");
                b bVar = this.this$0;
                i.e(getWindowExtensionsMethod, "getWindowExtensionsMethod");
                bVar.getClass();
                if (getWindowExtensionsMethod.getReturnType().equals(clsLoadClass2) && b.a(this.this$0, getWindowExtensionsMethod)) {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            }
        }) || !c(new kv1.a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f4247a.loadClass("androidx.window.extensions.WindowExtensions");
                i.e(clsLoadClass, "loader.loadClass(\"androi…nsions.WindowExtensions\")");
                boolean z12 = false;
                Method getWindowLayoutComponentMethod = clsLoadClass.getMethod("getWindowLayoutComponent", new Class[0]);
                Class<?> clsLoadClass2 = this.this$0.f4247a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.e(clsLoadClass2, "loader.loadClass(\"androi…t.WindowLayoutComponent\")");
                b bVar = this.this$0;
                i.e(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                if (b.a(bVar, getWindowLayoutComponentMethod)) {
                    this.this$0.getClass();
                    if (getWindowLayoutComponentMethod.getReturnType().equals(clsLoadClass2)) {
                        z12 = true;
                    }
                }
                return Boolean.valueOf(z12);
            }
        }) || !c(new kv1.a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Code duplicated, block: B:14:0x0056  */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsB;
                boolean z12;
                try {
                    clsB = this.this$0.f4248b.b();
                } catch (ClassNotFoundException unused) {
                    clsB = null;
                }
                if (clsB == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass = this.this$0.f4247a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.e(clsLoadClass, "loader.loadClass(\"androi…t.WindowLayoutComponent\")");
                Method addListenerMethod = clsLoadClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsB);
                Method removeListenerMethod = clsLoadClass.getMethod("removeWindowLayoutInfoListener", clsB);
                b bVar = this.this$0;
                i.e(addListenerMethod, "addListenerMethod");
                if (b.a(bVar, addListenerMethod)) {
                    b bVar2 = this.this$0;
                    i.e(removeListenerMethod, "removeListenerMethod");
                    z12 = b.a(bVar2, removeListenerMethod);
                }
                return Boolean.valueOf(z12);
            }
        }) || !c(new kv1.a<Boolean>() { // from class: androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f4247a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                i.e(clsLoadClass, "loader.loadClass(\"androi…s.layout.FoldingFeature\")");
                boolean z12 = false;
                Method getBoundsMethod = clsLoadClass.getMethod("getBounds", new Class[0]);
                Method getTypeMethod = clsLoadClass.getMethod("getType", new Class[0]);
                Method getStateMethod = clsLoadClass.getMethod("getState", new Class[0]);
                b bVar = this.this$0;
                i.e(getBoundsMethod, "getBoundsMethod");
                m mVar = l.f58004a;
                kotlin.reflect.d orCreateKotlinClass = mVar.getOrCreateKotlinClass(Rect.class);
                bVar.getClass();
                if (getBoundsMethod.getReturnType().equals(jv1.a.b(orCreateKotlinClass)) && b.a(this.this$0, getBoundsMethod)) {
                    b bVar2 = this.this$0;
                    i.e(getTypeMethod, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    kotlin.reflect.d orCreateKotlinClass2 = mVar.getOrCreateKotlinClass(cls);
                    bVar2.getClass();
                    if (getTypeMethod.getReturnType().equals(jv1.a.b(orCreateKotlinClass2)) && b.a(this.this$0, getTypeMethod)) {
                        b bVar3 = this.this$0;
                        i.e(getStateMethod, "getStateMethod");
                        kotlin.reflect.d orCreateKotlinClass3 = mVar.getOrCreateKotlinClass(cls);
                        bVar3.getClass();
                        if (getStateMethod.getReturnType().equals(jv1.a.b(orCreateKotlinClass3)) && b.a(this.this$0, getStateMethod)) {
                            z12 = true;
                        }
                    }
                }
                return Boolean.valueOf(z12);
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
