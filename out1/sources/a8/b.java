package a8;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.LinkedList;
import ke.i;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<String> f63a = new LinkedList<>();

    public final synchronized void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "936816938")) {
            iSurgeon.surgeon$dispatch("936816938", new Object[]{this, str});
        } else {
            this.f63a.add(str);
        }
    }

    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365240463")) {
            iSurgeon.surgeon$dispatch("-1365240463", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            String strReplace = this.f63a.get(i11);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1898854924")) {
                iSurgeon2.surgeon$dispatch("-1898854924", new Object[]{this, strReplace});
            } else if (!TextUtils.isEmpty(strReplace)) {
                try {
                    HashMap map = new HashMap();
                    if (strReplace != null) {
                        if (strReplace.contains(",")) {
                            strReplace = strReplace.replace(",", "|-f-|");
                        }
                        map.put("inputwords", strReplace);
                    }
                    map.put("isCancelRequest", "true");
                    map.put("spm-cnt", "a1z65.search.searchbar");
                    i.g("InputKeywordShow", map);
                } catch (Exception e10) {
                    e.i("SearchInputTracker", a.a(CodeInputView.EMPTY_TEXT, e10));
                }
            }
        }
    }

    public final synchronized void c(String str) {
        LinkedList<String> linkedList;
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-661030876")) {
                iSurgeon.surgeon$dispatch("-661030876", new Object[]{this, str});
                return;
            }
            try {
                int iIndexOf = this.f63a.indexOf(str);
                if (iIndexOf > 0) {
                    b(iIndexOf);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1838346718")) {
                        iSurgeon2.surgeon$dispatch("1838346718", new Object[]{this, Integer.valueOf(iIndexOf)});
                    } else {
                        String[] strArr = new String[iIndexOf];
                        int i10 = 0;
                        while (true) {
                            linkedList = this.f63a;
                            if (i10 >= iIndexOf) {
                                break;
                            }
                            strArr[i10] = linkedList.get(i10);
                            i10++;
                        }
                        for (int i11 = 0; i11 < iIndexOf; i11++) {
                            linkedList.remove(strArr[i11]);
                        }
                    }
                }
                this.f63a.remove(str);
            } catch (Throwable th2) {
                e.i("SearchInputTracker", CodeInputView.EMPTY_TEXT + th2);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
