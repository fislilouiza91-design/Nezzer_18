package t4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements s4.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.g
    public final s4.d call(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, s4.f fVar) throws AHEExprFunctionError {
        s4.d dVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697590393")) {
            return (s4.d) iSurgeon.surgeon$dispatch("-1697590393", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar});
        }
        if (i10 == 0) {
            throw new AHEExprFunctionError("argc == 0");
        }
        if (dVar == null || !dVar.A() || dVar.o() == null) {
            throw new AHEExprFunctionError("self is not string");
        }
        if (dVarArr.length != i10) {
            throw new AHEExprFunctionError("args == null || args.length != argc");
        }
        s4.d dVar3 = dVarArr[0];
        if (dVar3 == null || !dVar3.w()) {
            throw new AHEExprFunctionError("start index is not int");
        }
        String strO = dVar.o();
        long jL = dVar3.l();
        long length = strO.length();
        if (i10 == 2 && (dVar2 = dVarArr[1]) != null && dVar2.w()) {
            length = dVar2.l();
        }
        if (length <= jL) {
            long j10 = length;
            length = jL;
            jL = j10;
        }
        if (jL < 0) {
            jL = 0;
        }
        if (jL >= strO.length()) {
            return s4.d.J(CodeInputView.EMPTY_TEXT);
        }
        return length > ((long) strO.length()) ? s4.d.J(strO.substring((int) jL)) : s4.d.J(strO.substring((int) jL, (int) length));
    }

    @Override // s4.g
    public final String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "308214606") ? (String) iSurgeon.surgeon$dispatch("308214606", new Object[]{this}) : "substring";
    }
}
