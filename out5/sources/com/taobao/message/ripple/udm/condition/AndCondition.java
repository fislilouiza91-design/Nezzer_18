package com.taobao.message.ripple.udm.condition;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import nz1.g;
import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AndCondition extends AbsConditionSet {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.taobao.message.ripple.udm.condition.AbsConditionSet
    public i combine(g gVar, i iVar, i iVar2, i... iVarArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "290897415") ? (i) iSurgeon.surgeon$dispatch("290897415", new Object[]{this, gVar, iVar, iVar2, iVarArr}) : gVar.a.c(" AND ", iVar, iVar2, iVarArr);
    }
}
