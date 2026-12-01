package w20;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(JSONObject jSONObject, String str) {
        int iLastIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042995517")) {
            iSurgeon.surgeon$dispatch("2042995517", new Object[]{str, jSONObject});
            return;
        }
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.containsKey("tag") || jSONObject.containsKey("id")) {
            return;
        }
        String string = jSONObject.getString("compName");
        String[] strArr = null;
        String strRemoveCompPrefix = !TextUtils.isEmpty(string) ? GalaxyTemplate.removeCompPrefix(string) : null;
        if (!TextUtils.isEmpty(strRemoveCompPrefix)) {
            if (str.contains(strRemoveCompPrefix + "_")) {
                jSONObject.put("tag", strRemoveCompPrefix);
                jSONObject.put("id", str.replace(string + "_", InitSecurityBridge.BLANK_STRING).replace(strRemoveCompPrefix + "_", InitSecurityBridge.BLANK_STRING));
                return;
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1685396263")) {
            strArr = (String[]) iSurgeon2.surgeon$dispatch("1685396263", new Object[]{str});
        } else if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf("_")) > 0 && iLastIndexOf < str.length() - 1) {
            strArr = new String[]{str.substring(0, iLastIndexOf), str.substring(iLastIndexOf + 1)};
        }
        if (strArr == null || strArr.length != 2) {
            return;
        }
        jSONObject.put("tag", strArr[0]);
        jSONObject.put("id", strArr[1]);
    }

    public static List<IGalaxyComponent> b(IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858539995")) {
            return (List) iSurgeon.surgeon$dispatch("858539995", new Object[]{iGalaxyComponent});
        }
        if (iGalaxyComponent == null || iGalaxyComponent.getChildren() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : iGalaxyComponent.getChildren()) {
            if (iDMComponent instanceof IGalaxyComponent) {
                IGalaxyComponent iGalaxyComponent2 = (IGalaxyComponent) iDMComponent;
                arrayList.add(iGalaxyComponent2);
                List<IGalaxyComponent> listB = b(iGalaxyComponent2);
                if (listB != null) {
                    arrayList.addAll(listB);
                }
            }
        }
        return arrayList;
    }

    public static String c(String str, com.aliexpress.android.galaxy.datamodel.imp.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372960875")) {
            return (String) iSurgeon.surgeon$dispatch("-1372960875", new Object[]{str, aVar});
        }
        JSONObject jSONObjectO = aVar.o();
        Iterator it = jSONObjectO.entrySet().iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue().toString().contains(str)) {
                String str3 = (String) entry.getKey();
                if (entry.getValue() instanceof JSONArray) {
                    for (Object obj : (JSONArray) entry.getValue()) {
                        if (obj instanceof String) {
                            if (TextUtils.equals(obj.toString(), str)) {
                                break;
                            }
                            str2 = (String) obj;
                        }
                    }
                    return TextUtils.isEmpty(str2) ? c(str3, aVar) : g(jSONObjectO, str2);
                }
            }
        }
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
    public static IGalaxyComponent d(@NonNull GalaxyComponent galaxyComponent, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637762931")) {
            return (IGalaxyComponent) iSurgeon.surgeon$dispatch("-637762931", new Object[]{galaxyComponent, list});
        }
        if (list == null) {
            return null;
        }
        ArrayList<IGalaxyComponent> arrayList = new ArrayList();
        arrayList.add(galaxyComponent);
        List<IGalaxyComponent> listB = b(galaxyComponent);
        if (listB != null) {
            arrayList.addAll(listB);
        }
        for (IGalaxyComponent iGalaxyComponent : arrayList) {
            if (list.contains(iGalaxyComponent)) {
                return iGalaxyComponent;
            }
        }
        return null;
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
    public static IGalaxyComponent e(@NonNull GalaxyComponent galaxyComponent, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152699681")) {
            return (IGalaxyComponent) iSurgeon.surgeon$dispatch("-152699681", new Object[]{galaxyComponent, list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(galaxyComponent);
        List<IGalaxyComponent> listB = b(galaxyComponent);
        if (listB != null) {
            arrayList.addAll(listB);
        }
        try {
            for (int size = arrayList.size() - 1; size >= 0; size++) {
                IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) arrayList.get(size);
                if (list.contains(iGalaxyComponent)) {
                    return iGalaxyComponent;
                }
            }
            return null;
        } catch (Exception e) {
            q20.b.c("ComponentUtils", ah1.d.a(e, jc.a.a("Loop exception: ", e)));
            return null;
        }
    }

    public static IGalaxyComponent f(String str, com.aliexpress.android.galaxy.datamodel.imp.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613199937")) {
            return (IGalaxyComponent) iSurgeon.surgeon$dispatch("613199937", new Object[]{str, aVar});
        }
        List<IGalaxyComponent> listC = aVar.c();
        if (listC == null) {
            return null;
        }
        for (IGalaxyComponent iGalaxyComponent : listC) {
            if (iGalaxyComponent.getKey().equals(str)) {
                return iGalaxyComponent;
            }
        }
        return null;
    }

    public static String g(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1419452453")) {
            return (String) iSurgeon.surgeon$dispatch("1419452453", new Object[]{str, jSONObject});
        }
        if (!jSONObject.containsKey(str)) {
            return str;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        String string = jSONArray.getString(jSONArray.size() - 1);
        return jSONObject.containsKey(string) ? g(jSONObject, string) : string;
    }
}
