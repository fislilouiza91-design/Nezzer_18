package t;

import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<s.a> f15927a;

    @Override // s.a
    public final Object a() {
        JSONArray jSONArray = new JSONArray();
        if (this.f15927a.size() > 15) {
            List<s.a> list = this.f15927a;
            this.f15927a = list.subList(list.size() - 15, this.f15927a.size());
        }
        for (s.a aVar : this.f15927a) {
            if (aVar != null) {
                jSONArray.put(aVar.a());
            }
        }
        return jSONArray;
    }

    public final synchronized void b(String str, double d10, boolean z10) {
        List<s.a> list = this.f15927a;
        s.a aVar = list.get(list.size() - 1);
        if (aVar instanceof a) {
            a aVar2 = (a) aVar;
            synchronized (aVar2) {
                aVar2.f15919a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) aVar2.f15919a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                synchronized (aVar2) {
                    HashMap map = new HashMap();
                    map.put("t", String.valueOf(System.currentTimeMillis()));
                    aVar2.f15920b.add(map);
                }
                List<s.a> list2 = this.f15927a;
                list2.set(list2.size() - 1, aVar);
            }
            List<s.a> list3 = this.f15927a;
            list3.set(list3.size() - 1, aVar);
        } else if (aVar instanceof b) {
            b bVar = (b) aVar;
            synchronized (bVar) {
                bVar.f15922a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) bVar.f15922a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                bVar.b(str);
            }
            List<s.a> list4 = this.f15927a;
            list4.set(list4.size() - 1, aVar);
        } else if (aVar instanceof c) {
            c cVar = (c) aVar;
            synchronized (cVar) {
                cVar.f15925a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) cVar.f15925a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                cVar.b(z10);
            }
            List<s.a> list5 = this.f15927a;
            list5.set(list5.size() - 1, aVar);
        } else {
            if (aVar instanceof f) {
                f fVar = (f) aVar;
                synchronized (fVar) {
                    fVar.f15932a.put(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, Integer.valueOf(((Integer) fVar.f15932a.get(TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE)).intValue() + 1));
                    fVar.b(d10);
                }
            }
            List<s.a> list6 = this.f15927a;
            list6.set(list6.size() - 1, aVar);
        }
    }
}
