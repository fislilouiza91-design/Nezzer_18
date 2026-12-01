package qa0;

import android.net.Uri;
import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabs;
import com.aliexpress.service.nav.Nav;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b a;

    public c(b bVar) {
        this.a = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String searchParam;
        String osf;
        b bVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "162135794")) {
            iSurgeon.surgeon$dispatch("162135794", new Object[]{this, view});
            return;
        }
        try {
            Uri uri = Uri.parse("https://m.aliexpress.com/app/search.htm?AEUIPresentAnimaitonDisableUserInfoKey=true&back_reload_hint=false&hideSuggestView=false&index=0&from=brandDeal");
            JSONObject jSONObject = new JSONObject();
            HybridMultiTabs hybridMultiTabs = bVar.d;
            String str = InitSecurityBridge.BLANK_STRING;
            if (hybridMultiTabs == null || (searchParam = hybridMultiTabs.getSearchParam()) == null) {
                searchParam = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject.put("prt", searchParam);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            HybridMultiTabs hybridMultiTabs2 = bVar.d;
            if (hybridMultiTabs2 != null && (osf = hybridMultiTabs2.getOsf()) != null) {
                str = osf;
            }
            String string = builderBuildUpon.appendQueryParameter("osf", str).appendQueryParameter("extraParams", jSONObject.toJSONString()).build().toString();
            i.e(string, "searchUri.buildUpon()\n  …              .toString()");
            pa0.a.C0181a c0181a = pa0.a.a;
            c0181a.a("search url: ".concat(string));
            StringBuilder sb = new StringBuilder("prt: ");
            HybridMultiTabs hybridMultiTabs3 = bVar.d;
            sb.append(hybridMultiTabs3 != null ? hybridMultiTabs3.getSearchParam() : null);
            c0181a.a(sb.toString());
            i.e(view, "it");
            Result.constructor-impl(Boolean.valueOf(Nav.d(view.getContext()).z(string)));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
