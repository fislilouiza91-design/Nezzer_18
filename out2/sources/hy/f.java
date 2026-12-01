package hy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gy.l;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final gy.h a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1844728129") ? (gy.h) iSurgeon.surgeon$dispatch("1844728129", new Object[]{this}) : new gy.h(null, null, null, null, false, true);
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
    @NotNull
    public final gy.h b(boolean z, @NotNull com.aliexpress.android.aesearch.common.searchbar.repo.b bVar) {
        List<l> listA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107464148")) {
            return (gy.h) iSurgeon.surgeon$dispatch("107464148", new Object[]{this, Boolean.valueOf(z), bVar});
        }
        i.f(bVar, "reader");
        if (!z) {
            return a();
        }
        l lVarB = bVar.b();
        if (c(lVarB)) {
            i.c(lVarB);
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1250576714") ? (gy.h) iSurgeon2.surgeon$dispatch("1250576714", new Object[]{this, lVarB, Boolean.TRUE}) : gy.i.a(lVarB, true);
        }
        gy.f fVarA = bVar.a();
        l lVar = null;
        Object obj = null;
        lVar = null;
        if (fVarA != null && (listA = fVarA.a()) != null) {
            for (Object obj2 : listA) {
                if (c((l) obj2)) {
                    obj = obj2;
                    break;
                }
            }
            lVar = (l) obj;
        }
        if (lVar == null) {
            return a();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon3, "1250576714") ? (gy.h) iSurgeon3.surgeon$dispatch("1250576714", new Object[]{this, lVar, Boolean.FALSE}) : gy.i.a(lVar, false);
    }

    public final boolean c(l lVar) {
        String strE;
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669316525")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1669316525", new Object[]{this, lVar})).booleanValue();
        }
        return (lVar == null || (((strE = lVar.e()) == null || w.E(strE)) && ((strD = lVar.d()) == null || w.E(strD)))) ? false : true;
    }
}
