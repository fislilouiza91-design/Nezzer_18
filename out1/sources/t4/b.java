package t4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import s4.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements s4.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f16087b;

    public b(h hVar, String str) {
        this.f16086a = str;
        this.f16087b = hVar;
    }

    @Override // s4.g
    public final s4.d call(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, s4.f fVar) throws AHEExprFunctionError {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "799755725") ? (s4.d) iSurgeon.surgeon$dispatch("799755725", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar}) : this.f16087b.a(aHERuntimeContext, dVar, i10, dVarArr, this.f16086a, fVar);
    }

    @Override // s4.g
    public final String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1452934584") ? (String) iSurgeon.surgeon$dispatch("-1452934584", new Object[]{this}) : this.f16086a;
    }
}
