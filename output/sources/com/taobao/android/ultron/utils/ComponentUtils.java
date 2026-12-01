package com.taobao.android.ultron.utils;

import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ComponentUtils {

    public interface ReadComponentInfoListener {
        String read(IDMComponent iDMComponent);
    }

    public static List<String> getComponentInfo(List<IDMComponent> list, ReadComponentInfoListener readComponentInfoListener) {
        String str;
        if (list == null || readComponentInfoListener == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            if (iDMComponent != null && (str = readComponentInfoListener.read(iDMComponent)) != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
