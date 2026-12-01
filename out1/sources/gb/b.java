package gb;

import android.widget.TextView;
import com.alibaba.aliexpress.android.search.image.view.SearchProductSimilarFragment;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements com.alibaba.aliexpress.android.search.image.presenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchProductSimilarFragment f13595a;

    public b(SearchProductSimilarFragment searchProductSimilarFragment) {
        this.f13595a = searchProductSimilarFragment;
    }

    @Override // com.alibaba.aliexpress.android.search.image.presenter.a
    public final void a(@NotNull cb.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558066351")) {
            iSurgeon.surgeon$dispatch("-1558066351", new Object[]{this, aVar});
            return;
        }
        i.f(aVar, "result");
        JSONObject jSONObjectO = aVar.o();
        if (jSONObjectO == null || jSONObjectO.getJSONObject("content") == null) {
            return;
        }
        String string = jSONObjectO.getJSONObject("content").getString("tipsMessage");
        String string2 = jSONObjectO.getJSONObject("content").getString("subTipsMessage");
        String string3 = jSONObjectO.getJSONObject("content").getString("buttonMessage");
        SearchProductSimilarFragment searchProductSimilarFragment = this.f13595a;
        if (string != null) {
            TextView textView = searchProductSimilarFragment.f7333d;
            if (textView == null) {
                i.o("mTitle");
                throw null;
            }
            textView.setText(string);
        }
        if (string2 != null && string2.length() != 0) {
            TextView textView2 = searchProductSimilarFragment.f7334e;
            if (textView2 == null) {
                i.o("mSubTitle");
                throw null;
            }
            textView2.setText(string2);
            TextView textView3 = searchProductSimilarFragment.f7334e;
            if (textView3 == null) {
                i.o("mSubTitle");
                throw null;
            }
            textView3.setVisibility(0);
        }
        if (string3 == null || string3.length() == 0) {
            return;
        }
        RoundedTextView roundedTextView = searchProductSimilarFragment.f7335f;
        if (roundedTextView == null) {
            i.o("mCloseTitle");
            throw null;
        }
        roundedTextView.setText(string3);
        RoundedTextView roundedTextView2 = searchProductSimilarFragment.f7335f;
        if (roundedTextView2 != null) {
            roundedTextView2.setVisibility(0);
        } else {
            i.o("mCloseTitle");
            throw null;
        }
    }
}
