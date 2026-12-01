package d8;

import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.aliexpress.android.search.activate.event.SearchBarEvent;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements rb.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f12864a;

    public e(c cVar) {
        this.f12864a = cVar;
    }

    @Override // rb.c
    public final void b(@NotNull rb.d dVar) {
        NativeSuggestCellTypeBean nativeSuggestCellTypeBeanA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128682533")) {
            iSurgeon.surgeon$dispatch("128682533", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "event");
        String strB = dVar.b();
        boolean zA = kotlin.jvm.internal.i.a(strB, SearchEventType.ACT_SEARCHBAR_TEXT_CHANGED);
        c cVar = this.f12864a;
        if (zA) {
            Object objC = dVar.c();
            SearchBarEvent.a aVar = objC instanceof SearchBarEvent.a ? (SearchBarEvent.a) objC : null;
            if (aVar == null) {
                return;
            }
            if (aVar.b()) {
                cVar.m();
                return;
            } else {
                if (c.d(cVar)) {
                    return;
                }
                String str = aVar.f6613a;
                kotlin.jvm.internal.i.e(str, "searchBarTextChanged.keyword");
                cVar.l(str);
                return;
            }
        }
        if (kotlin.jvm.internal.i.a(strB, SearchEventType.ACT_SUGGEST_QUERY_CLICK_V2)) {
            Object objC2 = dVar.c();
            z7.b bVar = objC2 instanceof z7.b ? (z7.b) objC2 : null;
            if (bVar == null || (nativeSuggestCellTypeBeanA = bVar.a()) == null) {
                return;
            }
            String str2 = "a1z65.search.searchguidequery." + bVar.b();
            c.e(cVar, str2, nativeSuggestCellTypeBeanA.getUtLogMap(), kotlin.jvm.internal.i.a(bVar.a().getAiQuery(), Boolean.TRUE) ? SplashScreen.track.spmD : "1");
            if (TextUtils.isEmpty(nativeSuggestCellTypeBeanA.getActionUrl()) || TextUtils.isEmpty(nativeSuggestCellTypeBeanA.getDisplayKeyWord())) {
                return;
            }
            String actionUrl = nativeSuggestCellTypeBeanA.getActionUrl();
            kotlin.jvm.internal.i.c(actionUrl);
            String displayKeyWord = nativeSuggestCellTypeBeanA.getDisplayKeyWord();
            kotlin.jvm.internal.i.c(displayKeyWord);
            c.b(cVar, actionUrl, displayKeyWord, str2);
        }
    }
}
