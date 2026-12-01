package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h<DataType, ResourceType, Transcode> {
    public final Class<DataType> a;
    public final List<? extends ef1.g<DataType, ResourceType>> b;
    public final of1.e<ResourceType, Transcode> c;
    public final vf1.a.c d;
    public final String e;

    public h(Class cls, Class cls2, Class cls3, List list, of1.e eVar, vf1.a.c cVar) {
        this.a = cls;
        this.b = list;
        this.c = eVar;
        this.d = cVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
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
    public final s a(int i, int i2, com.bumptech.glide.load.data.e eVar, DecodeJob.b bVar, @NonNull ef1.f fVar) throws GlideException {
        s sVarA;
        ef1.i iVar;
        EncodeStrategy encodeStrategyA;
        boolean z;
        boolean z2;
        ef1.a dVar;
        vf1.a.c cVar = this.d;
        List<Throwable> list = (List) cVar.acquire();
        try {
            s<ResourceType> sVarB = b(eVar, i, i2, fVar, list);
            cVar.a(list);
            DecodeJob decodeJob = DecodeJob.this;
            decodeJob.getClass();
            Class<?> cls = sVarB.get().getClass();
            DataSource dataSource = DataSource.RESOURCE_DISK_CACHE;
            DataSource dataSource2 = bVar.a;
            g<R> gVar = decodeJob.a;
            ef1.h hVarA = null;
            if (dataSource2 != dataSource) {
                ef1.i iVarE = gVar.e((Class<Z>) cls);
                iVar = iVarE;
                sVarA = iVarE.a(decodeJob.h, sVarB, decodeJob.l, decodeJob.m);
            } else {
                sVarA = sVarB;
                iVar = null;
            }
            if (!sVarB.equals(sVarA)) {
                sVarB.recycle();
            }
            if (gVar.c.a().d.a(sVarA.b()) != null) {
                Registry registryA = gVar.c.a();
                registryA.getClass();
                hVarA = registryA.d.a(sVarA.b());
                if (hVarA == null) {
                    throw new Registry.NoResultEncoderAvailableException(sVarA.b());
                }
                encodeStrategyA = hVarA.a(decodeJob.o);
            } else {
                encodeStrategyA = EncodeStrategy.NONE;
            }
            ef1.h hVar = hVarA;
            ef1.c cVar2 = decodeJob.w;
            ArrayList arrayListB = gVar.b();
            int size = arrayListB.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z = false;
                    break;
                }
                if (((ModelLoader.LoadData) arrayListB.get(i3)).sourceKey.equals(cVar2)) {
                    z = true;
                    break;
                }
                i3++;
            }
            Object obj = sVarA;
            if (decodeJob.n.d(!z, dataSource2, encodeStrategyA)) {
                if (hVar == null) {
                    throw new Registry.NoResultEncoderAvailableException(sVarA.get().getClass());
                }
                int i4 = DecodeJob.a.c[encodeStrategyA.ordinal()];
                if (i4 == 1) {
                    z2 = true;
                    dVar = new d(decodeJob.w, decodeJob.i);
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyA);
                    }
                    z2 = true;
                    dVar = new u(gVar.c.a, decodeJob.w, decodeJob.i, decodeJob.l, decodeJob.m, iVar, cls, decodeJob.o);
                }
                r<Z> rVar = (r) r.e.acquire();
                rVar.d = false;
                rVar.c = z2;
                rVar.b = sVarA;
                DecodeJob.c<?> cVar3 = decodeJob.f;
                cVar3.a = dVar;
                cVar3.b = hVar;
                cVar3.c = rVar;
                obj = rVar;
            }
            return this.c.a(obj, fVar);
        } catch (Throwable th) {
            cVar.a(list);
            throw th;
        }
    }

    @NonNull
    public final s<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, @NonNull ef1.f fVar, List<Throwable> list) throws GlideException {
        List<? extends ef1.g<DataType, ResourceType>> list2 = this.b;
        int size = list2.size();
        s<ResourceType> sVarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            ef1.g<DataType, ResourceType> gVar = list2.get(i3);
            try {
                if (gVar.a(eVar.a(), fVar)) {
                    sVarB = gVar.b(eVar.a(), i, i2, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(gVar);
                }
                list.add(e);
            }
            if (sVarB != null) {
                break;
            }
        }
        if (sVarB != null) {
            return sVarB;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
