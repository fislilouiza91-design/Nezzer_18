package je1;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.AEApp;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lje1/b;", "T", "Lcom/aliexpress/w/library/page/base/a;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpenWalletBaseNetScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletBaseNetScene.kt\ncom/aliexpress/w/library/page/open/api/OpenWalletBaseNetScene\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n1855#2,2:45\n*S KotlinDebug\n*F\n+ 1 OpenWalletBaseNetScene.kt\ncom/aliexpress/w/library/page/open/api/OpenWalletBaseNetScene\n*L\n25#1:45,2\n*E\n"})
public abstract class b<T> extends com.aliexpress.w.library.page.base.a<T> {
    public /* synthetic */ b(String str, String str2, String str3, int i12) {
        this(str, str2, (i12 & 4) != 0 ? "1.0" : str3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull String apiTag, @NotNull String apiName, @NotNull String apiVersion) {
        String source;
        super(apiTag, apiName, apiVersion);
        i.f(apiTag, "apiTag");
        i.f(apiName, "apiName");
        i.f(apiVersion, "apiVersion");
        pe1.a aVar = pe1.a.f65599a;
        JSONObject jSONObjectB = aVar.b();
        if (jSONObjectB != null) {
            Set<Map.Entry<String, Object>> setEntrySet = jSONObjectB.entrySet();
            i.e(setEntrySet, "ext.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getValue() instanceof String) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    i.d(value, "null cannot be cast to non-null type kotlin.String");
                    putRequest(str, (String) value);
                }
            }
        }
        OpenSourceData openSourceDataD = aVar.d();
        if (openSourceDataD != null && (source = openSourceDataD.getSource()) != null) {
            putRequest("source", source);
        }
        String strC = aVar.c();
        if (strC != null) {
            putRequest(OpenSourceData.BIZ_SCENE_URL, strC);
        }
        putRequest(CommonConstant.KEY_COUNTRY_CODE, tg0.e.q().g());
        AEApp aEApp = com.aidc.immortal.a.f8351a;
        if (aEApp != null) {
            putRequest("wua", h.g(aEApp));
        }
    }
}
