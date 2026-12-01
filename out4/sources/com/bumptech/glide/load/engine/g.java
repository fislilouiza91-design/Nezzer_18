package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.model.ModelLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<Transcode> {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public com.bumptech.glide.e c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public DecodeJob.d h;
    public ef1.f i;
    public Map<Class<?>, ef1.i<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public ef1.c n;
    public Priority o;
    public i p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData loadData = (ModelLoader.LoadData) arrayListB.get(i);
                if (!arrayList.contains(loadData.sourceKey)) {
                    arrayList.add(loadData.sourceKey);
                }
                for (int i2 = 0; i2 < loadData.alternateKeys.size(); i2++) {
                    if (!arrayList.contains(loadData.alternateKeys.get(i2))) {
                        arrayList.add(loadData.alternateKeys.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.l;
        ArrayList arrayList = this.a;
        if (!z) {
            this.l = true;
            arrayList.clear();
            Registry registryA = this.c.a();
            List modelLoaders = registryA.a.getModelLoaders(this.d);
            int size = modelLoaders.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData loadDataBuildLoadData = ((ModelLoader) modelLoaders.get(i)).buildLoadData(this.d, this.e, this.f, this.i);
                if (loadDataBuildLoadData != null) {
                    arrayList.add(loadDataBuildLoadData);
                }
            }
        }
        return arrayList;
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
    public final <Data> q<Data, ?, Transcode> c(Class<Data> cls) {
        q<Data, ?, Transcode> qVar;
        Class cls2;
        Registry registryA = this.c.a();
        Class<?> cls3 = this.g;
        Class cls4 = this.k;
        qf1.b bVar = registryA.i;
        uf1.k andSet = bVar.b.getAndSet(null);
        if (andSet == null) {
            andSet = new uf1.k();
        }
        andSet.a = cls;
        andSet.b = cls3;
        andSet.c = cls4;
        synchronized (bVar.a) {
            qVar = (q) bVar.a.get(andSet);
        }
        bVar.b.set(andSet);
        registryA.i.getClass();
        if (qf1.b.c.equals(qVar)) {
            return null;
        }
        if (qVar != null) {
            return qVar;
        }
        q<Data, ?, Transcode> qVar2 = null;
        ArrayList arrayListD = registryA.d(cls, cls3, cls4);
        if (arrayListD.isEmpty()) {
            cls2 = cls;
        } else {
            Class cls5 = cls;
            qVar2 = new q<>(cls5, cls3, cls4, arrayListD, registryA.j);
            cls2 = cls5;
        }
        q<Data, ?, Transcode> qVar3 = qVar2;
        registryA.i.a(cls2, cls3, cls4, qVar3);
        return qVar3;
    }

    public final <X> ef1.b<X> d(X x) throws Registry.NoSourceEncoderAvailableException {
        ef1.b<X> bVar;
        qf1.a aVar = this.c.a().b;
        Class<?> cls = x.getClass();
        synchronized (aVar) {
            for (qf1.a.C0113a c0113a : aVar.a) {
                if (c0113a.a.isAssignableFrom(cls)) {
                    bVar = (ef1.b<X>) c0113a.b;
                }
            }
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        throw new Registry.NoSourceEncoderAvailableException(x.getClass());
    }

    public final <Z> ef1.i<Z> e(Class<Z> cls) {
        ef1.i<Z> iVar = (ef1.i) this.j.get(cls);
        if (iVar == null) {
            for (Map.Entry<Class<?>, ef1.i<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iVar = (ef1.i) entry.getValue();
                    break;
                }
            }
        }
        if (iVar != null) {
            return iVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return jf1.j.b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
