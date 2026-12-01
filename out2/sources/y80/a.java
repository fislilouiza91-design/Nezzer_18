package y80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.Comparator;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,328:1\n*E\n"})
public final class a<T> implements Comparator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58842217")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-58842217", new Object[]{this, t, t2})).intValue();
        }
        IGalaxyComponent data = ((jt.b) t).getData();
        PoDMComponent poDMComponent = data instanceof PoDMComponent ? (PoDMComponent) data : null;
        Integer numValueOf = Integer.valueOf(poDMComponent != null ? poDMComponent.getFloorIndex() : Integer.MAX_VALUE);
        IGalaxyComponent data2 = ((jt.b) t2).getData();
        PoDMComponent poDMComponent2 = data2 instanceof PoDMComponent ? (PoDMComponent) data2 : null;
        return fv1.a.a(numValueOf, Integer.valueOf(poDMComponent2 != null ? poDMComponent2.getFloorIndex() : Integer.MAX_VALUE));
    }
}
