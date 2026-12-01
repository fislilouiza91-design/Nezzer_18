package androidx.p001activity.result;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import e1.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f687a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f688b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f689c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f690d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<String> f691e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient HashMap f692f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f693g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f694h = new Bundle();

    public static class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.p001activity.result.a<O> f695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e1.a<?, O> f696b;

        public a(e1.a aVar, androidx.p001activity.result.a aVar2) {
            this.f695a = aVar2;
            this.f696b = aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<v> f698b = new ArrayList<>();

        public b(@NonNull Lifecycle lifecycle) {
            this.f697a = lifecycle;
        }
    }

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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v4 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @androidx.annotation.MainThread
    public final boolean a(int r4, int r5, @androidx.annotation.Nullable android.content.Intent r6) {
        /*
            r3 = this;
            java.util.HashMap r0 = r3.f688b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L10
            r4 = 0
            return r4
        L10:
            java.util.HashMap r0 = r3.f692f
            java.lang.Object r0 = r0.get(r4)
            androidx.activity.result.g$a r0 = (androidx.activity.result.g.a) r0
            if (r0 == 0) goto L35
            androidx.activity.result.a<O> r1 = r0.f695a
            if (r1 == 0) goto L35
            java.util.ArrayList<java.lang.String> r2 = r3.f691e
            boolean r2 = r2.contains(r4)
            if (r2 == 0) goto L35
            e1.a<?, O> r0 = r0.f696b
            java.lang.Object r5 = r0.c(r5, r6)
            r1.c(r5)
            java.util.ArrayList<java.lang.String> r5 = r3.f691e
            r5.remove(r4)
            goto L44
        L35:
            java.util.HashMap r0 = r3.f693g
            r0.remove(r4)
            androidx.activity.result.ActivityResult r0 = new androidx.activity.result.ActivityResult
            r0.<init>(r5, r6)
            android.os.Bundle r5 = r3.f694h
            r5.putParcelable(r4, r0)
        L44:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.p001activity.result.g.a(int, int, android.content.Intent):boolean");
    }

    @MainThread
    public abstract void b(int i10, @NonNull e1.a aVar, @SuppressLint({"UnknownNullness"}) Object obj);

    @NonNull
    public final e c(@NonNull final String str, @NonNull x xVar, @NonNull final e1.a aVar, @NonNull final androidx.p001activity.result.a aVar2) {
        Lifecycle lifecycle = xVar.getLifecycle();
        if (lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + xVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.f690d;
        b bVar = (b) map.get(str);
        if (bVar == null) {
            bVar = new b(lifecycle);
        }
        v vVar = new v() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.p002lifecycle.v
            public final void r(@NonNull x xVar2, @NonNull Lifecycle.Event event) {
                boolean zEquals = Lifecycle.Event.ON_START.equals(event);
                String str2 = str;
                g gVar = this.f680d;
                if (!zEquals) {
                    if (Lifecycle.Event.ON_STOP.equals(event)) {
                        gVar.f692f.remove(str2);
                        return;
                    } else {
                        if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                            gVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = gVar.f692f;
                a aVar3 = aVar2;
                a aVar4 = aVar;
                map2.put(str2, new g.a(aVar4, aVar3));
                HashMap map3 = gVar.f693g;
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    aVar3.c(obj);
                }
                Bundle bundle = gVar.f694h;
                ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str2);
                if (activityResult != null) {
                    bundle.remove(str2);
                    aVar3.c(aVar4.c(activityResult.getResultCode(), activityResult.getData()));
                }
            }
        };
        bVar.f697a.a(vVar);
        bVar.f698b.add(vVar);
        map.put(str, bVar);
        return new e(this, str, aVar);
    }

    @NonNull
    public final f d(@NonNull String str, @NonNull e1.a aVar, @NonNull androidx.p001activity.result.a aVar2) {
        e(str);
        this.f692f.put(str, new a(aVar, aVar2));
        HashMap map = this.f693g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            aVar2.c(obj);
        }
        Bundle bundle = this.f694h;
        ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str);
        if (activityResult != null) {
            bundle.remove(str);
            aVar2.c(aVar.c(activityResult.getResultCode(), activityResult.getData()));
        }
        return new f(this, str, aVar);
    }

    public final void e(String str) {
        HashMap map = this.f689c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.f687a.nextInt(2147418112);
        while (true) {
            int i10 = iNextInt + 65536;
            HashMap map2 = this.f688b;
            if (!map2.containsKey(Integer.valueOf(i10))) {
                map2.put(Integer.valueOf(i10), str);
                map.put(str, Integer.valueOf(i10));
                return;
            }
            iNextInt = this.f687a.nextInt(2147418112);
        }
    }

    @MainThread
    public final void f(@NonNull String str) {
        Integer num;
        if (!this.f691e.contains(str) && (num = (Integer) this.f689c.remove(str)) != null) {
            this.f688b.remove(num);
        }
        this.f692f.remove(str);
        HashMap map = this.f693g;
        if (map.containsKey(str)) {
            Objects.toString(map.get(str));
            map.remove(str);
        }
        Bundle bundle = this.f694h;
        if (bundle.containsKey(str)) {
            Objects.toString(bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap map2 = this.f690d;
        b bVar = (b) map2.get(str);
        if (bVar != null) {
            ArrayList<v> arrayList = bVar.f698b;
            Iterator<v> it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f697a.c(it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
