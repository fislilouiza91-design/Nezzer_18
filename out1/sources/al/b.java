package al;

import android.app.Application;
import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.motu.crashreporter.e;
import com.taobao.android.tcrash.TBEnvAdapter;
import com.taobao.android.tcrash.TCrashAdapter;
import com.taobao.android.tcrash.UncaughtCrashManager;
import com.taobao.android.tcrash.config.Configuration;
import com.taobao.android.tcrash.config.TCrashEnv;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements com.alibaba.motu.crashreporter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UncaughtCrashManager f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TCrashEnv f146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TCrashAdapter f148d;

    public final void a(Context context, String str, String str2, String str3, String str4, com.alibaba.motu.crashreporter.a aVar) {
        AbstractMap abstractMap = aVar.f12672a;
        if (abstractMap != null) {
            for (Map.Entry entry : abstractMap.entrySet()) {
                String str5 = (String) entry.getKey();
                e.a aVar2 = (e.a) entry.getValue();
                if (aVar2 != null && str5 != null) {
                    Configuration.instance().add(str5, aVar2.f12674b);
                }
            }
        }
        HashMap map = new HashMap();
        String strE = hl.a.e(context);
        this.f147c = strE;
        map.put("PROCESS_NAME", strE);
        Application application = context instanceof Application ? (Application) context : (Application) context.getApplicationContext();
        TCrashEnv tCrashEnv = new TCrashEnv(application);
        this.f146b = tCrashEnv;
        tCrashEnv.add("STARTUP_TIME", Long.valueOf(System.currentTimeMillis()));
        this.f146b.add("APP_ID", str);
        this.f146b.add("APP_KEY", str2);
        this.f146b.add("CHANNEL", str4);
        this.f146b.add("PROCESS_NAME", this.f147c);
        this.f146b.add("APP_VERSION", str3);
        TBEnvAdapter.init(application, str, str2, str3, str4, CodeInputView.EMPTY_TEXT, map);
        TCrashAdapter tCrashAdapterCreate = TCrashAdapter.create(this.f146b, map);
        this.f148d = tCrashAdapterCreate;
        tCrashAdapterCreate.sendLastCrashToEmas(this.f146b);
        UncaughtCrashManager manager = this.f148d.getManager();
        this.f145a = manager;
        manager.getUncaughtCrashHeader().addHeaderInfo("core sdk", "tcrash");
    }
}
