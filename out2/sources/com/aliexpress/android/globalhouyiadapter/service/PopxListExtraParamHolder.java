package com.aliexpress.android.globalhouyiadapter.service;

import aj1.j;
import android.taobao.windvane.connect.b;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ShipToParam;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.monitor.d;
import com.aliexpress.module.onboard.service.IOnboardService;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00072\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u000bJ\u001f\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u000eJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R(\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R(\u0010\u001c\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u0014\u0010 \u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0014\u0010!\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0016¨\u0006\""}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/PopxListExtraParamHolder;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "Lkotlin/l;", "updateExtParams", "(Ljava/util/Map;)V", "getPositionSign", "()Ljava/lang/String;", "getPositionId", "getDetailRuntimePullExtParam", "()Ljava/util/Map;", "Lcom/aliexpress/android/globalhouyiadapter/service/pojo/ShipToParam;", "getShipToParam", "()Lcom/aliexpress/android/globalhouyiadapter/service/pojo/ShipToParam;", "getExtKeyName", "getExtParam", "clearPopxListExt", PopxListExtraParamHolder.PopxListExtraParam, "Ljava/lang/String;", "positionSign", "positionId", "detialPoplayerRuntimePullExtParam", "Ljava/util/Map;", "COMMON_EXT_KEY", "commonExtParam", "extKeyName", "AFTER_PAY_EXT_POSITION_SIGN", "DETAIL_EXT_POSITION_SIGN", "MY_AE_EXT_POSITION_SIGN", "DETAIL_EXT_POSITION_ID", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PopxListExtraParamHolder {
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

    @NotNull
    public static final String PopxListExtraParam = "PopxListExtraParam";

    @Nullable
    private static Map<String, String> commonExtParam;

    @Nullable
    private static Map<String, String> detialPoplayerRuntimePullExtParam;

    @NotNull
    public static final PopxListExtraParamHolder INSTANCE = new PopxListExtraParamHolder();

    @NotNull
    private static String positionSign = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private static String positionId = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private static String extKeyName = InitSecurityBridge.BLANK_STRING;

    private PopxListExtraParamHolder() {
    }

    public final void clearPopxListExt() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185260670")) {
            iSurgeon.surgeon$dispatch("-1185260670", new Object[]{this});
            return;
        }
        positionSign = InitSecurityBridge.BLANK_STRING;
        extKeyName = InitSecurityBridge.BLANK_STRING;
        commonExtParam = null;
    }

    @Nullable
    public final Map<String, String> getDetailRuntimePullExtParam() {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "237973732")) {
            return (Map) iSurgeon.surgeon$dispatch("237973732", new Object[]{this});
        }
        synchronized (this) {
            map = "appDetailDeliveryPop".equals(positionId) ? detialPoplayerRuntimePullExtParam : null;
        }
        return map;
    }

    @NotNull
    public final String getExtKeyName() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242637914")) {
            return (String) iSurgeon.surgeon$dispatch("-242637914", new Object[]{this});
        }
        synchronized (this) {
            str = extKeyName;
        }
        return str;
    }

    @Nullable
    public final Map<String, String> getExtParam() {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516688372")) {
            return (Map) iSurgeon.surgeon$dispatch("-1516688372", new Object[]{this});
        }
        synchronized (this) {
            map = commonExtParam;
        }
        return map;
    }

    @NotNull
    public final String getPositionId() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843197985")) {
            return (String) iSurgeon.surgeon$dispatch("1843197985", new Object[]{this});
        }
        synchronized (this) {
            str = positionId;
        }
        return str;
    }

    @NotNull
    public final String getPositionSign() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158605053")) {
            return (String) iSurgeon.surgeon$dispatch("-158605053", new Object[]{this});
        }
        synchronized (this) {
            str = positionSign;
        }
        return str;
    }

    @NotNull
    public final ShipToParam getShipToParam() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463644963")) {
            return (ShipToParam) iSurgeon.surgeon$dispatch("463644963", new Object[]{this});
        }
        ShipToParam shipToParam = new ShipToParam();
        IOnboardService serviceInstance = c.getServiceInstance(IOnboardService.class);
        boolean zShouldShowShipToSnackBar = serviceInstance != null ? serviceInstance.shouldShowShipToSnackBar() : false;
        AtomicBoolean atomicBoolean = d.b;
        d.a.a.getClass();
        if (b.b && zShouldShowShipToSnackBar) {
            z = true;
        }
        shipToParam.setNewActivityDevice(z);
        return shipToParam;
    }

    public final void updateExtParams(@Nullable Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109375338")) {
            iSurgeon.surgeon$dispatch("2109375338", new Object[]{this, params});
            return;
        }
        if (params != null) {
            try {
                synchronized (this) {
                    try {
                        HashMap map = new HashMap();
                        map.putAll(params);
                        if (params.containsKey("positionSign")) {
                            String str = (String) map.get("positionSign");
                            if (str == null) {
                                str = InitSecurityBridge.BLANK_STRING;
                            }
                            positionSign = str;
                            if ("appAfterPayPoplayerRealTime".equals(str)) {
                                extKeyName = "orderPayParam";
                                commonExtParam = map;
                            } else if ("appDetailPoplayerRealTime".equals(positionSign)) {
                                extKeyName = "detailParam";
                                commonExtParam = map;
                            }
                            if (params.containsKey("positionExtKey")) {
                                String str2 = (String) map.get("positionExtKey");
                                if (str2 == null) {
                                    str2 = InitSecurityBridge.BLANK_STRING;
                                }
                                extKeyName = str2;
                                commonExtParam = map;
                            }
                        } else if (params.containsKey("positionId")) {
                            String str3 = (String) map.get("positionId");
                            if (str3 == null) {
                                str3 = InitSecurityBridge.BLANK_STRING;
                            }
                            positionId = str3;
                            if ("appDetailDeliveryPop".equals(str3)) {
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
