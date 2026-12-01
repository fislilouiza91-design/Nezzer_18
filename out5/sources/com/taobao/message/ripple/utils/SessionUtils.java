package com.taobao.message.ripple.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.kit.util.CollectionUtil;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.RippleManager;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private static String ensureDoToModelStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652027834")) {
            return (String) iSurgeon.surgeon$dispatch("652027834", new Object[]{str});
        }
        return str == null ? "" : str;
    }

    private static String ensureModelToDoStr(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155063698")) {
            return (String) iSurgeon.surgeon$dispatch("-1155063698", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static List<SessionModel> listParseSessionDoToSessionModel(List<Session> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608649624")) {
            return (List) iSurgeon.surgeon$dispatch("-1608649624", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            SessionModel sessionDoToSessionModel = parseSessionDoToSessionModel(list.get(size));
            if (sessionDoToSessionModel != null) {
                arrayList.add(sessionDoToSessionModel);
            }
        }
        return arrayList;
    }

    public static List<Session> listParseSessionModelToSessionDo(List<SessionModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178826316")) {
            return (List) iSurgeon.surgeon$dispatch("178826316", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<SessionModel> it = list.iterator();
        while (it.hasNext()) {
            Session sessionModelToSessionDo = parseSessionModelToSessionDo(it.next());
            if (sessionModelToSessionDo != null) {
                arrayList.add(sessionModelToSessionDo);
            }
        }
        return arrayList;
    }

    public static SessionModel parseSessionDoToSessionModel(Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417886887")) {
            return (SessionModel) iSurgeon.surgeon$dispatch("-417886887", new Object[]{session});
        }
        if (session == null) {
            return null;
        }
        SessionModel sessionModel = new SessionModel();
        sessionModel.setSessionId(SessionCodeConverter.getSessionId(session.getSessionCode()));
        sessionModel.setType(session.getType());
        sessionModel.setStatus(session.getStatus());
        sessionModel.setMergedAccount(session.getMergedAccount());
        sessionModel.setParentSessionId(session.getParentSessionId());
        sessionModel.setEntityId(ensureDoToModelStr(session.getEntityId()));
        HashMap map = new HashMap();
        if (session.getSessionData() != null) {
            map.putAll(session.getSessionData());
        }
        sessionModel.setSessionData(map);
        sessionModel.setMergeTag(session.getMergeTag());
        sessionModel.setExt(session.getExt());
        sessionModel.setCreateTime(TimeStamp.getCurrentTimeStamp());
        sessionModel.setModifyTime(TimeStamp.getCurrentTimeStamp());
        sessionModel.setServerTime(session.getServerTime());
        sessionModel.setTarget(session.getTarget());
        HashMap map2 = new HashMap();
        if (session.getLocalData() != null) {
            map2.putAll(session.getLocalData());
        }
        sessionModel.setLocalData(map2);
        if (RippleManager.getRippleDatabaseModelConverter() != null) {
            RippleManager.getRippleDatabaseModelConverter().sessionModelConvert(session, sessionModel);
        }
        sessionModel.setSortTime(session.getSortTime());
        try {
            if (session.getSessionData() != null) {
                String strValueOf = String.valueOf(session.getSessionData().get("tags"));
                if (!TextUtils.isEmpty(strValueOf)) {
                    sessionModel.setSessionTag(strValueOf);
                    return sessionModel;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sessionModel;
    }

    public static Session parseSessionModelToSessionDo(SessionModel sessionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393453371")) {
            return (Session) iSurgeon.surgeon$dispatch("-393453371", new Object[]{sessionModel});
        }
        if (sessionModel == null) {
            return null;
        }
        Session session = new Session();
        session.setSessionCode(new Code(ensureModelToDoStr(sessionModel.getSessionId())));
        session.setType(sessionModel.getType());
        session.setStatus(sessionModel.getStatus());
        session.setMergedAccount(sessionModel.getMergedAccount());
        session.setParentSessionId(sessionModel.getParentSessionId());
        session.setEntityId(sessionModel.getEntityId());
        HashMap map = new HashMap();
        if (sessionModel.getSessionData() != null) {
            map.putAll(sessionModel.getSessionData());
        }
        session.setSessionData(map);
        session.setMergeTag(sessionModel.getMergeTag());
        HashMap map2 = new HashMap();
        if (sessionModel.getExt() != null) {
            map2.putAll(sessionModel.getExt());
        }
        session.setExt(sessionModel.getExt());
        session.setCreateTime(sessionModel.getCreateTime());
        session.setModifyTime(sessionModel.getModifyTime());
        session.setServerTime(sessionModel.getServerTime());
        session.setTarget(sessionModel.getTarget());
        HashMap map3 = new HashMap();
        if (sessionModel.getLocalData() != null) {
            map3.putAll(sessionModel.getLocalData());
        }
        session.setLocalData(map3);
        try {
            if (sessionModel.getSessionData() != null) {
                String strValueOf = String.valueOf(session.getSessionData().get("tags"));
                if (!TextUtils.isEmpty(strValueOf)) {
                    session.setSessionTag(strValueOf);
                    return session;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return session;
    }

    public static SessionModel sessionMerge(@NonNull SessionModel sessionModel, @NonNull SessionModel sessionModel2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550644270")) {
            return (SessionModel) iSurgeon.surgeon$dispatch("550644270", new Object[]{sessionModel, sessionModel2});
        }
        sessionModel2.setId(sessionModel.getId());
        sessionModel2.setCreateTime(sessionModel.getCreateTime());
        sessionModel2.setLocalData(CollectionUtil.mapMerge(sessionModel.getLocalData(), sessionModel2.getLocalData()));
        return sessionModel2;
    }
}
