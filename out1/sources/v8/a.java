package v8;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCombinePrivacyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinePrivacyManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/util/CombinePrivacyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1855#2,2:59\n*S KotlinDebug\n*F\n+ 1 CombinePrivacyManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/util/CombinePrivacyManager\n*L\n34#1:59,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f16655a = new a();

    public final void a() {
        AHERuntimeContext aHERuntimeContext;
        g gVarV;
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903129252")) {
            iSurgeon.surgeon$dispatch("903129252", new Object[]{this});
            return;
        }
        Iterator<T> it = c.f16657a.c().iterator();
        while (it.hasNext()) {
            AHERootView aHERootView = (AHERootView) ((WeakReference) it.next()).get();
            if (aHERootView != null) {
                AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
                JSONObject jSONObject = aHERootView.getData().getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status);
                JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("refreshStatus") : null;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                jSONObject2.put("confirmDsaImageStatus", (Object) "true");
                jSONObject.put("refreshStatus", (Object) jSONObject2);
                AHEWidgetNode expandWidgetNode = aHERootView.getExpandWidgetNode();
                if (expandWidgetNode != null && (aHERuntimeContext = expandWidgetNode.getAHERuntimeContext()) != null && (gVarV = aHERuntimeContext.v()) != null && (aHEngineE = gVarV.e()) != null) {
                    aHEngineE.Q(expandWidgetNode, aHEWidgetRefreshOptionA);
                }
            }
        }
    }

    public final void b(@NotNull AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447225126")) {
            iSurgeon.surgeon$dispatch("-1447225126", new Object[]{this, aHERuntimeContext});
            return;
        }
        i.f(aHERuntimeContext, "aheRuntimeContext");
        if (aHERuntimeContext.a0() instanceof qb.a) {
            r0 r0VarA0 = aHERuntimeContext.a0();
            i.d(r0VarA0, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
            l<d, kotlin.l> lVarB = ((qb.a) r0VarA0).b();
            if (lVarB != null) {
                lVarB.invoke(new d(SearchEventType.SEARCH_DSA_REFRESH_LIST, null, null, new Object[0], 6));
            }
        }
        a();
    }
}
