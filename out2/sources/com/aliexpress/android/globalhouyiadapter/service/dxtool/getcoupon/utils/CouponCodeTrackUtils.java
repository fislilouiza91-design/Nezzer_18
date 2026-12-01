package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.utils;

import aj1.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.InnerTrackUtil;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00072\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/dxtool/getcoupon/utils/CouponCodeTrackUtils;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "params", "Lkotlin/l;", "appendUUID", "(Lcom/alibaba/fastjson/JSONObject;Ljava/util/HashMap;)V", "appendTrackParam", "Ljava/lang/Exception;", "e", "trackException", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/Exception;)V", "key", "trackParam", "trackFlow", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", "trackData", "trackGetFail", "(Lcom/aliexpress/service/task/task/BusinessResult;Ljava/lang/Object;)V", "message", "trackOpenWalletFail", "(Ljava/lang/String;Ljava/lang/Object;)V", "trackWalletOpenSuccess", "(Ljava/lang/Object;)V", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CouponCodeTrackUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CouponCodeTrackUtils INSTANCE = new CouponCodeTrackUtils();

    private CouponCodeTrackUtils() {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void appendTrackParam(@Nullable JSONObject data, @NotNull HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865592038")) {
            iSurgeon.surgeon$dispatch("865592038", new Object[]{this, data, params});
            return;
        }
        i.f(params, "params");
        if (data == null) {
            return;
        }
        for (Map.Entry entry : data.entrySet()) {
            Object key = entry.getKey();
            i.e(key, "it.key");
            Object value = entry.getValue();
            params.put(key, value == null ? null : value.toString());
        }
    }

    public final void appendUUID(@NotNull JSONObject data, @NotNull HashMap<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173438253")) {
            iSurgeon.surgeon$dispatch("173438253", new Object[]{this, data, params});
            return;
        }
        i.f(data, AHEWrapperView.DATA);
        i.f(params, "params");
        String string = data.getString("uuid");
        if (string != null) {
            params.put("uuid", string);
        }
        InnerTrackUtil.putTrackParam(params, data);
    }

    public final void trackException(@NotNull JSONObject data, @NotNull Exception e) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18520049")) {
            iSurgeon.surgeon$dispatch("18520049", new Object[]{this, data, e});
            return;
        }
        i.f(data, AHEWrapperView.DATA);
        i.f(e, "e");
        HashMap<String, String> map = new HashMap<>();
        map.put("popTrackTag", "true");
        map.put("errorMsg", e.getMessage());
        InnerTrackUtil.putTrackParam(map, data);
        trackFlow("DXCouponGetException", map);
        HashMap map2 = new HashMap();
        map2.put("popTrackTag", "true");
        if (e.getMessage() != null) {
            map2.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e.getMessage()));
        }
        j.g("CouponGetException", map2);
    }

    public final void trackFlow(@NotNull String key, @NotNull HashMap<String, String> trackParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776006057")) {
            iSurgeon.surgeon$dispatch("-1776006057", new Object[]{this, key, trackParam});
            return;
        }
        i.f(key, "key");
        i.f(trackParam, "trackParam");
        trackParam.put("popTrackTag", "true");
        j.e(key, trackParam);
    }

    public final void trackGetFail(@NotNull BusinessResult result, @Nullable Object trackData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709395873")) {
            iSurgeon.surgeon$dispatch("1709395873", new Object[]{this, result, trackData});
            return;
        }
        i.f(result, "result");
        Pair pair = new Pair(TrackConst.HOUYI_TRACK, trackData == null ? null : trackData.toString());
        Pair pair2 = new Pair("resultCode", String.valueOf(result.mResultCode));
        Exception exception = result.getException();
        ke.i.F(InitPoplayer.TAG, TrackConst.EVENT_COUPON_GET_FAILED, i0.k(new Pair[]{pair, pair2, new Pair("resultMsg", exception != null ? exception.getMessage() : null)}));
    }

    public final void trackOpenWalletFail(@Nullable String message, @Nullable Object trackData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-653374427")) {
            iSurgeon.surgeon$dispatch("-653374427", new Object[]{this, message, trackData});
            return;
        }
        Pair pair = new Pair(TrackConst.HOUYI_TRACK, trackData == null ? null : trackData.toString());
        if (message == null) {
            message = InitSecurityBridge.BLANK_STRING;
        }
        ke.i.F(InitPoplayer.TAG, TrackConst.EVENT_COUPON_OPEN_WALLET_FAIL, i0.k(new Pair[]{pair, new Pair("resultMsg", message)}));
    }

    public final void trackWalletOpenSuccess(@Nullable Object trackData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100771078")) {
            iSurgeon.surgeon$dispatch("1100771078", new Object[]{this, trackData});
        } else {
            ke.i.F(InitPoplayer.TAG, TrackConst.EVENT_COUPON_OPEN_WALLET_SUCCESS, i0.k(new Pair[]{new Pair(TrackConst.HOUYI_TRACK, trackData == null ? null : trackData.toString())}));
        }
    }
}
