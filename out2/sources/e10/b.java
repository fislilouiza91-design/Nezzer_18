package e10;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    public static List a(b bVar, List list, fy.a aVar, int i) {
        String string;
        JSONObject jSONObjectF;
        int iIntValue;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617655795")) {
            return (List) iSurgeon.surgeon$dispatch("-617655795", new Object[]{bVar, list, aVar, Integer.valueOf(i), 6});
        }
        i.f(list, "cells");
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-920766082")) {
            string = (String) iSurgeon2.surgeon$dispatch("-920766082", new Object[]{bVar, aVar});
        } else if (aVar == null || (jSONObjectF = aVar.f()) == null || (string = jSONObjectF.getString("listStyle")) == null) {
            string = PhotoPickerActivity.PHOTO_PICKER_LIST;
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                string = PhotoPickerActivity.PHOTO_PICKER_LIST;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wx.a aVar2 = (wx.a) it.next();
            if (arrayList.size() >= 6) {
                break;
            }
            try {
                JSONObject jSONObjectY0 = aVar2.y0();
                if (jSONObjectY0 != null) {
                    JSONObject jSONObject = jSONObjectY0.getJSONObject("image");
                    String string2 = jSONObject != null ? jSONObject.getString("imgUrl") : null;
                    if (string2 != null && string2.length() != 0) {
                        String string3 = jSONObjectY0.getString("displayStyle");
                        if (string3 == null || string3.length() == 0) {
                            string3 = string;
                        }
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1610052372")) {
                            iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("1610052372", new Object[]{bVar, string3, Integer.valueOf(i)})).intValue();
                        } else {
                            iIntValue = i.a(string3, "waterfall") ? i : (int) (i * 0.32f);
                        }
                        arrayList.add(new d10.b(string2, iIntValue));
                    }
                }
                try {
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    th = th;
                    Result.constructor-impl(g.a(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return arrayList;
    }
}
