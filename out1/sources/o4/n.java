package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsCustomEventAEHybridDataParser;
import com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15003b;
    }

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        AHEAbsFastReturnAEHybridDataParser aHEAbsFastReturnAEHybridDataParser;
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810008159")) {
            return iSurgeon.surgeon$dispatch("-810008159", new Object[]{this, cVar, aHERuntimeContext});
        }
        Object objEvalWithArgs = null;
        try {
            long j10 = this.f14999c;
            v4.a aVarA = j10 != 0 ? l4.a.a(j10, aHERuntimeContext) : null;
            if (aVarA == null) {
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_METHOD_NODE", 100001);
                aVar.f5163e = "exprId:" + this.f14999c;
                aHERuntimeContext.f().f5156c.add(aVar);
                return null;
            }
            if (aVarA instanceof AHEAbsFastReturnAEHybridDataParser) {
                aHEAbsFastReturnAEHybridDataParser = (AHEAbsFastReturnAEHybridDataParser) aVarA;
                z10 = true;
            } else {
                aHEAbsFastReturnAEHybridDataParser = null;
                z10 = false;
            }
            ArrayList arrayList = this.f14998b;
            int size = arrayList != null ? arrayList.size() : 0;
            a aVar2 = new a();
            aVar2.f15003b = 0;
            Object[] objArr = new Object[size];
            int i10 = 0;
            while (i10 < size) {
                objArr[i10] = ((g) this.f14998b.get(i10)).b(cVar, aHERuntimeContext);
                if (z10) {
                    com.ahe.android.preview.c.e().d(this, aHEAbsFastReturnAEHybridDataParser, Arrays.copyOfRange(objArr, 0, i10 + 1), aHERuntimeContext);
                    objEvalWithArgs = aHEAbsFastReturnAEHybridDataParser.evalWithArgs(objArr, aHERuntimeContext, aVar2, i10);
                    com.ahe.android.preview.c.e().c(this, objEvalWithArgs, aHERuntimeContext);
                    if (aVar2.f15002a) {
                        break;
                    }
                    int i11 = aVar2.f15003b;
                    if (i11 > 0) {
                        i10 += i11;
                        aVar2.f15003b = 0;
                    }
                }
                i10++;
            }
            if (!z10) {
                com.ahe.android.preview.c.e().d(this, aHEAbsFastReturnAEHybridDataParser, objArr, aHERuntimeContext);
                objEvalWithArgs = aVarA instanceof AHEAbsCustomEventAEHybridDataParser ? ((AHEAbsCustomEventAEHybridDataParser) aVarA).evalWithArgs(cVar, objArr, aHERuntimeContext) : aVarA.evalWithArgs(objArr, aHERuntimeContext);
                com.ahe.android.preview.c.e().c(this, objEvalWithArgs, aHERuntimeContext);
            }
            return objEvalWithArgs;
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h.a aVar3 = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_METHOD_NODE", 100002);
            aVar3.f5163e = n4.a.a(th2);
            aHERuntimeContext.f().f5156c.add(aVar3);
            return null;
        }
    }
}
