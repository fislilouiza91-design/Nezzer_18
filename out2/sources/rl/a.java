package rl;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import dm.j;
import fm.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import sl.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long a;
    public static volatile a b;

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352272255")) {
            return (a) iSurgeon.surgeon$dispatch("-1352272255", new Object[0]);
        }
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844360374")) {
            iSurgeon.surgeon$dispatch("844360374", new Object[]{this});
            return;
        }
        try {
            b.a().c();
        } catch (Throwable th) {
            j.a("SnsLoginSdk.logout", th);
        }
    }

    public final void c(Activity activity, String str, HashMap map, @Nullable DefaultSnsContextProvider defaultSnsContextProvider, tl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524095583")) {
            iSurgeon.surgeon$dispatch("524095583", new Object[]{this, activity, str, map, null, defaultSnsContextProvider, bVar});
            return;
        }
        if (activity == null) {
            throw new IllegalArgumentException("activity is null");
        }
        Intent intent = new Intent(activity, (Class<?>) SnsLoginActivity.class);
        long j = a + 1;
        a = j;
        ul.a.b(j, bVar);
        intent.putExtra("TransactionId", a);
        intent.putExtra("SnsAuthType", str);
        intent.putExtra("snsContextProvider", (Serializable) defaultSnsContextProvider);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
        }
        activity.startActivity(intent);
    }

    public final void d(String str, String str2, String str3, String str4, SkySnsEmailExistLoginFragmentV2.a.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352360040")) {
            iSurgeon.surgeon$dispatch("-352360040", new Object[]{this, str, str2, str3, str4, null, aVar});
        } else {
            c.a().c(str, str2, str3, str4, aVar);
        }
    }
}
