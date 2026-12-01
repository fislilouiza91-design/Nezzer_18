package yq1;

import android.preference.PreferenceManager;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.aliexpress.app.AEApp;
import com.t.u.instant.InstantPatchUpdater;
import com.t.u.instant.flow.PatchChecker;
import com.taobao.agoo.control.data.BaseDO;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalytics;
import dr1.h;
import dr1.i;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ a a;
    public final /* synthetic */ b b;

    public c(b bVar, a aVar) {
        this.b = bVar;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Class<?> cls;
        a aVar = this.a;
        File file = null;
        try {
            cls = Class.forName("com.taobao.update.monitor.UpdateMonitorImpl");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            cls = null;
        }
        if (cls != null) {
            kr1.a.b(cls);
        } else {
            kr1.a.c(new ar1.e());
        }
        b bVar = this.b;
        g gVar = new g();
        ArrayList arrayList = new ArrayList();
        gVar.a = arrayList;
        if (!i.i) {
            i.k.f(aVar.a, aVar.c, aVar.b, new ar1.d());
            nr1.a aVar2 = new nr1.a();
            aVar2.a = aVar;
            arrayList.add(aVar2);
        }
        int iB = or1.a.b(aVar.a);
        String strB = or1.c.b();
        AEApp aEApp = aVar.a;
        if (PreferenceManager.getDefaultSharedPreferences(aEApp).getInt(strB.concat("_bit_runtime"), 0) == 0) {
            AppMonitor.Counter.commit("u-sdk", "bit-runtime", iB);
            PreferenceManager.getDefaultSharedPreferences(aEApp).edit().putInt(strB.concat("_bit_runtime"), iB).apply();
        }
        cr1.a aVar3 = new cr1.a();
        aVar3.a = false;
        i.k.h(BaseDO.JSON_CMD, aVar3);
        arrayList.add(aVar3);
        String str = InstantPatchUpdater.j;
        InstantPatchUpdater instantPatchUpdater = InstantPatchUpdater.c.a;
        instantPatchUpdater.d(aEApp);
        i.k.h(h.a, instantPatchUpdater);
        arrayList.add(instantPatchUpdater);
        bVar.c = gVar;
        for (kr1.c cVar : this.b.c.a) {
            try {
                cVar.d(aVar.a);
            } catch (Throwable unused) {
                cVar.getClass();
            }
        }
        i.k.i(false);
        try {
            OrangeConfig orangeConfig = OrangeConfig.getInstance();
            String str2 = h.a;
            orangeConfig.registerListener(new String[]{"android_update"}, new d(aVar));
            OrangeConfig.getInstance().registerListener(new String[]{"minitb_jijian"}, new e(aVar), true);
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("mtb_plugin", "true");
        } catch (Throwable unused2) {
        }
        if (!aVar.f) {
            return;
        }
        String str3 = InstantPatchUpdater.j;
        InstantPatchUpdater instantPatchUpdater2 = InstantPatchUpdater.c.a;
        AEApp aEApp2 = aVar.a;
        instantPatchUpdater2.getClass();
        try {
            File file2 = new File(aEApp2.getExternalFilesDir(null), "local_test");
            try {
                if (file2.exists() && file2.length() != 0) {
                    ze1.b bVarB = ze1.b.b(aEApp2);
                    bVarB.a();
                    bVarB.d = new PatchChecker();
                    ye1.a aVar4 = new ye1.a();
                    aVar4.b = or1.c.b();
                    aVar4.a = 999999999;
                    aVar4.c = 1;
                    ye1.b bVarD = bVarB.d(file2.getPath(), aVar4);
                    System.out.println("a_a, surgeon, applyLocalTest path=" + file2.getPath() + ", resCode=" + bVarD.b);
                }
            } catch (Throwable th) {
                th = th;
                file = file2;
                PrintStream printStream = System.err;
                StringBuilder sb = new StringBuilder("a_a, surgeon, applyLocalTest error, path=");
                sb.append(file == null ? "" : file.getPath());
                printStream.println(sb.toString());
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
