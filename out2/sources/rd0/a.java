package rd0;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b a;

    /* JADX INFO: renamed from: rd0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0194a {
        void a(int i, Intent intent);
    }

    public static a a(Activity activity) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462050783")) {
            return (a) iSurgeon.surgeon$dispatch("-462050783", new Object[]{activity});
        }
        a aVar = new a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1035046229")) {
            bVar = (b) iSurgeon2.surgeon$dispatch("1035046229", new Object[]{aVar, activity});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            b bVarA = InstrumentAPI.support(iSurgeon3, "1412628250") ? (b) iSurgeon3.surgeon$dispatch("1412628250", new Object[]{aVar, activity}) : (b) activity.getFragmentManager().findFragmentByTag("PLauncher");
            if (bVarA == null) {
                bVarA = b.a();
                FragmentManager fragmentManager = activity.getFragmentManager();
                fragmentManager.beginTransaction().add(bVarA, "PLauncher").commitAllowingStateLoss();
                fragmentManager.executePendingTransactions();
            }
            bVar = bVarA;
        }
        aVar.a = bVar;
        return aVar;
    }

    public final void b(Intent intent, InterfaceC0194a interfaceC0194a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216896214")) {
            iSurgeon.surgeon$dispatch("-1216896214", new Object[]{this, intent, interfaceC0194a});
            return;
        }
        b bVar = this.a;
        if (bVar == null) {
            throw new RuntimeException("please do init first!");
        }
        bVar.b(intent, interfaceC0194a);
    }
}
