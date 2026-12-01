package qe0;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ke0.c f66406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f66407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public IDMComponent f66408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66409d = -1;

    public interface a {
        void a();
    }

    public b(ke0.c cVar) {
        this.f66406a = cVar;
    }

    public final void a(IDMComponent iDMComponent) throws Exception {
        boolean z12 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017035895")) {
            iSurgeon.surgeon$dispatch("1017035895", new Object[]{this, iDMComponent});
            return;
        }
        try {
            boolean zEquals = "dinamic".equals(iDMComponent.getContainerType());
            IDMComponent iDMComponent2 = this.f66408c;
            if (iDMComponent2 == null || iDMComponent2 != iDMComponent || iDMComponent2.getModifiedCount() != this.f66409d) {
                z12 = false;
            }
            if (!z12) {
                f(iDMComponent);
                a aVar = (a) this.f66406a.b(a.class);
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.f66408c = iDMComponent;
            if (!z12 || zEquals) {
                d(iDMComponent);
            }
            this.f66409d = iDMComponent.getModifiedCount();
        } catch (Exception e12) {
            l.c("AbsViewHolder", e12.getMessage(), new Object[0]);
            if (y51.c.b().a().isDebug()) {
                throw e12;
            }
        }
    }

    public final void b(@Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11638844")) {
        } else {
            this.f66407b = e(viewGroup);
        }
    }

    public final View c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287884437") ? (View) iSurgeon.surgeon$dispatch("-1287884437", new Object[]{this}) : this.f66407b;
    }

    public abstract void d(@NonNull IDMComponent iDMComponent);

    public abstract View e(@Nullable ViewGroup viewGroup);

    public final void f(IDMComponent iDMComponent) {
        JSONObject jSONObject;
        ke0.c cVar = this.f66406a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271359401")) {
            iSurgeon.surgeon$dispatch("-271359401", new Object[]{this, iDMComponent});
            return;
        }
        try {
            if (iDMComponent.getEvents() != null && !iDMComponent.getEvents().isEmpty()) {
                JSONObject events = iDMComponent.getEvents();
                Iterator<String> it = events.keySet().iterator();
                JSONArray jSONArray = null;
                while (it.hasNext()) {
                    Object obj = events.get(it.next());
                    if (obj instanceof JSONArray) {
                        jSONArray = (JSONArray) obj;
                    }
                    if (jSONArray != null && jSONArray.size() != 0) {
                        JSONObject jSONObject2 = (JSONObject) cVar.a().get("data");
                        for (Object obj2 : jSONArray) {
                            if (obj2 instanceof JSONObject) {
                                JSONObject jSONObject3 = (JSONObject) obj2;
                                if (jSONObject3.getJSONObject("fields") != null) {
                                    if (jSONObject3.getJSONObject("fields").getString("url") != null) {
                                        jSONObject3.getJSONObject("fields").put("url", pe0.b.b(jSONObject2, jSONObject3.getJSONObject("fields").getString("url")));
                                    }
                                    if (jSONObject3.getJSONObject("fields").getJSONObject("params") != null && (jSONObject = jSONObject3.getJSONObject("fields").getJSONObject("params")) != null) {
                                        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                                            Object value = entry.getValue();
                                            if (cVar.a() != null && cVar.a().get("data") != null && (cVar.a().get("data") instanceof JSONObject)) {
                                                Object objB = pe0.b.b(jSONObject2, value);
                                                if (objB != null) {
                                                    entry.setValue(objB.toString());
                                                } else {
                                                    entry.setValue(null);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
            }
        } catch (Exception e12) {
            l.c("AbsViewHolder", ah1.d.a(e12, new StringBuilder("ultron parse event error: ")), new Object[0]);
        }
    }
}
