package j70;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String c(a aVar, String str, String str2, String str3, String str4, Map map, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        return aVar.b(str, str2, str3, str4, map);
    }

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708630925")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("708630925", new Object[]{this, str})).booleanValue();
        }
        return i.a(str, "SelectMyVehicle") || i.a(str, "myvehiclesNotification");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:44:0x00b2, B:49:0x00bd, B:54:0x00c7, B:56:0x00cd, B:57:0x00d2, B:58:0x00da, B:60:0x00e0, B:61:0x00f4), top: B:69:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:44:0x00b2, B:49:0x00bd, B:54:0x00c7, B:56:0x00cd, B:57:0x00d2, B:58:0x00da, B:60:0x00e0, B:61:0x00f4), top: B:69:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0 A[Catch: all -> 0x00c2, LOOP:0: B:58:0x00da->B:60:0x00e0, LOOP_END, TryCatch #0 {all -> 0x00c2, blocks: (B:44:0x00b2, B:49:0x00bd, B:54:0x00c7, B:56:0x00cd, B:57:0x00d2, B:58:0x00da, B:60:0x00e0, B:61:0x00f4), top: B:69:0x00b2 }] */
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
    @Nullable
    public final String b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Map<String, ? extends Object> map) {
        Map map2;
        String strDecode;
        Object obj;
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557660259")) {
            return (String) iSurgeon.surgeon$dispatch("-1557660259", new Object[]{this, str, str2, str3, str4, map});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1058822460")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("1058822460", new Object[]{this, str2, str3, str4, map});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str2 != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    linkedHashMap.put("treeKey", str2);
                }
            }
            if (str3 != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    linkedHashMap.put("currentVehicleId", str3);
                }
            }
            if (str4 != null) {
                if (str4.length() <= 0) {
                    str4 = null;
                }
                if (str4 != null) {
                    linkedHashMap.put("tdIdentity", str4);
                }
            }
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
            map2 = linkedHashMap;
        }
        if (map2.isEmpty()) {
            return str;
        }
        if (str != null) {
            try {
                String str5 = str.length() > 0 ? str : null;
                if (str5 != null) {
                    strDecode = URLDecoder.decode(str5, "UTF-8");
                } else {
                    strDecode = null;
                }
                object = strDecode != null ? JSON.parseObject(strDecode) : null;
                if (object == null) {
                    object = new JSONObject();
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    object.put((String) entry2.getKey(), entry2.getValue());
                }
                obj = Result.constructor-impl(URLEncoder.encode(object.toJSONString(), "UTF-8"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            strDecode = null;
            if (strDecode != null) {
            }
            if (object == null) {
                object = new JSONObject();
            }
            while (r12.hasNext()) {
                object.put((String) entry2.getKey(), entry2.getValue());
            }
            obj = Result.constructor-impl(URLEncoder.encode(object.toJSONString(), "UTF-8"));
        }
        Object obj2 = str;
        if (Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    @Nullable
    public final String d(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700431460")) {
            return (String) iSurgeon.surgeon$dispatch("1700431460", new Object[]{this, str, str2});
        }
        return str == null ? str2 : str;
    }
}
