package com.taobao.message.ripple.db.dao;

import ah1.d;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.DaoSession;
import com.taobao.message.orm_common.model.OfficialTabModel;
import com.taobao.message.orm_common.model.OfficialTabModelDao;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.db.DatabaseManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jc.a;
import nz1.g;
import nz1.i;
import org.android.agoo.common.AgooConstants;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int LIMIT = 3000;
    private static final String TAG = "OfficialTabDaoWrapper";
    private final String mIdentifier;

    public OfficialTabDaoWrapper(String str) {
        this.mIdentifier = str;
    }

    private boolean allReplaceUnLock(OfficialTabModelDao officialTabModelDao, List<OfficialTabModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1853342067")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1853342067", new Object[]{this, officialTabModelDao, list})).booleanValue();
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            officialTabModelDao.deleteAll();
            officialTabModelDao.insertInTx(list);
            MessageLog.d(TAG, " insert or replace success");
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "2");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_TAB_ADD);
            return true;
        } catch (Exception e) {
            MessageLog.e(TAG, new Object[]{"insert or replace exception", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_TAB_ADD, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    private boolean updateUnLock(OfficialTabModelDao officialTabModelDao, List<OfficialTabModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057679127")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1057679127", new Object[]{this, officialTabModelDao, list})).booleanValue();
        }
        try {
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            officialTabModelDao.updateInTx(list);
            MessageLog.d(TAG, " update success");
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "2");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(list.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_TAB_UPDATE);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"update exception", e.getMessage(), ":", list.toString()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_TAB_UPDATE, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return false;
        }
    }

    public List<OfficialTabModel> query(CallContext callContext) {
        OfficialTabModelDao officialTabModelDao;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673688548")) {
            return (List) iSurgeon.surgeon$dispatch("-1673688548", new Object[]{this, callContext});
        }
        DaoSession session = DatabaseManager.getInstance(this.mIdentifier).getSession();
        if (session == null || (officialTabModelDao = session.getOfficialTabModelDao()) == null) {
            return null;
        }
        try {
            g<OfficialTabModel> gVarQueryBuilder = officialTabModelDao.queryBuilder();
            gVarQueryBuilder.f(OfficialTabModelDao.Properties.Status.a(0), new i[0]);
            gVarQueryBuilder.c(3000);
            long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
            List<OfficialTabModel> listD = gVarQueryBuilder.d();
            MessageLog.d(TAG, new Object[]{"query success: size ", listD != null ? Integer.valueOf(listD.size()) : "0"});
            long currentTimeStamp2 = MsgKitTimeUtil.getCurrentTimeStamp() - currentTimeStamp;
            HashMap map = new HashMap();
            map.put("type", "1");
            HashMap map2 = new HashMap();
            map2.put("timeCost", Double.valueOf(currentTimeStamp2));
            map2.put(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT, Double.valueOf(listD == null ? 0 : listD.size()));
            MsgMonitor.commitStat("im", RippleMonitorConstants.MONITOR_POINT_DB_COST, map, map2);
            MsgMonitor.commitSuccess("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_TAB_QUERY);
            return listD;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(TAG, new Object[]{"query error: ", e.getMessage()});
            MsgMonitor.commitFail("im", RippleMonitorConstants.OPERATE_DB_EXCEPTION_NEW, RippleMonitorConstants.MONITOR_DB_OFFICIAL_TAB_QUERY, AgooConstants.ACK_BODY_NULL, e.getMessage());
            return null;
        }
    }

    public List<OfficialTabModel> replace(List<OfficialTabModel> list, CallContext callContext) {
        OfficialTabModelDao officialTabModelDao;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737503647")) {
            return (List) iSurgeon.surgeon$dispatch("-1737503647", new Object[]{this, list, callContext});
        }
        if (list == null) {
            MessageLog.e(TAG, "replace error: tabs is null");
            return null;
        }
        if (list.isEmpty()) {
            MessageLog.d(TAG, "replace: tabs is empty");
            return list;
        }
        DaoSession session = DatabaseManager.getInstance(this.mIdentifier).getSession();
        if (session == null || (officialTabModelDao = session.getOfficialTabModelDao()) == null || !allReplaceUnLock(officialTabModelDao, list)) {
            return null;
        }
        return list;
    }

    public List<OfficialTabModel> update(List<OfficialTabModel> list, CallContext callContext) {
        OfficialTabModelDao officialTabModelDao;
        Map<String, Object> storeSenseableMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591805628")) {
            return (List) iSurgeon.surgeon$dispatch("-591805628", new Object[]{this, list, callContext});
        }
        if (list == null) {
            MessageLog.e(TAG, "update error: tabs is null");
            return null;
        }
        DaoSession session = DatabaseManager.getInstance(this.mIdentifier).getSession();
        if (session != null && (officialTabModelDao = session.getOfficialTabModelDao()) != null) {
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            for (OfficialTabModel officialTabModel : list) {
                if (officialTabModel != null) {
                    String dbCodeId = officialTabModel.getDbCodeId();
                    if (TextUtils.isEmpty(dbCodeId)) {
                        MessageLog.e(TAG, "update error: dbCodeId is empty");
                    } else {
                        map.put(dbCodeId, officialTabModel);
                        arrayList.add(dbCodeId);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                MessageLog.e(TAG, "update error: dbCodeIdList is empty");
                return null;
            }
            try {
                g<OfficialTabModel> gVarQueryBuilder = officialTabModelDao.queryBuilder();
                e eVar = OfficialTabModelDao.Properties.DbCodeId;
                eVar.getClass();
                gVarQueryBuilder.f(eVar.c(arrayList.toArray()), new i[0]);
                List<OfficialTabModel> listD = gVarQueryBuilder.d();
                ArrayList arrayList2 = new ArrayList();
                if (!listD.isEmpty()) {
                    for (OfficialTabModel officialTabModel2 : listD) {
                        OfficialTabModel officialTabModel3 = (OfficialTabModel) map.remove(officialTabModel2.getDbCodeId());
                        if (officialTabModel3 != null && (storeSenseableMap = officialTabModel3.getStoreSenseableMap()) != null && !storeSenseableMap.isEmpty()) {
                            officialTabModel2.restoreSenseableData(storeSenseableMap);
                            arrayList2.add(officialTabModel2);
                        }
                    }
                    if (updateUnLock(officialTabModelDao, arrayList2)) {
                        return listD;
                    }
                }
            } catch (Exception e) {
                MessageLog.e(TAG, new Object[]{d.a(e, a.a("update error: ", e)), e});
            }
        }
        return null;
    }
}
