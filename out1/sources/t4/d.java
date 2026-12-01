package t4;

import android.text.TextUtils;
import androidx.core.os.l;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import s4.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    @Override // s4.h
    public final s4.d a(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, String str, s4.f fVar) throws AHEExprFunctionError {
        byte b10 = 6;
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413930866")) {
            return (s4.d) iSurgeon.surgeon$dispatch("413930866", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, str, fVar});
        }
        if (i10 == 0) {
            throw new AHEExprFunctionError("argc == 0");
        }
        if (dVarArr.length != i10) {
            throw new AHEExprFunctionError("args == null || args.length != argc");
        }
        if (TextUtils.isEmpty(str)) {
            throw new AHEExprFunctionError("function is null");
        }
        s4.d dVar2 = null;
        switch (str.hashCode()) {
            case 96370:
                if (!str.equals("abs")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case 100893:
                if (!str.equals("exp")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case 107876:
                if (!str.equals("max")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case 108114:
                if (!str.equals("min")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case 3049733:
                if (!str.equals("ceil")) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case 97526796:
                if (!str.equals("floor")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case 108704142:
                if (!str.equals("round")) {
                    b10 = -1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1630164741")) {
                    return (s4.d) iSurgeon2.surgeon$dispatch("-1630164741", new Object[]{this, dVarArr});
                }
                s4.d dVar3 = dVarArr[0];
                if (dVar3 == null || !dVar3.y()) {
                    throw new AHEExprFunctionError("args[0] not number");
                }
                return dVar3.w() ? s4.d.G(Math.abs(dVar3.l())) : s4.d.E(Math.abs(dVar3.j()));
            case 1:
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1202301040")) {
                    return (s4.d) iSurgeon3.surgeon$dispatch("1202301040", new Object[]{this, dVarArr});
                }
                s4.d dVar4 = dVarArr[0];
                if (dVar4 == null || !dVar4.y()) {
                    throw new AHEExprFunctionError("args[0] not number");
                }
                return s4.d.E(Math.exp(dVar4.b()));
            case 2:
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "530060604")) {
                    return (s4.d) iSurgeon4.surgeon$dispatch("530060604", new Object[]{this, Integer.valueOf(i10), dVarArr});
                }
                while (i11 < i10) {
                    s4.d dVar5 = dVarArr[i11];
                    if (dVar5 == null || !dVar5.y()) {
                        throw new AHEExprFunctionError(l.c(i11, "args[", "] not number"));
                    }
                    if (dVar2 == null || dVar2.b() < dVar5.b()) {
                        dVar2 = dVar5;
                    }
                    i11++;
                }
                return dVar2;
            case 3:
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-1950556886")) {
                    return (s4.d) iSurgeon5.surgeon$dispatch("-1950556886", new Object[]{this, Integer.valueOf(i10), dVarArr});
                }
                while (i11 < i10) {
                    s4.d dVar6 = dVarArr[i11];
                    if (dVar6 == null || !dVar6.y()) {
                        throw new AHEExprFunctionError(l.c(i11, "args[", "] not number"));
                    }
                    if (dVar2 == null || dVar2.b() > dVar6.b()) {
                        dVar2 = dVar6;
                    }
                    i11++;
                }
                return dVar2;
            case 4:
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1499460090")) {
                    return (s4.d) iSurgeon6.surgeon$dispatch("1499460090", new Object[]{this, dVarArr});
                }
                s4.d dVar7 = dVarArr[0];
                if (dVar7 == null || !dVar7.y()) {
                    throw new AHEExprFunctionError("args[0] not number");
                }
                return s4.d.G((int) Math.ceil(dVar7.b()));
            case 5:
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-331123871")) {
                    return (s4.d) iSurgeon7.surgeon$dispatch("-331123871", new Object[]{this, dVarArr});
                }
                s4.d dVar8 = dVarArr[0];
                if (dVar8 == null || !dVar8.y()) {
                    throw new AHEExprFunctionError("args[0] not number");
                }
                return s4.d.G((int) Math.floor(dVar8.b()));
            case 6:
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "828447903")) {
                    return (s4.d) iSurgeon8.surgeon$dispatch("828447903", new Object[]{this, dVarArr});
                }
                s4.d dVar9 = dVarArr[0];
                if (dVar9 == null || !dVar9.y()) {
                    throw new AHEExprFunctionError("args[0] not number");
                }
                return s4.d.G(Math.round(dVar9.b()));
            default:
                throw new AHEExprFunctionError("can not find function on Math:".concat(str));
        }
    }
}
