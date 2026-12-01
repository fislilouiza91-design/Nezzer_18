package t4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements s4.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.g
    public final s4.d call(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, s4.f fVar) throws AHEExprFunctionError {
        String strValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707933660")) {
            return (s4.d) iSurgeon.surgeon$dispatch("707933660", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar});
        }
        if (i10 == 0) {
            throw new AHEExprFunctionError("argc == 0");
        }
        if (dVarArr.length != i10) {
            throw new AHEExprFunctionError("args == null || args.length != argc");
        }
        s4.d dVar2 = dVarArr[0];
        if (dVar2 == null || !(dVar2.A() || dVar2.y())) {
            throw new AHEExprFunctionError("args[0] not string or number");
        }
        int iL = 10;
        if (dVar2.A()) {
            strValueOf = dVar2.o();
            if (strValueOf.startsWith("0x") || strValueOf.startsWith("0X")) {
                iL = 16;
            }
        } else {
            strValueOf = String.valueOf((long) Math.floor(dVar2.b()));
        }
        if (i10 == 2) {
            s4.d dVar3 = dVarArr[1];
            if (dVar3 == null || !dVar3.w()) {
                throw new AHEExprFunctionError("args[1] not int");
            }
            iL = (int) dVar3.l();
        }
        return s4.d.G(Long.parseLong(strValueOf, iL));
    }

    @Override // s4.g
    public final String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "437130585") ? (String) iSurgeon.surgeon$dispatch("437130585", new Object[]{this}) : "parseInt";
    }
}
