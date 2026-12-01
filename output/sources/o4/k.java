package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEIFStatement;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.platform.PlatformTaskType;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class k extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1781705746")) {
            return iSurgeon.surgeon$dispatch("1781705746", new Object[]{this, cVar, aHERuntimeContext});
        }
        ArrayList arrayList = this.f63742b;
        if (arrayList == null || arrayList.isEmpty()) {
            return Boolean.FALSE;
        }
        try {
            if (!o.d(((g) this.f63742b.get(0)).b(cVar, aHERuntimeContext))) {
                return new AHEIFStatement.a(false, null);
            }
            if (this.f63742b.size() < 2) {
                return new AHEIFStatement.a(true, null);
            }
            Object objB = null;
            for (int i12 = 1; i12 < this.f63742b.size(); i12++) {
                objB = ((g) this.f63742b.get(i12)).b(cVar, aHERuntimeContext);
            }
            return new AHEIFStatement.a(true, objB);
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_ASYNC", PlatformTaskType.EXTENT_CLEAR_MERGE_OFFICIAL_REMIND);
            hVar.f7258b = aHERuntimeContext.k();
            if (cVar != null) {
                aVar.f7266e = "eventId: " + cVar.b() + " isPrepareBind: " + cVar.c() + "  type：ForEach   stack： " + n4.a.a(th2);
            }
            hVar.f7259c.add(aVar);
            AHEAppMonitor.h(hVar);
            return new AHEIFStatement.a(true, null);
        }
    }
}
