package com.aliexpress.android.globalhouyi.trigger;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.misc.PopMiscInfoFileHelper;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.track.module.OnePopModule;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.net.URLDecoder;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CommonConfigRule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum ConfigStatus {
        INVALIED,
        VALIED,
        VALIED_BUT_UNSTARTED
    }

    /* JADX WARN: Code duplicated, block: B:126:0x034a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0194  */
    /* JADX WARN: Code duplicated, block: B:56:0x019d  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ec  */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean] */
    public static ConfigStatus a(k kVar, boolean z) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        ISurgeon iSurgeon;
        boolean zBooleanValue3;
        long startTimeStamp;
        long endTimeStamp;
        int i;
        boolean zE;
        boolean zBooleanValue4;
        boolean zC;
        BaseConfigItem.ProtocolCheck protocolCheck;
        boolean z2;
        boolean zB;
        boolean zBooleanValue5;
        boolean zBooleanValue6;
        int iCheckConfigFrequencyInfo;
        boolean z3 = true;
        ?? r5 = 1;
        i = 1;
        int i2 = 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-872096227")) {
            return (ConfigStatus) iSurgeon2.surgeon$dispatch("-872096227", new Object[]{kVar, Boolean.valueOf(z)});
        }
        BaseConfigItem baseConfigItemW = kVar.w();
        Event eventY = kVar.y();
        ConfigStatus configStatus = ConfigStatus.INVALIED;
        t30.b.h(baseConfigItemW.uuid, baseConfigItemW.indexID);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1875235324")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1875235324", new Object[]{baseConfigItemW})).booleanValue();
        } else if (baseConfigItemW.appear) {
            t30.f.f("CommonConfigRule.checkAppear.UUID{%s}.ignoreTime", baseConfigItemW.uuid);
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        String str = InitSecurityBridge.BLANK_STRING;
        if (zBooleanValue) {
            configStatus = ConfigStatus.VALIED;
            t30.b.d(baseConfigItemW.uuid, true);
            t30.b.K(baseConfigItemW.uuid, true, false);
            baseConfigItemW = baseConfigItemW;
        } else {
            t30.b.d(baseConfigItemW.uuid, false);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-219273832")) {
                zBooleanValue2 = ((Boolean) iSurgeon4.surgeon$dispatch("-219273832", new Object[]{eventY, baseConfigItemW})).booleanValue();
            } else {
                long startTimeStamp2 = baseConfigItemW.getStartTimeStamp();
                long endTimeStamp2 = baseConfigItemW.getEndTimeStamp();
                if (eventY.source == 3 && (startTimeStamp2 == Long.MAX_VALUE || endTimeStamp2 == Long.MAX_VALUE)) {
                    zBooleanValue2 = true;
                } else {
                    if (endTimeStamp2 <= startTimeStamp2) {
                        t30.f.g("configCheck", baseConfigItemW.uuid, "CommonConfigRule.checkTimeAndRescheduleIfNeed.error.endTime<=startTime", new Object[0]);
                        zBooleanValue2 = false;
                    } else {
                        long jF = PopLayer.m().f();
                        if (jF <= startTimeStamp2 || jF >= endTimeStamp2) {
                            baseConfigItemW = baseConfigItemW;
                            t30.f.f("CommonConfigRule.checkTimeAndRescheduleIfNeed.indexId{%s}.return.outOfTime", baseConfigItemW.indexID);
                        } else {
                            BaseConfigItem.DisableTimeParam[] disableTimeParamArr = baseConfigItemW.disableTimeConfigs;
                            if (disableTimeParamArr != null) {
                                int length = disableTimeParamArr.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        BaseConfigItem.DisableTimeParam disableTimeParam = disableTimeParamArr[i3];
                                        if (disableTimeParam == null) {
                                            baseConfigItemW = baseConfigItemW;
                                        } else {
                                            long startTimeStamp3 = disableTimeParam.getStartTimeStamp();
                                            BaseConfigItem baseConfigItem = baseConfigItemW;
                                            long endTimeStamp3 = disableTimeParam.getEndTimeStamp();
                                            if (endTimeStamp3 <= startTimeStamp3) {
                                                baseConfigItemW = baseConfigItem;
                                                t30.f.g("configCheck", baseConfigItemW.uuid, "CommonConfigRule.checkTimeAndRescheduleIfNeed.error.indexId{%s}.disableEndTime<=disableStartTime", baseConfigItemW.indexID);
                                                l30.d.b("CommonConfigRule.checkTimeAndRescheduleIfNeed.timeError.", null, baseConfigItemW);
                                            } else {
                                                baseConfigItemW = baseConfigItem;
                                                if (jF >= startTimeStamp3 && jF < endTimeStamp3) {
                                                    HashMap map = new HashMap();
                                                    map.put("curTime", jF + InitSecurityBridge.BLANK_STRING);
                                                    map.put("disableStartTime", a50.a.d(new StringBuilder(), startTimeStamp3, InitSecurityBridge.BLANK_STRING));
                                                    map.put("disableEndTime", endTimeStamp3 + InitSecurityBridge.BLANK_STRING);
                                                    l30.d.b("CommonConfigRule.checkTimeAndRescheduleIfNeed.hitDisableTime.", map, baseConfigItemW);
                                                    z3 = true;
                                                    t30.f.g("configCheck", baseConfigItemW.uuid, "CommonConfigRule.checkTimeAndRescheduleIfNeed.indexId{%s}.return.inDisableTime", baseConfigItemW.indexID);
                                                }
                                            }
                                            i2 = 1;
                                        }
                                        i3 += i2;
                                        baseConfigItemW = baseConfigItemW;
                                        i2 = i2;
                                    }
                                }
                            }
                            baseConfigItemW = baseConfigItemW;
                            Object[] objArr = new Object[i2];
                            objArr[0] = baseConfigItemW.indexID;
                            t30.f.f("CommonConfigRule.checkTimeAndRescheduleIfNeed.indexId{%s}.return.timeToStart", objArr);
                            zBooleanValue2 = true;
                            r5 = i2;
                        }
                        zBooleanValue2 = false;
                        r5 = z3;
                    }
                    if (zBooleanValue2) {
                        configStatus = ConfigStatus.VALIED;
                        t30.b.K(baseConfigItemW.uuid, r5, false);
                    } else {
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1009633616")) {
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = eventY;
                            objArr2[r5] = baseConfigItemW;
                            zBooleanValue3 = ((Boolean) iSurgeon.surgeon$dispatch("1009633616", objArr2)).booleanValue();
                        } else if (2 == eventY.source) {
                            startTimeStamp = baseConfigItemW.getStartTimeStamp();
                            endTimeStamp = baseConfigItemW.getEndTimeStamp();
                            long jF2 = PopLayer.m().f();
                            if (startTimeStamp < endTimeStamp || jF2 >= startTimeStamp) {
                                zBooleanValue3 = false;
                            } else {
                                zBooleanValue3 = true;
                            }
                        } else {
                            zBooleanValue3 = false;
                        }
                        if (zBooleanValue3) {
                            configStatus = ConfigStatus.VALIED_BUT_UNSTARTED;
                            t30.b.K(baseConfigItemW.uuid, false, true);
                            t30.k.h(kVar, "Unstarted");
                        } else {
                            t30.b.K(baseConfigItemW.uuid, false, false);
                            t30.k.h(kVar, "startTimeOrEndTimeIsError");
                        }
                    }
                }
            }
            if (zBooleanValue2) {
                configStatus = ConfigStatus.VALIED;
                t30.b.K(baseConfigItemW.uuid, r5, false);
            } else {
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1009633616")) {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = eventY;
                    objArr3[r5] = baseConfigItemW;
                    zBooleanValue3 = ((Boolean) iSurgeon.surgeon$dispatch("1009633616", objArr3)).booleanValue();
                } else if (2 == eventY.source) {
                    startTimeStamp = baseConfigItemW.getStartTimeStamp();
                    endTimeStamp = baseConfigItemW.getEndTimeStamp();
                    long jF3 = PopLayer.m().f();
                    if (startTimeStamp < endTimeStamp) {
                        zBooleanValue3 = false;
                    } else {
                        zBooleanValue3 = false;
                    }
                } else {
                    zBooleanValue3 = false;
                }
                if (zBooleanValue3) {
                    configStatus = ConfigStatus.VALIED_BUT_UNSTARTED;
                    t30.b.K(baseConfigItemW.uuid, false, true);
                    t30.k.h(kVar, "Unstarted");
                } else {
                    t30.b.K(baseConfigItemW.uuid, false, false);
                    t30.k.h(kVar, "startTimeOrEndTimeIsError");
                }
            }
        }
        ConfigStatus configStatus2 = ConfigStatus.VALIED;
        if (configStatus == configStatus2) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "666846308")) {
                iCheckConfigFrequencyInfo = ((Integer) iSurgeon5.surgeon$dispatch("666846308", new Object[]{baseConfigItemW})).intValue();
            } else {
                iCheckConfigFrequencyInfo = com.aliexpress.android.globalhouyi.info.frequency.c.r().checkConfigFrequencyInfo(baseConfigItemW);
                t30.f.g("configCheck", baseConfigItemW.uuid, "checkFrequency.result=%s.", Integer.valueOf(iCheckConfigFrequencyInfo));
            }
            if (iCheckConfigFrequencyInfo == 4 || iCheckConfigFrequencyInfo == 2) {
                configStatus2 = ConfigStatus.INVALIED;
                t30.k.h(kVar, iCheckConfigFrequencyInfo == 4 ? "frequencyCheck_unableSection" : "frequencyCheck_notStarted");
            }
            i = iCheckConfigFrequencyInfo;
        } else {
            configStatus2 = configStatus;
            i = -1;
        }
        try {
            zE = PopLayer.m().E(baseConfigItemW);
        } catch (Throwable th) {
            t30.f.h("CommonConfigRule.checkConfigItemStatus.isValidConfigBeforeMonitor.error.", th);
            zE = true;
        }
        t30.b.S(baseConfigItemW.uuid, zE);
        if (!zE) {
            t30.b.g(baseConfigItemW.uuid, "INVALIED(validConfigBeforeMonitor)");
            return b(kVar, "isValidConfigBeforeMonitor", false);
        }
        if (configStatus2 == ConfigStatus.VALIED) {
            if (z) {
                kVar.i().G = PopLayer.m().g(false);
                kVar.i().F = r30.c.L().p();
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            boolean zBooleanValue7 = InstrumentAPI.support(iSurgeon6, "-1868954992") ? ((Boolean) iSurgeon6.surgeon$dispatch("-1868954992", new Object[]{baseConfigItemW})).booleanValue() : d(baseConfigItemW.appVersions, PopLayer.m().h().getCurAppVersion(PopLayer.m().c()));
            t30.b.c(baseConfigItemW.uuid, zBooleanValue7);
            if (!zBooleanValue7) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(appVersion)");
                return b(kVar, "appVersion", z);
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            boolean zBooleanValue8 = InstrumentAPI.support(iSurgeon7, "-692707755") ? ((Boolean) iSurgeon7.surgeon$dispatch("-692707755", new Object[]{baseConfigItemW})).booleanValue() : d(baseConfigItemW.osVersions, Build.VERSION.RELEASE);
            t30.b.A(baseConfigItemW.uuid, zBooleanValue8);
            if (!zBooleanValue8) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(osVersion)");
                return b(kVar, "osVersion", z);
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon8, "1589647499")) {
                String[] strArr = baseConfigItemW.disableDeviceArray;
                if (strArr != null && strArr.length != 0) {
                    String str2 = Build.MODEL;
                    if (TextUtils.isEmpty(str2)) {
                        zBooleanValue4 = true;
                        break;
                    }
                    String[] strArr2 = baseConfigItemW.disableDeviceArray;
                    int length2 = strArr2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            zBooleanValue4 = true;
                            break;
                        }
                        String str3 = strArr2[i4];
                        if (!TextUtils.isEmpty(str3) && str3.equals(str2)) {
                            zBooleanValue4 = false;
                            break;
                        }
                        i4++;
                    }
                } else {
                    zBooleanValue4 = true;
                    break;
                }
            } else {
                zBooleanValue4 = ((Boolean) iSurgeon8.surgeon$dispatch("1589647499", new Object[]{baseConfigItemW})).booleanValue();
            }
            t30.b.i(baseConfigItemW.uuid, zBooleanValue4);
            if (!zBooleanValue4) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(disableDevice)");
                return b(kVar, "disableDevice", z);
            }
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-1535882592")) {
                zC = ((Boolean) iSurgeon9.surgeon$dispatch("-1535882592", new Object[]{eventY, baseConfigItemW})).booleanValue();
            } else {
                baseConfigItemW.parseProtocolCheck();
                if (!Event.b.a(eventY.source) || (protocolCheck = baseConfigItemW.protocolCheckInfo) == null || !protocolCheck.isValid() || TextUtils.isEmpty(eventY.curPage)) {
                    zC = true;
                } else {
                    if (eventY.curPage.equals(baseConfigItemW.protocolCheckInfo.uri)) {
                        z2 = true;
                    } else {
                        String[] strArr3 = baseConfigItemW.protocolCheckInfo.uris;
                        if (strArr3 == null || strArr3.length == 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                            for (String str4 : strArr3) {
                                if (eventY.curPage.equals(str4)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    zC = (!z2 || TextUtils.isEmpty(baseConfigItemW.protocolCheckInfo.paramContains)) ? z2 : c(baseConfigItemW, eventY.curPageUrl, baseConfigItemW.protocolCheckInfo.paramContains);
                }
            }
            t30.b.J(baseConfigItemW.uuid, zC);
            if (!zC) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(protocolCheck)");
                return b(kVar, "protocolCheck", z);
            }
            Pair<Boolean, String> pairF = PopLayer.m().F(baseConfigItemW);
            boolean z4 = pairF == null || ((Boolean) pairF.first).booleanValue();
            if (pairF != null) {
                str = (String) pairF.second;
            }
            t30.b.T(baseConfigItemW.uuid, str, z4);
            if (pairF != null && !((Boolean) pairF.first).booleanValue()) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(" + ((String) pairF.second) + ")");
                return b(kVar, (String) pairF.second, z);
            }
            boolean zD = PopLayer.m().D(baseConfigItemW);
            t30.b.R(baseConfigItemW.uuid, zD);
            if (!zD) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(validConfig)");
                return b(kVar, "validConfig", z);
            }
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "-236190408")) {
                zB = ((Boolean) iSurgeon10.surgeon$dispatch("-236190408", new Object[]{eventY, baseConfigItemW})).booleanValue();
            } else {
                zB = PopMiscInfoFileHelper.m().b(eventY.domain, baseConfigItemW.sourceType, baseConfigItemW.indexID);
                t30.f.g("pageLifeCycle", baseConfigItemW.uuid, "CommonConfigRule.enablePercentCheck?indexID=%s&enable=%s", baseConfigItemW.indexID, Boolean.valueOf(zB));
            }
            t30.b.j(baseConfigItemW.uuid, zB);
            if (!zB) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(enablePercent)");
                return b(kVar, "enablePercent", z);
            }
            int popCountsFor = f30.b.d().getPopCountsFor(baseConfigItemW.uuid, 0);
            ISurgeon iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "-1038456394")) {
                zBooleanValue5 = ((Boolean) iSurgeon11.surgeon$dispatch("-1038456394", new Object[]{baseConfigItemW, Integer.valueOf(popCountsFor)})).booleanValue();
            } else if (popCountsFor == -1) {
                t30.f.f("CommonConfigRule.popupCountCheck.This pop is finished.uuid=%s", baseConfigItemW.uuid);
                zBooleanValue5 = false;
            } else {
                zBooleanValue5 = true;
            }
            t30.b.p(popCountsFor, baseConfigItemW.uuid, zBooleanValue5);
            if (!zBooleanValue5) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(finished)");
                return b(kVar, "finished", z);
            }
            ISurgeon iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "-560393145")) {
                zBooleanValue6 = ((Boolean) iSurgeon12.surgeon$dispatch("-560393145", new Object[]{baseConfigItemW, Integer.valueOf(popCountsFor)})).booleanValue();
            } else {
                if (popCountsFor == -1) {
                    t30.f.f("CommonConfigRule.popupCountCheck.This pop is finished.uuid=%s", baseConfigItemW.uuid);
                } else {
                    if (baseConfigItemW.times != 0) {
                        t30.f.f("CommonConfigRule.popupCountCheck?localCount=%s&configTimes=%s", Integer.valueOf(popCountsFor), Integer.valueOf(baseConfigItemW.times));
                        if (popCountsFor < baseConfigItemW.times) {
                        }
                    }
                    zBooleanValue6 = true;
                }
                zBooleanValue6 = false;
            }
            t30.b.H(popCountsFor, baseConfigItemW.times, zBooleanValue6, baseConfigItemW.uuid);
            if (!zBooleanValue6) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(popCount)");
                return b(kVar, "popCount", z);
            }
            boolean z5 = i != 5;
            t30.b.r(baseConfigItemW.uuid, z5);
            if (!z5) {
                t30.b.g(baseConfigItemW.uuid, "INVALIED(freqInterval)");
                return b(kVar, "freqInterval", z);
            }
            boolean z6 = i == -1 || i == 0;
            t30.b.q(i, baseConfigItemW.uuid, z6);
            if (!z6) {
                String str5 = i == 1 ? "freqCommonFailed" : i == 3 ? "freqReachMaxCount" : "frequency";
                t30.b.g(baseConfigItemW.uuid, "INVALIED(" + str5 + ")");
                return b(kVar, str5, z);
            }
        }
        t30.b.g(baseConfigItemW.uuid, String.valueOf(configStatus2));
        return configStatus2;
    }

    public static ConfigStatus b(k kVar, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-511073154")) {
            return (ConfigStatus) iSurgeon.surgeon$dispatch("-511073154", new Object[]{kVar, str, Boolean.valueOf(z)});
        }
        String str2 = "appVersion".equals(str) ? "AppVersionCheck" : str;
        if ("enablePercent".equals(str)) {
            str2 = "EnablePercentCheck";
        }
        if ("popCount".equals(str)) {
            str2 = "PopupCountCheck";
        }
        if ("freqInterval".equals(str)) {
            str2 = "frequencyCheck_interval";
        }
        if ("frequency".equals(str)) {
            str2 = "frequencyCheck_frequency";
        }
        if ("freqCommonFailed".equals(str)) {
            str2 = "frequencyCheck_commonFailed";
        }
        if ("freqReachMaxCount".equals(str)) {
            str2 = "frequencyCheck_freqReachMaxCount";
        }
        t30.k.h(kVar, str2);
        if (z) {
            kVar.i().B = OnePopModule.OnePopLoseReasonCode.ConfigCheckFail;
            kVar.i().C = str;
            l30.c.d(kVar);
        }
        kVar.u(PopRequest.Status.REMOVED);
        t30.f.g("configCheck", k.E(kVar), "CommonConfigRule.checkFail.reason=%s", str);
        return ConfigStatus.INVALIED;
    }

    public static boolean c(BaseConfigItem baseConfigItem, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471329117")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("471329117", new Object[]{str, baseConfigItem, str2})).booleanValue();
        }
        if (TextUtils.isEmpty(str2)) {
            t30.f.a("CommonConfigRule.paramContainsCheck.paramContains is empty,check success.", new Object[0]);
            return true;
        }
        try {
            str = URLDecoder.decode(str, "utf-8");
        } catch (Throwable th) {
            t30.f.c("CommonConfigRule.paramContainsCheck.currentParam:{%s} decode failed", str);
            t30.j.b("handleEventHanging_decode_error", th);
        }
        t30.f.f("CommonConfigRule.paramContainsCheck.after decode:currentParam:{%s},paramContains{%s}.", str, str2);
        if (str == null) {
            t30.f.c("CommonConfigRule.paramContainsCheck.miss.currentParam == null!!notContains.paramContain{%s}", str2);
            return false;
        }
        int length = str2.length();
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (length > 1 && str2.startsWith("@") && str2.endsWith("@")) {
            str2 = anet.channel.session.h.b(1, 1, str2);
            if (t30.g.a(str2, str)) {
                if (baseConfigItem != null) {
                    str3 = baseConfigItem.uuid;
                }
                t30.f.g("configCheck", str3, "CommonConfigRule.paramContainsCheck.currentParam({%s}).findMatch({%s}),check success.", str, str2);
                return true;
            }
        } else if (str.contains(str2)) {
            if (baseConfigItem != null) {
                str3 = baseConfigItem.uuid;
            }
            t30.f.g("configCheck", str3, "CommonConfigRule.paramContainsCheck.currentParam({%s}).contains({%s}),check success.", str, str2);
            return true;
        }
        if (baseConfigItem != null) {
            str3 = baseConfigItem.uuid;
        }
        t30.f.g("configCheck", str3, "CommonConfigRule.paramContainsCheck.miss.currentParam({%s}).notContains.paramContain({%s})", str, str2);
        return false;
    }

    public static boolean d(String str, String str2) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "548894956")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("548894956", new Object[]{str, str2})).booleanValue();
        }
        if (TextUtils.isEmpty(str) || str.equals("*") || str.equals("-")) {
            return true;
        }
        try {
            t30.l lVar = new t30.l(str2);
            if (str.contains("|")) {
                try {
                    int iIndexOf = str.indexOf("|");
                    String strSubstring = str.substring(0, iIndexOf);
                    String[] strArrSplit = str.substring(iIndexOf + 1).split(",");
                    if (strArrSplit.length > 0) {
                        for (String str3 : strArrSplit) {
                            if (!TextUtils.isEmpty(str3)) {
                                try {
                                    if (new t30.l(str3).equals(lVar)) {
                                        return false;
                                    }
                                } catch (IllegalArgumentException e) {
                                    t30.f.h("CommonConfigRule.versionCheck.check enum version error.", e);
                                    return false;
                                }
                            }
                        }
                    }
                    str = strSubstring;
                } catch (Throwable th) {
                    t30.f.h("CommonConfigRule.versionCheck.check enum version error.", th);
                    return false;
                }
            } else {
                t30.f.f("CommonConfigRule.versionCheck.no exclude info.", new Object[0]);
            }
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (str.contains("-")) {
                String[] strArrSplit2 = str.split("-");
                if (str.endsWith("-") && strArrSplit2.length == 1) {
                    try {
                        if (lVar.compareTo(new t30.l(strArrSplit2[0])) < 0) {
                            z = false;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("CommonConfigRule.versionCheck.Interval.Start.");
                        sb.append(z ? "Success" : "Fail");
                        t30.f.f(sb.toString(), new Object[0]);
                        return z;
                    } catch (IllegalArgumentException e2) {
                        t30.f.h("CommonConfigRule.versionCheck.check end version error.", e2);
                    }
                } else if (str.startsWith("-") && strArrSplit2.length == 2) {
                    try {
                        if (lVar.compareTo(new t30.l(strArrSplit2[1])) > 0) {
                            z = false;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("CommonConfigRule.versionCheck.Interval.End.");
                        sb2.append(z ? "Success" : "Fail");
                        t30.f.f(sb2.toString(), new Object[0]);
                        return z;
                    } catch (IllegalArgumentException e3) {
                        t30.f.h("CommonConfigRule.versionCheck.check start version error.", e3);
                    }
                } else if (strArrSplit2.length == 2) {
                    try {
                        t30.l lVar2 = new t30.l(strArrSplit2[0]);
                        t30.l lVar3 = new t30.l(strArrSplit2[1]);
                        if (lVar2.compareTo(lVar3) > 0 || lVar.compareTo(lVar3) > 0 || lVar.compareTo(lVar2) < 0) {
                            z = false;
                        }
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("CommonConfigRule.versionCheck.Interval.End.");
                        sb3.append(z ? "Success" : "Fail");
                        t30.f.f(sb3.toString(), new Object[0]);
                        return z;
                    } catch (IllegalArgumentException e4) {
                        t30.f.h("CommonConfigRule.versionCheck.check start end version error.", e4);
                    }
                }
            } else {
                String[] strArrSplit3 = str.split(",");
                if (strArrSplit3.length > 0) {
                    for (String str4 : strArrSplit3) {
                        try {
                            if (new t30.l(str4).equals(lVar)) {
                                t30.f.f("CommonConfigRule.versionCheck.enum.success", new Object[0]);
                                return true;
                            }
                            continue;
                        } catch (IllegalArgumentException e5) {
                            t30.f.h("CommonConfigRule.versionCheck.check enum version error.", e5);
                        }
                    }
                }
            }
            return false;
        } catch (IllegalArgumentException e6) {
            t30.f.i(true, "CommonConfigRule.versionCheck.format curVersion error.", e6);
            return false;
        }
    }
}
