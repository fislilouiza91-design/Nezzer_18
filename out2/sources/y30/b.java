package y30;

import aj1.j;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import c40.h;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpresshd.home.ui.p;
import com.alibaba.aliexpresshd.home.ui.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiSearchImgResultCallback;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PlayDeliveryMaterialSchemaBean;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PlayDeliveryResult;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public static void a(IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback, String str, String str2, Ref.ObjectRef objectRef, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39683713")) {
            iSurgeon.surgeon$dispatch("-39683713", new Object[]{iGlobalHouyiSearchImgResultCallback, str, str2, objectRef, str3});
        } else {
            if (iGlobalHouyiSearchImgResultCallback == null) {
                return;
            }
            iGlobalHouyiSearchImgResultCallback.onSuccess(str, str2, (String) objectRef.element, str3);
        }
    }

    public static void b(Ref.ObjectRef objectRef) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902583036")) {
            iSurgeon.surgeon$dispatch("-1902583036", new Object[]{objectRef});
            return;
        }
        h.i();
        String str = (String) objectRef.element;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1818399270")) {
            iSurgeon2.surgeon$dispatch("-1818399270", new Object[]{a, str});
            return;
        }
        w30.a aVar = w30.a.a;
        int iC = aVar.c();
        i.l(Integer.valueOf(iC), "count = ");
        if (iC >= 1) {
            return;
        }
        if (x.f(str)) {
            IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
            if (iGlobalHouyiService == null) {
                j.d("ShakePop", "Pop_ShakeDataRequest_failed", android.taobao.windvane.jsbridge.c.a("reason", "other_error_popService_null", "popTrackTag", "true"));
                return;
            } else {
                aVar.e();
                if (str != null) {
                    Nav.d(iGlobalHouyiService.getCurrentActivity()).z(i.l(Uri.encode(str), "aecmd://app/showwebpop?url="));
                }
            }
        }
        j.d("RebateCode", "Pop_RebateCode_failed", android.taobao.windvane.jsbridge.c.a("reason", "data_invalid", "popTrackTag", "true"));
    }

    public static void c(IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240621514")) {
            iSurgeon.surgeon$dispatch("1240621514", new Object[]{iGlobalHouyiSearchImgResultCallback});
        } else {
            if (iGlobalHouyiSearchImgResultCallback == null) {
                return;
            }
            iGlobalHouyiSearchImgResultCallback.onFailure();
        }
    }

    public static void d(IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084054775")) {
            iSurgeon.surgeon$dispatch("-2084054775", new Object[]{iGlobalHouyiSearchImgResultCallback});
        } else {
            if (iGlobalHouyiSearchImgResultCallback == null) {
                return;
            }
            iGlobalHouyiSearchImgResultCallback.onFailure();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    public static l e(IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback, d61.f.e eVar) throws GdmBaseException {
        final IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback2;
        List<String> keywords;
        List<PlayDeliveryMaterialSchemaBean.ComponentInfoBean.SourcesBean> sources;
        List<PlayDeliveryMaterialSchemaBean.ComponentInfoBean.SourcesBean> sources2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907259573")) {
            return (l) iSurgeon.surgeon$dispatch("1907259573", new Object[]{iGlobalHouyiSearchImgResultCallback, eVar});
        }
        try {
            final String strRequest = new z30.f().request();
            PlayDeliveryResult playDeliveryResult = (PlayDeliveryResult) JSON.parseObject(strRequest, PlayDeliveryResult.class);
            i.l(strRequest, "result = ");
            if (playDeliveryResult == null || playDeliveryResult.isNotSuccess()) {
                new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.placeorder.biz.ui.a(iGlobalHouyiSearchImgResultCallback, 3));
            } else {
                b bVar = a;
                if (!bVar.f(playDeliveryResult)) {
                    new Handler(Looper.getMainLooper()).post(new p(iGlobalHouyiSearchImgResultCallback, 4));
                    return l.a;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = InitSecurityBridge.BLANK_STRING;
                if (playDeliveryResult.getModel() != null && playDeliveryResult.getModel().getMaterials() != null && playDeliveryResult.getModel().getMaterials().size() > 0) {
                    Iterator<PlayDeliveryResult.ModelBean.MaterialsBean> it = playDeliveryResult.getModel().getMaterials().iterator();
                    while (it.hasNext()) {
                        String materialSchema = it.next().getMaterialSchema();
                        if (materialSchema == null || materialSchema.length() == 0) {
                            iGlobalHouyiSearchImgResultCallback2 = iGlobalHouyiSearchImgResultCallback;
                            iGlobalHouyiSearchImgResultCallback = iGlobalHouyiSearchImgResultCallback2;
                        } else {
                            Object object = JSON.parseObject(materialSchema, PlayDeliveryMaterialSchemaBean.class);
                            i.e(object, "parseObject(materialSchema, PlayDeliveryMaterialSchemaBean::class.java)");
                            PlayDeliveryMaterialSchemaBean playDeliveryMaterialSchemaBean = (PlayDeliveryMaterialSchemaBean) object;
                            if (playDeliveryMaterialSchemaBean.getComponentInfo() != null) {
                                if (playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords() == null || (keywords = playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords()) == null || keywords.isEmpty()) {
                                    iGlobalHouyiSearchImgResultCallback2 = iGlobalHouyiSearchImgResultCallback;
                                    iGlobalHouyiSearchImgResultCallback = iGlobalHouyiSearchImgResultCallback2;
                                } else if (playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords().contains("POPLAYER")) {
                                    if (playDeliveryMaterialSchemaBean.getComponentInfo().getSources() != null && (sources = playDeliveryMaterialSchemaBean.getComponentInfo().getSources()) != null && !sources.isEmpty()) {
                                        for (PlayDeliveryMaterialSchemaBean.ComponentInfoBean.SourcesBean sourcesBean : playDeliveryMaterialSchemaBean.getComponentInfo().getSources()) {
                                            if (sourcesBean.getType().equals(DialogData.ActionBtn.ACTION_URL)) {
                                                objectRef.element = sourcesBean.getUrl() + "&popStorageKey=" + playDeliveryResult.getModel().getTrace().getPlayActivityId();
                                                break;
                                            }
                                        }
                                    }
                                } else if (playDeliveryMaterialSchemaBean.getComponentInfo().getKeywords().contains("SearchImgResult")) {
                                    if (playDeliveryMaterialSchemaBean.getComponentInfo().getSources() == null || (sources2 = playDeliveryMaterialSchemaBean.getComponentInfo().getSources()) == null || sources2.isEmpty()) {
                                        iGlobalHouyiSearchImgResultCallback2 = iGlobalHouyiSearchImgResultCallback;
                                    } else {
                                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                        objectRef2.element = InitSecurityBridge.BLANK_STRING;
                                        for (PlayDeliveryMaterialSchemaBean.ComponentInfoBean.SourcesBean sourcesBean2 : playDeliveryMaterialSchemaBean.getComponentInfo().getSources()) {
                                            if (sourcesBean2.getType().equals("zip")) {
                                                String url = sourcesBean2.getUrl();
                                                i.e(url, "item.url");
                                                objectRef2.element = url;
                                                break;
                                            }
                                        }
                                        final String componentCode = playDeliveryMaterialSchemaBean.getComponentInfo().getComponentCode();
                                        final String source_version = playDeliveryMaterialSchemaBean.getComponentInfo().getSource_version();
                                        iGlobalHouyiSearchImgResultCallback2 = iGlobalHouyiSearchImgResultCallback;
                                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: y30.a
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Ref.ObjectRef objectRef3 = objectRef2;
                                                b.a(iGlobalHouyiSearchImgResultCallback2, componentCode, source_version, objectRef3, strRequest);
                                            }
                                        });
                                    }
                                    iGlobalHouyiSearchImgResultCallback = iGlobalHouyiSearchImgResultCallback2;
                                }
                            }
                        }
                    }
                }
                if (x.c((String) objectRef.element)) {
                    return l.a;
                }
                bVar.g(String.valueOf(playDeliveryResult.getModel().getTrace().getPlayActivityId()), strRequest);
                new Handler(Looper.getMainLooper()).post(new q(objectRef, 2));
            }
        } catch (Exception e) {
            c40.l.a("getSearchImgResultActivity", e);
        }
        return l.a;
    }

    public final boolean f(PlayDeliveryResult playDeliveryResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82905782")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-82905782", new Object[]{this, playDeliveryResult})).booleanValue();
        }
        return playDeliveryResult.getModel().getTrace() != null && playDeliveryResult.getModel().getTrace().getPlayActivityId() > 0 && playDeliveryResult.getModel().getMaterials() != null && playDeliveryResult.getModel().getMaterials().size() > 0;
    }

    public final void g(String str, String str2) {
        JSONObject object;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545513907")) {
            iSurgeon.surgeon$dispatch("-1545513907", new Object[]{this, str, str2});
            return;
        }
        if (str2 == null || w.E(str2) || (object = JSON.parseObject(str2)) == null || (jSONObject = object.getJSONObject("model")) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = com.aidc.immortal.a.a.getSharedPreferences("AE_POP_STORAGE", 0).edit();
        editorEdit.putString(i.l(str, "AE_POP_STORAGE_"), jSONObject.toJSONString());
        editorEdit.apply();
    }

    public final void h(@Nullable IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487637683")) {
            iSurgeon.surgeon$dispatch("-487637683", new Object[]{this, iGlobalHouyiSearchImgResultCallback});
        } else {
            d61.e.b().b(new com.aliexpress.android.aehome.page.repo.a(iGlobalHouyiSearchImgResultCallback, 3));
        }
    }
}
