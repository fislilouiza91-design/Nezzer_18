package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.lifecycle.r0;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import com.etao.feimagesearch.result.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class Registry {
    public final ModelLoaderRegistry a;
    public final qf1.a b;
    public final qf1.d c;
    public final qf1.e d;
    public final com.bumptech.glide.load.data.f e;
    public final of1.f f;
    public final l g;
    public final qf1.c h = new qf1.c();
    public final qf1.b i = new qf1.b();
    public final vf1.a.c j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<ModelLoader<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super(r0.a(cls, "Failed to find source encoder for data class: "));
        }
    }

    public Registry() {
        vf1.a.c cVar = new vf1.a.c(new androidx.core.util.f(20), new vf1.b(), new vf1.c());
        this.j = cVar;
        this.a = new ModelLoaderRegistry(cVar);
        this.b = new qf1.a();
        this.c = new qf1.d();
        this.d = new qf1.e();
        this.e = new com.bumptech.glide.load.data.f();
        this.f = new of1.f();
        l lVar = new l();
        lVar.a = new ArrayList();
        this.g = lVar;
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        qf1.d dVar = this.c;
        synchronized (dVar) {
            try {
                ArrayList<String> arrayList2 = new ArrayList(dVar.a);
                dVar.a.clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    dVar.a.add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        dVar.a.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public final void a(@NonNull Class cls, @NonNull ef1.b bVar) {
        qf1.a aVar = this.b;
        synchronized (aVar) {
            aVar.a.add(new qf1.a.C0113a(cls, bVar));
        }
    }

    @NonNull
    public final void b(@NonNull Class cls, @NonNull ef1.h hVar) {
        qf1.e eVar = this.d;
        synchronized (eVar) {
            eVar.a.add(new qf1.e.a(cls, hVar));
        }
    }

    @NonNull
    public final void c(@NonNull String str, @NonNull Class cls, @NonNull Class cls2, @NonNull ef1.g gVar) {
        qf1.d dVar = this.c;
        synchronized (dVar) {
            dVar.a(str).add(new qf1.d.a<>(cls, cls2, gVar));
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
    @NonNull
    public final ArrayList d(@NonNull Class cls, @NonNull Class cls2, @NonNull Class cls3) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Class cls4 : this.c.b(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                qf1.d dVar = this.c;
                synchronized (dVar) {
                    arrayList = new ArrayList();
                    Iterator it = dVar.a.iterator();
                    while (it.hasNext()) {
                        List<qf1.d.a> list = (List) dVar.b.get((String) it.next());
                        if (list != null) {
                            for (qf1.d.a aVar : list) {
                                if (aVar.a.isAssignableFrom(cls) && cls4.isAssignableFrom(aVar.b)) {
                                    arrayList.add(aVar.c);
                                }
                            }
                        }
                    }
                }
                arrayList2.add(new com.bumptech.glide.load.engine.h(cls, cls4, cls5, arrayList, this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList2;
    }

    @NonNull
    public final ArrayList e() {
        ArrayList arrayList;
        l lVar = this.g;
        synchronized (lVar) {
            arrayList = (ArrayList) lVar.a;
        }
        if (arrayList.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return arrayList;
    }

    @NonNull
    public final <X> com.bumptech.glide.load.data.e<X> f(@NonNull X x) {
        com.bumptech.glide.load.data.e<X> eVarBuild;
        com.bumptech.glide.load.data.f fVar = this.e;
        synchronized (fVar) {
            try {
                uf1.l.b(x);
                com.bumptech.glide.load.data.e.a aVar = (com.bumptech.glide.load.data.e.a) fVar.a.get(x.getClass());
                if (aVar == null) {
                    for (com.bumptech.glide.load.data.e.a aVar2 : fVar.a.values()) {
                        if (aVar2.getDataClass().isAssignableFrom(x.getClass())) {
                            aVar = aVar2;
                            break;
                        }
                    }
                }
                if (aVar == null) {
                    aVar = com.bumptech.glide.load.data.f.b;
                }
                eVarBuild = aVar.build(x);
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVarBuild;
    }

    @NonNull
    public final void g(@NonNull String str, @NonNull Class cls, @NonNull Class cls2, @NonNull ef1.g gVar) {
        qf1.d dVar = this.c;
        synchronized (dVar) {
            dVar.a(str).add(0, new qf1.d.a<>(cls, cls2, gVar));
        }
    }

    @NonNull
    public final void h(@NonNull ImageHeaderParser imageHeaderParser) {
        l lVar = this.g;
        synchronized (lVar) {
            ((ArrayList) lVar.a).add(imageHeaderParser);
        }
    }

    @NonNull
    public final void i(@NonNull com.bumptech.glide.load.data.e.a aVar) {
        com.bumptech.glide.load.data.f fVar = this.e;
        synchronized (fVar) {
            fVar.a.put(aVar.getDataClass(), aVar);
        }
    }

    @NonNull
    public final void j(@NonNull Class cls, @NonNull Class cls2, @NonNull of1.e eVar) {
        of1.f fVar = this.f;
        synchronized (fVar) {
            fVar.a.add(new of1.f.a(cls, cls2, eVar));
        }
    }
}
