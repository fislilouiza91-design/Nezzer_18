package com.taobao.message.ripple.db.dao;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.orm_common.model.ConfigModel;
import com.taobao.message.orm_common.model.ConfigModelDao;
import com.taobao.message.ripple.db.DatabaseManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nz1.g;
import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "ConfigDaoWrapper";
    private String mIdentifier;

    public ConfigDaoWrapper(String str) {
        this.mIdentifier = str;
    }

    public boolean add(ConfigModel configModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836889396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1836889396", new Object[]{this, configModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (configModel == null) {
            MessageLog.e(this.TAG, "add error: configModel is null");
            return false;
        }
        if (TextUtils.isEmpty(configModel.getSettingType())) {
            stringBuffer.append("settingType is null;");
        }
        if (TextUtils.isEmpty(configModel.getType())) {
            stringBuffer.append("type is null;");
        }
        if (TextUtils.isEmpty(configModel.getSubType())) {
            stringBuffer.append("subType is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"add error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long jInsertOrReplace = DatabaseManager.getInstance(this.mIdentifier).getSession().getConfigModelDao().insertOrReplace(configModel);
            if (jInsertOrReplace != -1) {
                MessageLog.d(this.TAG, new Object[]{" add result：", Long.valueOf(jInsertOrReplace), ":", configModel.toString()});
                return true;
            }
            MessageLog.e(this.TAG, new Object[]{" add fail：", jInsertOrReplace + "", ":", configModel.toString()});
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"add exception", e.getMessage(), ":", configModel.toString()});
            return false;
        }
    }

    public boolean delete(long j, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265877094")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1265877094", new Object[]{this, Long.valueOf(j), callContext})).booleanValue();
        }
        if (j <= 0) {
            MessageLog.e(this.TAG, "deleted error: id is null");
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getConfigModelDao().deleteByKey(Long.valueOf(j));
            MessageLog.d(this.TAG, new Object[]{" deleted success：", ":id=", Long.valueOf(j)});
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"deleted exception", e.getMessage(), ":id=", Long.valueOf(j)});
            return false;
        }
    }

    public List<ConfigModel> query(ConfigModel configModel, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336308749")) {
            return (List) iSurgeon.surgeon$dispatch("-1336308749", new Object[]{this, configModel, Integer.valueOf(i), callContext});
        }
        List<ConfigModel> arrayList = new ArrayList<>();
        if (configModel == null) {
            MessageLog.e(this.TAG, "query error: configModel is null");
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.isEmpty(configModel.getType()) && TextUtils.isEmpty(configModel.getSettingType()) && TextUtils.isEmpty(configModel.getSubType()) && configModel.getVersion() < 0) {
            stringBuffer.append(" all search condition null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<ConfigModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getConfigModelDao().queryBuilder();
        if (!TextUtils.isEmpty(configModel.getSettingType())) {
            gVarQueryBuilder.f(ConfigModelDao.Properties.SettingType.a(configModel.getSettingType()), new i[0]);
        }
        if (!TextUtils.isEmpty(configModel.getType())) {
            gVarQueryBuilder.f(ConfigModelDao.Properties.Type.a(configModel.getType()), new i[0]);
        }
        if (!TextUtils.isEmpty(configModel.getSubType())) {
            gVarQueryBuilder.f(ConfigModelDao.Properties.SubType.a(configModel.getSubType()), new i[0]);
        }
        if (!TextUtils.isEmpty(configModel.getCountry())) {
            gVarQueryBuilder.f(ConfigModelDao.Properties.Country.a(configModel.getCountry()), new i[0]);
        }
        if (configModel.getVersion() > 0) {
            gVarQueryBuilder.f(ConfigModelDao.Properties.Version.a(Integer.valueOf(configModel.getVersion())), new i[0]);
        }
        if (configModel.getUpdateVersion() > 0) {
            gVarQueryBuilder.f(ConfigModelDao.Properties.UpdateVersion.a(Integer.valueOf(configModel.getUpdateVersion())), new i[0]);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        try {
            arrayList = gVarQueryBuilder.d();
            MessageLog.d(this.TAG, new Object[]{"query success: ", ":", configModel.toString()});
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage(), ":", configModel.toString()});
            return arrayList;
        }
    }

    public boolean update(ConfigModel configModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66190292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-66190292", new Object[]{this, configModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (configModel == null) {
            MessageLog.e(this.TAG, "update error: configModel is null");
            return false;
        }
        if (TextUtils.isEmpty(configModel.getType()) && TextUtils.isEmpty(configModel.getSettingType()) && TextUtils.isEmpty(configModel.getSubType()) && configModel.getVersion() < 0) {
            stringBuffer.append(" all search condition null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"update error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            try {
                g<ConfigModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getConfigModelDao().queryBuilder();
                if (!TextUtils.isEmpty(configModel.getSettingType())) {
                    gVarQueryBuilder.f(ConfigModelDao.Properties.SettingType.a(configModel.getSettingType()), new i[0]);
                }
                if (!TextUtils.isEmpty(configModel.getType())) {
                    gVarQueryBuilder.f(ConfigModelDao.Properties.Type.a(configModel.getType()), new i[0]);
                }
                if (!TextUtils.isEmpty(configModel.getSubType())) {
                    gVarQueryBuilder.f(ConfigModelDao.Properties.SubType.a(configModel.getSubType()), new i[0]);
                }
                if (!TextUtils.isEmpty(configModel.getCountry())) {
                    gVarQueryBuilder.f(ConfigModelDao.Properties.Country.a(configModel.getCountry()), new i[0]);
                }
                if (configModel.getVersion() > 0) {
                    gVarQueryBuilder.f(ConfigModelDao.Properties.Version.a(Integer.valueOf(configModel.getVersion())), new i[0]);
                }
                if (configModel.getUpdateVersion() > 0) {
                    gVarQueryBuilder.f(ConfigModelDao.Properties.UpdateVersion.a(Integer.valueOf(configModel.getUpdateVersion())), new i[0]);
                }
                List<ConfigModel> listD = gVarQueryBuilder.d();
                if (listD.size() > 0) {
                    Iterator<ConfigModel> it = listD.iterator();
                    while (it.hasNext()) {
                        it.next().restoreSenseableData(configModel.getStoreSenseableMap());
                    }
                    DatabaseManager.getInstance(this.mIdentifier).getSession().getConfigModelDao().updateInTx(listD);
                    MessageLog.d(this.TAG, new Object[]{" update success：", ":", configModel.toString()});
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(this.TAG, new Object[]{"update exception", e.getMessage(), ":", configModel.toString()});
            }
        }
        return false;
    }
}
