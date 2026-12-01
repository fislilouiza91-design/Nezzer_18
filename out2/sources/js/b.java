package js;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ljs/b;", "Lva0/c;", InitSecurityBridge.BLANK_STRING, "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public final class b extends va0.c<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final c a;

    public b(@NotNull c cVar, @Nullable Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet;
        Set<Map.Entry<String, String>> setEntrySet2;
        super(cVar.c(), cVar.b(), cVar.f(), cVar.a());
        this.a = cVar;
        Map<String, String> mapD = cVar.d();
        if (mapD != null && (setEntrySet2 = mapD.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getValue() != null) {
                    putRequest((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                if (entry2.getValue() != null) {
                    putRequest((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
        }
        putRequest("isPreload", "true");
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1489390843") ? ((Boolean) iSurgeon.surgeon$dispatch("-1489390843", new Object[]{this})).booleanValue() : this.a.e();
    }

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420327703") ? ((Boolean) iSurgeon.surgeon$dispatch("1420327703", new Object[]{this})).booleanValue() : this.a.g();
    }
}
