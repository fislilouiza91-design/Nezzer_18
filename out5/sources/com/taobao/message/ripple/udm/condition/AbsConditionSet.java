package com.taobao.message.ripple.udm.condition;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nz1.g;
import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AbsConditionSet implements Condition {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected List<Condition> conditions = new ArrayList();

    @Override // com.taobao.message.ripple.udm.condition.Condition
    public void addCondition(@NonNull Condition... conditionArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040115822")) {
            iSurgeon.surgeon$dispatch("-1040115822", new Object[]{this, conditionArr});
        } else {
            Collections.addAll(this.conditions, conditionArr);
        }
    }

    public abstract i combine(g gVar, i iVar, i iVar2, i... iVarArr);

    @Override // com.taobao.message.ripple.udm.condition.Condition
    public i transfer(@NonNull g gVar) {
        i[] iVarArr;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267522482")) {
            return (i) iSurgeon.surgeon$dispatch("-267522482", new Object[]{this, gVar});
        }
        if (this.conditions.size() < 2) {
            if (this.conditions.size() == 1) {
                return this.conditions.get(0).transfer(gVar);
            }
            return null;
        }
        i iVarTransfer = this.conditions.get(0).transfer(gVar);
        i iVarTransfer2 = this.conditions.get(1).transfer(gVar);
        if (iVarTransfer == null || iVarTransfer2 == null) {
            return null;
        }
        if (this.conditions.size() > 2) {
            iVarArr = new i[this.conditions.size() - 2];
            for (int i2 = 2; i2 < this.conditions.size(); i2++) {
                i iVarTransfer3 = this.conditions.get(i2).transfer(gVar);
                if (iVarTransfer3 != null) {
                    iVarArr[i] = iVarTransfer3;
                    i++;
                }
            }
        } else {
            iVarArr = new i[0];
        }
        return combine(gVar, iVarTransfer, iVarTransfer2, iVarArr);
    }
}
