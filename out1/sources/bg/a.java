package bg;

import com.alibaba.aliexpresshd.push.ManageEDMsubscriptionsFragment;
import com.alibaba.aliexpresshd.push.pojo.NSUpdateUserSettingV1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.w;
import dg.c;
import eb0.b;
import eg.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends eb0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0044a f4541a = new C0044a();

    /* JADX INFO: renamed from: bg.a$a, reason: collision with other inner class name */
    public static final class C0044a extends w<a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1444741559") ? (a) iSurgeon.surgeon$dispatch("-1444741559", new Object[]{this}) : new a();
        }
    }

    public static a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1405930199") ? (a) iSurgeon.surgeon$dispatch("-1405930199", new Object[0]) : (a) f4541a.b();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, dg.c] */
    public final void a(com.aliexpress.service.task.task.async.a aVar, String str, String str2, String str3, eg.a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679622930")) {
            iSurgeon.surgeon$dispatch("679622930", new Object[]{this, aVar, str, str2, str3, aVar2});
            return;
        }
        ?? cVar = new c();
        cVar.setAppName();
        cVar.setFrom();
        cVar.b();
        cVar.setStatus(str);
        cVar.setMemberSeq(str2);
        cVar.setLocal(str3);
        b bVar = new b(9003, aVar, cVar, aVar2);
        bVar.s(true);
        bVar.d(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, dg.a] */
    public final void b(com.aliexpress.service.task.task.async.a aVar, String str, String str2, String str3, String str4, eg.a aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262445633")) {
            iSurgeon.surgeon$dispatch("-262445633", new Object[]{this, aVar, str, str2, str3, str4, aVar2});
            return;
        }
        ?? aVar3 = new dg.a();
        aVar3.setAppName();
        aVar3.setFrom();
        aVar3.b();
        aVar3.setStatus(str);
        aVar3.setMemberSeq(str2);
        aVar3.setLocal(str3);
        aVar3.c(str4);
        b bVar = new b(9004, aVar, aVar3, aVar2);
        bVar.s(true);
        bVar.d(this);
    }

    public final void c(com.aliexpress.service.task.task.async.a aVar, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600652454")) {
            iSurgeon.surgeon$dispatch("1600652454", new Object[]{this, aVar, dVar});
            return;
        }
        b bVar = new b(9007, aVar, new dg.b(), dVar);
        bVar.s(true);
        bVar.d(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, dg.d] */
    public final void e(com.aliexpress.service.task.task.async.a aVar, b61.b bVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501279173")) {
            iSurgeon.surgeon$dispatch("1501279173", new Object[]{this, aVar, str, bVar});
            return;
        }
        ?? dVar = new dg.d();
        dVar.setAppName();
        dVar.b();
        dVar.setMemberSeq(str);
        b bVar2 = new b(9005, aVar, dVar, bVar);
        bVar2.s(true);
        bVar2.d(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpresshd.push.pojo.NSUpdateUserSettingV1] */
    public final void f(com.aliexpress.service.task.task.async.a aVar, String str, String str2, ManageEDMsubscriptionsFragment manageEDMsubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253463224")) {
            iSurgeon.surgeon$dispatch("-1253463224", new Object[]{this, aVar, str, str2, manageEDMsubscriptionsFragment});
            return;
        }
        ?? nSUpdateUserSettingV1 = new NSUpdateUserSettingV1();
        nSUpdateUserSettingV1.setAppName();
        nSUpdateUserSettingV1.setSubCode(str);
        nSUpdateUserSettingV1.setNewStatus(str2);
        b bVar = new b(9008, aVar, nSUpdateUserSettingV1, manageEDMsubscriptionsFragment);
        bVar.s(true);
        bVar.d(this);
    }
}
