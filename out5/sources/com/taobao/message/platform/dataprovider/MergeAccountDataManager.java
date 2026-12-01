package com.taobao.message.platform.dataprovider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MergeAccountDataManager extends DataManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public MergeAccountDataManager(String str) {
        super(str);
    }

    private int getOrder(Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429731186")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-429731186", new Object[]{this, session})).intValue();
        }
        Map<String, String> sessionData = session.getSessionData();
        if (sessionData != null) {
            return ValueUtil.getInteger(sessionData, "schemaOrder", 0);
        }
        return 0;
    }

    private boolean hasUnreadMsg(Session session) {
        int integer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623650209")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-623650209", new Object[]{this, session})).booleanValue();
        }
        Map<String, String> localData = session.getLocalData();
        Map<String, String> sessionData = session.getSessionData();
        if (localData == null || !localData.containsKey("nonReadNumber")) {
            integer = sessionData != null ? ValueUtil.getInteger(sessionData, "nonReadNumber") : 0;
        } else {
            integer = ValueUtil.getInteger(localData, "nonReadNumber");
        }
        return integer > 0;
    }

    @Override // com.taobao.message.platform.dataprovider.DataManager
    public int compare(ContentNode contentNode, ContentNode contentNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695424606")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1695424606", new Object[]{this, contentNode, contentNode2})).intValue();
        }
        if (!(contentNode.getEntityData() instanceof Session) || !(contentNode2.getEntityData() instanceof Session)) {
            return super.compare(contentNode, contentNode2);
        }
        Session session = (Session) contentNode.getEntityData();
        Session session2 = (Session) contentNode2.getEntityData();
        if (session.getMergedAccount() != 1 || session2.getMergedAccount() != 1) {
            return super.compare(contentNode, contentNode2);
        }
        boolean zHasUnreadMsg = hasUnreadMsg(session);
        boolean zHasUnreadMsg2 = hasUnreadMsg(session2);
        if (this.reverseFlag) {
            if (zHasUnreadMsg && !zHasUnreadMsg2) {
                return -1;
            }
            if (!zHasUnreadMsg && zHasUnreadMsg2) {
                return 1;
            }
            int order = getOrder(session);
            int order2 = getOrder(session2);
            if (order == order2) {
                return 0;
            }
            return order > order2 ? 1 : -1;
        }
        if (zHasUnreadMsg && !zHasUnreadMsg2) {
            return 1;
        }
        if (!zHasUnreadMsg && zHasUnreadMsg2) {
            return -1;
        }
        int order3 = getOrder(session);
        int order4 = getOrder(session2);
        if (order3 == order4) {
            return 0;
        }
        return order3 > order4 ? -1 : 1;
    }
}
