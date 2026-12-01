package com.taobao.message.msgboxtree.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionContainUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean isContain(List<Session> list, Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115470750")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1115470750", new Object[]{list, session})).booleanValue();
        }
        if (list != null && !list.isEmpty() && session != null && !TextUtils.isEmpty(session.getEntityId())) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (TextUtils.equals(list.get(i12).getEntityId(), session.getEntityId())) {
                    return true;
                }
            }
        }
        return false;
    }
}
