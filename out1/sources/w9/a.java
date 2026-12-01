package w9;

import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import kotlin.Metadata;
import kv1.l;
import org.jetbrains.annotations.Nullable;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\n\u001a\u00020\u00072\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00104\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0015R\u0018\u00107\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u00109\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\"\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%¨\u0006;"}, d2 = {"Lw9/a;", "Lcom/aliexpress/anc/core/container/vm/n;", CodeInputView.EMPTY_TEXT, "<init>", "()V", "Lkotlin/Function1;", "Lrb/d;", "Lkotlin/l;", "Lcom/alibaba/aliexpress/android/search/util/event/Format;", "format", "setUserContext", "(Lkv1/l;)V", "Lqb/a;", "getUserContext", "()Lqb/a;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "getBean", "()Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "Ll8/a;", "searchViewAdapter", "setViewAdapter", "(Ll8/a;)V", "getViewAdapter", "()Ll8/a;", "Lcom/ahe/android/hybridengine/x0;", "getAHEEngine", "()Lcom/ahe/android/hybridengine/x0;", "getFormat", "()Lkv1/l;", "Lcom/alibaba/aliexpress/android/search/core/monitor/analysis/a;", "getSearchMonitor", "()Lcom/alibaba/aliexpress/android/search/core/monitor/analysis/a;", CodeInputView.EMPTY_TEXT, "isRenderFinish", "Z", "()Z", "setRenderFinish", "(Z)V", "Lcom/alibaba/fastjson/JSONObject;", "originData", "Lcom/alibaba/fastjson/JSONObject;", "getOriginData", "()Lcom/alibaba/fastjson/JSONObject;", "setOriginData", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lw9/b;", "searchResult", "Lw9/b;", "getSearchResult", "()Lw9/b;", "setSearchResult", "(Lw9/b;)V", "Ll8/a;", "getSearchViewAdapter", "setSearchViewAdapter", "mSearchUserContext", "Lqb/a;", "isShow", "setShow", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean isRenderFinish;
    private boolean isShow = true;

    @Nullable
    private qb.a mSearchUserContext;

    @Nullable
    private JSONObject originData;

    @Nullable
    private b searchResult;

    @Nullable
    private l8.a searchViewAdapter;

    private final void setUserContext(l<? super d, kotlin.l> format) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30246879")) {
            iSurgeon.surgeon$dispatch("30246879", new Object[]{this, format});
            return;
        }
        if (this.mSearchUserContext == null) {
            qb.a aVar = new qb.a();
            this.mSearchUserContext = aVar;
            aVar.d(format);
            qb.a aVar2 = this.mSearchUserContext;
            if (aVar2 == null) {
                return;
            }
            l8.a aVar3 = this.searchViewAdapter;
            aVar2.c(aVar3 != null ? aVar3.e() : null);
        }
    }

    @Nullable
    public x0 getAHEEngine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098535390")) {
            return (x0) iSurgeon.surgeon$dispatch("1098535390", new Object[]{this});
        }
        l8.a aVar = this.searchViewAdapter;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    @Nullable
    public abstract BaseSearchBean getBean();

    @Nullable
    public l<d, kotlin.l> getFormat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014021626")) {
            return (l) iSurgeon.surgeon$dispatch("2014021626", new Object[]{this});
        }
        l8.a aVar = this.searchViewAdapter;
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    @Nullable
    public final JSONObject getOriginData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1341763753") ? (JSONObject) iSurgeon.surgeon$dispatch("1341763753", new Object[]{this}) : this.originData;
    }

    @Nullable
    public com.alibaba.aliexpress.android.search.core.monitor.analysis.a getSearchMonitor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104283196")) {
            return (com.alibaba.aliexpress.android.search.core.monitor.analysis.a) iSurgeon.surgeon$dispatch("-2104283196", new Object[]{this});
        }
        l8.a aVar = this.searchViewAdapter;
        if (aVar != null) {
            return aVar.g();
        }
        return null;
    }

    @Nullable
    public final b getSearchResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1107846163") ? (b) iSurgeon.surgeon$dispatch("1107846163", new Object[]{this}) : this.searchResult;
    }

    @Nullable
    public final l8.a getSearchViewAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1291845086") ? (l8.a) iSurgeon.surgeon$dispatch("1291845086", new Object[]{this}) : this.searchViewAdapter;
    }

    @Nullable
    public final qb.a getUserContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-577095731") ? (qb.a) iSurgeon.surgeon$dispatch("-577095731", new Object[]{this}) : this.mSearchUserContext;
    }

    @Nullable
    public l8.a getViewAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "143489958") ? (l8.a) iSurgeon.surgeon$dispatch("143489958", new Object[]{this}) : this.searchViewAdapter;
    }

    public final boolean isRenderFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1789045260") ? ((Boolean) iSurgeon.surgeon$dispatch("1789045260", new Object[]{this})).booleanValue() : this.isRenderFinish;
    }

    public final boolean isShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881704872") ? ((Boolean) iSurgeon.surgeon$dispatch("-881704872", new Object[]{this})).booleanValue() : this.isShow;
    }

    public final void setOriginData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147267219")) {
            iSurgeon.surgeon$dispatch("147267219", new Object[]{this, jSONObject});
        } else {
            this.originData = jSONObject;
        }
    }

    public final void setRenderFinish(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041558992")) {
            iSurgeon.surgeon$dispatch("1041558992", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isRenderFinish = z10;
        }
    }

    public final void setSearchResult(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966970503")) {
            iSurgeon.surgeon$dispatch("966970503", new Object[]{this, bVar});
        } else {
            this.searchResult = bVar;
        }
    }

    public final void setSearchViewAdapter(@Nullable l8.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43060306")) {
            iSurgeon.surgeon$dispatch("43060306", new Object[]{this, aVar});
        } else {
            this.searchViewAdapter = aVar;
        }
    }

    public final void setShow(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1217291524")) {
            iSurgeon.surgeon$dispatch("1217291524", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isShow = z10;
        }
    }

    public void setViewAdapter(@Nullable l8.a searchViewAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971292534")) {
            iSurgeon.surgeon$dispatch("-971292534", new Object[]{this, searchViewAdapter});
        } else {
            this.searchViewAdapter = searchViewAdapter;
            setUserContext(searchViewAdapter != null ? searchViewAdapter.f() : null);
        }
    }
}
