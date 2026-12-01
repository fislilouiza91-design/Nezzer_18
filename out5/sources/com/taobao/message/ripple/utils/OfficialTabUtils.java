package com.taobao.message.ripple.utils;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.OfficialDbCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.orm_common.model.OfficialTabModel;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private static String ensureDoToModelStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213343910")) {
            return (String) iSurgeon.surgeon$dispatch("213343910", new Object[]{str});
        }
        return str == null ? "" : str;
    }

    private static String ensureModelToDoStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593747622")) {
            return (String) iSurgeon.surgeon$dispatch("-1593747622", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static List<OfficialTabModel> listParseOfficialTabDoToOfficialTabModel(List<OfficialTab> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074402092")) {
            return (List) iSurgeon.surgeon$dispatch("-1074402092", new Object[]{list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<OfficialTab> it = list.iterator();
        while (it.hasNext()) {
            OfficialTabModel officialTabDoToOfficialTabModel = parseOfficialTabDoToOfficialTabModel(it.next());
            if (officialTabDoToOfficialTabModel != null) {
                arrayList.add(officialTabDoToOfficialTabModel);
            }
        }
        return arrayList;
    }

    public static List<OfficialTab> listParseOfficialTabModelToOfficialTabDo(List<OfficialTabModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200587872")) {
            return (List) iSurgeon.surgeon$dispatch("200587872", new Object[]{list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OfficialTabModel> it = list.iterator();
        while (it.hasNext()) {
            OfficialTab officialTabModelToOfficialTabDo = parseOfficialTabModelToOfficialTabDo(it.next());
            if (officialTabModelToOfficialTabDo != null) {
                arrayList.add(officialTabModelToOfficialTabDo);
            }
        }
        return arrayList;
    }

    public static OfficialTabModel parseOfficialTabDoToOfficialTabModel(OfficialTab officialTab) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054643563")) {
            return (OfficialTabModel) iSurgeon.surgeon$dispatch("-2054643563", new Object[]{officialTab});
        }
        if (officialTab == null) {
            return null;
        }
        OfficialTabModel officialTabModel = new OfficialTabModel();
        officialTabModel.setNamespace(officialTab.getNamespace());
        officialTabModel.setSessionId(ensureDoToModelStr(SessionCodeConverter.getSessionId(officialTab.getSessionCode())));
        officialTabModel.setSessionType(officialTab.getSessionType());
        officialTabModel.setParentSessionId(ensureDoToModelStr(SessionCodeConverter.getSessionId(officialTab.getParentSessionCode())));
        officialTabModel.setDbCodeId(OfficialDbCodeConverter.getDbCodeId(officialTab.getSessionCode(), officialTab.getParentSessionCode()));
        officialTabModel.setName(officialTab.getTitle());
        officialTabModel.setIcon(officialTab.getIcon());
        officialTabModel.setPublicAccountId(officialTab.getPublicAccountId());
        officialTabModel.setAccountType(officialTab.getAccountType());
        officialTabModel.setSubscribeLevel(officialTab.getSubscribeLevel());
        officialTabModel.setSubscribeBindPush(officialTab.isSubscribeBindPush() ? 1 : 0);
        Map<String, String> ext = officialTab.getExt();
        if (ext != null && !ext.isEmpty()) {
            officialTabModel.setExt(new ConcurrentHashMap(ext));
        }
        officialTabModel.setOrder(officialTab.getOrder());
        officialTabModel.setStatus(officialTab.getStatus());
        return officialTabModel;
    }

    public static OfficialTab parseOfficialTabModelToOfficialTabDo(OfficialTabModel officialTabModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422054863")) {
            return (OfficialTab) iSurgeon.surgeon$dispatch("-422054863", new Object[]{officialTabModel});
        }
        if (officialTabModel == null) {
            return null;
        }
        OfficialTab officialTab = new OfficialTab();
        officialTab.setNamespace(officialTabModel.getNamespace());
        officialTab.setSessionCode(new Code(ensureModelToDoStr(officialTabModel.getSessionId())));
        officialTab.setCode(ContentNodeBuilder.buildNodeCodeWithSession(officialTab.getSessionCode()));
        officialTab.setSessionType(officialTabModel.getSessionType());
        String parentSessionId = officialTabModel.getParentSessionId();
        if (!TextUtils.isEmpty(parentSessionId)) {
            officialTab.setParentSessionCode(new Code(parentSessionId));
        }
        officialTab.setTitle(officialTabModel.getName());
        officialTab.setIcon(officialTabModel.getIcon());
        officialTab.setPublicAccountId(officialTabModel.getPublicAccountId());
        officialTab.setAccountType(officialTabModel.getAccountType());
        officialTab.setSubscribeLevel(officialTabModel.getSubscribeLevel());
        officialTab.setSubscribeBindPush(officialTabModel.getSubscribeBindPush() == 1);
        Map<String, String> ext = officialTabModel.getExt();
        if (ext != null && !ext.isEmpty()) {
            officialTab.setExt(new ConcurrentHashMap(ext));
        }
        officialTab.setOrder(officialTabModel.getOrder());
        officialTab.setStatus(officialTab.getStatus());
        return officialTab;
    }
}
