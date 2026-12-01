package t;

import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<s.a> f68656a;

    @Override // s.a
    public final Object a() {
        JSONArray jSONArray = new JSONArray();
        if (this.f68656a.size() > 15) {
            List<s.a> list = this.f68656a;
            this.f68656a = list.subList(list.size() - 15, this.f68656a.size());
        }
        for (s.a aVar : this.f68656a) {
            if (aVar != null) {
                jSONArray.put(aVar.a());
            }
        }
        return jSONArray;
    }

    public final synchronized void b(String str, double d12, boolean z12) {
        List<s.a> list = this.f68656a;
        s.a aVar = list.get(list.size() - 1);
        if (aVar instanceof a) {
            a aVar2 = (a) aVar;
            synchronized (aVar2) {
                aVar2.f68648a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) aVar2.f68648a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                synchronized (aVar2) {
                    HashMap map = new HashMap();
                    map.put("t", String.valueOf(System.currentTimeMillis()));
                    aVar2.f68649b.add(map);
                }
                List<s.a> list2 = this.f68656a;
                list2.set(list2.size() - 1, aVar);
            }
            List<s.a> list3 = this.f68656a;
            list3.set(list3.size() - 1, aVar);
        } else if (aVar instanceof b) {
            b bVar = (b) aVar;
            synchronized (bVar) {
                bVar.f68651a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) bVar.f68651a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                bVar.b(str);
            }
            List<s.a> list4 = this.f68656a;
            list4.set(list4.size() - 1, aVar);
        } else if (aVar instanceof c) {
            c cVar = (c) aVar;
            synchronized (cVar) {
                cVar.f68654a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) cVar.f68654a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                cVar.b(z12);
            }
            List<s.a> list5 = this.f68656a;
            list5.set(list5.size() - 1, aVar);
        } else {
            if (aVar instanceof f) {
                f fVar = (f) aVar;
                synchronized (fVar) {
                    fVar.f68661a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) fVar.f68661a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                    fVar.b(d12);
                }
            }
            List<s.a> list6 = this.f68656a;
            list6.set(list6.size() - 1, aVar);
        }
    }
}
