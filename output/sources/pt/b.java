package pt;

import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b<T> extends e<List<? extends T>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public List<? extends T> f65954t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public List<? extends List<? extends T>> f65955u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public List<? extends List<? extends T>> f65956v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f65957w = true;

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
    @Override // pt.e
    public final void D(@Nullable List<? extends List<? extends T>> list) {
        List<? extends List<? extends T>> list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1382165408")) {
            iSurgeon.surgeon$dispatch("-1382165408", new Object[]{this, list});
            return;
        }
        this.f65954t = null;
        this.f65955u = list;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (this.f65957w && (list2 = this.f65956v) != null) {
            arrayList.addAll(list2);
        }
        super.D(arrayList);
    }

    @Nullable
    public final List<List<T>> G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1731477854") ? (List) iSurgeon.surgeon$dispatch("1731477854", new Object[]{this}) : this.f65956v;
    }

    @Nullable
    public final List<List<T>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47276065")) {
            return (List) iSurgeon.surgeon$dispatch("-47276065", new Object[]{this});
        }
        List<? extends List<? extends T>> list = this.f65955u;
        if (list != null && !list.isEmpty()) {
            return this.f65955u;
        }
        List<? extends T> list2 = this.f65954t;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        List<? extends T> list3 = this.f65954t;
        i.c(list3);
        return q.b(list3);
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
    public final void I(@NotNull List<? extends List<? extends T>> data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436588622")) {
            iSurgeon.surgeon$dispatch("436588622", new Object[]{this, data});
            return;
        }
        i.f(data, "data");
        this.f65956v = data;
        if (this.f65957w) {
            ArrayList arrayList = new ArrayList();
            List<? extends T> list = this.f65954t;
            if (list != null) {
                arrayList.add(list);
            }
            List<? extends List<? extends T>> list2 = this.f65955u;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            List<? extends List<? extends T>> list3 = this.f65956v;
            i.c(list3);
            arrayList.addAll(list3);
            super.D(arrayList);
        }
    }

    @Override // pt.e
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void z(@Nullable List<? extends T> list, @Nullable List<? extends T> list2, @Nullable List<? extends T> list3) {
        List<? extends List<? extends T>> list4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740229621")) {
            iSurgeon.surgeon$dispatch("1740229621", new Object[]{this, list, list2, list3});
            return;
        }
        this.f65954t = list;
        this.f65955u = null;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.add(list);
        }
        if (this.f65957w && (list4 = this.f65956v) != null) {
            arrayList.addAll(list4);
        }
        C(arrayList, list2, list3);
    }

    public final void K(@NotNull h state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744756175")) {
            iSurgeon.surgeon$dispatch("1744756175", new Object[]{this, state});
        } else {
            i.f(state, "state");
            B(state);
        }
    }
}
