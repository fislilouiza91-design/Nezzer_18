package rz;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import ky.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qz.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map a(int i, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1740787121") ? (Map) iSurgeon.surgeon$dispatch("-1740787121", new Object[]{this, str, Integer.valueOf(i), str2}) : i0.i(new Pair[]{new Pair("source", str), new Pair("dropScene", String.valueOf(i)), new Pair("style", "0"), new Pair("search_guide", str2)});
    }

    @NotNull
    public final Map<String, String> b(@NotNull String str, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961912277")) {
            return (Map) iSurgeon.surgeon$dispatch("961912277", new Object[]{this, str, map});
        }
        i.f(map, "commonUtLogMap");
        return i0.i(new Pair[]{new Pair("search_guide", str), new Pair("utLogMap", JSON.toJSONString(map))});
    }

    @NotNull
    public final Map<String, String> c(@NotNull String str, boolean z, @NotNull String str2, @NotNull Map<String, String> map, @NotNull Map<String, ? extends Map<String, String>> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940232169")) {
            return (Map) iSurgeon.surgeon$dispatch("940232169", new Object[]{this, str, Boolean.valueOf(z), str2, map, map2});
        }
        i.f(str, "term");
        i.f(map, "commonUtLogMap");
        i.f(map2, "queryUtLogMap");
        return i0.i(new Pair[]{new Pair("selectStatus", z ? "0" : "1"), new Pair("display_keyword", str), new Pair("search_guide", str2), new Pair("aiRecWordsPosition", "panel"), new Pair("utLogMap", JSON.toJSONString(g(map, map2.get(str))))});
    }

    @NotNull
    public final z10.i d(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191380031")) {
            return (z10.i) iSurgeon.surgeon$dispatch("191380031", new Object[]{this, str, str2});
        }
        i.f(str, "rawQuery");
        i.f(str2, "dispQ");
        if (str2.length() <= 0) {
            str2 = str;
        }
        z10.i iVar = new z10.i();
        iVar.h("aiOrigQ", str);
        iVar.h("q", str2);
        iVar.h("query", str2);
        iVar.h("keywords", str2);
        iVar.d("aiRecWords", "aiRecWordsPosition", "pinPids");
        return iVar;
    }

    @NotNull
    public final Map<String, String> e(@NotNull String str, @NotNull Map<String, String> map, @NotNull Map<String, ? extends Map<String, String>> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484976913")) {
            return (Map) iSurgeon.surgeon$dispatch("484976913", new Object[]{this, str, map, map2});
        }
        i.f(map, "commonUtLogMap");
        i.f(map2, "queryUtLogMap");
        Map<String, String> mapG = g(map, map2.get(str));
        Pair pair = new Pair("show_querys", str);
        String str2 = map.get("scene");
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        return i0.i(new Pair[]{pair, new Pair("search_guide", str2), new Pair("utLogMap", JSON.toJSONString(mapG))});
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0096 A[Catch: Exception -> 0x0082, PHI: r6
      0x0096: PHI (r6v8 java.lang.String) = (r6v7 java.lang.String), (r6v16 java.lang.String) binds: [B:10:0x005e, B:23:0x0092] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0082, blocks: (B:9:0x0058, B:11:0x0060, B:12:0x0068, B:14:0x006e, B:19:0x0085, B:21:0x0089, B:25:0x0096, B:28:0x00a8), top: B:58:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8 A[Catch: Exception -> 0x0082, TRY_LEAVE, TryCatch #0 {Exception -> 0x0082, blocks: (B:9:0x0058, B:11:0x0060, B:12:0x0068, B:14:0x006e, B:19:0x0085, B:21:0x0089, B:25:0x0096, B:28:0x00a8), top: B:58:0x0058 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00a8, please report this as an issue */
    @Nullable
    public final z10.i f(@NotNull String str, @NotNull Map<String, String> map, @NotNull Map<String, String> map2, @NotNull String str2, @NotNull String str3) {
        String str4;
        JSONObject jSONObject;
        Object next;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342556652")) {
            return (z10.i) iSurgeon.surgeon$dispatch("-1342556652", new Object[]{this, str, map, map2, str2, str3});
        }
        i.f(map, "querySearchMap");
        i.f(map2, "researchTerms");
        i.f(str2, "rawQuery");
        i.f(str3, "dispQ");
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str5 = null;
        if (InstrumentAPI.support(iSurgeon2, "-1893737591")) {
            str4 = (String) iSurgeon2.surgeon$dispatch("-1893737591", new Object[]{this, str, map});
        } else {
            try {
                String str6 = map.get(str);
                if (str6 == null) {
                    Iterator<T> it = map.entrySet().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!t.m((String) ((Map.Entry) next).getKey(), str, true));
                    Map.Entry entry = (Map.Entry) next;
                    str6 = entry != null ? (String) entry.getValue() : null;
                    if (str6 == null) {
                        str4 = null;
                    } else {
                        jSONObject = JSON.parseObject(c.a(str6)).getJSONObject("algoParams");
                        if (jSONObject == null) {
                            str4 = null;
                        } else {
                            str4 = str + ':' + jSONObject;
                        }
                    }
                } else {
                    jSONObject = JSON.parseObject(c.a(str6)).getJSONObject("algoParams");
                    if (jSONObject == null) {
                        str4 = null;
                    } else {
                        str4 = str + ':' + jSONObject;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (str4 == null) {
            return null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2111809903")) {
            str3 = (String) iSurgeon3.surgeon$dispatch("-2111809903", new Object[]{this, str, map2, str3, str2});
        } else {
            String str7 = map2.get(str);
            if (str7 == null) {
                Iterator<T> it2 = map2.entrySet().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!t.m((String) ((Map.Entry) next2).getKey(), str, true));
                Map.Entry entry2 = (Map.Entry) next2;
                if (entry2 != null) {
                    str5 = (String) entry2.getValue();
                }
            } else {
                str5 = str7;
            }
            if (str5 != null && str5.length() != 0) {
                str3 = str5;
            } else if (str3.length() <= 0) {
                str3 = str2;
            }
        }
        z10.i iVar = new z10.i();
        iVar.h("aiRecWords", str4);
        iVar.h("aiRecWordsPosition", "panel");
        iVar.h("aiOrigQ", str2);
        iVar.h("q", str3);
        iVar.h("query", str3);
        iVar.h("keywords", str3);
        iVar.d("pinPids");
        return iVar;
    }

    @NotNull
    public final Map<String, String> g(@NotNull Map<String, String> map, @Nullable Map<String, String> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703926297")) {
            return (Map) iSurgeon.surgeon$dispatch("1703926297", new Object[]{this, map, map2});
        }
        i.f(map, "commonMap");
        return (map2 == null || map2.isEmpty()) ? map : i0.m(map, map2);
    }

    public final qz.a h(JSONObject jSONObject) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708307199")) {
            return (qz.a) iSurgeon.surgeon$dispatch("1708307199", new Object[]{this, jSONObject});
        }
        try {
            String string = jSONObject.getString("contentType");
            if (string == null) {
                return null;
            }
            String string2 = jSONObject.getString("name");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            String string3 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
            JSONArray jSONArray = jSONObject.getJSONArray("contentList");
            if (jSONArray == null) {
                return new qz.a(string, string2, string3, EmptyList.INSTANCE);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : jSONArray) {
                JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject2 == null) {
                    bVar = null;
                } else {
                    String string4 = jSONObject2.getString("showText");
                    if (string4 == null) {
                        string4 = InitSecurityBridge.BLANK_STRING;
                    }
                    bVar = new b(string4, jSONObject2.getString("dimName"));
                }
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            return new qz.a(string, string2, string3, arrayList);
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final qz.c i(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416804305")) {
            return (qz.c) iSurgeon.surgeon$dispatch("416804305", new Object[]{this, jSONObject});
        }
        try {
            String string = jSONObject.getString("aiScene");
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = jSONObject.getString("horizontalWordsText");
            if (string2 != null) {
                str = string2;
            }
            boolean booleanValue = jSONObject.getBooleanValue("needExpand");
            JSONArray jSONArray = jSONObject.getJSONArray("content");
            if (jSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : jSONArray) {
                    JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                    qz.a aVarH = jSONObject2 == null ? null : h(jSONObject2);
                    if (aVarH != null) {
                        arrayList.add(aVarH);
                    }
                }
                return new qz.c(string, str, arrayList, booleanValue);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void j(@NotNull String str, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245359086")) {
            iSurgeon.surgeon$dispatch("-1245359086", new Object[]{this, str, list});
            return;
        }
        i.f(str, "aiScene");
        i.f(list, "sortedTerms");
        if ((str.equals("dropDown") || str.equals("discovery")) && list.isEmpty()) {
            Properties properties = new Properties();
            properties.put("type", str.equals("dropDown") ? "dropDown" : "discovery");
            ke.i.d("DeepInsight_Error_Data", properties);
        }
    }
}
