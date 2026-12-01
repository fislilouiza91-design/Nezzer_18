package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEIFStatement extends AHEAbsFastReturnAEHybridDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DATA_PARSER_IF_STATEMENT = -6251896452488116625L;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f5123b;

        public a(boolean z10, Object obj) {
            this.f5123b = obj;
            this.f5122a = z10;
        }
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext, n.a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354259333")) {
            return iSurgeon.surgeon$dispatch("1354259333", new Object[]{this, objArr, aHERuntimeContext, aVar, Integer.valueOf(i10)});
        }
        Object obj = objArr[i10];
        if (!(obj instanceof a)) {
            aVar.f15002a = true;
            return null;
        }
        a aVar2 = (a) obj;
        if (aVar2.f5122a) {
            aVar.f15002a = true;
            return aVar2.f5123b;
        }
        aVar.f15002a = false;
        return null;
    }
}
