package ea0;

import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import dh0.p;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEApp a;

    @NotNull
    public final ConcurrentHashMap<String, b> b = new ConcurrentHashMap<>();

    public a(@NotNull AEApp aEApp) {
        this.a = aEApp;
    }

    @NotNull
    public final SharedPreferences a(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586896396")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-586896396", new Object[]{this, str, Integer.valueOf(i)});
        }
        i.f(str, "name");
        boolean zX = p.X();
        AEApp aEApp = this.a;
        if (!zX) {
            return new b(aEApp.getSuperSharedPreferences(str, i));
        }
        String str2 = str + '_' + i;
        ConcurrentHashMap<String, b> concurrentHashMap = this.b;
        b bVar = concurrentHashMap.get(str2);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(aEApp.getSuperSharedPreferences(str, i));
        concurrentHashMap.put(str2, bVar2);
        return bVar2;
    }
}
