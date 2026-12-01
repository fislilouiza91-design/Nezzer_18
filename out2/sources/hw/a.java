package hw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$fetchShadingOnVisible$1;
import java.util.Set;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements oa.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SearchBarModule$fetchShadingOnVisible$1 a;

    public a(SearchBarModule$fetchShadingOnVisible$1 searchBarModule$fetchShadingOnVisible$1) {
        this.a = searchBarModule$fetchShadingOnVisible$1;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103978961")) {
            iSurgeon.surgeon$dispatch("2103978961", new Object[]{this});
            return;
        }
        if (vw.e.a.f()) {
            System.out.println((Object) "ShadingRequest: onShaddingError");
        }
        invoke((Object) null, new IllegalStateException("getSearchShadding onShaddingError"));
    }

    public final void b(@Nullable JSONObject jSONObject) {
        Set setKeySet;
        Set setKeySet2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509555526")) {
            iSurgeon.surgeon$dispatch("-1509555526", new Object[]{this, jSONObject});
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sb = new StringBuilder("onShaddingSuccess keys=");
            sb.append((jSONObject == null || (setKeySet2 = jSONObject.keySet()) == null) ? 0 : setKeySet2.size());
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("ShadingRequest: ");
            StringBuilder sb3 = new StringBuilder("onShaddingSuccess keys=");
            sb3.append((jSONObject == null || (setKeySet = jSONObject.keySet()) == null) ? 0 : setKeySet.size());
            sb2.append(sb3.toString());
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        if (!(jSONObject != null)) {
            jSONObject = null;
        }
        invoke(jSONObject, (Object) null);
    }
}
