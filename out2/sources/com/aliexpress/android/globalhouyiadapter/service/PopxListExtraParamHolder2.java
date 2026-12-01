package com.aliexpress.android.globalhouyiadapter.service;

import aj1.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00072\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R(\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R(\u0010\u0016\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/PopxListExtraParamHolder2;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "Lkotlin/l;", "updateExtParams", "(Ljava/util/Map;)V", "getPositionSign", "()Ljava/lang/String;", "getExtKeyName", "getExtParam", "()Ljava/util/Map;", "clearPopxListExt", "positionSign", "Ljava/lang/String;", "positionId", "detialPoplayerRuntimePullExtParam", "Ljava/util/Map;", "COMMON_EXT_KEY", "commonExtParam", "extKeyName", "AFTER_PAY_EXT_POSITION_SIGN", "DETAIL_EXT_POSITION_SIGN", "MY_AE_EXT_POSITION_SIGN", "DETAIL_EXT_POSITION_ID", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PopxListExtraParamHolder2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String AFTER_PAY_EXT_POSITION_SIGN = "appAfterPayPoplayerRealTime";

    @NotNull
    public static final String COMMON_EXT_KEY = "positionExtKey";

    @NotNull
    public static final String DETAIL_EXT_POSITION_ID = "appDetailDeliveryPop";

    @NotNull
    public static final String DETAIL_EXT_POSITION_SIGN = "appDetailPoplayerRealTime";

    @NotNull
    public static final String MY_AE_EXT_POSITION_SIGN = "appMyAEPoplayerRealTime";

    @Nullable
    private static Map<String, ? extends Object> commonExtParam;

    @Nullable
    private static Map<String, ? extends Object> detialPoplayerRuntimePullExtParam;

    @NotNull
    public static final PopxListExtraParamHolder2 INSTANCE = new PopxListExtraParamHolder2();

    @NotNull
    private static String positionSign = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private static String positionId = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private static String extKeyName = InitSecurityBridge.BLANK_STRING;

    private PopxListExtraParamHolder2() {
    }

    public final void clearPopxListExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1338413802")) {
            iSurgeon.surgeon$dispatch("-1338413802", new Object[]{this});
            return;
        }
        positionSign = InitSecurityBridge.BLANK_STRING;
        extKeyName = InitSecurityBridge.BLANK_STRING;
        commonExtParam = null;
    }

    @NotNull
    public final String getExtKeyName() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064671290")) {
            return (String) iSurgeon.surgeon$dispatch("2064671290", new Object[]{this});
        }
        synchronized (this) {
            str = extKeyName;
        }
        return str;
    }

    @Nullable
    public final Map<String, Object> getExtParam() {
        Map<String, ? extends Object> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345153784")) {
            return (Map) iSurgeon.surgeon$dispatch("345153784", new Object[]{this});
        }
        synchronized (this) {
            map = commonExtParam;
        }
        return map;
    }

    @NotNull
    public final String getPositionSign() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962415255")) {
            return (String) iSurgeon.surgeon$dispatch("962415255", new Object[]{this});
        }
        synchronized (this) {
            str = positionSign;
        }
        return str;
    }

    public final void updateExtParams(@Nullable Map<String, ? extends Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121717246")) {
            iSurgeon.surgeon$dispatch("121717246", new Object[]{this, params});
            return;
        }
        if (params != null) {
            try {
                synchronized (this) {
                    try {
                        HashMap map = new HashMap();
                        map.putAll(params);
                        if (params.containsKey("positionSign")) {
                            Object obj = map.get("positionSign");
                            if (obj == null) {
                                obj = InitSecurityBridge.BLANK_STRING;
                            }
                            String str = (String) obj;
                            positionSign = str;
                            if ("appAfterPayPoplayerRealTime".equals(str)) {
                                extKeyName = "orderPayParam";
                                commonExtParam = map;
                            } else if ("appDetailPoplayerRealTime".equals(positionSign)) {
                                extKeyName = "detailParam";
                                commonExtParam = map;
                            }
                            if (params.containsKey("positionExtKey")) {
                                Object obj2 = map.get("positionExtKey");
                                if (obj2 == null) {
                                    obj2 = InitSecurityBridge.BLANK_STRING;
                                }
                                extKeyName = (String) obj2;
                                commonExtParam = map;
                            }
                        } else if (params.containsKey("positionId")) {
                            Object obj3 = map.get("positionId");
                            if (obj3 == null) {
                                obj3 = InitSecurityBridge.BLANK_STRING;
                            }
                            String str2 = (String) obj3;
                            positionId = str2;
                            if ("appDetailDeliveryPop".equals(str2)) {
                                detialPoplayerRuntimePullExtParam = map;
                            }
                        }
                        l lVar = l.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                HashMap map2 = new HashMap();
                map2.put("popTrackTag", "true");
                map2.put("errorMsg", i.l(InitSecurityBridge.BLANK_STRING, e.getMessage()));
                j.g("updateTimeLimitedBenefitExtParam", map2);
            }
        }
    }
}
