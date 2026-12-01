package t4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import s4.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.h
    public final s4.d a(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, String str, s4.f fVar) throws AHEExprFunctionError {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056998706")) {
            return (s4.d) iSurgeon.surgeon$dispatch("2056998706", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, str, fVar});
        }
        if (i10 == 0) {
            throw new AHEExprFunctionError("argc == 0");
        }
        if (dVarArr.length != i10) {
            throw new AHEExprFunctionError("args == null || args.length != argc");
        }
        s4.d dVar2 = dVarArr[0];
        if (str.equals("stringify")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1509336203")) {
                return (s4.d) iSurgeon2.surgeon$dispatch("-1509336203", new Object[]{this, dVar2});
            }
            if (dVar2 == null || !dVar2.z() || dVar2.n() == null) {
                throw new AHEExprFunctionError("args[0] not object");
            }
            return s4.d.J(dVar2.n().toJSONString());
        }
        if (!str.equals("parse")) {
            throw new AHEExprFunctionError("can not find function on JSON:".concat(str));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2046844797")) {
            return (s4.d) iSurgeon3.surgeon$dispatch("2046844797", new Object[]{this, dVar2});
        }
        if (dVar2 == null || !dVar2.A()) {
            throw new AHEExprFunctionError("args[0] not string");
        }
        return s4.d.I(JSON.parseObject(dVar2.o()));
    }
}
