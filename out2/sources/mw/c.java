package mw;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import ke.i;
import kotlin.Pair;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static String b = "";

    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    public final Pair<String, String> a(d dVar) {
        String str;
        IDMComponent data;
        IDMComponent data2;
        JSONObject events;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043821594")) {
            return (Pair) iSurgeon.surgeon$dispatch("-2043821594", new Object[]{this, dVar});
        }
        String id = null;
        Object obj = (dVar == null || (data2 = dVar.getData()) == null || (events = data2.getEvents()) == null) ? null : events.get("onAppear");
        JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (jSONArray == null) {
            str = InitSecurityBridge.BLANK_STRING;
        } else {
            if (jSONArray.isEmpty()) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                Object obj2 = jSONArray.get(0);
                JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                Object obj3 = jSONObject != null ? jSONObject.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                JSONObject jSONObject2 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                Object obj4 = jSONObject2 != null ? jSONObject2.get("spm") : null;
                str = obj4 instanceof String ? (String) obj4 : null;
            } else {
                str = InitSecurityBridge.BLANK_STRING;
            }
        }
        if (str != null) {
            str2 = str;
        }
        if (dVar != null && (data = dVar.getData()) != null) {
            id = data.getId();
        }
        return new Pair<>(str2, id);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-906919716") ? (String) iSurgeon.surgeon$dispatch("-906919716", new Object[]{this}) : b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015b  */
    /* JADX WARN: Code duplicated, block: B:102:0x015e A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0163  */
    /* JADX WARN: Code duplicated, block: B:106:0x0168 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x016b  */
    /* JADX WARN: Code duplicated, block: B:109:0x016e A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0176  */
    /* JADX WARN: Code duplicated, block: B:113:0x017b A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0185 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x018a  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x013f A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0142  */
    /* JADX WARN: Code duplicated, block: B:92:0x0145 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x014b  */
    /* JADX WARN: Code duplicated, block: B:95:0x014c  */
    /* JADX WARN: Code duplicated, block: B:97:0x014f A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0158 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:10:0x0029, B:12:0x003c, B:13:0x0044, B:15:0x004a, B:18:0x0066, B:26:0x007b, B:29:0x0082, B:31:0x009c, B:34:0x00a5, B:36:0x00ab, B:38:0x00b1, B:40:0x00b5, B:43:0x00bb, B:44:0x00bf, B:46:0x00c5, B:48:0x00cf, B:53:0x00d8, B:55:0x00de, B:57:0x00e4, B:59:0x00e8, B:62:0x00ee, B:64:0x00f5, B:66:0x00f9, B:69:0x00ff, B:71:0x0108, B:73:0x010c, B:76:0x0112, B:79:0x011a, B:82:0x0125, B:84:0x0130, B:87:0x013b, B:89:0x013f, B:92:0x0145, B:97:0x014f, B:99:0x0158, B:102:0x015e, B:104:0x0164, B:106:0x0168, B:109:0x016e, B:111:0x0177, B:113:0x017b, B:115:0x017f, B:117:0x0185, B:119:0x018b, B:23:0x0070, B:122:0x01c2, B:124:0x01ca, B:125:0x01d3, B:127:0x01d9, B:128:0x01e2, B:130:0x01fd, B:131:0x0207, B:135:0x0213, B:138:0x0229, B:142:0x0234, B:143:0x023f, B:145:0x0245, B:146:0x0257, B:148:0x0267, B:150:0x02ac), top: B:156:0x0029 }] */
    public final void c(@Nullable String str, @Nullable String str2, @Nullable List<? extends d> list) {
        int i;
        Object obj;
        JSONArray jSONArray;
        Object obj2;
        JSONObject jSONObject;
        Object obj3;
        JSONObject jSONObject2;
        Object obj4;
        String str3;
        IDMComponent data;
        String id;
        JSONObject jSONObject3;
        JSONObject data2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477027592")) {
            iSurgeon.surgeon$dispatch("-1477027592", new Object[]{this, str, str2, list});
            return;
        }
        String str4 = InitSecurityBridge.BLANK_STRING;
        try {
            b = str2 == null ? InitSecurityBridge.BLANK_STRING : str2;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (list != null) {
                for (d dVar : list) {
                    Pair<String, String> pairA = a.a(dVar);
                    String str5 = (String) pairA.component1();
                    String str6 = (String) pairA.component2();
                    if (str5 == null || str5.length() == 0) {
                        sb2.append(str6);
                        sb2.append(",");
                    }
                    if (str5 == null || str5.length() == 0) {
                        IDMComponent data3 = dVar.getData();
                        Object obj5 = (data3 == null || (data2 = data3.getData()) == null) ? null : data2.get(AHEWrapperView.DATA);
                        JSONArray jSONArray2 = obj5 instanceof JSONArray ? (JSONArray) obj5 : null;
                        if (jSONArray2 != null) {
                            for (Object obj6 : jSONArray2) {
                                JSONObject jSONObject4 = obj6 instanceof JSONObject ? (JSONObject) obj6 : null;
                                Object obj7 = (jSONObject4 == null || (jSONObject3 = jSONObject4.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) == null) ? null : jSONObject3.get(AHEWrapperView.DATA);
                                JSONArray jSONArray3 = obj7 instanceof JSONArray ? (JSONArray) obj7 : null;
                                Object obj8 = jSONArray3 != null ? jSONArray3.get(0) : null;
                                JSONObject jSONObject5 = obj8 instanceof JSONObject ? (JSONObject) obj8 : null;
                                Object obj9 = jSONObject5 != null ? jSONObject5.get("products") : null;
                                JSONArray jSONArray4 = obj9 instanceof JSONArray ? (JSONArray) obj9 : null;
                                int size = jSONArray4 != null ? jSONArray4.size() : 0;
                                String string = jSONObject4 != null ? jSONObject4.getString("spmc") : null;
                                if (jSONObject4 != null) {
                                    i = size;
                                    JSONObject jSONObject6 = jSONObject4.getJSONObject("events");
                                    obj = jSONObject6 != null ? jSONObject6.get("onAppear") : null;
                                    if (obj instanceof JSONArray) {
                                        jSONArray = (JSONArray) obj;
                                    } else {
                                        jSONArray = null;
                                    }
                                    if (jSONArray == null) {
                                        if (!jSONArray.isEmpty()) {
                                            jSONArray = null;
                                        }
                                        if (jSONArray != null) {
                                            obj2 = jSONArray.get(0);
                                            if (obj2 instanceof JSONObject) {
                                                jSONObject = (JSONObject) obj2;
                                            } else {
                                                jSONObject = null;
                                            }
                                            if (jSONObject != null) {
                                                obj3 = jSONObject.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                                            } else {
                                                obj3 = null;
                                            }
                                            if (obj3 instanceof JSONObject) {
                                                jSONObject2 = (JSONObject) obj3;
                                            } else {
                                                jSONObject2 = null;
                                            }
                                            if (jSONObject2 != null) {
                                                obj4 = jSONObject2.get("spm");
                                            } else {
                                                obj4 = null;
                                            }
                                            if (obj4 instanceof String) {
                                                str3 = (String) obj4;
                                            } else {
                                                str3 = null;
                                            }
                                            data = dVar.getData();
                                            if (data != null) {
                                                id = data.getId();
                                            } else {
                                                id = null;
                                            }
                                            linkedHashMap.put(string + "ProductSize", String.valueOf(i));
                                            sb.append(str3);
                                            sb.append("_");
                                            sb.append(id);
                                            sb.append("_");
                                            sb.append(dVar.getFloorName());
                                            sb.append(",");
                                        }
                                    }
                                } else {
                                    i = size;
                                }
                                if (obj instanceof JSONArray) {
                                    jSONArray = (JSONArray) obj;
                                } else {
                                    jSONArray = null;
                                }
                                if (jSONArray == null) {
                                    if (!jSONArray.isEmpty()) {
                                        jSONArray = null;
                                    }
                                    if (jSONArray != null) {
                                        obj2 = jSONArray.get(0);
                                        if (obj2 instanceof JSONObject) {
                                            jSONObject = (JSONObject) obj2;
                                        } else {
                                            jSONObject = null;
                                        }
                                        if (jSONObject != null) {
                                            obj3 = jSONObject.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                                        } else {
                                            obj3 = null;
                                        }
                                        if (obj3 instanceof JSONObject) {
                                            jSONObject2 = (JSONObject) obj3;
                                        } else {
                                            jSONObject2 = null;
                                        }
                                        if (jSONObject2 != null) {
                                            obj4 = jSONObject2.get("spm");
                                        } else {
                                            obj4 = null;
                                        }
                                        if (obj4 instanceof String) {
                                            str3 = (String) obj4;
                                        } else {
                                            str3 = null;
                                        }
                                        data = dVar.getData();
                                        if (data != null) {
                                            id = data.getId();
                                        } else {
                                            id = null;
                                        }
                                        linkedHashMap.put(string + "ProductSize", String.valueOf(i));
                                        sb.append(str3);
                                        sb.append("_");
                                        sb.append(id);
                                        sb.append("_");
                                        sb.append(dVar.getFloorName());
                                        sb.append(",");
                                    }
                                }
                            }
                        }
                    } else {
                        sb.append(str5);
                        sb.append("_");
                        sb.append(str6);
                        sb.append("_");
                        sb.append(dVar.getFloorName());
                        sb.append(",");
                    }
                }
            }
            boolean z = true;
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 1);
            }
            Properties properties = new Properties();
            properties.put("responsePageId", str2);
            properties.put("floorList", sb.toString());
            if (sb2.length() > 0) {
                properties.put("emptySpmList", sb2.toString());
            }
            if (sb.length() != 0) {
                z = false;
            }
            properties.put("isEmpty", String.valueOf(z));
            String strA = AEGlobalExperimentSDK.a.A("gop_scene");
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
            properties.put("gabGopScene", strA);
            if (str != null) {
                str4 = str;
            }
            properties.put("traceId", str4);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                properties.put(entry.getKey(), entry.getValue());
            }
            i.d("home_request_flow_context", properties);
            e eVar = e.a;
            if (eVar.f()) {
                String str7 = "[FloorMonitor] params = " + properties + '}';
                StringBuilder sb3 = new StringBuilder();
                sb3.append("HomeFlowLog_New");
                sb3.append(": ");
                sb3.append("[FloorMonitor] params = " + properties + '}');
                System.out.println((Object) sb3.toString());
                if (eVar.g()) {
                    eVar.a().add(str7);
                }
            }
        } catch (Throwable th) {
            if (e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[FloorMonitor] monitorFloorViewModel threw: "), new StringBuilder("HomeFlowLog_New: ")));
            }
        }
    }
}
