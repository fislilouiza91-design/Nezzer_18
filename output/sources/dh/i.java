package dh;

import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2075791517")) {
                iSurgeon.surgeon$dispatch("-2075791517", new Object[]{this});
                return;
            }
            try {
                androidx.core.os.n nVar = androidx.core.os.i.a(Resources.getSystem().getConfiguration()).f2381a;
                HashMap map = new HashMap(2);
                if (nVar.size() > 0) {
                    String language = nVar.get(0).getLanguage();
                    String strA = i.a(tg0.i.e().getAppLanguage());
                    map.put("sysLang", language);
                    map.put("appLang", strA);
                }
                ke.i.u("langUni", map);
            } catch (Throwable unused) {
            }
        }
    }

    public static String a(String str) {
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390933403")) {
            return (String) iSurgeon.surgeon$dispatch("-390933403", new Object[]{str});
        }
        return (str == null || !str.contains(BaseParamBuilder.DIVIDER) || (strArrSplit = str.split(BaseParamBuilder.DIVIDER)) == null || strArrSplit.length <= 0) ? str : strArrSplit[0];
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948636403")) {
            iSurgeon.surgeon$dispatch("1948636403", new Object[0]);
        } else {
            try {
                hh0.a.a().f11429b.execute(new a());
            } catch (Throwable unused) {
            }
        }
    }
}
