package com.taobao.message.ripple.udm.condition;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import nz1.g;
import nz1.i;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OperatorCondition implements Condition {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    private e key;

    @NonNull
    private OperatorEnum operator;

    @NonNull
    private Object value;

    public OperatorCondition(@NonNull e eVar, @NonNull OperatorEnum operatorEnum, @NonNull Object obj) {
        this.key = eVar;
        this.operator = operatorEnum;
        this.value = obj;
    }

    @Override // com.taobao.message.ripple.udm.condition.Condition
    public void addCondition(@NonNull Condition... conditionArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344057196")) {
            iSurgeon.surgeon$dispatch("-344057196", new Object[]{this, conditionArr});
        } else if (Env.isDebug()) {
            throw new IllegalStateException("not impl");
        }
    }

    @Override // com.taobao.message.ripple.udm.condition.Condition
    public i transfer(@NonNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084777076")) {
            return (i) iSurgeon.surgeon$dispatch("-2084777076", new Object[]{this, gVar});
        }
        if (OperatorEnum.EQUAL.equals(this.operator)) {
            return this.key.a(this.value);
        }
        if (OperatorEnum.GREATER.equals(this.operator)) {
            e eVar = this.key;
            Object obj = this.value;
            eVar.getClass();
            return new i.b(eVar, ">?", obj);
        }
        if (OperatorEnum.LESS.equals(this.operator)) {
            e eVar2 = this.key;
            Object obj2 = this.value;
            eVar2.getClass();
            return new i.b(eVar2, "<?", obj2);
        }
        if (OperatorEnum.NOT_EQUAL.equals(this.operator)) {
            return this.key.e(this.value);
        }
        if (!OperatorEnum.BETWEEN.equals(this.operator)) {
            return this.key.c(this.value);
        }
        Object obj3 = this.value;
        if (obj3 instanceof Object[]) {
            Object[] objArr = (Object[]) obj3;
            if (objArr.length == 2) {
                e eVar3 = this.key;
                Object obj4 = objArr[0];
                Object obj5 = objArr[1];
                eVar3.getClass();
                return new i.b(eVar3, " BETWEEN ? AND ?", new Object[]{obj4, obj5});
            }
        }
        throw new IllegalArgumentException("between operator must have 2 values");
    }
}
