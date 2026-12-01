package t4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements s4.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.g
    public final s4.d call(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, s4.f fVar) throws AHEExprFunctionError {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082284745")) {
            return (s4.d) iSurgeon.surgeon$dispatch("2082284745", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar});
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
        return s4.d.E(Double.parseDouble(dVar2.A() ? dVar2.o() : String.valueOf(dVar2.b())));
    }

    @Override // s4.g
    public final String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972789708") ? (String) iSurgeon.surgeon$dispatch("972789708", new Object[]{this}) : "parseFloat";
    }
}
