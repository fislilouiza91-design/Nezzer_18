package ds;

import android.net.Uri;
import as.f;
import as.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.TabHeaderModel;
import com.aliexpress.adc.utils.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sr.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ds.e
    public final void a(@NotNull g gVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868870749")) {
            iSurgeon.surgeon$dispatch("1868870749", new Object[]{this, gVar, str});
        } else {
            e.a.a(this, gVar, str);
        }
    }

    @Override // ds.e
    @Nullable
    public final f b(@NotNull g gVar, @NotNull String str, @NotNull as.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166655606")) {
            return (f) iSurgeon.surgeon$dispatch("-166655606", new Object[]{this, gVar, str, eVar});
        }
        i.f(gVar, "view");
        i.f(eVar, "request");
        Uri url = eVar.getUrl();
        i.e(url, "uri");
        if (!er.a.J(url)) {
            return null;
        }
        com.aliexpress.adc.utils.d.e("hit resistant cdn url = ".concat(str));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> requestHeaders = eVar.getRequestHeaders();
        i.e(requestHeaders, "request.requestHeaders");
        linkedHashMap.putAll(requestHeaders);
        linkedHashMap.put(TabHeaderModel.POSITION_STATIC, "true");
        Uri uriA = w.a.a(url, i0.k(new Pair[]{new Pair(TabHeaderModel.POSITION_STATIC, "true")}));
        h hVar = h.a;
        String string = uriA.toString();
        i.e(string, "newUrl.toString()");
        return hVar.f(linkedHashMap, string);
    }
}
