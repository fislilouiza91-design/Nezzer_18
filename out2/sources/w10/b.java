package w10;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aesearch.srp.page.pvfeature.repo.KvFactoryPvFeatureStore;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a = new KvFactoryPvFeatureStore();

    public static final List a(b bVar, String str, String str2) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077661907")) {
            return (List) iSurgeon.surgeon$dispatch("-1077661907", new Object[]{bVar, str, str2});
        }
        if (w.E(str2)) {
            return EmptyList.INSTANCE;
        }
        List listM = w.M(str2, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (!w.E((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new x10.a(str, w.X((String) it.next()).toString()));
        }
        return arrayList2;
    }

    @NotNull
    public final List<x10.a> b(@Nullable String str) {
        boolean zBooleanValue;
        ArrayList arrayList;
        EmptyList emptyList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998108377")) {
            return (List) iSurgeon.surgeon$dispatch("1998108377", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-2040521982");
        c cVar = this.a;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-2040521982", new Object[]{this})).booleanValue();
        } else {
            long jB = cVar.b();
            zBooleanValue = jB != 0 && System.currentTimeMillis() - jB > 2592000000L;
        }
        if (zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1384832605")) {
                iSurgeon3.surgeon$dispatch("1384832605", new Object[]{this});
            } else {
                cVar.clear();
            }
            return EmptyList.INSTANCE;
        }
        String strA = cVar.a();
        if (strA != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1523109295")) {
                emptyList = (List) iSurgeon4.surgeon$dispatch("1523109295", new Object[]{this, strA});
            } else {
                JSONArray array = JSON.parseArray(strA);
                if (array == null) {
                    emptyList = EmptyList.INSTANCE;
                } else {
                    EmptyList arrayList2 = new ArrayList();
                    for (Object obj : array) {
                        x10.a aVar = null;
                        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject != null) {
                            String string = jSONObject.getString("query");
                            String str2 = InitSecurityBridge.BLANK_STRING;
                            if (string == null) {
                                string = InitSecurityBridge.BLANK_STRING;
                            }
                            String string2 = jSONObject.getString("productId");
                            if (string2 != null) {
                                str2 = string2;
                            }
                            aVar = new x10.a(string, str2);
                        }
                        if (aVar != null) {
                            arrayList2.add(aVar);
                        }
                    }
                    emptyList = arrayList2;
                }
            }
            arrayList = y.j0((Collection) emptyList);
        } else {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty() && str != null) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1640640151")) {
                iSurgeon5.surgeon$dispatch("1640640151", new Object[]{this, str, arrayList});
                return arrayList;
            }
            du.b bVarA = du.c.b.a();
            String[] strArr = {"seqId", INoCaptchaComponent.sessionId, "bizId", "scene", "createTime", "updateTime", InitSecurityBridge.ARGS_USER_ID, "actionType", "actionName", "actionDuration", "actionArgs", "bizArgs", "isFirstEnter", "fromScene", "toScene", "reserve1", "reserve2", "dc_create_time"};
            if (bVarA != null) {
                bVarA.getPVFeatureForSearch(strArr, "Page_ProductList", str, new a(arrayList, this));
            }
        }
        return arrayList;
    }

    public final void c(@NotNull ArrayList arrayList) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849420972")) {
            iSurgeon.surgeon$dispatch("1849420972", new Object[]{this, arrayList});
            return;
        }
        i.f(arrayList, "records");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1397461696")) {
            jSONString = (String) iSurgeon2.surgeon$dispatch("-1397461696", new Object[]{this, arrayList});
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x10.a aVar = (x10.a) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("query", aVar.b());
                jSONObject.put("productId", aVar.a());
                jSONArray.add(jSONObject);
            }
            jSONString = jSONArray.toJSONString();
            i.e(jSONString, "array.toJSONString()");
        }
        c cVar = this.a;
        cVar.c(jSONString);
        cVar.d(System.currentTimeMillis());
    }
}
