package androidx.p002lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nViewModelProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e1 f2982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f2983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i2.a f2984c;

    public static class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public static a f2985c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final Application f2986b;

        public a(Application application) {
            this.f2986b = application;
        }

        @Override // androidx.lifecycle.z0.c, androidx.lifecycle.z0.b
        @NotNull
        public final v0 a(@NotNull Class cls, @NotNull i2.c cVar) {
            i.f(cls, "modelClass");
            if (this.f2986b != null) {
                return b(cls);
            }
            Application application = (Application) cVar.f13861a.get(y0.f2971a);
            if (application != null) {
                return c(application, cls);
            }
            if (androidx.p002lifecycle.a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.b(cls);
        }

        @Override // androidx.lifecycle.z0.c, androidx.lifecycle.z0.b
        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            i.f(cls, "modelClass");
            Application application = this.f2986b;
            if (application != null) {
                return (T) c(application, cls);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public final v0 c(Application application, Class cls) {
            if (!androidx.p002lifecycle.a.class.isAssignableFrom(cls)) {
                return super.b(cls);
            }
            try {
                v0 v0Var = (v0) cls.getConstructor(Application.class).newInstance(application);
                i.e(v0Var, "{\n                try {\n…          }\n            }");
                return v0Var;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e13);
            }
        }
    }

    public interface b {
        @NotNull
        v0 a(@NotNull Class cls, @NotNull i2.c cVar);

        @NotNull
        <T extends v0> T b(@NotNull Class<T> cls);
    }

    public static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public static c f2987a;

        @Override // androidx.lifecycle.z0.b
        public /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @Override // androidx.lifecycle.z0.b
        @NotNull
        public <T extends v0> T b(@NotNull Class<T> cls) throws InvocationTargetException {
            i.f(cls, "modelClass");
            try {
                T tNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                i.e(tNewInstance, "{\n                modelC…wInstance()\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException(r0.a(cls, "Cannot create an instance of "), e12);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class d {
        public void c(@NotNull v0 v0Var) {
        }
    }

    @JvmOverloads
    public z0(@NotNull e1 e1Var, @NotNull b bVar, @NotNull i2.a aVar) {
        i.f(e1Var, "store");
        i.f(bVar, "factory");
        i.f(aVar, "defaultCreationExtras");
        this.f2982a = e1Var;
        this.f2983b = bVar;
        this.f2984c = aVar;
    }

    @MainThread
    @NotNull
    public final <T extends v0> T a(@NotNull Class<T> cls) {
        i.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) b(cls, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @MainThread
    @NotNull
    public final v0 b(@NotNull Class cls, @NotNull String str) {
        v0 v0VarB;
        i.f(str, "key");
        i.f(cls, "modelClass");
        e1 e1Var = this.f2982a;
        e1Var.getClass();
        LinkedHashMap linkedHashMap = e1Var.f2899a;
        v0 v0Var = (v0) linkedHashMap.get(str);
        boolean zIsInstance = cls.isInstance(v0Var);
        b bVar = this.f2983b;
        if (zIsInstance) {
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar != null) {
                i.c(v0Var);
                dVar.c(v0Var);
            }
            i.d(v0Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return v0Var;
        }
        i2.c cVar = new i2.c(this.f2984c);
        cVar.f13861a.put(b1.f2889a, str);
        try {
            v0VarB = bVar.a(cls, cVar);
        } catch (AbstractMethodError unused) {
            v0VarB = bVar.b(cls);
        }
        i.f(v0VarB, "viewModel");
        v0 v0Var2 = (v0) linkedHashMap.put(str, v0VarB);
        if (v0Var2 != null) {
            v0Var2.onCleared();
        }
        return v0VarB;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@NotNull e1 e1Var, @NotNull b bVar) {
        this(e1Var, bVar, i2.a.C0134a.f13862b);
        i.f(e1Var, "store");
        i.f(bVar, "factory");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z0(@NotNull f1 f1Var) {
        b defaultViewModelProviderFactory;
        i.f(f1Var, "owner");
        e1 viewModelStore = f1Var.getViewModelStore();
        if (f1Var instanceof o) {
            defaultViewModelProviderFactory = ((o) f1Var).getDefaultViewModelProviderFactory();
        } else {
            if (c.f2987a == null) {
                c.f2987a = new c();
            }
            defaultViewModelProviderFactory = c.f2987a;
            i.c(defaultViewModelProviderFactory);
        }
        this(viewModelStore, defaultViewModelProviderFactory, c1.a(f1Var));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z0(@NotNull f1 f1Var, @NotNull b bVar) {
        this(f1Var.getViewModelStore(), bVar, c1.a(f1Var));
        i.f(f1Var, "owner");
    }
}
