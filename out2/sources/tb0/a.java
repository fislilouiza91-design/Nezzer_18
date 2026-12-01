package tb0;

import android.os.SystemClock;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ArrayList b = r.i(new String[]{"divider"});

    @Nullable
    public final JSONObject a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        JSONObject jSONObjectG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166002445")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1166002445", new Object[]{this, jSONObject, jSONObject2});
        }
        l.a("floorSafe", "-----------recoverFloor start----------", new Object[0]);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jSONObject2 == null) {
            l.a("floorSafe", "cache data is null, recovery fail.", new Object[0]);
            return jSONObject;
        }
        try {
            JSONObject jSONObjectB = b(jSONObject);
            if (jSONObjectB != null) {
                for (Map.Entry entry : jSONObjectB.entrySet()) {
                    Object value = entry.getValue();
                    JSONObject jSONObject3 = value instanceof JSONObject ? (JSONObject) value : null;
                    a aVar = a;
                    String strC = aVar.c(jSONObject3);
                    if (!y.A(b, strC) && (jSONObjectG = aVar.g(jSONObject3, jSONObject2, strC)) != null) {
                        jSONObjectB.put(entry.getKey(), jSONObjectG);
                    }
                }
            }
            l.a("floorSafe", "-----------recoverFloor end total cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "----------", new Object[0]);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public final JSONObject b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049067426")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2049067426", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject == null ? null : jSONObject.getJSONObject(AHEWrapperView.DATA);
        Object obj = jSONObject2 == null ? null : jSONObject2.get(AHEWrapperView.DATA);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        return null;
    }

    @Nullable
    public final String c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1379568089")) {
            return (String) iSurgeon.surgeon$dispatch("1379568089", new Object[]{this, jSONObject});
        }
        Object obj = jSONObject == null ? null : jSONObject.get("events");
        JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
        Object obj2 = jSONObject2 == null ? null : jSONObject2.get("onAppear");
        JSONArray jSONArray = obj2 instanceof JSONArray ? (JSONArray) obj2 : null;
        if (jSONArray == null) {
            return "not_registered_name";
        }
        Object obj3 = jSONArray.get(0);
        JSONObject jSONObject3 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
        Object obj4 = jSONObject3 == null ? null : jSONObject3.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        JSONObject jSONObject4 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
        Object obj5 = jSONObject4 == null ? null : jSONObject4.get("spm");
        String str = obj5 instanceof String ? (String) obj5 : null;
        if (str == null) {
            return "not_registered_name";
        }
        List listM = w.M(str, new String[]{"."}, 0, 6);
        if (listM.isEmpty()) {
            return (String) listM.get(0);
        }
        return listM.size() >= 3 ? (String) listM.get(2) : (String) androidx.appcompat.view.menu.a.a(1, listM);
    }

    public final c d(int i, String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829820663")) {
            return (c) iSurgeon.surgeon$dispatch("1829820663", new Object[]{this, str, jSONObject, Integer.valueOf(i)});
        }
        Object obj = jSONObject == null ? null : jSONObject.get(INoCaptchaComponent.errorCode);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        Object obj2 = jSONObject == null ? null : jSONObject.get("errorMessage");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        String str3 = i == 0 ? "server" : ManifestProperty.FetchType.CACHE;
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 1)) {
            l.a("floorSafe", "【" + str3 + "】 floor " + ((Object) str) + " errorCode = " + num + ", errorMsg = " + ((Object) str2), new Object[0]);
            return new c(true);
        }
        l.a("floorSafe", "【" + str3 + "】 floor " + ((Object) str) + " errorCode = " + num + ", errorMsg = " + ((Object) str2), new Object[0]);
        String string = num != null ? num.toString() : null;
        c cVar = new c();
        cVar.a = false;
        cVar.b = str2;
        cVar.c = string;
        return cVar;
    }

    public final b e(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043681188")) {
            return (b) iSurgeon.surgeon$dispatch("-2043681188", new Object[]{this, jSONObject});
        }
        Object obj = jSONObject == null ? null : jSONObject.get(INoCaptchaComponent.errorCode);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        boolean z = (jSONObject != null ? jSONObject.get("errorMessage") : null) instanceof String;
        int iIntValue = num == null ? -1 : num.intValue();
        b bVar = new b();
        bVar.a = iIntValue;
        return bVar;
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959859595")) {
            iSurgeon.surgeon$dispatch("-959859595", new Object[]{this, str});
            return;
        }
        l.a("floorSafe", "-----------" + ((Object) str) + " end-----------", new Object[0]);
        l.a("floorSafe", "            ", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [tb0.c] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [tb0.c] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final JSONObject g(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        ?? cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977737139")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-977737139", new Object[]{this, str, jSONObject, jSONObject2});
        }
        l.a("floorSafe", "            ", new Object[0]);
        l.a("floorSafe", "-----------" + ((Object) str) + " start----------", new Object[0]);
        if (d(0, str, jSONObject).a) {
            int i = e(jSONObject).a;
            if (i == 0) {
                AppMonitor.Alarm.commitSuccess("homepage", "floorRecoveryV2", str);
                return null;
            }
            if (i == 1) {
                AppMonitor.Alarm.commitFail("homepage", "floorRecoveryV2", str, "0", "服务端兜底成功");
            }
        } else {
            if (e(jSONObject).a == -1) {
                l.a("floorSafe", "---没有数据节点跳过", new Object[0]);
                return null;
            }
            l.a("floorSafe", ">>> start recovery", new Object[0]);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "51429643")) {
                cVar = iSurgeon2.surgeon$dispatch("51429643", new Object[]{this, jSONObject2, str});
            } else {
                cVar = new c(false);
                try {
                    JSONObject jSONObjectB = b(jSONObject2);
                    if (jSONObjectB != null) {
                        Iterator it = jSONObjectB.entrySet().iterator();
                        while (it.hasNext()) {
                            Object value = ((Map.Entry) it.next()).getValue();
                            JSONObject jSONObject3 = value instanceof JSONObject ? (JSONObject) value : null;
                            a aVar = a;
                            String strC = aVar.c(jSONObject3);
                            if (i.a(strC, str)) {
                                l.a("floorSafe", "floor " + ((Object) strC) + " cache = " + ((Object) strC) + " hit", new Object[0]);
                                cVar = aVar.d(1, strC, jSONObject3);
                                if (cVar.a) {
                                    cVar = jSONObject3;
                                    break;
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (cVar instanceof JSONObject) {
                l.a("floorSafe", "*** success recover ***", new Object[0]);
                f(str);
                AppMonitor.Alarm.commitFail("homepage", "floorRecoveryV2", str, "1", "客户端容灾成功");
                return (JSONObject) cVar;
            }
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                l.a("floorSafe", i.l(cVar2.b, "*** fail recover *** , data errorMsg = "), new Object[0]);
                f(str);
                AppMonitor.Alarm.commitFail("homepage", "floorRecoveryV2", str, cVar2.c, cVar2.b);
                return null;
            }
        }
        return null;
    }
}
