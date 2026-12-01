package t4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements s4.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.g
    public final s4.d call(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, s4.f fVar) throws AHEExprFunctionError {
        s4.d dVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079078887")) {
            return (s4.d) iSurgeon.surgeon$dispatch("-1079078887", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar});
        }
        if (i10 == 0) {
            throw new AHEExprFunctionError("argc == 0");
        }
        if (dVar == null || !dVar.s() || dVar.g() == null) {
            throw new AHEExprFunctionError("self is not array");
        }
        if (dVarArr.length != i10) {
            throw new AHEExprFunctionError("args == null || args.length != argc");
        }
        s4.d dVar3 = dVarArr[0];
        if (dVar3 == null || !dVar3.w()) {
            throw new AHEExprFunctionError("start index is not int");
        }
        JSONArray jSONArrayG = dVar.g();
        long jL = dVar3.l();
        if (jL >= jSONArrayG.size() || jL < 0) {
            return s4.d.B(new JSONArray());
        }
        long size = jSONArrayG.size();
        if (i10 == 2 && (dVar2 = dVarArr[1]) != null && dVar2.w()) {
            size = dVar2.l();
        }
        if (size <= jL) {
            return s4.d.B(new JSONArray());
        }
        return size > ((long) jSONArrayG.size()) ? s4.d.B(new JSONArray(jSONArrayG.subList((int) jL, jSONArrayG.size()))) : s4.d.B(new JSONArray(jSONArrayG.subList((int) jL, (int) size)));
    }

    @Override // s4.g
    public final String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1815399812") ? (String) iSurgeon.surgeon$dispatch("-1815399812", new Object[]{this}) : "slice";
    }
}
