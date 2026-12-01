package hc;

import androidx.annotation.CallSuper;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a implements b61.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String HEADER_KEY = "header";
    public static final String STATISTIC_DATA_KEY = "StatisticData";

    public void executeRequest(int i10, com.aliexpress.service.task.task.async.a aVar, GdmOceanNetScene gdmOceanNetScene, b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287177017")) {
            iSurgeon.surgeon$dispatch("-1287177017", new Object[]{this, Integer.valueOf(i10), aVar, gdmOceanNetScene, bVar});
        } else {
            executeRequest(i10, aVar, gdmOceanNetScene, bVar, true);
        }
    }

    public void executeTask(b61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77678547")) {
            iSurgeon.surgeon$dispatch("77678547", new Object[]{this, cVar});
        } else {
            cVar.d(this);
        }
    }

    public void handleResult(b61.c<c> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769245512")) {
            iSurgeon.surgeon$dispatch("769245512", new Object[]{this, cVar});
            return;
        }
        BusinessResult businessResultN = cVar.n();
        if (cVar.g() == 4) {
            return;
        }
        businessResultN.putAll(cVar.m());
        c cVar2 = (c) cVar.e();
        if (cVar2.c() != null || (cVar2.c() == null && cVar2.a() == null)) {
            businessResultN.mResultCode = 0;
            businessResultN.put(HEADER_KEY, cVar2.d());
            businessResultN.put(STATISTIC_DATA_KEY, cVar2.b());
            businessResultN.setData(cVar2.c());
        } else {
            businessResultN.mResultCode = 1;
            businessResultN.put(HEADER_KEY, cVar2.d());
            businessResultN.put(STATISTIC_DATA_KEY, cVar2.b());
            businessResultN.setData(cVar2.a());
            businessResultN.setException(cVar2.a());
        }
        if (cVar.g() != 4) {
            cVar.q();
        }
    }

    @CallSuper
    public void onTaskDone(b61.d<c> dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048783511")) {
            iSurgeon.surgeon$dispatch("-2048783511", new Object[]{this, dVar});
            return;
        }
        b61.c<c> cVar = (b61.c) dVar;
        if (cVar.o()) {
            return;
        }
        handleResult(cVar);
    }

    public void executeRequest(int i10, com.aliexpress.service.task.task.async.a aVar, GdmOceanNetScene gdmOceanNetScene, b61.b bVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247736083")) {
            iSurgeon.surgeon$dispatch("-1247736083", new Object[]{this, Integer.valueOf(i10), aVar, gdmOceanNetScene, bVar, Boolean.valueOf(z10)});
            return;
        }
        f fVar = new f(i10);
        fVar.l(aVar).k(gdmOceanNetScene).j(z10).g(bVar);
        fVar.f().d(this);
    }
}
