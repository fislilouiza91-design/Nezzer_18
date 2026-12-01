package p61;

import aj1.j;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.SettingsFragment;
import com.aliexpress.sky.user.util.p;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static b a;

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506572563")) {
            return (b) iSurgeon.surgeon$dispatch("-1506572563", new Object[0]);
        }
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void b(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, SettingsFragment.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407885998")) {
            iSurgeon.surgeon$dispatch("407885998", new Object[]{this, fragmentActivity, str, str2, str3, str4, null, null, aVar});
            return;
        }
        j.d("UselessCodeDelete", "SkyAccountManager2", null);
        HashMap map = new HashMap();
        map.put("phId", str3);
        map.put("adId", str4);
        p.a(fragmentActivity, str, new a(aVar, str2, map));
    }
}
