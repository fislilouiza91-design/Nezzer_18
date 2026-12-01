package r30;

import aj1.j;
import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l30.e;
import org.json.JSONObject;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends com.aliexpress.android.globalhouyi.trigger.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void A(Event event) {
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656417036")) {
            iSurgeon.surgeon$dispatch("1656417036", new Object[]{this, event});
            return;
        }
        if (event == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            map.put("uuid", InitSecurityBridge.BLANK_STRING);
            map.put("indexId", InitSecurityBridge.BLANK_STRING);
            String str2 = event.curPage;
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("pageName", str2);
            String str3 = event.uri;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("eventUri", str3);
            String str4 = event.curPageUrl;
            if (str4 != null) {
                str = str4;
            }
            map.put("curPageUrl", str);
            map.put("result", "UriNotInConfig");
            j.e("PageUri_NotMatched", map);
        } catch (Throwable th) {
            t30.j.b("PageConfigMgr_trackPageUriNotInConfig", th);
        }
    }

    public final void B(Event event, BaseConfigItem baseConfigItem, String str) {
        String str2;
        String str3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330112966")) {
            iSurgeon.surgeon$dispatch("1330112966", new Object[]{this, event, baseConfigItem, str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            String str5 = baseConfigItem.uuid;
            String str6 = InitSecurityBridge.BLANK_STRING;
            if (str5 == null) {
                str5 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("uuid", str5);
            String str7 = baseConfigItem.indexID;
            if (str7 == null) {
                str7 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("indexId", str7);
            if (event == null || (str2 = event.curPage) == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("pageName", str2);
            if (event == null || (str3 = event.uri) == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("eventUri", str3);
            if (event != null && (str4 = event.curPageUrl) != null) {
                str6 = str4;
            }
            map.put("curPageUrl", str6);
            map.put("result", str);
            j.e("Matched".equals(str) ? "PageUri_Matched" : "PageUri_NotMatched", map);
        } catch (Throwable th) {
            t30.j.b("PageConfigMgr_trackPageUriResult", th);
        }
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.b
    public final i e(Event event, List<BaseConfigItem> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197691615")) {
            return (i) iSurgeon.surgeon$dispatch("197691615", new Object[]{this, event, list, Boolean.valueOf(z)});
        }
        try {
            Map<String, List<BaseConfigItem>> mapF = f();
            if (t30.b.b()) {
                t30.b.O(event.uri, mapF != null ? mapF.keySet() : null);
            }
            ArrayList<BaseConfigItem> arrayList = new ArrayList<>();
            List<BaseConfigItem> list2 = mapF.get(event.uri);
            if (list2 != null) {
                List<BaseConfigItem> listB = b(list2, list);
                t30.b.N(listB.size(), event.uri);
                for (BaseConfigItem baseConfigItem : listB) {
                    if (baseConfigItem != null) {
                        if (a(baseConfigItem, event)) {
                            t30.b.G(baseConfigItem.uuid, event.uri);
                            B(event, baseConfigItem, "Matched");
                            arrayList.add(baseConfigItem);
                        } else {
                            t30.b.F(baseConfigItem.uuid, event.uri);
                            B(event, baseConfigItem, "ParamContainsFail");
                        }
                    }
                }
                t30.b.P(listB.size(), arrayList.size(), event.uri);
            } else {
                t30.b.Q(event.uri);
                A(event);
            }
            return c(event, arrayList, z);
        } catch (Throwable th) {
            f.h("PageConfigMgr.findValidConfigs.error.", th);
            return null;
        }
    }

    @Override // com.aliexpress.android.globalhouyi.trigger.b
    public final BaseConfigItem o(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1107580642")) {
            return (BaseConfigItem) iSurgeon.surgeon$dispatch("-1107580642", new Object[]{this, event});
        }
        Uri uri = Uri.parse(event.originUri);
        if (!"directly".equals(uri.getQueryParameter("openType"))) {
            return null;
        }
        JSONObject jSONObjectQ = q(uri);
        if (event.source == 3 && "true".equals(uri.getQueryParameter("hasExternalPopData")) && jSONObjectQ != null && event.param != null) {
            try {
                JSONObject jSONObject = new JSONObject(event.param);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectQ.put(next, jSONObject.get(next));
                }
            } catch (Exception e) {
                f.h("PageConfigMgr.parseEventUriConfig.json.put", e);
            }
        }
        BaseConfigItem baseConfigItem = (BaseConfigItem) JSON.parseObject(jSONObjectQ.toString(), BaseConfigItem.class);
        try {
            String strG = InternalTriggerController.g();
            HashMap map = new HashMap();
            map.put("uri", uri.getHost());
            map.put("error", "usingOpenTypeDirectly");
            map.put("page", strG);
            map.put("pageUrl", InternalTriggerController.d());
            map.put("type", "directly");
            map.put("uuid", baseConfigItem.uuid);
            map.put("indexID", baseConfigItem.uuid);
            map.put(ManifestProperty.FetchType.CONFIG, event.originUri);
            e.a().c(CyPrCtPickerV2ResultParams.TYPE_OTHER, strG, null, map);
        } catch (Throwable th) {
            f.h("PageConfigMgr.parseEventUriConfig.trackAction.error.", th);
        }
        baseConfigItem.pageInfo = p(jSONObjectQ.toString(), baseConfigItem.uuid);
        baseConfigItem.parseConfigParams();
        if (PopLayer.m().k() == null || !PopLayer.m().k().isHitBlackList(uri, baseConfigItem, this.c.getDirectlyBlackList())) {
            return baseConfigItem;
        }
        f.g("configCheck", baseConfigItem.uuid, "PageConfigMgr.parseEventUriConfig.HitBlackList.Ignore.", new Object[0]);
        return null;
    }

    public final void y(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514584881")) {
            iSurgeon.surgeon$dispatch("-1514584881", new Object[]{this, Integer.valueOf(i)});
        } else {
            c.L().I();
            t30.c.a().d(i);
        }
    }

    public final BaseConfigItem z(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1673201771") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("1673201771", new Object[]{this, str}) : a.a().b(str);
    }
}
