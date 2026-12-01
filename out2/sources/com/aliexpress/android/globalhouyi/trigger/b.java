package com.aliexpress.android.globalhouyi.trigger;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Monitor.TargetField
    public p30.b a;

    @Monitor.TargetField
    public p30.a b;
    public s30.a c;

    public static String j(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954378703")) {
            return (String) iSurgeon.surgeon$dispatch("-954378703", new Object[]{list});
        }
        StringBuilder sb = new StringBuilder();
        if (list == null || list.isEmpty()) {
            sb.append(list != null ? "EMPTY" : "NULL");
        } else {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                BaseConfigItem baseConfigItem = list.get(i);
                sb.append("{");
                if (baseConfigItem != null) {
                    sb.append("trackUuid: ");
                    sb.append(baseConfigItem.trackUuid);
                    sb.append(", uuid: ");
                    sb.append(baseConfigItem.uuid);
                    sb.append(", hashCode: ");
                    sb.append(baseConfigItem.hashCode());
                } else {
                    sb.append("NULL");
                }
                sb.append("}");
                if (i < size - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    public static boolean l(List<BaseConfigItem> list, BaseConfigItem baseConfigItem) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1077804250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1077804250", new Object[]{list, baseConfigItem})).booleanValue();
        }
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                BaseConfigItem baseConfigItem2 = list.get(i);
                if (baseConfigItem2 != null && (str = baseConfigItem2.trackUuid) != null && str.equals(baseConfigItem.trackUuid)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void v(BaseConfigItem baseConfigItem, String str, String str2, long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492334514")) {
            iSurgeon.surgeon$dispatch("-1492334514", new Object[]{baseConfigItem, str, str2, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            String str3 = baseConfigItem.uuid;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("uuid", str3);
            String str4 = baseConfigItem.indexID;
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("indexId", str4);
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            map.put("pageName", str);
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("interactionType", str2);
            map.put("showCount", String.valueOf(j));
            map.put("maxCount", String.valueOf(i));
            map.put("reason", "GlobalMaxCountOneDay");
            map.put("fatigueTz", t30.a.b());
            aj1.j.e("ConfigCheck_Filtered", map);
        } catch (Throwable th) {
            t30.j.b("AConfigManager_trackGlobalMaxCountOneDayBlocked", th);
        }
    }

    public static void w(BaseConfigItem baseConfigItem, String str, String str2, String str3, long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438489300")) {
            iSurgeon.surgeon$dispatch("-1438489300", new Object[]{baseConfigItem, str, str2, str3, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("popTrackTag", "true");
            String str4 = baseConfigItem.uuid;
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("uuid", str4);
            String str5 = baseConfigItem.indexID;
            if (str5 == null) {
                str5 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("indexId", str5);
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            map.put("curUri", str);
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("pageName", str2);
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("interactionType", str3);
            map.put("showCount", String.valueOf(j));
            map.put("maxCount", String.valueOf(i));
            map.put("reason", "PageMaxCountOneDay");
            map.put("fatigueTz", t30.a.b());
            aj1.j.e("ConfigCheck_Filtered", map);
        } catch (Throwable th) {
            t30.j.b("AConfigManager_trackPageMaxCountOneDayBlocked", th);
        }
    }

    public final boolean a(BaseConfigItem baseConfigItem, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858202295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("858202295", new Object[]{this, event, baseConfigItem})).booleanValue();
        }
        BaseConfigItem.PageInfo pageInfo = baseConfigItem.pageInfo;
        boolean zC = CommonConfigRule.c(baseConfigItem, event.param, pageInfo == null ? null : pageInfo.paramContains);
        if (!zC) {
            t30.k.j(baseConfigItem, "paramContainsCheck");
        }
        return zC;
    }

    public final List<BaseConfigItem> b(List<BaseConfigItem> list, List<BaseConfigItem> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383744333")) {
            return (List) iSurgeon.surgeon$dispatch("1383744333", new Object[]{this, list, list2});
        }
        if (list2 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list);
        for (BaseConfigItem baseConfigItem : list) {
            for (BaseConfigItem baseConfigItem2 : list2) {
                if (!TextUtils.isEmpty(baseConfigItem2.indexID)) {
                    if (baseConfigItem2.indexID.equals(baseConfigItem.indexID)) {
                        arrayList.remove(baseConfigItem);
                        t30.f.c("AConfigManager.filterExclusiveConfigs remove config indexID{%s} ", baseConfigItem.indexID);
                        break;
                    }
                } else {
                    if (baseConfigItem2.uuid.equals(baseConfigItem.uuid)) {
                        arrayList.remove(baseConfigItem);
                        t30.f.c("AConfigManager.filterExclusiveConfigs remove config uuid{%s}", baseConfigItem.uuid);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0303  */
    /* JADX WARN: Code duplicated, block: B:133:0x031c  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:165:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:173:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:176:0x03fd A[Catch: Exception -> 0x0421, TryCatch #10 {Exception -> 0x0421, blocks: (B:174:0x03f7, B:176:0x03fd, B:178:0x0401, B:181:0x040f, B:183:0x0415, B:187:0x0428), top: B:277:0x03f7 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0409  */
    /* JADX WARN: Code duplicated, block: B:208:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:213:0x04db  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:218:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:222:0x0500 A[Catch: Exception -> 0x0507, TryCatch #4 {Exception -> 0x0507, blocks: (B:220:0x04fa, B:222:0x0500, B:225:0x050a, B:227:0x0512), top: B:265:0x04fa }] */
    /* JADX WARN: Code duplicated, block: B:225:0x050a A[Catch: Exception -> 0x0507, TryCatch #4 {Exception -> 0x0507, blocks: (B:220:0x04fa, B:222:0x0500, B:225:0x050a, B:227:0x0512), top: B:265:0x04fa }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0512 A[Catch: Exception -> 0x0507, TRY_LEAVE, TryCatch #4 {Exception -> 0x0507, blocks: (B:220:0x04fa, B:222:0x0500, B:225:0x050a, B:227:0x0512), top: B:265:0x04fa }] */
    /* JADX WARN: Code duplicated, block: B:233:0x051d  */
    /* JADX WARN: Code duplicated, block: B:237:0x0531  */
    /* JADX WARN: Code duplicated, block: B:238:0x0538  */
    /* JADX WARN: Code duplicated, block: B:240:0x053c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0541  */
    /* JADX WARN: Code duplicated, block: B:244:0x054c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0550  */
    /* JADX WARN: Code duplicated, block: B:247:0x0558  */
    /* JADX WARN: Code duplicated, block: B:249:0x055e  */
    /* JADX WARN: Code duplicated, block: B:280:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0208  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:94:0x023a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0248  */
    public final i c(Event event, ArrayList<BaseConfigItem> arrayList, boolean z) {
        char c;
        boolean zBooleanValue;
        List<String> list;
        List<String> pagePopMutexRules;
        ArrayList arrayList2;
        Iterator<BaseConfigItem> it;
        BaseConfigItem next;
        boolean zA;
        boolean zC;
        String str;
        ISurgeon iSurgeon;
        char c2;
        char c3;
        boolean zBooleanValue2;
        BaseConfigItem.GlobalExtension globalExtension;
        k kVar;
        CommonConfigRule.ConfigStatus configStatusA;
        boolean z2;
        BaseConfigItem.GlobalExtension globalExtension2;
        String str2;
        String str3;
        String str4;
        ISurgeon iSurgeon2;
        List<String> list2;
        Iterator<BaseConfigItem> it2;
        boolean zBooleanValue3;
        BaseConfigItem.GlobalExtension globalExtension3;
        ISurgeon iSurgeon3;
        boolean zBooleanValue4;
        JSONArray jSONArrayS;
        i iVar;
        boolean zBooleanValue5;
        this = this;
        int i = 2;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1042969982")) {
            return (i) iSurgeon4.surgeon$dispatch("1042969982", new Object[]{this, event, arrayList, Boolean.valueOf(z)});
        }
        i iVar2 = new i();
        ArrayList<k> arrayList3 = iVar2.a;
        t30.b.o(event.curPage, arrayList);
        t30.f.f("ConfigManager.blackList check.", new Object[0]);
        List<String> listE = this.a.e();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1337960085")) {
            zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("-1337960085", new Object[]{this, listE})).booleanValue();
            c = 3;
        } else {
            if (listE == null || listE.isEmpty()) {
                c = 3;
                t30.f.f("ConfigManager.isInList.return.emptyList", new Object[0]);
            } else {
                ISurgeon iSurgeon6 = $surgeonFlag;
                String str5 = InstrumentAPI.support(iSurgeon6, "813241423") ? (String) iSurgeon6.surgeon$dispatch("813241423", new Object[]{this}) : Build.MODEL;
                boolean zContains = listE.contains(str5);
                if (!zContains) {
                    Iterator<String> it3 = listE.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            c = 3;
                            break;
                        }
                        String next2 = it3.next();
                        if (!TextUtils.isEmpty(next2)) {
                            c = 3;
                            if (Pattern.compile(next2).matcher(str5).matches()) {
                                t30.f.f("ConfigManager.list.in regex : %s,buildType: %s ", next2, str5);
                                zContains = true;
                                break;
                            }
                        }
                    }
                } else {
                    c = 3;
                    break;
                }
                ISurgeon iSurgeon7 = $surgeonFlag;
                t30.f.f("ConfigManager.isInList.return?contains-%s=%s", InstrumentAPI.support(iSurgeon7, "813241423") ? (String) iSurgeon7.surgeon$dispatch("813241423", new Object[]{this}) : Build.MODEL, Boolean.valueOf(zContains));
                ISurgeon iSurgeon8 = $surgeonFlag;
                boolean zContains2 = listE.contains(InstrumentAPI.support(iSurgeon8, "-902487527") ? (String) iSurgeon8.surgeon$dispatch("-902487527", new Object[]{this}) : Build.VERSION.RELEASE);
                ISurgeon iSurgeon9 = $surgeonFlag;
                t30.f.f("ConfigManager.isInList.return?containsVersion-%s=%s", InstrumentAPI.support(iSurgeon9, "-902487527") ? (String) iSurgeon9.surgeon$dispatch("-902487527", new Object[]{this}) : Build.VERSION.RELEASE, Boolean.valueOf(zContains2));
                if (zContains || zContains2) {
                    zBooleanValue = true;
                }
            }
            zBooleanValue = false;
        }
        t30.b.e(arrayList, zBooleanValue);
        String str6 = InitSecurityBridge.BLANK_STRING;
        if (zBooleanValue) {
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "2132592924")) {
                iSurgeon10.surgeon$dispatch("2132592924", new Object[]{this, event});
                return iVar2;
            }
            try {
                HashMap map = new HashMap();
                map.put("popTrackTag", "true");
                String str7 = event.curPage;
                if (str7 == null) {
                    str7 = InitSecurityBridge.BLANK_STRING;
                }
                map.put("pageName", str7);
                String str8 = event.uri;
                if (str8 != null) {
                    str6 = str8;
                }
                map.put("curUri", str6);
                map.put("reason", "BlackList");
                map.put("fatigueTz", t30.a.b());
                aj1.j.e("ConfigCheck_Filtered", map);
                return iVar2;
            } catch (Throwable th) {
                t30.j.b("AConfigManager_trackBlackListBlocked", th);
                return iVar2;
            }
        }
        String str9 = event.uri;
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon11, "-1735694658")) {
            IConfigAdapter iConfigAdapterG = this.g();
            if (iConfigAdapterG != null) {
                pagePopMutexRules = iConfigAdapterG.getPagePopMutexRules(str9);
            } else {
                list = null;
            }
            arrayList2 = t30.b.b() ? new ArrayList() : null;
            it = arrayList.iterator();
            while (it.hasNext()) {
                next = it.next();
                zA = p30.d.b.a(next.activityUuid);
                t30.b.M(next.uuid, zA);
                if (zA) {
                    t30.k.j(next, "isTriggerTypePop");
                } else {
                    zC = g30.a.b.c(next, event);
                    t30.b.I(next.uuid, zC);
                    if (zC) {
                        t30.k.j(next, "shouldPreventPop");
                    } else {
                        if (t30.b.b()) {
                            t30.b.m(next, com.aliexpress.android.globalhouyi.layermanager.c.g(next), com.aliexpress.android.globalhouyi.layermanager.c.k(next));
                        }
                        str = event.curPage;
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "557639020")) {
                            c2 = 1;
                            Object[] objArr = new Object[i];
                            objArr[0] = next;
                            objArr[1] = str;
                            zBooleanValue2 = ((Boolean) iSurgeon.surgeon$dispatch("557639020", objArr)).booleanValue();
                        } else {
                            c2 = 1;
                            try {
                                globalExtension = next.globalExtension;
                                if (globalExtension != null || TextUtils.isEmpty(globalExtension.interactionType)) {
                                    iVar2 = iVar2;
                                    next = next;
                                    c3 = 2;
                                    t30.b.w(next.uuid);
                                } else {
                                    int iG = com.aliexpress.android.globalhouyi.layermanager.c.g(next);
                                    if (iG < 0) {
                                        t30.b.w(next.uuid);
                                        zBooleanValue2 = false;
                                    } else {
                                        String str10 = next.globalExtension.interactionType;
                                        long jK = b30.e.k(str10);
                                        long jL = b30.e.l(str10);
                                        iVar2 = iVar2;
                                        c3 = 2;
                                        try {
                                            long jF = PopLayer.m().f();
                                            SimpleDateFormat simpleDateFormatE = t30.a.e();
                                            if (simpleDateFormatE.format(new Date(jL)).equals(simpleDateFormatE.format(new Date(jF)))) {
                                                if (jK >= iG) {
                                                    t30.b.t(next.uuid, true, iG, jK, str10);
                                                    try {
                                                        v(next, str, str10, jK, iG);
                                                        next = next;
                                                        zBooleanValue2 = true;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        next = next;
                                                        t30.j.b("checkGlobalMaxCountOneDayFreq_error", th);
                                                        zBooleanValue2 = false;
                                                    }
                                                } else {
                                                    next = next;
                                                    try {
                                                        t30.b.t(next.uuid, false, iG, jK, str10);
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        t30.j.b("checkGlobalMaxCountOneDayFreq_error", th);
                                                    }
                                                }
                                                t30.j.b("checkGlobalMaxCountOneDayFreq_error", th);
                                            } else {
                                                b30.e.C(str10);
                                                t30.b.t(next.uuid, false, iG, jK, str10);
                                                next = next;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            next = next;
                                        }
                                    }
                                    if (zBooleanValue2) {
                                        t30.k.j(next, "globalMaxCountOneDay");
                                    } else {
                                        kVar = new k(event, next, PopLayer.m().r(), r30.c.L());
                                        configStatusA = CommonConfigRule.a(kVar, z);
                                        if (list == null && CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                            ISurgeon iSurgeon12 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon12, "1343660599")) {
                                                Object[] objArr2 = new Object[4];
                                                objArr2[0] = this;
                                                objArr2[c2] = iVar2;
                                                objArr2[c3] = kVar;
                                                objArr2[c] = list;
                                                zBooleanValue5 = ((Boolean) iSurgeon12.surgeon$dispatch("1343660599", objArr2)).booleanValue();
                                            } else {
                                                try {
                                                    String str11 = kVar.w().globalExtension.interactionType;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 >= list.size()) {
                                                            zBooleanValue5 = false;
                                                            break;
                                                        }
                                                        String[] strArrSplit = list.get(i2).split("#");
                                                        if (strArrSplit.length == 2 && strArrSplit[c2].equals(str11)) {
                                                            int i3 = 0;
                                                            while (i3 < arrayList3.size()) {
                                                                String str12 = str11;
                                                                if (arrayList3.get(i3).w().globalExtension.interactionType.equals(strArrSplit[0])) {
                                                                    zBooleanValue5 = true;
                                                                    break;
                                                                }
                                                                i3++;
                                                                str11 = str12;
                                                            }
                                                        }
                                                        i2++;
                                                        str11 = str11;
                                                    }
                                                } catch (Exception e) {
                                                    t30.f.h("checkPagePopMutexStatus_error", e);
                                                    t30.j.b("checkPagePopMutexStatus_error", e);
                                                }
                                            }
                                            if (zBooleanValue5) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                        globalExtension2 = next.globalExtension;
                                        if (globalExtension2 != null) {
                                            str2 = globalExtension2.interactionType;
                                        } else {
                                            str2 = InitSecurityBridge.BLANK_STRING;
                                        }
                                        t30.b.E(next.uuid, str2, z2);
                                        if (z2) {
                                            t30.k.j(next, "popTypeExclusive");
                                            this = this;
                                        } else {
                                            str3 = event.uri;
                                            str4 = event.curPage;
                                            iSurgeon2 = $surgeonFlag;
                                            if (InstrumentAPI.support(iSurgeon2, "2140043248")) {
                                                Object[] objArr3 = new Object[3];
                                                objArr3[0] = next;
                                                objArr3[c2] = str3;
                                                objArr3[2] = str4;
                                                zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("2140043248", objArr3)).booleanValue();
                                                list2 = list;
                                                it2 = it;
                                            } else {
                                                try {
                                                    if (!TextUtils.isEmpty(str3) || (globalExtension3 = next.globalExtension) == null || TextUtils.isEmpty(globalExtension3.interactionType)) {
                                                        list2 = list;
                                                        it2 = it;
                                                        t30.b.D(next.uuid);
                                                    } else {
                                                        int iK = com.aliexpress.android.globalhouyi.layermanager.c.k(next);
                                                        if (iK < 0) {
                                                            t30.b.D(next.uuid);
                                                            list2 = list;
                                                            it2 = it;
                                                        } else {
                                                            String str13 = next.globalExtension.interactionType;
                                                            long j = b30.e.j(str3, str13);
                                                            long jW = b30.e.w(str3, str13);
                                                            list2 = list;
                                                            it2 = it;
                                                            try {
                                                                long jF2 = PopLayer.m().f();
                                                                SimpleDateFormat simpleDateFormatE2 = t30.a.e();
                                                                if (!simpleDateFormatE2.format(new Date(jW)).equals(simpleDateFormatE2.format(new Date(jF2)))) {
                                                                    b30.e.B(str3, str13);
                                                                    t30.b.C(false, iK, next.uuid, j, str3, str13);
                                                                } else if (j >= iK) {
                                                                    t30.b.C(true, iK, next.uuid, j, str3, str13);
                                                                    BaseConfigItem baseConfigItem = next;
                                                                    try {
                                                                        w(baseConfigItem, str3, str4, str13, j, iK);
                                                                        next = baseConfigItem;
                                                                        zBooleanValue3 = true;
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        next = baseConfigItem;
                                                                        t30.f.h("checkPageMaxCountOneDayFeq_error", e);
                                                                        t30.j.b("checkPageMaxCountOneDayFeq_error", e);
                                                                        zBooleanValue3 = false;
                                                                    }
                                                                } else {
                                                                    t30.b.C(false, iK, next.uuid, j, str3, str13);
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    list2 = list;
                                                    it2 = it;
                                                }
                                                zBooleanValue3 = false;
                                            }
                                            if (zBooleanValue3) {
                                                t30.k.j(next, "PageMaxCountOneDay");
                                            } else {
                                                iSurgeon3 = $surgeonFlag;
                                                if (InstrumentAPI.support(iSurgeon3, "-578529795")) {
                                                    zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("-578529795", new Object[]{next})).booleanValue();
                                                } else {
                                                    if (next.oneTimePerDay) {
                                                        try {
                                                            jSONArrayS = b30.e.s();
                                                            if (jSONArrayS == null) {
                                                                t30.b.z(next.uuid, false);
                                                                zBooleanValue4 = false;
                                                            } else if (jSONArrayS.contains(next.uuid)) {
                                                                try {
                                                                    t30.b.z(next.uuid, true);
                                                                    zBooleanValue4 = true;
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    t30.f.h("checkActivityOneTimePerDay_error", e);
                                                                    t30.j.b("checkActivityOneTimePerDay_error", e);
                                                                    t30.b.z(next.uuid, false);
                                                                    zBooleanValue4 = false;
                                                                }
                                                            } else {
                                                                t30.b.z(next.uuid, false);
                                                                zBooleanValue4 = false;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                        }
                                                    } else {
                                                        t30.b.z(next.uuid, false);
                                                        zBooleanValue4 = false;
                                                    }
                                                    if (zBooleanValue4) {
                                                        t30.k.j(next, "OneTimePerDay");
                                                    } else {
                                                        if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                                            arrayList3.add(kVar);
                                                            if (arrayList2 != null) {
                                                                arrayList2.add(next.uuid);
                                                            }
                                                            t30.k.g(next);
                                                            iVar = iVar2;
                                                        } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                                            iVar = iVar2;
                                                            iVar.c.add(next);
                                                        } else {
                                                            iVar = iVar2;
                                                            if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA && kVar.i() != null && kVar.i().B != null) {
                                                                iVar.b.add(kVar);
                                                            }
                                                        }
                                                        iVar2 = iVar;
                                                    }
                                                    list = list2;
                                                    it = it2;
                                                    i = 2;
                                                    c = 3;
                                                }
                                                if (zBooleanValue4) {
                                                    t30.k.j(next, "OneTimePerDay");
                                                } else {
                                                    if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                                        arrayList3.add(kVar);
                                                        if (arrayList2 != null) {
                                                            arrayList2.add(next.uuid);
                                                        }
                                                        t30.k.g(next);
                                                        iVar = iVar2;
                                                    } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                                        iVar = iVar2;
                                                        iVar.c.add(next);
                                                    } else {
                                                        iVar = iVar2;
                                                        if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                            iVar.b.add(kVar);
                                                        }
                                                    }
                                                    iVar2 = iVar;
                                                }
                                                list = list2;
                                                it = it2;
                                                i = 2;
                                                c = 3;
                                            }
                                            iVar2 = iVar2;
                                            list = list2;
                                            it = it2;
                                            i = 2;
                                            c = 3;
                                        }
                                    }
                                    iVar2 = iVar2;
                                    i = 2;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                iVar2 = iVar2;
                                next = next;
                                c3 = 2;
                            }
                            zBooleanValue2 = false;
                            if (zBooleanValue2) {
                                t30.k.j(next, "globalMaxCountOneDay");
                            } else {
                                kVar = new k(event, next, PopLayer.m().r(), r30.c.L());
                                configStatusA = CommonConfigRule.a(kVar, z);
                                if (list == null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                globalExtension2 = next.globalExtension;
                                if (globalExtension2 != null) {
                                    str2 = globalExtension2.interactionType;
                                } else {
                                    str2 = InitSecurityBridge.BLANK_STRING;
                                }
                                t30.b.E(next.uuid, str2, z2);
                                if (z2) {
                                    t30.k.j(next, "popTypeExclusive");
                                    this = this;
                                } else {
                                    str3 = event.uri;
                                    str4 = event.curPage;
                                    iSurgeon2 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon2, "2140043248")) {
                                        Object[] objArr4 = new Object[3];
                                        objArr4[0] = next;
                                        objArr4[c2] = str3;
                                        objArr4[2] = str4;
                                        zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("2140043248", objArr4)).booleanValue();
                                        list2 = list;
                                        it2 = it;
                                    } else if (TextUtils.isEmpty(str3)) {
                                        list2 = list;
                                        it2 = it;
                                        t30.b.D(next.uuid);
                                        zBooleanValue3 = false;
                                    } else {
                                        list2 = list;
                                        it2 = it;
                                        t30.b.D(next.uuid);
                                        zBooleanValue3 = false;
                                    }
                                    if (zBooleanValue3) {
                                        t30.k.j(next, "PageMaxCountOneDay");
                                    } else {
                                        iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "-578529795")) {
                                            zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("-578529795", new Object[]{next})).booleanValue();
                                        } else {
                                            if (next.oneTimePerDay) {
                                                t30.b.z(next.uuid, false);
                                                zBooleanValue4 = false;
                                            } else {
                                                jSONArrayS = b30.e.s();
                                                if (jSONArrayS == null) {
                                                    t30.b.z(next.uuid, false);
                                                    zBooleanValue4 = false;
                                                } else if (jSONArrayS.contains(next.uuid)) {
                                                    t30.b.z(next.uuid, true);
                                                    zBooleanValue4 = true;
                                                } else {
                                                    t30.b.z(next.uuid, false);
                                                    zBooleanValue4 = false;
                                                }
                                            }
                                            if (zBooleanValue4) {
                                                t30.k.j(next, "OneTimePerDay");
                                            } else {
                                                if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                                    arrayList3.add(kVar);
                                                    if (arrayList2 != null) {
                                                        arrayList2.add(next.uuid);
                                                    }
                                                    t30.k.g(next);
                                                    iVar = iVar2;
                                                } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                                    iVar = iVar2;
                                                    iVar.c.add(next);
                                                } else {
                                                    iVar = iVar2;
                                                    if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                        iVar.b.add(kVar);
                                                    }
                                                }
                                                iVar2 = iVar;
                                            }
                                            list = list2;
                                            it = it2;
                                            i = 2;
                                            c = 3;
                                        }
                                        if (zBooleanValue4) {
                                            t30.k.j(next, "OneTimePerDay");
                                        } else {
                                            if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                                arrayList3.add(kVar);
                                                if (arrayList2 != null) {
                                                    arrayList2.add(next.uuid);
                                                }
                                                t30.k.g(next);
                                                iVar = iVar2;
                                            } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                                iVar = iVar2;
                                                iVar.c.add(next);
                                            } else {
                                                iVar = iVar2;
                                                if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                    iVar.b.add(kVar);
                                                }
                                            }
                                            iVar2 = iVar;
                                        }
                                        list = list2;
                                        it = it2;
                                        i = 2;
                                        c = 3;
                                    }
                                    iVar2 = iVar2;
                                    list = list2;
                                    it = it2;
                                    i = 2;
                                    c = 3;
                                }
                            }
                            iVar2 = iVar2;
                            i = 2;
                        }
                        c3 = 2;
                        if (zBooleanValue2) {
                            t30.k.j(next, "globalMaxCountOneDay");
                        } else {
                            kVar = new k(event, next, PopLayer.m().r(), r30.c.L());
                            configStatusA = CommonConfigRule.a(kVar, z);
                            if (list == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            globalExtension2 = next.globalExtension;
                            if (globalExtension2 != null) {
                                str2 = globalExtension2.interactionType;
                            } else {
                                str2 = InitSecurityBridge.BLANK_STRING;
                            }
                            t30.b.E(next.uuid, str2, z2);
                            if (z2) {
                                t30.k.j(next, "popTypeExclusive");
                                this = this;
                            } else {
                                str3 = event.uri;
                                str4 = event.curPage;
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "2140043248")) {
                                    Object[] objArr5 = new Object[3];
                                    objArr5[0] = next;
                                    objArr5[c2] = str3;
                                    objArr5[2] = str4;
                                    zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("2140043248", objArr5)).booleanValue();
                                    list2 = list;
                                    it2 = it;
                                } else if (TextUtils.isEmpty(str3)) {
                                    list2 = list;
                                    it2 = it;
                                    t30.b.D(next.uuid);
                                    zBooleanValue3 = false;
                                } else {
                                    list2 = list;
                                    it2 = it;
                                    t30.b.D(next.uuid);
                                    zBooleanValue3 = false;
                                }
                                if (zBooleanValue3) {
                                    t30.k.j(next, "PageMaxCountOneDay");
                                } else {
                                    iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-578529795")) {
                                        zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("-578529795", new Object[]{next})).booleanValue();
                                    } else {
                                        if (next.oneTimePerDay) {
                                            t30.b.z(next.uuid, false);
                                            zBooleanValue4 = false;
                                        } else {
                                            jSONArrayS = b30.e.s();
                                            if (jSONArrayS == null) {
                                                t30.b.z(next.uuid, false);
                                                zBooleanValue4 = false;
                                            } else if (jSONArrayS.contains(next.uuid)) {
                                                t30.b.z(next.uuid, true);
                                                zBooleanValue4 = true;
                                            } else {
                                                t30.b.z(next.uuid, false);
                                                zBooleanValue4 = false;
                                            }
                                        }
                                        if (zBooleanValue4) {
                                            t30.k.j(next, "OneTimePerDay");
                                        } else {
                                            if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                                arrayList3.add(kVar);
                                                if (arrayList2 != null) {
                                                    arrayList2.add(next.uuid);
                                                }
                                                t30.k.g(next);
                                                iVar = iVar2;
                                            } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                                iVar = iVar2;
                                                iVar.c.add(next);
                                            } else {
                                                iVar = iVar2;
                                                if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                    iVar.b.add(kVar);
                                                }
                                            }
                                            iVar2 = iVar;
                                        }
                                        list = list2;
                                        it = it2;
                                        i = 2;
                                        c = 3;
                                    }
                                    if (zBooleanValue4) {
                                        t30.k.j(next, "OneTimePerDay");
                                    } else {
                                        if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                            arrayList3.add(kVar);
                                            if (arrayList2 != null) {
                                                arrayList2.add(next.uuid);
                                            }
                                            t30.k.g(next);
                                            iVar = iVar2;
                                        } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                            iVar = iVar2;
                                            iVar.c.add(next);
                                        } else {
                                            iVar = iVar2;
                                            if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                iVar.b.add(kVar);
                                            }
                                        }
                                        iVar2 = iVar;
                                    }
                                    list = list2;
                                    it = it2;
                                    i = 2;
                                    c = 3;
                                }
                                iVar2 = iVar2;
                                list = list2;
                                it = it2;
                                i = 2;
                                c = 3;
                            }
                        }
                        iVar2 = iVar2;
                        i = 2;
                    }
                }
            }
            i iVar3 = iVar2;
            t30.b.n(arrayList3.size(), arrayList2, arrayList.size());
            g30.a.b.b(event.curPage);
            return iVar3;
        }
        pagePopMutexRules = (List) iSurgeon11.surgeon$dispatch("-1735694658", new Object[]{this, str9});
        list = pagePopMutexRules;
        if (t30.b.b()) {
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            next = it.next();
            zA = p30.d.b.a(next.activityUuid);
            t30.b.M(next.uuid, zA);
            if (zA) {
                t30.k.j(next, "isTriggerTypePop");
            } else {
                zC = g30.a.b.c(next, event);
                t30.b.I(next.uuid, zC);
                if (zC) {
                    t30.k.j(next, "shouldPreventPop");
                } else {
                    if (t30.b.b()) {
                        t30.b.m(next, com.aliexpress.android.globalhouyi.layermanager.c.g(next), com.aliexpress.android.globalhouyi.layermanager.c.k(next));
                    }
                    str = event.curPage;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "557639020")) {
                        c2 = 1;
                        Object[] objArr6 = new Object[i];
                        objArr6[0] = next;
                        objArr6[1] = str;
                        zBooleanValue2 = ((Boolean) iSurgeon.surgeon$dispatch("557639020", objArr6)).booleanValue();
                    } else {
                        c2 = 1;
                        globalExtension = next.globalExtension;
                        if (globalExtension != null) {
                            iVar2 = iVar2;
                            next = next;
                            c3 = 2;
                            t30.b.w(next.uuid);
                            zBooleanValue2 = false;
                        } else {
                            iVar2 = iVar2;
                            next = next;
                            c3 = 2;
                            t30.b.w(next.uuid);
                            zBooleanValue2 = false;
                        }
                        if (zBooleanValue2) {
                            t30.k.j(next, "globalMaxCountOneDay");
                        } else {
                            kVar = new k(event, next, PopLayer.m().r(), r30.c.L());
                            configStatusA = CommonConfigRule.a(kVar, z);
                            if (list == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            globalExtension2 = next.globalExtension;
                            if (globalExtension2 != null) {
                                str2 = globalExtension2.interactionType;
                            } else {
                                str2 = InitSecurityBridge.BLANK_STRING;
                            }
                            t30.b.E(next.uuid, str2, z2);
                            if (z2) {
                                t30.k.j(next, "popTypeExclusive");
                                this = this;
                            } else {
                                str3 = event.uri;
                                str4 = event.curPage;
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "2140043248")) {
                                    Object[] objArr7 = new Object[3];
                                    objArr7[0] = next;
                                    objArr7[c2] = str3;
                                    objArr7[2] = str4;
                                    zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("2140043248", objArr7)).booleanValue();
                                    list2 = list;
                                    it2 = it;
                                } else if (TextUtils.isEmpty(str3)) {
                                    list2 = list;
                                    it2 = it;
                                    t30.b.D(next.uuid);
                                    zBooleanValue3 = false;
                                } else {
                                    list2 = list;
                                    it2 = it;
                                    t30.b.D(next.uuid);
                                    zBooleanValue3 = false;
                                }
                                if (zBooleanValue3) {
                                    t30.k.j(next, "PageMaxCountOneDay");
                                } else {
                                    iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-578529795")) {
                                        zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("-578529795", new Object[]{next})).booleanValue();
                                    } else {
                                        if (next.oneTimePerDay) {
                                            t30.b.z(next.uuid, false);
                                            zBooleanValue4 = false;
                                        } else {
                                            jSONArrayS = b30.e.s();
                                            if (jSONArrayS == null) {
                                                t30.b.z(next.uuid, false);
                                                zBooleanValue4 = false;
                                            } else if (jSONArrayS.contains(next.uuid)) {
                                                t30.b.z(next.uuid, true);
                                                zBooleanValue4 = true;
                                            } else {
                                                t30.b.z(next.uuid, false);
                                                zBooleanValue4 = false;
                                            }
                                        }
                                        if (zBooleanValue4) {
                                            t30.k.j(next, "OneTimePerDay");
                                        } else {
                                            if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                                arrayList3.add(kVar);
                                                if (arrayList2 != null) {
                                                    arrayList2.add(next.uuid);
                                                }
                                                t30.k.g(next);
                                                iVar = iVar2;
                                            } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                                iVar = iVar2;
                                                iVar.c.add(next);
                                            } else {
                                                iVar = iVar2;
                                                if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                    iVar.b.add(kVar);
                                                }
                                            }
                                            iVar2 = iVar;
                                        }
                                        list = list2;
                                        it = it2;
                                        i = 2;
                                        c = 3;
                                    }
                                    if (zBooleanValue4) {
                                        t30.k.j(next, "OneTimePerDay");
                                    } else {
                                        if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                            arrayList3.add(kVar);
                                            if (arrayList2 != null) {
                                                arrayList2.add(next.uuid);
                                            }
                                            t30.k.g(next);
                                            iVar = iVar2;
                                        } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                            iVar = iVar2;
                                            iVar.c.add(next);
                                        } else {
                                            iVar = iVar2;
                                            if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                iVar.b.add(kVar);
                                            }
                                        }
                                        iVar2 = iVar;
                                    }
                                    list = list2;
                                    it = it2;
                                    i = 2;
                                    c = 3;
                                }
                                iVar2 = iVar2;
                                list = list2;
                                it = it2;
                                i = 2;
                                c = 3;
                            }
                        }
                        iVar2 = iVar2;
                        i = 2;
                    }
                    c3 = 2;
                    if (zBooleanValue2) {
                        t30.k.j(next, "globalMaxCountOneDay");
                    } else {
                        kVar = new k(event, next, PopLayer.m().r(), r30.c.L());
                        configStatusA = CommonConfigRule.a(kVar, z);
                        if (list == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        globalExtension2 = next.globalExtension;
                        if (globalExtension2 != null) {
                            str2 = globalExtension2.interactionType;
                        } else {
                            str2 = InitSecurityBridge.BLANK_STRING;
                        }
                        t30.b.E(next.uuid, str2, z2);
                        if (z2) {
                            t30.k.j(next, "popTypeExclusive");
                            this = this;
                        } else {
                            str3 = event.uri;
                            str4 = event.curPage;
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "2140043248")) {
                                Object[] objArr8 = new Object[3];
                                objArr8[0] = next;
                                objArr8[c2] = str3;
                                objArr8[2] = str4;
                                zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("2140043248", objArr8)).booleanValue();
                                list2 = list;
                                it2 = it;
                            } else if (TextUtils.isEmpty(str3)) {
                                list2 = list;
                                it2 = it;
                                t30.b.D(next.uuid);
                                zBooleanValue3 = false;
                            } else {
                                list2 = list;
                                it2 = it;
                                t30.b.D(next.uuid);
                                zBooleanValue3 = false;
                            }
                            if (zBooleanValue3) {
                                t30.k.j(next, "PageMaxCountOneDay");
                            } else {
                                iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-578529795")) {
                                    zBooleanValue4 = ((Boolean) iSurgeon3.surgeon$dispatch("-578529795", new Object[]{next})).booleanValue();
                                } else {
                                    if (next.oneTimePerDay) {
                                        t30.b.z(next.uuid, false);
                                        zBooleanValue4 = false;
                                    } else {
                                        jSONArrayS = b30.e.s();
                                        if (jSONArrayS == null) {
                                            t30.b.z(next.uuid, false);
                                            zBooleanValue4 = false;
                                        } else if (jSONArrayS.contains(next.uuid)) {
                                            t30.b.z(next.uuid, true);
                                            zBooleanValue4 = true;
                                        } else {
                                            t30.b.z(next.uuid, false);
                                            zBooleanValue4 = false;
                                        }
                                    }
                                    if (zBooleanValue4) {
                                        t30.k.j(next, "OneTimePerDay");
                                    } else {
                                        if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                            arrayList3.add(kVar);
                                            if (arrayList2 != null) {
                                                arrayList2.add(next.uuid);
                                            }
                                            t30.k.g(next);
                                            iVar = iVar2;
                                        } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                            iVar = iVar2;
                                            iVar.c.add(next);
                                        } else {
                                            iVar = iVar2;
                                            if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                                iVar.b.add(kVar);
                                            }
                                        }
                                        iVar2 = iVar;
                                    }
                                    list = list2;
                                    it = it2;
                                    i = 2;
                                    c = 3;
                                }
                                if (zBooleanValue4) {
                                    t30.k.j(next, "OneTimePerDay");
                                } else {
                                    if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                                        arrayList3.add(kVar);
                                        if (arrayList2 != null) {
                                            arrayList2.add(next.uuid);
                                        }
                                        t30.k.g(next);
                                        iVar = iVar2;
                                    } else if (CommonConfigRule.ConfigStatus.VALIED_BUT_UNSTARTED == configStatusA) {
                                        iVar = iVar2;
                                        iVar.c.add(next);
                                    } else {
                                        iVar = iVar2;
                                        if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA) {
                                            iVar.b.add(kVar);
                                        }
                                    }
                                    iVar2 = iVar;
                                }
                                list = list2;
                                it = it2;
                                i = 2;
                                c = 3;
                            }
                            iVar2 = iVar2;
                            list = list2;
                            it = it2;
                            i = 2;
                            c = 3;
                        }
                    }
                    iVar2 = iVar2;
                    i = 2;
                }
            }
        }
        i iVar4 = iVar2;
        t30.b.n(arrayList3.size(), arrayList2, arrayList.size());
        g30.a.b.b(event.curPage);
        return iVar4;
    }

    public final i d(Event event, List<BaseConfigItem> list, boolean z) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516958935")) {
            return (i) iSurgeon.surgeon$dispatch("1516958935", new Object[]{this, event, list, Boolean.valueOf(z)});
        }
        i iVar = new i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1337779521")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1337779521", new Object[]{this, event})).booleanValue();
        } else if (event.source != 3) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            return e(event, list, z);
        }
        BaseConfigItem baseConfigItemO = o(event);
        if (baseConfigItemO != null) {
            k kVar = new k(event, baseConfigItemO, PopLayer.m().r(), r30.c.L());
            CommonConfigRule.ConfigStatus configStatusA = CommonConfigRule.a(kVar, z);
            if (CommonConfigRule.ConfigStatus.VALIED == configStatusA) {
                iVar.a.add(kVar);
                return iVar;
            }
            if (CommonConfigRule.ConfigStatus.INVALIED == configStatusA && kVar.i() != null && kVar.i().B != null) {
                iVar.b.add(kVar);
            }
        }
        return iVar;
    }

    public abstract i e(Event event, List<BaseConfigItem> list, boolean z);

    public final Map<String, List<BaseConfigItem>> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626046700")) {
            return (Map) iSurgeon.surgeon$dispatch("1626046700", new Object[]{this});
        }
        u();
        return this.c.a();
    }

    public final IConfigAdapter g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1244218427") ? (IConfigAdapter) iSurgeon.surgeon$dispatch("-1244218427", new Object[]{this}) : this.a.c();
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-52709497") ? (String) iSurgeon.surgeon$dispatch("-52709497", new Object[]{this}) : this.a.d();
    }

    public final List<String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1152389645") ? (List) iSurgeon.surgeon$dispatch("-1152389645", new Object[]{this}) : this.a.g();
    }

    public final void k(Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1639520652")) {
            iSurgeon.surgeon$dispatch("1639520652", new Object[]{this, set});
        } else {
            this.b.f(set);
        }
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123725205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1123725205", new Object[]{this})).booleanValue();
        }
        return this.a.j() || this.b.h();
    }

    public final List<BaseConfigItem> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2114453173")) {
            return (List) iSurgeon.surgeon$dispatch("-2114453173", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.e());
        arrayList.addAll(this.a.f());
        return arrayList;
    }

    public abstract BaseConfigItem o(Event event);

    public final BaseConfigItem.PageInfo p(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "959327353") ? (BaseConfigItem.PageInfo) iSurgeon.surgeon$dispatch("959327353", new Object[]{this, str, str2}) : r30.a.a().c(str, str2);
    }

    public final JSONObject q(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364961141")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-364961141", new Object[]{this, uri});
        }
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                for (String str : uri.getQueryParameterNames()) {
                    jSONObject2.put(str, uri.getQueryParameter(str));
                }
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                t30.f.b("DefaultConfigManager.parseUri.");
                t30.j.b("DefaultConfigManager_parseUri_error", th);
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void r(String str, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633402902")) {
            iSurgeon.surgeon$dispatch("1633402902", new Object[]{this, list, str});
            return;
        }
        if (PopLayer.v()) {
            t30.f.a("AConfigManager, putConfigsInfoMap, configList: %s, source: %s", j(list), str);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseConfigItem baseConfigItem = (BaseConfigItem) it.next();
            if (baseConfigItem != null && baseConfigItem.pageInfo != null) {
                Map<String, List<BaseConfigItem>> mapA = s30.c.c().a();
                if (!TextUtils.isEmpty(baseConfigItem.pageInfo.uri)) {
                    List<BaseConfigItem> arrayList = mapA.get(baseConfigItem.pageInfo.uri);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    if (!l(arrayList, baseConfigItem)) {
                        arrayList.add(baseConfigItem);
                    }
                    if (PopLayer.v()) {
                        t30.f.a("AConfigManager, putConfigsInfoMap, configMap put uri: %s, res: %s", baseConfigItem.pageInfo.uri, j(arrayList));
                    }
                    mapA.put(baseConfigItem.pageInfo.uri, arrayList);
                }
                String[] strArr = baseConfigItem.pageInfo.uris;
                if (strArr != null && strArr.length > 0) {
                    for (String str2 : strArr) {
                        if (!TextUtils.isEmpty(str2)) {
                            List<BaseConfigItem> arrayList2 = mapA.get(str2);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList<>();
                            }
                            if (!l(arrayList2, baseConfigItem)) {
                                arrayList2.add(baseConfigItem);
                            }
                            if (PopLayer.v()) {
                                t30.f.a("AConfigManager, putConfigsInfoMap, uris block, configMap put eachUri: %s, res: %s", str2, j(arrayList2));
                            }
                            mapA.put(str2, arrayList2);
                        }
                    }
                }
            }
        }
    }

    public final void s(CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677257215")) {
            iSurgeon.surgeon$dispatch("1677257215", new Object[]{this, copyOnWriteArrayList});
        } else {
            this.c.b(copyOnWriteArrayList);
        }
    }

    public final void t(IConfigAdapter iConfigAdapter, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-65300639")) {
            iSurgeon.surgeon$dispatch("-65300639", new Object[]{this, iConfigAdapter, context});
        }
    }

    public final synchronized void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605200209")) {
            iSurgeon.surgeon$dispatch("1605200209", new Object[]{this});
            return;
        }
        if (PopLayer.m().x()) {
            boolean zI = this.a.i();
            boolean zG = this.b.g();
            t30.f.a("AConfigManager, syncConfigs, observerIsDirty: %s, incrementalIsDirty: %s", Boolean.valueOf(zI), Boolean.valueOf(zG));
            if (zI || zG) {
                s30.c.c().a().clear();
                r("mConfigObserverManager", this.a.f());
                r("mConfigIncrementalManager", this.b.e());
                this.a.k();
                this.b.i();
            }
        }
    }

    public final void x(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711626028")) {
            iSurgeon.surgeon$dispatch("711626028", new Object[]{this, Boolean.FALSE, InitSecurityBridge.BLANK_STRING, context});
        } else {
            this.a.l(context);
        }
    }
}
