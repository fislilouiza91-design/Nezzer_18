package com.taobao.message.ripple.udm.condition;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import nz1.g;
import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConditionBuilder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void build(@NonNull g gVar, @NonNull Condition condition) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219613758")) {
            iSurgeon.surgeon$dispatch("1219613758", new Object[]{gVar, condition});
            return;
        }
        i iVarTransfer = condition.transfer(gVar);
        if (iVarTransfer != null) {
            gVar.f(iVarTransfer, new i[0]);
        }
    }
}
