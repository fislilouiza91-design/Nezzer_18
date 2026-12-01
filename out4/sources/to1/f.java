package to1;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.platform.MessageSummaryManager;
import com.taobao.message.platform.SendMessageHookManager;
import java.util.ArrayList;
import jp1.g;
import jp1.h;
import jp1.j;
import jp1.k;
import jp1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844266620")) {
            iSurgeon.surgeon$dispatch("844266620", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2026763914")) {
            iSurgeon2.surgeon$dispatch("-2026763914", new Object[0]);
        } else {
            mn1.a.g().i();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-304293044")) {
            iSurgeon3.surgeon$dispatch("-304293044", new Object[0]);
        } else {
            Application application = Env.getApplication();
            new SendMessageHookManager().registerMessageHook(3, new jp1.c());
            new SendMessageHookManager().registerMessageHook(5, new j());
            h hVar = new h();
            hVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(1, hVar);
            g gVar = new g();
            gVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(2, gVar);
            jp1.a aVar = new jp1.a();
            aVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(4, aVar);
            jp1.d dVar = new jp1.d();
            dVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(3, dVar);
            jp1.e eVar = new jp1.e();
            eVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(10004, eVar);
            Integer numValueOf = Integer.valueOf(CardType.SINGLE_GOOD);
            jp1.f fVar = new jp1.f();
            fVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(numValueOf, fVar);
            Integer numValueOf2 = Integer.valueOf(AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR);
            l lVar = new l();
            lVar.a = application;
            MessageSummaryManager.registerMessageSummaryTransform(numValueOf2, lVar);
            MessageSummaryManager.registerMessageSummaryTransform(5, new k(application));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1681141009")) {
            iSurgeon4.surgeon$dispatch("1681141009", new Object[0]);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ConfigManager.getInstance().getLoginAdapter().getIdentifier());
            xo1.b.d().k(arrayList);
            zo1.b.a().h(arrayList);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1482222521")) {
            iSurgeon5.surgeon$dispatch("-1482222521", new Object[0]);
        }
    }
}
