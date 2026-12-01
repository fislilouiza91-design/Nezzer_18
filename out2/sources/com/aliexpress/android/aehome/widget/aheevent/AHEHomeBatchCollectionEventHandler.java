package com.aliexpress.android.aehome.widget.aheevent;

import bg0.c;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.getcoupon.CouponCodeMsgMergeResult;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import j61.a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sv.e;
import sv.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 *2\u00020\u0001:\u0001+B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J_\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001f\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010)¨\u0006,"}, d2 = {"Lcom/aliexpress/android/aehome/ahe/aheevent/AHEHomeBatchCollectionEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Lsv/f;", "cb", "<init>", "(Lsv/f;)V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "putTrackParams", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/HashMap;)V", "jsonObject", "Lcom/aliexpress/android/aehome/ahe/aheevent/getcoupon/CouponCodeMsgMergeResult;", "couponCodeResult", "getResultTipString", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/aehome/ahe/aheevent/getcoupon/CouponCodeMsgMergeResult;)V", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "bizExtension", InitSecurityBridge.BLANK_STRING, "batchCollect", AsacHolder.ASAC, "getCouponCodeList", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;ZLjava/lang/String;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "TAG", "Ljava/lang/String;", "callback", "Lsv/f;", "Lcom/aliexpress/android/aehome/ahe/aheevent/getcoupon/CouponCodeMsgMergeResult;", "Companion", "a", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEHomeBatchCollectionEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_HOMEBATCHCOLLECTION = -2861973107341748822L;

    @Nullable
    private f callback;

    @NotNull
    private final String TAG = "AHEHomeBatchCollectionEventHandler";

    @NotNull
    private CouponCodeMsgMergeResult couponCodeResult = new CouponCodeMsgMergeResult();

    public static final class b implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-918424531")) {
                iSurgeon.surgeon$dispatch("-918424531", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1027336864")) {
                iSurgeon.surgeon$dispatch("-1027336864", new Object[]{this});
            }
        }
    }

    public AHEHomeBatchCollectionEventHandler(@Nullable f fVar) {
        this.callback = fVar;
    }

    private final void getCouponCodeList(AHERuntimeContext runtimeContext, JSONObject data, String bizExtension, boolean batchCollect, String asac, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699289964")) {
            iSurgeon.surgeon$dispatch("-699289964", new Object[]{this, runtimeContext, data, bizExtension, Boolean.valueOf(batchCollect), asac, params});
        } else if (batchCollect) {
            e.a(data, bizExtension, asac, params, runtimeContext, new WeakReference(this.callback), this.couponCodeResult);
        } else {
            e.b(data, bizExtension, asac, params, runtimeContext, new WeakReference(this.callback), this.couponCodeResult);
        }
    }

    private final void getResultTipString(JSONObject jsonObject, CouponCodeMsgMergeResult couponCodeResult) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1549521613")) {
            iSurgeon.surgeon$dispatch("1549521613", new Object[]{this, jsonObject, couponCodeResult});
            return;
        }
        if (jsonObject == null) {
            return;
        }
        JSONObject jSONObject = jsonObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONObject == null || (string = jSONObject.getString("successTip")) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        couponCodeResult.mergedSuccessMsg = string;
        JSONObject jSONObject2 = jsonObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject2 != null && (string2 = jSONObject2.getString("failedTip")) != null) {
            str = string2;
        }
        couponCodeResult.mergedErrorMsg = str;
    }

    private final void putTrackParams(JSONObject data, HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752422357")) {
            iSurgeon.surgeon$dispatch("1752422357", new Object[]{this, data, params});
            return;
        }
        String string = data.getString("uuid");
        if (string != null) {
            params.put("uuid", string);
        }
    }

    public void handleEvent(@NotNull p4.c event, @NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412167232")) {
            iSurgeon.surgeon$dispatch("-1412167232", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(args, "args");
        i.f(runtimeContext, "runtimeContext");
        JSONObject jSONObjectT = runtimeContext.t();
        try {
            if (!a.b().k()) {
                IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
                if (iGlobalHouyiService == null) {
                    return;
                }
                bg0.a.b(iGlobalHouyiService.getCurrentActivity(), new b());
                return;
            }
            getResultTipString(jSONObjectT, this.couponCodeResult);
            if (args.length < 4) {
                return;
            }
            f fVar = this.callback;
            if (fVar != null) {
                fVar.onNetRequestStarted();
            }
            String string = args[0].toString();
            String str2 = string == null ? InitSecurityBridge.BLANK_STRING : string;
            boolean zA = i.a(args[1].toString(), "true");
            int i = Integer.parseInt(args[2].toString());
            String string2 = args[3].toString();
            String str3 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
            HashMap<String, String> map = new HashMap<>();
            i.e(jSONObjectT, AHEWrapperView.DATA);
            putTrackParams(jSONObjectT, map);
            map.put("index", String.valueOf(i));
            map.put(AsacHolder.ASAC, str3);
            getCouponCodeList(runtimeContext, jSONObjectT, str2, zA, str3, map);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message != null) {
                str = message;
            }
            ke.i.u("HomeGetCouponException", h0.b(new Pair("errorMsg", str)));
            ToastUtil.b(com.aidc.immortal.a.a, 1, this.couponCodeResult.mergedErrorMsg);
        }
    }

    public void prepareBindEventWithArgs(@NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "517147970")) {
            iSurgeon.surgeon$dispatch("517147970", new Object[]{this, args, runtimeContext});
            return;
        }
        i.f(args, "args");
        i.f(runtimeContext, "runtimeContext");
        super.prepareBindEventWithArgs(args, runtimeContext);
    }
}
