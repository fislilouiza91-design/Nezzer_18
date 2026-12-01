package com.aliexpress.android.moduleaisku.usecase.p001bottombar;

import aa0.z0;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import d20.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuBuyNowCaseServiceParamUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static final boolean b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Code duplicated, block: B:100:0x0163  */
        /* JADX WARN: Code duplicated, block: B:103:0x016a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0052 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:8:0x0037, B:14:0x0047, B:16:0x004c, B:19:0x0057, B:20:0x005e, B:22:0x0064, B:24:0x006d, B:27:0x0077, B:28:0x007d, B:31:0x0086, B:36:0x0090, B:38:0x0096, B:43:0x00a2, B:18:0x0052, B:13:0x0042), top: B:108:0x0037 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:8:0x0037, B:14:0x0047, B:16:0x004c, B:19:0x0057, B:20:0x005e, B:22:0x0064, B:24:0x006d, B:27:0x0077, B:28:0x007d, B:31:0x0086, B:36:0x0090, B:38:0x0096, B:43:0x00a2, B:18:0x0052, B:13:0x0042), top: B:108:0x0037 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x006d A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:8:0x0037, B:14:0x0047, B:16:0x004c, B:19:0x0057, B:20:0x005e, B:22:0x0064, B:24:0x006d, B:27:0x0077, B:28:0x007d, B:31:0x0086, B:36:0x0090, B:38:0x0096, B:43:0x00a2, B:18:0x0052, B:13:0x0042), top: B:108:0x0037 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0074  */
        /* JADX WARN: Code duplicated, block: B:27:0x0077 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:8:0x0037, B:14:0x0047, B:16:0x004c, B:19:0x0057, B:20:0x005e, B:22:0x0064, B:24:0x006d, B:27:0x0077, B:28:0x007d, B:31:0x0086, B:36:0x0090, B:38:0x0096, B:43:0x00a2, B:18:0x0052, B:13:0x0042), top: B:108:0x0037 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x008f  */
        /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:95:0x0145  */
        /* JADX WARN: Code duplicated, block: B:97:0x0159  */
        /* JADX WARN: Code duplicated, block: B:99:0x0161  */
        /* JADX WARN: Instruction removed from duplicated block: B:22:0x0064, please report this as an issue */
        @JvmStatic
        @NotNull
        public final DiffResult a(@Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
            Set<String> setKeySet;
            ArrayList arrayList;
            Object obj;
            boolean z;
            Set<String> hashSet;
            String str;
            String str2;
            boolean z2;
            boolean z3;
            String str3;
            String str4;
            String str5;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-115677223")) {
                return (DiffResult) iSurgeon.surgeon$dispatch("-115677223", new Object[]{this, map, map2});
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashSet<String> hashSet2 = new HashSet();
            if (map != null) {
                try {
                    setKeySet = map.keySet();
                    if (setKeySet == null) {
                        setKeySet = new HashSet<>();
                    }
                    hashSet2.addAll(setKeySet);
                    if (map2 != null || (hashSet = map2.keySet()) == null) {
                        hashSet = new HashSet<>();
                    }
                    hashSet2.addAll(hashSet);
                    for (String str6 : hashSet2) {
                        if (map != null) {
                            str = map.get(str6);
                        } else {
                            str = null;
                        }
                        str2 = map2 != null ? map2.get(str6) : null;
                        if (!TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!TextUtils.equals(str, str2) || (z2 && z3)) {
                            String str7 = str;
                            str3 = str2;
                            str4 = str7;
                            arrayList = arrayList3;
                            str5 = str6;
                        } else {
                            arrayList = arrayList3;
                            str5 = str6;
                            try {
                                a aVar = AISkuBuyNowCaseServiceParamUtil.a;
                                JSONObject jSONObjectD = aVar.d(str);
                                JSONObject jSONObjectD2 = aVar.d(str2);
                                if (jSONObjectD == null || jSONObjectD2 == null || !jSONObjectD.equals(jSONObjectD2)) {
                                    String str8 = str;
                                    str3 = str2;
                                    str4 = str8;
                                    if (!aVar.c(str5, str4, str3, jSONObjectD, jSONObjectD2, arrayList)) {
                                        String str9 = z2 ? "localMissing" : z3 ? "serviceMissing" : "diff";
                                        arrayList2.add(new DiffInfo(str5, str4 == null ? "-data-null-" : str4, str3 == null ? "-data-null-" : str3, str9));
                                        arrayList4.add(new DiffInfo(str5, str4 == null ? "-data-null-" : str4, str3 == null ? "-data-null-" : str3, str9));
                                    }
                                } else {
                                    String str10 = str;
                                    str3 = str2;
                                    str4 = str10;
                                }
                            } catch (Throwable th) {
                                th = th;
                                obj = Result.constructor-impl(g.a(th));
                                if (Result.exceptionOrNull-impl(obj) != null) {
                                    return new DiffResult(true, true, null, null, null, 28, null);
                                }
                                if (arrayList2.size() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return new DiffResult(z, arrayList4.size() > 0, arrayList2, arrayList4, arrayList);
                            }
                        }
                        if (!z2 && z3) {
                            if (str4 == null) {
                                str4 = "-data-null-";
                            }
                            if (str3 == null) {
                                str3 = "-data-null-";
                            }
                            arrayList2.add(new DiffInfo(str5, str4, str3, "null"));
                        }
                        arrayList3 = arrayList;
                    }
                    arrayList = arrayList3;
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    th = th2;
                    arrayList = arrayList3;
                    obj = Result.constructor-impl(g.a(th));
                    if (Result.exceptionOrNull-impl(obj) != null) {
                        return new DiffResult(true, true, null, null, null, 28, null);
                    }
                    if (arrayList2.size() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return new DiffResult(z, arrayList4.size() > 0, arrayList2, arrayList4, arrayList);
                }
            } else {
                setKeySet = new HashSet<>();
                hashSet2.addAll(setKeySet);
                if (map2 != null) {
                    hashSet = new HashSet<>();
                } else {
                    hashSet = new HashSet<>();
                }
                hashSet2.addAll(hashSet);
                while (r13.hasNext()) {
                    if (map != null) {
                        str = map.get(str6);
                    } else {
                        str = null;
                    }
                    if (map2 != null) {
                    }
                    if (TextUtils.isEmpty(str)) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (TextUtils.equals(str, str2)) {
                        String str11 = str;
                        str3 = str2;
                        str4 = str11;
                        arrayList = arrayList3;
                        str5 = str6;
                    } else {
                        String str12 = str;
                        str3 = str2;
                        str4 = str12;
                        arrayList = arrayList3;
                        str5 = str6;
                    }
                    if (!z2) {
                    }
                    arrayList3 = arrayList;
                }
                arrayList = arrayList3;
                obj = Result.constructor-impl(l.a);
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                return new DiffResult(true, true, null, null, null, 28, null);
            }
            if (arrayList2.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            return new DiffResult(z, arrayList4.size() > 0, arrayList2, arrayList4, arrayList);
        }

        @JvmStatic
        @Nullable
        public final Map<String, String> b(@Nullable String str) {
            HashMap map;
            List listF0;
            HashMap map2;
            List listF1;
            List listF2;
            List listF3;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1432698105")) {
                return (Map) iSurgeon.surgeon$dispatch("-1432698105", new Object[]{this, str});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1641754572")) {
                map = (HashMap) iSurgeon2.surgeon$dispatch("1641754572", new Object[]{this, str});
            } else if (str == null || str.length() == 0) {
                map = null;
            } else {
                try {
                    if (w.u(str, "?", false)) {
                        String strSubstring = str.substring(w.C(str, "?", 0, false, 6) + 1, str.length());
                        i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        List listSplit = new Regex("&").split(strSubstring, 0);
                        if (listSplit.isEmpty()) {
                            listF2 = EmptyList.INSTANCE;
                            break;
                        }
                        ListIterator listIterator = listSplit.listIterator(listSplit.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                listF2 = EmptyList.INSTANCE;
                                break;
                            }
                            if (((String) listIterator.previous()).length() != 0) {
                                listF2 = y.f0(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        String[] strArr = (String[]) listF2.toArray(new String[0]);
                        if (strArr != null && strArr.length > 0) {
                            map2 = new HashMap(strArr.length);
                            for (String str2 : strArr) {
                                List listSplit2 = new Regex("=").split(str2, 0);
                                if (listSplit2.isEmpty()) {
                                    listF3 = EmptyList.INSTANCE;
                                    break;
                                }
                                ListIterator listIterator2 = listSplit2.listIterator(listSplit2.size());
                                while (true) {
                                    if (!listIterator2.hasPrevious()) {
                                        listF3 = EmptyList.INSTANCE;
                                        break;
                                    }
                                    if (((String) listIterator2.previous()).length() != 0) {
                                        listF3 = y.f0(listSplit2, listIterator2.nextIndex() + 1);
                                        break;
                                    }
                                }
                                String[] strArr2 = (String[]) listF3.toArray(new String[0]);
                                if (strArr2 != null && strArr2.length >= 1) {
                                    map2.put(strArr2[0], strArr2.length >= 2 ? strArr2[1] : InitSecurityBridge.BLANK_STRING);
                                }
                            }
                            map = map2;
                        }
                        Result.constructor-impl(l.a);
                        map = null;
                    } else {
                        List listSplit3 = new Regex("&").split(str, 0);
                        if (listSplit3.isEmpty()) {
                            listF0 = EmptyList.INSTANCE;
                            break;
                        }
                        ListIterator listIterator3 = listSplit3.listIterator(listSplit3.size());
                        while (true) {
                            if (!listIterator3.hasPrevious()) {
                                listF0 = EmptyList.INSTANCE;
                                break;
                            }
                            if (((String) listIterator3.previous()).length() != 0) {
                                listF0 = y.f0(listSplit3, listIterator3.nextIndex() + 1);
                                break;
                            }
                        }
                        String[] strArr3 = (String[]) listF0.toArray(new String[0]);
                        if (strArr3 != null && strArr3.length > 0) {
                            map2 = new HashMap(strArr3.length);
                            for (String str3 : strArr3) {
                                List listSplit4 = new Regex("=").split(str3, 0);
                                if (listSplit4.isEmpty()) {
                                    listF1 = EmptyList.INSTANCE;
                                    break;
                                }
                                ListIterator listIterator4 = listSplit4.listIterator(listSplit4.size());
                                while (true) {
                                    if (!listIterator4.hasPrevious()) {
                                        listF1 = EmptyList.INSTANCE;
                                        break;
                                    }
                                    if (((String) listIterator4.previous()).length() != 0) {
                                        listF1 = y.f0(listSplit4, listIterator4.nextIndex() + 1);
                                        break;
                                    }
                                }
                                String[] strArr4 = (String[]) listF1.toArray(new String[0]);
                                if (strArr4 != null && strArr4.length >= 1) {
                                    map2.put(strArr4[0], strArr4.length >= 2 ? strArr4[1] : InitSecurityBridge.BLANK_STRING);
                                }
                            }
                            map = map2;
                        }
                        Result.constructor-impl(l.a);
                        map = null;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1890032581")) {
                return (Map) iSurgeon3.surgeon$dispatch("-1890032581", new Object[]{this, map, str});
            }
            if (str == null || map == null) {
                return map;
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str4 = (String) entry.getValue();
                    if (str4 == null || TextUtils.isEmpty(str4)) {
                        linkedHashMap.put(entry.getKey(), str4);
                    } else {
                        try {
                            linkedHashMap.put(entry.getKey(), Uri.decode(str4));
                            obj = Result.constructor-impl(l.a);
                        } catch (Throwable th2) {
                            obj = Result.constructor-impl(g.a(th2));
                        }
                        if (Result.exceptionOrNull-impl(obj) != null) {
                            linkedHashMap.put(entry.getKey(), str4);
                        }
                    }
                }
                return linkedHashMap;
            } catch (Throwable th3) {
                Result.constructor-impl(g.a(th3));
                return map;
            }
        }

        public final boolean c(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, ArrayList arrayList) {
            boolean zEquals = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "888172835")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("888172835", new Object[]{this, str, str2, str3, jSONObject, jSONObject2, arrayList})).booleanValue();
            }
            if (TextUtils.equals("pdpBuyParams", str) && jSONObject != null && jSONObject2 != null) {
                if (jSONObject.containsKey("customizeInfoId")) {
                    jSONObject.remove("customizeInfoId");
                    zEquals = jSONObject.equals(jSONObject2);
                }
                if (AISkuBuyNowCaseServiceParamUtil.b && !zEquals && jSONObject.containsKey("promotionToolCodes") && jSONObject2.containsKey("promotionToolCodes")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("promotionToolCodes");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("promotionToolCodes");
                    jSONObject.remove("promotionToolCodes");
                    jSONObject2.remove("promotionToolCodes");
                    if (jSONObject.equals(jSONObject2)) {
                        Iterator it = jSONArray2.iterator();
                        while (it.hasNext()) {
                            if (!jSONArray.contains(it.next())) {
                            }
                        }
                        if (str2 == null) {
                            str2 = "-data-null-";
                        }
                        if (str3 == null) {
                            str3 = "-data-null-";
                        }
                        arrayList.add(new DiffInfo(str, str2, str3, "localMissing"));
                        return true;
                    }
                }
            }
            return zEquals;
        }

        @Nullable
        public final JSONObject d(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "855797989")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("855797989", new Object[]{this, str});
            }
            try {
                return JSON.parseObject(str);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
    }

    static {
        z zVar = z.a;
        zVar.N0();
        b = zVar.D();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/moduleaisku/usecase/bottombar/AISkuBuyNowCaseServiceParamUtil$DiffInfo;", "Ljava/io/Serializable;", "key", InitSecurityBridge.BLANK_STRING, "localValue", "serviceValue", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getLocalValue", "getServiceValue", "getType", "component1", "component2", "component3", "component4", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DiffInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String key;

        @Nullable
        private final String localValue;

        @Nullable
        private final String serviceValue;

        @Nullable
        private final String type;

        public DiffInfo(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            i.f(str, "key");
            this.key = str;
            this.localValue = str2;
            this.serviceValue = str3;
            this.type = str4;
        }

        public static /* synthetic */ DiffInfo copy$default(DiffInfo diffInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = diffInfo.key;
            }
            if ((i & 2) != 0) {
                str2 = diffInfo.localValue;
            }
            if ((i & 4) != 0) {
                str3 = diffInfo.serviceValue;
            }
            if ((i & 8) != 0) {
                str4 = diffInfo.type;
            }
            return diffInfo.copy(str, str2, str3, str4);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1949910456") ? (String) iSurgeon.surgeon$dispatch("-1949910456", new Object[]{this}) : this.key;
        }

        @Nullable
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1738559543") ? (String) iSurgeon.surgeon$dispatch("-1738559543", new Object[]{this}) : this.localValue;
        }

        @Nullable
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1527208630") ? (String) iSurgeon.surgeon$dispatch("-1527208630", new Object[]{this}) : this.serviceValue;
        }

        @Nullable
        public final String component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1315857717") ? (String) iSurgeon.surgeon$dispatch("-1315857717", new Object[]{this}) : this.type;
        }

        @NotNull
        public final DiffInfo copy(@NotNull String key, @Nullable String localValue, @Nullable String serviceValue, @Nullable String type) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1498289300")) {
                return (DiffInfo) iSurgeon.surgeon$dispatch("1498289300", new Object[]{this, key, localValue, serviceValue, type});
            }
            i.f(key, "key");
            return new DiffInfo(key, localValue, serviceValue, type);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1814886739")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1814886739", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiffInfo)) {
                return false;
            }
            DiffInfo diffInfo = (DiffInfo) other;
            return i.a(this.key, diffInfo.key) && i.a(this.localValue, diffInfo.localValue) && i.a(this.serviceValue, diffInfo.serviceValue) && i.a(this.type, diffInfo.type);
        }

        @NotNull
        public final String getKey() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "491669149") ? (String) iSurgeon.surgeon$dispatch("491669149", new Object[]{this}) : this.key;
        }

        @Nullable
        public final String getLocalValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-239838146") ? (String) iSurgeon.surgeon$dispatch("-239838146", new Object[]{this}) : this.localValue;
        }

        @Nullable
        public final String getServiceValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-267524876") ? (String) iSurgeon.surgeon$dispatch("-267524876", new Object[]{this}) : this.serviceValue;
        }

        @Nullable
        public final String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-540425614") ? (String) iSurgeon.surgeon$dispatch("-540425614", new Object[]{this}) : this.type;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1382812572")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1382812572", new Object[]{this})).intValue();
            }
            int iHashCode = this.key.hashCode() * 31;
            String str = this.localValue;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.serviceValue;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.type;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "684762144")) {
                return (String) iSurgeon.surgeon$dispatch("684762144", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("DiffInfo(key=");
            sb.append(this.key);
            sb.append(", localValue=");
            sb.append(this.localValue);
            sb.append(", serviceValue=");
            sb.append(this.serviceValue);
            sb.append(", type=");
            return z0.b(sb, this.type, ')');
        }

        public /* synthetic */ DiffInfo(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003JS\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/moduleaisku/usecase/bottombar/AISkuBuyNowCaseServiceParamUtil$DiffResult;", "Ljava/io/Serializable;", "hasDiff", InitSecurityBridge.BLANK_STRING, "hasDiffIgnoreNull", "diffList", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/usecase/bottombar/AISkuBuyNowCaseServiceParamUtil$DiffInfo;", "diffListIgnoreNull", "subDiffList", "(ZZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDiffList", "()Ljava/util/List;", "getDiffListIgnoreNull", "getHasDiff", "()Z", "getHasDiffIgnoreNull", "getSubDiffList", "component1", "component2", "component3", "component4", "component5", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", InitSecurityBridge.BLANK_STRING, "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DiffResult implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final List<DiffInfo> diffList;

        @Nullable
        private final List<DiffInfo> diffListIgnoreNull;
        private final boolean hasDiff;
        private final boolean hasDiffIgnoreNull;

        @Nullable
        private final List<DiffInfo> subDiffList;

        public DiffResult(boolean z, boolean z2, @Nullable List<DiffInfo> list, @Nullable List<DiffInfo> list2, @Nullable List<DiffInfo> list3) {
            this.hasDiff = z;
            this.hasDiffIgnoreNull = z2;
            this.diffList = list;
            this.diffListIgnoreNull = list2;
            this.subDiffList = list3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DiffResult copy$default(DiffResult diffResult, boolean z, boolean z2, List list, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = diffResult.hasDiff;
            }
            if ((i & 2) != 0) {
                z2 = diffResult.hasDiffIgnoreNull;
            }
            if ((i & 4) != 0) {
                list = diffResult.diffList;
            }
            if ((i & 8) != 0) {
                list2 = diffResult.diffListIgnoreNull;
            }
            if ((i & 16) != 0) {
                list3 = diffResult.subDiffList;
            }
            List list4 = list3;
            List list5 = list;
            return diffResult.copy(z, z2, list5, list2, list4);
        }

        public final boolean component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "433090701") ? ((Boolean) iSurgeon.surgeon$dispatch("433090701", new Object[]{this})).booleanValue() : this.hasDiff;
        }

        public final boolean component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "433120492") ? ((Boolean) iSurgeon.surgeon$dispatch("433120492", new Object[]{this})).booleanValue() : this.hasDiffIgnoreNull;
        }

        @Nullable
        public final List<DiffInfo> component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1881924128") ? (List) iSurgeon.surgeon$dispatch("1881924128", new Object[]{this}) : this.diffList;
        }

        @Nullable
        public final List<DiffInfo> component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1037452257") ? (List) iSurgeon.surgeon$dispatch("1037452257", new Object[]{this}) : this.diffListIgnoreNull;
        }

        @Nullable
        public final List<DiffInfo> component5() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "192980386") ? (List) iSurgeon.surgeon$dispatch("192980386", new Object[]{this}) : this.subDiffList;
        }

        @NotNull
        public final DiffResult copy(boolean hasDiff, boolean hasDiffIgnoreNull, @Nullable List<DiffInfo> diffList, @Nullable List<DiffInfo> diffListIgnoreNull, @Nullable List<DiffInfo> subDiffList) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "298472801") ? (DiffResult) iSurgeon.surgeon$dispatch("298472801", new Object[]{this, Boolean.valueOf(hasDiff), Boolean.valueOf(hasDiffIgnoreNull), diffList, diffListIgnoreNull, subDiffList}) : new DiffResult(hasDiff, hasDiffIgnoreNull, diffList, diffListIgnoreNull, subDiffList);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2050095134")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2050095134", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiffResult)) {
                return false;
            }
            DiffResult diffResult = (DiffResult) other;
            return this.hasDiff == diffResult.hasDiff && this.hasDiffIgnoreNull == diffResult.hasDiffIgnoreNull && i.a(this.diffList, diffResult.diffList) && i.a(this.diffListIgnoreNull, diffResult.diffListIgnoreNull) && i.a(this.subDiffList, diffResult.subDiffList);
        }

        @Nullable
        public final List<DiffInfo> getDiffList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "920612371") ? (List) iSurgeon.surgeon$dispatch("920612371", new Object[]{this}) : this.diffList;
        }

        @Nullable
        public final List<DiffInfo> getDiffListIgnoreNull() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2045800660") ? (List) iSurgeon.surgeon$dispatch("-2045800660", new Object[]{this}) : this.diffListIgnoreNull;
        }

        public final boolean getHasDiff() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2121796024") ? ((Boolean) iSurgeon.surgeon$dispatch("2121796024", new Object[]{this})).booleanValue() : this.hasDiff;
        }

        public final boolean getHasDiffIgnoreNull() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-285083201") ? ((Boolean) iSurgeon.surgeon$dispatch("-285083201", new Object[]{this})).booleanValue() : this.hasDiffIgnoreNull;
        }

        @Nullable
        public final List<DiffInfo> getSubDiffList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1101477129") ? (List) iSurgeon.surgeon$dispatch("-1101477129", new Object[]{this}) : this.subDiffList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        public int hashCode() {
            ?? r2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "759031765")) {
                return ((Integer) iSurgeon.surgeon$dispatch("759031765", new Object[]{this})).intValue();
            }
            boolean z = this.hasDiff;
            if (z) {
                r2 = z;
                r2 = 1;
            }
            r2 = z;
            int i = r2 * 31;
            boolean z2 = this.hasDiffIgnoreNull;
            int i2 = (i + (z2 ? 1 : z2)) * 31;
            List<DiffInfo> list = this.diffList;
            int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
            List<DiffInfo> list2 = this.diffListIgnoreNull;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<DiffInfo> list3 = this.subDiffList;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "240115919")) {
                return (String) iSurgeon.surgeon$dispatch("240115919", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("DiffResult(hasDiff=");
            sb.append(this.hasDiff);
            sb.append(", hasDiffIgnoreNull=");
            sb.append(this.hasDiffIgnoreNull);
            sb.append(", diffList=");
            sb.append(this.diffList);
            sb.append(", diffListIgnoreNull=");
            sb.append(this.diffListIgnoreNull);
            sb.append(", subDiffList=");
            return c.a(sb, this.subDiffList, ')');
        }

        public /* synthetic */ DiffResult(boolean z, boolean z2, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : list3);
        }
    }
}
