package fm;

import android.app.Activity;
import android.content.Intent;
import com.alibaba.snsauth.user.interf.ISnsConfig;
import com.alibaba.snsauth.user.ui.SnsAuthActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.e;
import gm.d;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long a;
    public static b b;

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583467527")) {
            return (b) iSurgeon.surgeon$dispatch("-1583467527", new Object[0]);
        }
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424998880") ? ((Boolean) iSurgeon.surgeon$dispatch("-424998880", new Object[]{this, str})).booleanValue() : d.c().d(str);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518712877")) {
            iSurgeon.surgeon$dispatch("-1518712877", new Object[]{this});
        } else {
            d.c().e();
        }
    }

    public final void d(HashMap<String, String> map, hm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836373249")) {
            iSurgeon.surgeon$dispatch("1836373249", new Object[]{this, map, bVar});
        } else if (map.isEmpty()) {
            bVar.onError(-1, "params is empty");
        } else {
            e.b().b(new a(map, bVar, 0));
        }
    }

    public final void e(Activity activity, String str, HashMap map, ISnsConfig iSnsConfig, hm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829178594")) {
            iSurgeon.surgeon$dispatch("829178594", new Object[]{this, activity, str, map, null, iSnsConfig, aVar});
            return;
        }
        if (activity == null) {
            throw new IllegalArgumentException("activity is null");
        }
        if (!d.c().a(str)) {
            throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("invalid snsAuthType: ", str));
        }
        Intent intent = new Intent(activity, (Class<?>) SnsAuthActivity.class);
        long j = a + 1;
        a = j;
        gm.a.b(j, aVar);
        intent.putExtra("TransactionId", a);
        intent.putExtra("SnsAuthType", str);
        intent.putExtra(SnsAuthActivity.INTENT_EXTRA_KEY_SNS_CONFIG, iSnsConfig);
        if (str.equals("instagram") && map != null && map.containsKey("forceShowEnglish")) {
            intent.putExtra("forceShowEnglish", (String) map.get("forceShowEnglish"));
        }
        activity.startActivity(intent);
    }
}
