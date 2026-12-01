package com.aliexpress.anc.adapter.multitype;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.v;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class MutableTypes {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<f<?>> a = new ArrayList(0);

    public MutableTypes(int i) {
    }

    public final int a(@NotNull Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108706681")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1108706681", new Object[]{this, cls})).intValue();
        }
        i.f(cls, "clazz");
        Iterator<f<?>> it = e().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (i.a(it.next().a(), cls)) {
                break;
            }
            i++;
        }
        if (i != -1) {
            return i;
        }
        Iterator<f<?>> it2 = e().iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Class<? extends Object> clsA = it2.next().a();
            if (clsA == null ? false : clsA.isAssignableFrom(cls)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[RETURN] */
    public final int b(@NotNull String str) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168639340")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-168639340", new Object[]{this, str})).intValue();
        }
        i.f(str, "viewTypeId");
        if (str.length() == 0) {
            return -1;
        }
        Iterator<f<?>> it = e().iterator();
        while (it.hasNext()) {
            if (i.a(it.next().d(), str)) {
                if (i != -1) {
                    return i;
                }
                return -1;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return i;
        }
        return -1;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-684230794") ? ((Integer) iSurgeon.surgeon$dispatch("-684230794", new Object[]{this})).intValue() : e().size();
    }

    @NotNull
    public final <T> f<T> d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1651037524") ? (f) iSurgeon.surgeon$dispatch("-1651037524", new Object[]{this, Integer.valueOf(i)}) : (f) e().get(i);
    }

    @NotNull
    public final List<f<?>> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1357698074") ? (List) iSurgeon.surgeon$dispatch("1357698074", new Object[]{this}) : this.a;
    }

    public final <T> int f(@NotNull c<T, ?> cVar, @NotNull String str) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1805329900")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1805329900", new Object[]{this, cVar, str})).intValue();
        }
        i.f(str, "viewTypeId");
        int size = e().size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                f<?> fVar = e().get(i);
                if (i.a(fVar.b(), cVar) && i.a(fVar.d(), str)) {
                    return i;
                }
                if (i2 <= size) {
                    i = i2;
                }
            }
        }
        return -1;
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
    public final <T> void g(@NotNull f<T> fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776658902")) {
            iSurgeon.surgeon$dispatch("1776658902", new Object[]{this, fVar});
        } else {
            e().add(fVar);
        }
    }

    public final <T> void h(@NotNull final c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311631692")) {
            iSurgeon.surgeon$dispatch("311631692", new Object[]{this, cVar});
        } else {
            i.f(cVar, "delegate");
            v.u(e(), new l<f<?>, Boolean>() { // from class: com.aliexpress.anc.adapter.multitype.MutableTypes$unregister$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull f<?> fVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1888515182")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("1888515182", new Object[]{this, fVar});
                    }
                    i.f(fVar, "it");
                    return Boolean.valueOf(i.a(fVar.b(), cVar));
                }
            });
        }
    }

    public final boolean i(@NotNull final Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "372881933")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("372881933", new Object[]{this, cls})).booleanValue();
        }
        i.f(cls, "clazz");
        return v.u(e(), new l<f<?>, Boolean>() { // from class: com.aliexpress.anc.adapter.multitype.MutableTypes$unregister$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @NotNull
            public final Boolean invoke(@NotNull f<?> fVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1450930835")) {
                    return (Boolean) iSurgeon2.surgeon$dispatch("-1450930835", new Object[]{this, fVar});
                }
                i.f(fVar, "it");
                return Boolean.valueOf(i.a(fVar.a(), cls));
            }
        });
    }
}
