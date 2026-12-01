package h40;

import aj1.j;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import c40.h;
import c40.l;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpresshd.home.ui.g;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PlayDeliveryMaterialSchemaBean;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PlayDeliveryResult;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static f c;

    @Nullable
    public static Map<String, String> e;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final Handler d = new Handler(Looper.getMainLooper());

    static {
        e = new LinkedHashMap();
        AEApp aEApp = com.aidc.immortal.a.a;
        i.e(aEApp, "getContext()");
        c = new f(aEApp);
        e = OrangeConfig.getInstance().getConfigs("pop_shake_config");
    }

    public static void a(Ref.ObjectRef objectRef) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600631017")) {
            iSurgeon.surgeon$dispatch("1600631017", new Object[]{objectRef});
            return;
        }
        h.i();
        b bVar = a;
        String str = (String) objectRef.element;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-751512861")) {
            iSurgeon2.surgeon$dispatch("-751512861", new Object[]{bVar, str});
        } else if (x.f(str)) {
            IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
            if (iGlobalHouyiService == null) {
                j.d("ShakePop", "Pop_ShakeDataRequest_failed", android.taobao.windvane.jsbridge.c.a("reason", "other_error_popService_null", "popTrackTag", "true"));
            } else {
                try {
                    bVar.m("readyToShow");
                    if (str != null) {
                        Nav.d(iGlobalHouyiService.getCurrentActivity()).z("aecmd://app/showwebpop?url=" + ((Object) Uri.encode(str)) + "&bizType=shake");
                    }
                } catch (Exception e2) {
                    l.a("shakeOnEventTriggered", e2);
                }
                d61.e.b().b(new androidx.room.j());
            }
        } else {
            j.d("ShakePop", "Pop_ShakeDataRequest_failed", android.taobao.windvane.jsbridge.c.a("reason", "data_invalid", "popTrackTag", "true"));
        }
        b.set(false);
    }

    public static kotlin.l b(d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41797506")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("41797506", new Object[]{eVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "313665464")) {
            iSurgeon2.surgeon$dispatch("313665464", new Object[]{a});
        } else {
            Map<String, String> map = e;
            if (map != null && !map.isEmpty() && "false".equals(OrangeConfig.getInstance().getConfig("pop_shake_config", "shake_reaction", "false"))) {
                f fVar = c;
                if (fVar != null) {
                    fVar.a();
                }
                d.a.c();
            }
        }
        return kotlin.l.a;
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581975181")) {
            iSurgeon.surgeon$dispatch("-581975181", new Object[0]);
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        i.e(aEApp, "getContext()");
        c = new f(aEApp);
        e = OrangeConfig.getInstance().getConfigs("pop_shake_config");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    public static kotlin.l d(d61.f.e eVar) throws GdmBaseException {
        PlayDeliveryResult.ModelBean model;
        PlayDeliveryResult.ModelBean.DataBean data;
        PlayDeliveryResult.ModelBean model2;
        List<PlayDeliveryResult.ModelBean.MaterialsBean> materials;
        List<String> keywords;
        List<PlayDeliveryMaterialSchemaBean.ComponentInfoBean.SourcesBean> sources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703946390")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1703946390", new Object[]{eVar});
        }
        b bVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1122640919")) {
            iSurgeon2.surgeon$dispatch("-1122640919", new Object[]{bVar});
        } else {
            Map<String, String> map = e;
            if (map != null && !map.isEmpty() && "true".equals(OrangeConfig.getInstance().getConfig("pop_shake_config", "shake_reaction", "false"))) {
                f fVar = c;
                if (fVar != null) {
                    fVar.a();
                }
                d.a.c();
            }
        }
        AtomicBoolean atomicBoolean = b;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1661116816")) {
            iSurgeon3.surgeon$dispatch("-1661116816", new Object[]{bVar});
        } else {
            z30.e eVar2 = new z30.e();
            eVar2.b();
            j.d("ShakePop", "Pop_ShakeDataRequest", i0.k(new Pair[]{new Pair("popTrackTag", "true")}));
            try {
                bVar.m("mtopSend");
                String strRequest = eVar2.request();
                PlayDeliveryResult playDeliveryResult = (PlayDeliveryResult) JSON.parseObject(strRequest, PlayDeliveryResult.class);
                if (bVar.g(playDeliveryResult)) {
                    try {
                        bVar.m("mtopSuccess");
                    } catch (Exception e2) {
                        l.a("shakeOnEventTriggered", e2);
                    }
                    Integer numValueOf = null;
                    String landing_page_url = (playDeliveryResult == null || (model = playDeliveryResult.getModel()) == null || (data = model.getData()) == null) ? null : data.getLanding_page_url();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = InitSecurityBridge.BLANK_STRING;
                    if (((playDeliveryResult == null || (model2 = playDeliveryResult.getModel()) == null) ? null : model2.getMaterials()) != null) {
                        PlayDeliveryResult.ModelBean model3 = playDeliveryResult.getModel();
                        if (model3 != null && (materials = model3.getMaterials()) != null) {
                            numValueOf = Integer.valueOf(materials.size());
                        }
                        i.c(numValueOf);
                        if (numValueOf.intValue() > 0) {
                            Iterator<PlayDeliveryResult.ModelBean.MaterialsBean> it = playDeliveryResult.getModel().getMaterials().iterator();
                            while (it.hasNext()) {
                                String materialSchema = it.next().getMaterialSchema();
                                if (materialSchema != null && materialSchema.length() != 0) {
                                    Object object = JSON.parseObject(materialSchema, PlayDeliveryMaterialSchemaBean.class);
                                    i.e(object, "parseObject(materialSchema, PlayDeliveryMaterialSchemaBean::class.java)");
                                    PlayDeliveryMaterialSchemaBean playDeliveryMaterialSchemaBean = (PlayDeliveryMaterialSchemaBean) object;
                                    if (playDeliveryMaterialSchemaBean.getComponentInfo() != null && playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords() != null && (keywords = playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords()) != null && !keywords.isEmpty() && playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords().contains("POPLAYER") && playDeliveryMaterialSchemaBean.getComponentInfo().getSources() != null && (sources = playDeliveryMaterialSchemaBean.getComponentInfo().getSources()) != null && !sources.isEmpty()) {
                                        for (PlayDeliveryMaterialSchemaBean.ComponentInfoBean.SourcesBean sourcesBean : playDeliveryMaterialSchemaBean.getComponentInfo().getSources()) {
                                            if (sourcesBean.getType().equals(DialogData.ActionBtn.ACTION_URL)) {
                                                String url = sourcesBean.getUrl();
                                                i.e(url, "item.url");
                                                objectRef.element = url;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (x.c((String) objectRef.element)) {
                        atomicBoolean.set(false);
                    } else {
                        bVar.j(strRequest);
                        d.post(new g(objectRef, 3));
                        bVar.i(landing_page_url);
                    }
                } else {
                    atomicBoolean.set(false);
                }
            } catch (Exception e3) {
                l.a("requestPopAndOpen", e3);
                atomicBoolean.set(false);
            }
        }
        return kotlin.l.a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "719787850")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("719787850", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("pop_shake_config", "preloadSwitch", InitSecurityBridge.BLANK_STRING);
        if (config == null || w.E(config)) {
            return false;
        }
        return "true".equals(config);
    }

    public final boolean f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "765878356")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("765878356", new Object[]{this, str})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("pop_shake_config", "targetEventPageRegex", InitSecurityBridge.BLANK_STRING);
        if (config == null || w.E(config)) {
            return false;
        }
        String strB = PopLayer.m().b(PopLayer.m().r());
        if (strB == null || w.E(strB)) {
            return h(str, config);
        }
        return h(str, config) && !h(strB, config);
    }

    public final boolean g(PlayDeliveryResult playDeliveryResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110638495")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1110638495", new Object[]{this, playDeliveryResult})).booleanValue();
        }
        return (playDeliveryResult == null || playDeliveryResult.getModel().getTrace() == null || playDeliveryResult.getModel().getTrace().getPlayActivityId() <= 0 || playDeliveryResult.getModel().getMaterials() == null || playDeliveryResult.getModel().getMaterials().size() <= 0) ? false : true;
    }

    public final boolean h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906035212")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-906035212", new Object[]{this, str, str2})).booleanValue();
        }
        if (str != null) {
            try {
                if (!w.E(str) && str2 != null && !w.E(str2)) {
                    Pattern patternCompile = Pattern.compile(str2);
                    i.e(patternCompile, "compile(regex)");
                    Matcher matcher = patternCompile.matcher(str);
                    i.e(matcher, "pattern.matcher(input)");
                    return matcher.matches();
                }
            } catch (Exception e2) {
                l.a("isUrlMatched", e2);
            }
        }
        return false;
    }

    public final void i(String str) {
        IAdcService iAdcService;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350225983")) {
            iSurgeon.surgeon$dispatch("1350225983", new Object[]{this, str});
            return;
        }
        try {
            if (e() && str != null && !w.E(str) && f(str) && (iAdcService = (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class)) != null) {
                iAdcService.startPreRender(str, "pop", null);
            }
        } catch (Exception e2) {
            l.a("preloadTarget", e2);
        }
    }

    public final void j(String str) {
        JSONObject object;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868978124")) {
            iSurgeon.surgeon$dispatch("868978124", new Object[]{this, str});
            return;
        }
        if (str == null || w.E(str) || (object = JSON.parseObject(str)) == null || (jSONObject = object.getJSONObject("model")) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = com.aidc.immortal.a.a.getSharedPreferences("AE_POP_STORAGE", 0).edit();
        editorEdit.putString("AE_POP_STORAGE_AEMotionShake", jSONObject.toJSONString());
        editorEdit.apply();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1981479013")) {
            iSurgeon.surgeon$dispatch("1981479013", new Object[]{this});
        } else {
            EventCenter.b().e(this, new EventType[]{EventType.build("AEMotionShakeEnded", 183784)});
            d.postDelayed(new a(), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }

    public final void l(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1375929210")) {
            iSurgeon.surgeon$dispatch("1375929210", new Object[]{this, str, str2});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("reason", str2);
        linkedHashMap.put("popTrackTag", "true");
        j.e(str, linkedHashMap);
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1219562410")) {
            iSurgeon.surgeon$dispatch("1219562410", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("curUrl", PopLayer.m().b(PopLayer.m().r()));
        map2.put("curUri", PopLayer.m().s());
        map.put(PhotoPickerActivity.BIZ_CODE, "ShakePOP");
        map.put("sceneCode", str);
        map.put("params", JSON.toJSONString(map2));
        map.put("popTrackTag", "true");
        j.e("AEUGBizTriggerEvent", map);
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995610872")) {
            iSurgeon.surgeon$dispatch("-1995610872", new Object[]{this});
            return;
        }
        try {
            m("shake");
        } catch (Exception e2) {
            l.a("shakeOnEventTriggered", e2);
        }
        d61.e.b().b(new androidx.recyclerview.widget.c(3));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    public void onEventHandler(@Nullable EventBean eventBean) {
        boolean zBooleanValue;
        boolean zU;
        String curUri;
        boolean zH;
        String strB;
        boolean zBooleanValue2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443778694")) {
            iSurgeon.surgeon$dispatch("-1443778694", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null && i.a(eventBean.getEventName(), "AEMotionShakeEnded")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "1998551880");
            AtomicBoolean atomicBoolean = b;
            if (zSupport) {
                zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("1998551880", new Object[]{this})).booleanValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1945568268") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1945568268", new Object[]{this})).booleanValue() : ib0.a.c().a("setting_switch_shake_and_win", true)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1372489595")) {
                        zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1372489595", new Object[]{this})).booleanValue();
                    } else {
                        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("pop_shake_config");
                        e = configs;
                        if (configs == null || configs.isEmpty()) {
                            zBooleanValue = false;
                        } else {
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                String config = OrangeConfig.getInstance().getConfig("pop_shake_config", "startTimeStamp", "0");
                                i.e(config, "getInstance()\n                .getConfig(POP_SHAKE_ORANGE_CONFIG, POP_SHAKE_ORANGE_CONFIG_KEY_START, \"0\")");
                                long j = Long.parseLong(config);
                                String config2 = OrangeConfig.getInstance().getConfig("pop_shake_config", "endTimeStamp", "0");
                                i.e(config2, "getInstance()\n                .getConfig(POP_SHAKE_ORANGE_CONFIG, POP_SHAKE_ORANGE_CONFIG_KEY_END, \"0\")");
                                long j2 = Long.parseLong(config2);
                                if (j > jCurrentTimeMillis || jCurrentTimeMillis > j2) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                            } catch (Exception e2) {
                                l.a("checkStartEndTime", e2);
                            }
                        }
                    }
                    if (zBooleanValue) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-1004098987")) {
                            zU = ((Boolean) iSurgeon5.surgeon$dispatch("-1004098987", new Object[]{this})).booleanValue();
                        } else {
                            String config3 = OrangeConfig.getInstance().getConfig("pop_shake_config", "blockShakePageUri", InitSecurityBridge.BLANK_STRING);
                            zU = (config3 == null || w.E(config3) || (curUri = o30.b.c().getCurUri()) == null || w.E(curUri)) ? false : w.u(config3, curUri, false);
                        }
                        if (zU) {
                            l("AEUGShakePopTriggerFailed", "invalidPage");
                        } else {
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "1100428419")) {
                                zH = ((Boolean) iSurgeon6.surgeon$dispatch("1100428419", new Object[]{this})).booleanValue();
                            } else {
                                String config4 = OrangeConfig.getInstance().getConfig("pop_shake_config", "blockShakePageUrlRegex", InitSecurityBridge.BLANK_STRING);
                                zH = (config4 == null || w.E(config4) || (strB = PopLayer.m().b(PopLayer.m().r())) == null || w.E(strB)) ? false : h(strB, config4);
                            }
                            if (zH) {
                                l("AEUGShakePopTriggerFailed", "invalidPage");
                            } else if (atomicBoolean.get()) {
                                l("AEUGShakePopTriggerFailed", "isLoading");
                            } else {
                                zBooleanValue2 = true;
                            }
                        }
                    } else {
                        l("AEUGShakePopTriggerFailed", "invalidTime");
                    }
                } else {
                    l("AEUGForbidShakePop", InitSecurityBridge.BLANK_STRING);
                }
            }
            if (zBooleanValue2) {
                atomicBoolean.set(true);
                n();
            }
        }
    }
}
