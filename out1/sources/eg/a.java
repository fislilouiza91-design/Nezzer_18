package eg;

import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.task.task.BusinessResult;
import eu0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(String str, String str2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1179938218")) {
            iSurgeon.surgeon$dispatch("-1179938218", new Object[]{this, bool, str, str2});
            return;
        }
        String str3 = bool.booleanValue() ? "Y" : "D";
        if (str2 == null) {
            str2 = "edm";
        }
        try {
            bg.a.d().b(((h) this).taskManager, str3, String.valueOf(j61.a.b().c().memberSeq), str, str2, this);
        } catch (SkyNeedLoginException e10) {
            i.a("EdmDialogPresenter_performAccountDialogClick", e10);
            e10.printStackTrace();
        }
    }

    public final void b(String str, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668996020")) {
            iSurgeon.surgeon$dispatch("-668996020", new Object[]{this, bool, str});
            return;
        }
        try {
            bg.a.d().a(((h) this).taskManager, bool.booleanValue() ? "Y" : "D", String.valueOf(j61.a.b().c().memberSeq), str, this);
        } catch (SkyNeedLoginException e10) {
            i.a("EdmDialogPresenter_performHomeDialogClick", e10);
            e10.printStackTrace();
        }
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730209524")) {
            iSurgeon.surgeon$dispatch("-730209524", new Object[]{this, businessResult});
        }
    }
}
