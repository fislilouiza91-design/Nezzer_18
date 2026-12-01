package cr;

import androidx.annotation.NonNull;
import androidx.core.app.q;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.StorageApi;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ArrayList a;
    public Pattern b;
    public final jr.a c;

    public h() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        q.e("queryParams", DialogData.ActionBtn.ACTION_URL, "cookie", "env", arrayList);
        arrayList.add(StorageApi.NAME);
        arrayList.add("ttid");
        arrayList.add(InitSecurityBridge.ARGS_UTDID);
        b();
    }

    public static boolean c(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760231602")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1760231602", new Object[]{obj})).booleanValue();
        }
        return (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Boolean) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Long) || (obj instanceof String);
    }

    public final void a(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134266650")) {
            iSurgeon.surgeon$dispatch("-2134266650", new Object[]{this, str});
        } else {
            this.a.add(str);
            b();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515259759")) {
            iSurgeon.surgeon$dispatch("515259759", new Object[]{this});
            return;
        }
        StringBuilder sb = new StringBuilder("\\$\\{(");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1381306530");
        ArrayList arrayList = this.a;
        if (zSupport) {
            string = (String) iSurgeon2.surgeon$dispatch("-1381306530", new Object[]{"|", arrayList});
        } else if (arrayList == null || arrayList.size() <= 0) {
            string = InitSecurityBridge.BLANK_STRING;
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                sb2.append((String) arrayList.get(i));
                if (i != arrayList.size() - 1) {
                    sb2.append("|");
                }
            }
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(")(\\.(\\w|-)+)?\\}");
        this.b = Pattern.compile(sb.toString());
    }

    public final JSONArray d(@NonNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778041981")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1778041981", new Object[]{this, jSONArray});
        }
        jr.a aVar = this.c;
        if (aVar != null) {
            return e(jSONArray, aVar);
        }
        com.aliexpress.adc.utils.d.i("h", "No default DataSource Provided");
        return jSONArray;
    }

    public final JSONArray e(@NonNull JSONArray jSONArray, @NonNull jr.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561374693")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1561374693", new Object[]{this, jSONArray, aVar});
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.size(); i++) {
            Object obj = jSONArray.get(i);
            if (obj != null) {
                if (c(obj)) {
                    jSONArray2.add(h(obj.toString(), aVar));
                } else if (obj instanceof JSONObject) {
                    jSONArray2.add(g((JSONObject) obj, aVar));
                } else if (obj instanceof JSONArray) {
                    jSONArray2.add(e((JSONArray) obj, aVar));
                } else {
                    com.aliexpress.adc.utils.d.i("h", "unsupported type");
                }
            }
        }
        return jSONArray2;
    }

    public final JSONObject f(@NonNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "423005099")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("423005099", new Object[]{this, jSONObject});
        }
        jr.a aVar = this.c;
        if (aVar != null) {
            return g(jSONObject, aVar);
        }
        com.aliexpress.adc.utils.d.i("h", "No default DataSource Provided");
        return jSONObject;
    }

    @NonNull
    public final JSONObject g(@NonNull JSONObject jSONObject, @NonNull jr.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721507763")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1721507763", new Object[]{this, jSONObject, aVar});
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : jSONObject.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String strH = h(str, aVar);
                Object value = entry.getValue();
                if (value != null && !strH.equals(InitSecurityBridge.BLANK_STRING)) {
                    if (c(value)) {
                        jSONObject2.put(strH, h(value.toString(), aVar));
                    } else if (value instanceof JSONObject) {
                        jSONObject2.put(strH, g((JSONObject) value, aVar));
                    } else if (value instanceof JSONArray) {
                        jSONObject2.put(strH, e((JSONArray) value, aVar));
                    } else {
                        com.aliexpress.adc.utils.d.i("h", "unsupported type");
                    }
                }
            }
        }
        return jSONObject2;
    }

    public final String h(@NonNull String str, @NonNull jr.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142419495")) {
            return (String) iSurgeon.surgeon$dispatch("-142419495", new Object[]{this, str, aVar});
        }
        Matcher matcher = this.b.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strA = aVar.a(matcher.group());
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
            matcher.appendReplacement(stringBuffer, strA);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public h(jr.a aVar) {
        this();
        this.c = aVar;
    }
}
