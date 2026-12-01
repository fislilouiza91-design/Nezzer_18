package r60;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.moduleaidetail.usecase.async.AsyncRequestInfo;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject a;

    public final void a(@NotNull JSONObject jSONObject, @NotNull AsyncRequestInfo asyncRequestInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2595647")) {
            iSurgeon.surgeon$dispatch("2595647", new Object[]{this, jSONObject, asyncRequestInfo});
            return;
        }
        try {
            boolean zEquals = "mtop.ae.gop.render".equals(jSONObject.getString("apiName"));
            boolean zEquals2 = "mtop.ae.guide.sellpoint.pdp.recommend.floor.get".equals(jSONObject.getString("apiName"));
            boolean zEquals3 = "true".equals(jSONObject.getString("isGopChannel"));
            if ((zEquals || zEquals2) && zEquals3) {
                this.a = jSONObject;
                JSONObject jSONObject2 = asyncRequestInfo.params;
                if (jSONObject2 != null) {
                    try {
                        jSONObject2.put("clientAppVersion", String.valueOf(wa0.b.b()));
                        jSONObject2.put("currency", CurrencyUtil.getAppCurrencyCode());
                        jSONObject2.put("country", e.q().g());
                        jSONObject2.put("platform", "android");
                        Result.constructor-impl(jSONObject2.put("page", "1"));
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void b(@Nullable JSONObject jSONObject, @Nullable Object obj, @NotNull String str) {
        String str2;
        Set setKeySet;
        Object next;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453824893")) {
            iSurgeon.surgeon$dispatch("453824893", new Object[]{this, jSONObject, str, obj});
            return;
        }
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = this.a;
                String string = jSONObject2 != null ? jSONObject2.getString("gopModuleKey") : null;
                if (string != null && string.length() != 0) {
                    JSONObject jSONObject3 = ((JSONObject) obj).getJSONObject(AHEWrapperView.DATA);
                    JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject(AHEWrapperView.DATA) : null;
                    if (jSONObject4 == null || (setKeySet = jSONObject4.keySet()) == null) {
                        str2 = null;
                    } else {
                        Iterator it = setKeySet.iterator();
                        do {
                            if (!it.hasNext()) {
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            next = it.next();
                            str3 = (String) next;
                            i.e(str3, "it");
                        } while (!w.u(str3, string, false));
                        str2 = (String) next;
                    }
                    if (str2 != null && str2.length() != 0) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                        JSONObject jSONObject6 = jSONObject5 != null ? jSONObject5.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                        if (jSONObject6 == null) {
                            return;
                        }
                        Result.constructor-impl(jSONObject.put(str, jSONObject6));
                    }
                }
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean c(@Nullable AsyncRequestInfo asyncRequestInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292554014")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1292554014", new Object[]{this, asyncRequestInfo})).booleanValue();
        }
        try {
            boolean zEquals = "mtop.ae.gop.render".equals(asyncRequestInfo.apiName);
            boolean zEquals2 = "mtop.ae.guide.sellpoint.pdp.recommend.floor.get".equals(asyncRequestInfo.apiName);
            JSONObject jSONObject = asyncRequestInfo.params;
            return zEquals2 || (zEquals && "DetailPDPRecommend".equals(jSONObject != null ? jSONObject.getString("sceneId") : null));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }
}
