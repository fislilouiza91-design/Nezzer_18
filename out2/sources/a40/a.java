package a40;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a;

    static {
        a aVar = new a();
        a = aVar;
        EventCenter.b().e(aVar, new EventType[]{EventType.build("AEPopLayerRemoveAHEViewNotification", 19000)});
    }

    public final boolean a(@NotNull BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1770591902")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1770591902", new Object[]{this, baseConfigItem})).booleanValue();
        }
        i.f(baseConfigItem, "configItem");
        String str = baseConfigItem.uuid;
        if (f30.b.d().getPopCountsFor(i.l(str, "showDirectly_"), 0) < baseConfigItem.times) {
            return true;
        }
        b40.f.l("customPopCountReturn", str);
        return false;
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50986796")) {
            iSurgeon.surgeon$dispatch("-50986796", new Object[]{this, eventBean});
            return;
        }
        Object obj = eventBean == null ? null : eventBean.object;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        String string = jSONObject == null ? null : jSONObject.getString("activityUuid");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        Map<String, String> mapA = AEHouyiProcessor.s().A();
        String str = mapA != null ? mapA.get(string) : null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f30.b.d().b(i.l(JSON.parseObject(str).getString("uuid"), "showDirectly_"));
    }
}
