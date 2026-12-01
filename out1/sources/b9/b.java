package b9;

import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.pageflashservice.IPageFlashService;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import xa.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ANCContainerView f4502a;

    public static final class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-795150204")) {
                iSurgeon.surgeon$dispatch("-795150204", new Object[]{this, recyclerView, Integer.valueOf(i10)});
                return;
            }
            i.f(recyclerView, "recyclerView");
            if (i10 == 0) {
                b.this.b();
            }
        }
    }

    public b(ANCContainerView aNCContainerView) {
        i.f(aNCContainerView, "mAncContainer");
        this.f4502a = aNCContainerView;
    }

    public static void a(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969135934")) {
            iSurgeon.surgeon$dispatch("-969135934", new Object[]{bVar});
        } else {
            i.f(bVar, "this$0");
            bVar.b();
        }
    }

    public final void b() {
        Object obj;
        AHEListBean aHEListBeanN0;
        String string;
        JSONObject jSONObject;
        String strA;
        JSONObject object;
        ANCContainerView aNCContainerView = this.f4502a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-922248768")) {
            iSurgeon.surgeon$dispatch("-922248768", new Object[]{this});
            return;
        }
        try {
            int iFindFirstVisibleItemPosWithOffset = aNCContainerView.findFirstVisibleItemPosWithOffset(0);
            int iFindLastVisibleItemPos = aNCContainerView.findLastVisibleItemPos();
            if (iFindFirstVisibleItemPosWithOffset >= 0 && iFindLastVisibleItemPos >= iFindFirstVisibleItemPosWithOffset) {
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                if (iFindFirstVisibleItemPosWithOffset <= iFindLastVisibleItemPos) {
                    while (true) {
                        if (iFindFirstVisibleItemPosWithOffset < aNCContainerView.getAdapterHelper().g().getItemCount()) {
                            w8.a aVarK = aNCContainerView.getAdapterHelper().g().k(iFindFirstVisibleItemPosWithOffset);
                            String str = null;
                            string = null;
                            string = null;
                            String string2 = null;
                            Boolean boolValueOf = null;
                            w8.a aVar = aVarK instanceof w8.a ? aVarK : null;
                            if (aVar != null && (aHEListBeanN0 = aVar.N0()) != null) {
                                try {
                                    JSONObject jSONObject2 = aHEListBeanN0.getModel().getJSONObject("trace");
                                    if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("pdpParams")) == null) {
                                        string = null;
                                    } else {
                                        String string3 = jSONObject.getString("pdp_cdi");
                                        if (string3 != null && (strA = j.a(string3)) != null && (object = JSON.parseObject(strA)) != null) {
                                            string2 = object.getString("itemId");
                                        }
                                        String string4 = jSONObject.getString("pdp_npi");
                                        if (string4 == null) {
                                            string4 = CodeInputView.EMPTY_TEXT;
                                        }
                                        String str2 = string2;
                                        boolValueOf = Boolean.valueOf(arrayList.add(string4));
                                        string = str2;
                                    }
                                    try {
                                        Result.constructor-impl(boolValueOf);
                                    } catch (Throwable th2) {
                                        str = string;
                                        th = th2;
                                        Result.constructor-impl(g.a(th));
                                        string = str;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                if ((string == null || TextUtils.isEmpty(string)) && ((string = aHEListBeanN0.getModel().getString("redirectedId")) == null || TextUtils.isEmpty(string))) {
                                    string = aHEListBeanN0.getProductId();
                                }
                                if (string != null) {
                                    sb2.append(string);
                                    sb2.append(",");
                                }
                            }
                            if (iFindFirstVisibleItemPosWithOffset == iFindLastVisibleItemPos) {
                                break;
                            } else {
                                iFindFirstVisibleItemPosWithOffset++;
                            }
                        } else {
                            l.c("PerfDetailPreload", "findVisibleItemId2Preload: i " + iFindFirstVisibleItemPosWithOffset + " >= count " + aNCContainerView.getAdapterHelper().g().getItemCount(), new Object[0]);
                            break;
                        }
                    }
                }
                if (sb2.length() > 0) {
                    sb2.deleteCharAt(sb2.length() - 1);
                    String string5 = sb2.toString();
                    i.e(string5, "productIdSB.toString()");
                    String jSONString = JSON.toJSONString(arrayList);
                    i.e(jSONString, "toJSONString(pdpNpiList)");
                    c(string5, jSONString);
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th4) {
            obj = Result.constructor-impl(g.a(th4));
        }
        Throwable th5 = Result.exceptionOrNull-impl(obj);
        if (th5 != null) {
            l.b("PerfDetailPreload", "findVisibleItemId2Preload: ", th5, new Object[0]);
        }
    }

    public final void c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494311847")) {
            iSurgeon.surgeon$dispatch("494311847", new Object[]{this, str, str2});
            return;
        }
        if (str.length() > 0) {
            JSONObject jSONObjectA = u.a("source", "search", "productIdList", str);
            jSONObjectA.put("pdp_npi", str2);
            IPageFlashService serviceInstance = c.getServiceInstance(IPageFlashService.class);
            if (serviceInstance != null) {
                serviceInstance.preLoadBatchForBiz("Batch-UltronDetail", jSONObjectA);
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964857704")) {
            iSurgeon.surgeon$dispatch("964857704", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.f4502a;
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new a());
        }
        aNCContainerView.postDelayed(new b9.a(this, 0), 300L);
    }
}
