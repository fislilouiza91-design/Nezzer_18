package j2;

import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.i;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.a1;
import androidx.p002lifecycle.e1;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.x;
import androidx.p002lifecycle.z0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends j2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Object f14153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final c f14154b;

    public static class a<D> extends C0250e0<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f14155l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NonNull
        public final k2.c<D> f14156m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Object f14157n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public C0143b<D> f14158o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public k2.c<D> f14159p;

        public a(int i10, @NonNull k2.c cVar, @Nullable k2.c cVar2) {
            this.f14155l = i10;
            this.f14156m = cVar;
            this.f14159p = cVar2;
            if (cVar.f14316b != null) {
                throw new IllegalStateException("There is already a listener registered");
            }
            cVar.f14316b = this;
            cVar.f14315a = i10;
        }

        @Override // androidx.p002lifecycle.LiveData
        public final void h() {
            k2.c<D> cVar = this.f14156m;
            cVar.f14318d = true;
            cVar.f14320f = false;
            cVar.f14319e = false;
            cVar.g();
        }

        @Override // androidx.p002lifecycle.LiveData
        public final void i() {
            k2.c<D> cVar = this.f14156m;
            cVar.f14318d = false;
            cVar.h();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p002lifecycle.LiveData
        public final void k(@NonNull f0<? super D> f0Var) {
            super.k(f0Var);
            this.f14157n = null;
            this.f14158o = null;
        }

        @Override // androidx.p002lifecycle.LiveData
        public final void m(D d10) {
            super.m(d10);
            k2.c<D> cVar = this.f14159p;
            if (cVar != null) {
                cVar.f();
                cVar.f14320f = true;
                cVar.f14318d = false;
                cVar.f14319e = false;
                cVar.f14321g = false;
                cVar.f14322h = false;
                this.f14159p = null;
            }
        }

        @MainThread
        public final k2.c<D> n(boolean z10) {
            k2.c<D> cVar = this.f14156m;
            cVar.c();
            cVar.f14319e = true;
            C0143b<D> c0143b = this.f14158o;
            if (c0143b != null) {
                k(c0143b);
                if (z10 && c0143b.f14162c) {
                    c0143b.f14161b.a(c0143b.f14160a);
                }
            }
            a<D> aVar = cVar.f14316b;
            if (aVar == null) {
                throw new IllegalStateException("No listener register");
            }
            if (aVar != this) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            cVar.f14316b = null;
            if ((c0143b == null || c0143b.f14162c) && !z10) {
                return cVar;
            }
            cVar.f();
            cVar.f14320f = true;
            cVar.f14318d = false;
            cVar.f14319e = false;
            cVar.f14321g = false;
            cVar.f14322h = false;
            return this.f14159p;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.x, java.lang.Object] */
        public final void o() {
            ?? r1 = this.f14157n;
            C0143b<D> c0143b = this.f14158o;
            if (r1 == 0 || c0143b == null) {
                return;
            }
            super.k(c0143b);
            f(r1, c0143b);
        }

        @NonNull
        public final String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(64, "LoaderInfo{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" #");
            sbA.append(this.f14155l);
            sbA.append(" : ");
            Class<?> cls = this.f14156m.getClass();
            sbA.append(cls.getSimpleName());
            sbA.append("{");
            sbA.append(Integer.toHexString(System.identityHashCode(cls)));
            sbA.append("}}");
            return sbA.toString();
        }
    }

    /* JADX INFO: renamed from: j2.b$b, reason: collision with other inner class name */
    public static class C0143b<D> implements f0<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final k2.c<D> f14160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final j2.a.InterfaceC0142a<D> f14161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14162c = false;

        public C0143b(@NonNull k2.c<D> cVar, @NonNull j2.a.InterfaceC0142a<D> interfaceC0142a) {
            this.f14160a = cVar;
            this.f14161b = interfaceC0142a;
        }

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(@Nullable D d10) {
            this.f14162c = true;
            this.f14161b.b(this.f14160a, d10);
        }

        @NonNull
        public final String toString() {
            return this.f14161b.toString();
        }
    }

    public static class c extends v0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f14163c = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i<a> f14164a = new i<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14165b = false;

        public static class a implements z0.b {
            @Override // androidx.lifecycle.z0.b
            public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
                return a1.a(this, cls, cVar);
            }

            @Override // androidx.lifecycle.z0.b
            @NonNull
            public final <T extends v0> T b(@NonNull Class<T> cls) {
                return new c();
            }
        }

        @Override // androidx.p002lifecycle.v0
        public final void onCleared() {
            super.onCleared();
            i<a> iVar = this.f14164a;
            int iJ = iVar.j();
            for (int i10 = 0; i10 < iJ; i10++) {
                iVar.k(i10).n(true);
            }
            iVar.b();
        }
    }

    public b(@NonNull x xVar, @NonNull e1 e1Var) {
        this.f14153a = xVar;
        this.f14154b = (c) new z0(e1Var, c.f14163c).a(c.class);
    }

    @Override // j2.a
    @MainThread
    public final void a(int i10) {
        c cVar = this.f14154b;
        if (cVar.f14165b) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        a aVar = (a) cVar.f14164a.e(i10, null);
        if (aVar != null) {
            aVar.n(true);
            cVar.f14164a.i(i10);
        }
    }

    @Override // j2.a
    @Nullable
    public final k2.c c() {
        c cVar = this.f14154b;
        if (cVar.f14165b) {
            throw new IllegalStateException("Called while creating a loader");
        }
        a aVar = (a) cVar.f14164a.e(0, null);
        if (aVar != null) {
            return aVar.f14156m;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.lifecycle.x, java.lang.Object] */
    @Override // j2.a
    @NonNull
    @MainThread
    public final k2.c d(int i10, @NonNull j2.a.InterfaceC0142a interfaceC0142a) {
        c cVar = this.f14154b;
        if (cVar.f14165b) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVar = (a) cVar.f14164a.e(i10, null);
        if (aVar == 0) {
            return f(i10, interfaceC0142a, null);
        }
        ?? r6 = this.f14153a;
        k2.c<D> cVar2 = aVar.f14156m;
        C0143b<D> c0143b = new C0143b<>(cVar2, interfaceC0142a);
        aVar.f(r6, c0143b);
        Object obj = aVar.f14158o;
        if (obj != null) {
            aVar.k(obj);
        }
        aVar.f14157n = r6;
        aVar.f14158o = c0143b;
        return cVar2;
    }

    @Override // j2.a
    @NonNull
    @MainThread
    public final k2.c e(int i10, @NonNull j2.a.InterfaceC0142a interfaceC0142a) {
        c cVar = this.f14154b;
        if (cVar.f14165b) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        a aVar = (a) cVar.f14164a.e(i10, null);
        return f(i10, interfaceC0142a, aVar != null ? aVar.n(false) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.lifecycle.x, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    @MainThread
    public final k2.c f(int i10, @NonNull j2.a.InterfaceC0142a interfaceC0142a, @Nullable k2.c cVar) {
        c cVar2 = this.f14154b;
        try {
            cVar2.f14165b = true;
            k2.c cVarC = interfaceC0142a.c(i10);
            if (cVarC == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (cVarC.getClass().isMemberClass() && !Modifier.isStatic(cVarC.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + cVarC);
            }
            a aVar = new a(i10, cVarC, cVar);
            cVar2.f14164a.g(i10, aVar);
            cVar2.f14165b = false;
            ?? r6 = this.f14153a;
            k2.c<D> cVar3 = aVar.f14156m;
            C0143b<D> c0143b = new C0143b<>(cVar3, interfaceC0142a);
            aVar.f(r6, c0143b);
            Object obj = aVar.f14158o;
            if (obj != null) {
                aVar.k(obj);
            }
            aVar.f14157n = r6;
            aVar.f14158o = c0143b;
            return cVar3;
        } catch (Throwable th2) {
            cVar2.f14165b = false;
            throw th2;
        }
    }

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
    @Deprecated
    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        i<a> iVar = this.f14154b.f14164a;
        if (iVar.j() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i10 = 0; i10 < iVar.j(); i10++) {
                a aVarK = iVar.k(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(iVar.f(i10));
                printWriter.print(": ");
                printWriter.println(aVarK.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(aVarK.f14155l);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                k2.c<D> cVar = aVarK.f14156m;
                printWriter.println(cVar);
                cVar.b(str2 + "  ", fileDescriptor, printWriter, strArr);
                if (aVarK.f14158o != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(aVarK.f14158o);
                    C0143b<D> c0143b = aVarK.f14158o;
                    c0143b.getClass();
                    printWriter.print(str2 + "  ");
                    printWriter.print("mDeliveredData=");
                    printWriter.println(c0143b.f14162c);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                D d10 = aVarK.d();
                StringBuilder sb2 = new StringBuilder(64);
                if (d10 == 0) {
                    sb2.append("null");
                } else {
                    Class<?> cls = d10.getClass();
                    sb2.append(cls.getSimpleName());
                    sb2.append("{");
                    sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb2.append("}");
                }
                printWriter.println(sb2.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(aVarK.e());
            }
        }
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "LoaderManager{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        sbA.append(" in ");
        Class<?> cls = this.f14153a.getClass();
        sbA.append(cls.getSimpleName());
        sbA.append("{");
        sbA.append(Integer.toHexString(System.identityHashCode(cls)));
        sbA.append("}}");
        return sbA.toString();
    }
}
