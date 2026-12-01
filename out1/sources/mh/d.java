package mh;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.Collections;
import oh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements oh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f14749a;

    @Override // oh.e
    public final h b() {
        c cVar = this.f14749a;
        if (cVar == null) {
            return null;
        }
        if (cVar.f14747f >= a.b().f14739g) {
            cVar.f14748g = true;
            cVar.f14744c = CodeInputView.EMPTY_TEXT;
            return null;
        }
        try {
            cVar.a();
        } catch (Throwable th2) {
            ph.e.h("SipStrategyList", th2, new Object[0]);
        }
        ArrayList arrayList = cVar.f14742a;
        if (arrayList == null || arrayList.isEmpty()) {
            cVar.f14744c = CodeInputView.EMPTY_TEXT;
            return null;
        }
        b bVar = (b) arrayList.get(0);
        if (bVar == null) {
            cVar.f14744c = CodeInputView.EMPTY_TEXT;
            return null;
        }
        if (bVar.f14741b >= a.b().f14738f) {
            cVar.f14744c = CodeInputView.EMPTY_TEXT;
            return null;
        }
        h hVar = new h();
        String str = bVar.f14740a;
        hVar.f15114a = str;
        hVar.f15116c = 2;
        hVar.f15117d = 2;
        cVar.f14744c = str;
        return hVar;
    }

    @Override // oh.e
    public final void c(oh.b bVar) {
        ArrayList<b> arrayList;
        b bVar2;
        c cVar = this.f14749a;
        if (cVar != null) {
            boolean zA = bVar.a();
            if (TextUtils.isEmpty(cVar.f14744c) || (arrayList = cVar.f14742a) == null || arrayList.isEmpty() || (bVar2 = (b) arrayList.get(0)) == null || !cVar.f14744c.equalsIgnoreCase(bVar2.f14740a)) {
                return;
            }
            if (zA) {
                bVar2.f14741b = 0;
                cVar.f14747f = 0;
            } else {
                bVar2.f14741b++;
                cVar.f14747f++;
                Collections.sort(arrayList, cVar.f14745d);
            }
            if (ph.e.f15322a) {
                if (arrayList.size() == 0) {
                    ph.e.f(CodeInputView.EMPTY_TEXT, "sipConnStrategyList is Empty");
                    return;
                }
                for (b bVar3 : arrayList) {
                    ph.e.f("SipStrategyList", "ip", bVar3.f14740a, "failCount", Integer.valueOf(bVar3.f14741b));
                }
                ph.e.f("SipStrategyList", "amdcSipFailCountAll", Integer.valueOf(cVar.f14747f), "AmdcSipFailCountAll config", Integer.valueOf(a.b().f14739g));
            }
        }
    }
}
