package kw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.repo.CoinEntryRepository$1;
import com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase$refreshOnPageVisible$1;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<a> a;

    public c(int i) {
        CoinEntryRepository$1 coinEntryRepository$1 = CoinEntryRepository$1.INSTANCE;
        i.f(coinEntryRepository$1, "netSceneFactory");
        this.a = coinEntryRepository$1;
    }

    public static void a(TopBarUseCase$refreshOnPageVisible$1 topBarUseCase$refreshOnPageVisible$1, c cVar, BusinessResult businessResult) {
        lw.a aVarA;
        JSONObject jSONObject;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-749692785")) {
            iSurgeon.surgeon$dispatch("-749692785", new Object[]{topBarUseCase$refreshOnPageVisible$1, cVar, businessResult});
            return;
        }
        i.f(cVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-836931113")) {
            aVarA = (lw.a) iSurgeon2.surgeon$dispatch("-836931113", new Object[]{cVar, businessResult});
        } else {
            lw.a.C0162a c0162a = lw.a.e;
            if (businessResult == null || !businessResult.isSuccessful()) {
                e eVar = e.a;
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [CoinEntryRepo] business unsuccessful, fallback to empty");
                    if (eVar.g()) {
                        eVar.a().add("[CoinEntryRepo] business unsuccessful, fallback to empty");
                    }
                }
                aVarA = c0162a.a();
            } else {
                Object data = businessResult.getData();
                JSONObject jSONObject2 = data instanceof JSONObject ? (JSONObject) data : null;
                if (jSONObject2 == null) {
                    aVarA = c0162a.a();
                } else {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "406863166")) {
                        aVarA = (lw.a) iSurgeon3.surgeon$dispatch("406863166", new Object[]{cVar, jSONObject2});
                    } else {
                        try {
                            if (cVar.c(jSONObject2) && (jSONObject = jSONObject2.getJSONObject(AHEWrapperView.DATA)) != null) {
                                Integer numD = cVar.d(jSONObject, "coinCount");
                                if (numD != null) {
                                    iIntValue = numD.intValue();
                                } else {
                                    Integer numD2 = cVar.d(jSONObject, "coinNum");
                                    if (numD2 != null) {
                                        iIntValue = numD2.intValue();
                                    }
                                }
                                aVarA = new lw.a(jSONObject.getString("title"), iIntValue, jSONObject.getString("subTitle"), true);
                            } else {
                                aVarA = c0162a.a();
                            }
                        } catch (Throwable th) {
                            if (e.a.f()) {
                                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                                sb.append("[CoinEntryRepo] parse threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                                System.out.println((Object) sb.toString());
                            }
                            aVarA = c0162a.a();
                        }
                    }
                }
            }
        }
        topBarUseCase$refreshOnPageVisible$1.invoke(aVarA);
    }

    public final void b(@NotNull final TopBarUseCase$refreshOnPageVisible$1 topBarUseCase$refreshOnPageVisible$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293245901")) {
            iSurgeon.surgeon$dispatch("1293245901", new Object[]{this, topBarUseCase$refreshOnPageVisible$1});
            return;
        }
        try {
            ((a) this.a.invoke()).asyncRequest(new b61.b() { // from class: kw.b
                public final void onBusinessResult(BusinessResult businessResult) {
                    c.a(topBarUseCase$refreshOnPageVisible$1, this, businessResult);
                }
            });
        } catch (Throwable th) {
            if (e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[CoinEntryRepo] asyncRequest threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
            topBarUseCase$refreshOnPageVisible$1.invoke(lw.a.e.a());
        }
    }

    public final boolean c(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129630995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2129630995", new Object[]{this, jSONObject, "success", Boolean.FALSE})).booleanValue();
        }
        try {
            Object obj = jSONObject.get("success");
            if (obj != null) {
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
                if (obj instanceof String) {
                    return ((String) obj).equalsIgnoreCase("true");
                }
                if ((obj instanceof Number) && ((Number) obj).intValue() != 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final Integer d(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760930681")) {
            return (Integer) iSurgeon.surgeon$dispatch("760930681", new Object[]{this, jSONObject, str});
        }
        try {
            Object obj = jSONObject.get(str);
            if (obj == null) {
                return null;
            }
            if (obj instanceof Number) {
                return Integer.valueOf(((Number) obj).intValue());
            }
            if (obj instanceof String) {
                return s.h((String) obj);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
