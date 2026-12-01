package jz;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.pager.d;
import com.aliexpress.android.aesearch.recommend.module.tabbar.h;
import com.aliexpress.android.aesearch.recommend.parse.RecommendFloorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    @NotNull
    public final List<wx.a> a(@NotNull JSONArray jSONArray) {
        wx.a aVar;
        String string;
        wx.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971987310")) {
            return (List) iSurgeon.surgeon$dispatch("-1971987310", new Object[]{this, jSONArray});
        }
        i.f(jSONArray, "componentsJson");
        if (jSONArray.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1525150864")) {
                    aVar = (wx.a) iSurgeon2.surgeon$dispatch("1525150864", new Object[]{this, jSONArray, Integer.valueOf(i)});
                } else {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject == null || (string = jSONObject.getString("compName")) == null) {
                        aVar = null;
                    } else {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string == null || (aVarA = RecommendFloorFactory.a.a(string)) == null) {
                            aVar = null;
                        } else {
                            aVarA.C(jSONObject);
                            aVar = aVarA;
                        }
                    }
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            } catch (Exception unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-109907148")) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof h) {
                    arrayList2.add(obj);
                }
            }
            h hVar = (h) y.I(arrayList2);
            if (hVar != null && !hVar.U0().isEmpty()) {
                if (arrayList.isEmpty()) {
                    d dVar = new d();
                    dVar.a1();
                    arrayList.add(dVar);
                    break;
                }
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        d dVar2 = new d();
                        dVar2.a1();
                        arrayList.add(dVar2);
                        break;
                    }
                } while (!(((wx.a) it.next()) instanceof d));
            }
        } else {
            iSurgeon3.surgeon$dispatch("-109907148", new Object[]{this, arrayList});
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "373208313")) {
            return (List) iSurgeon4.surgeon$dispatch("373208313", new Object[]{this, arrayList});
        }
        if (arrayList.size() < 2 || (y.G(arrayList) instanceof h)) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((wx.a) obj2) instanceof h) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList3, arrayList4);
        List list = (List) pair.component1();
        return list.isEmpty() ? arrayList : y.V(list, (List) pair.component2());
    }
}
