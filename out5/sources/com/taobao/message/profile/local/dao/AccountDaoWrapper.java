package com.taobao.message.profile.local.dao;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.orm_common.model.AccountModel;
import com.taobao.message.orm_common.model.AccountModelDao;
import com.taobao.message.ripple.db.DatabaseManager;
import com.taobao.message.ripple.udm.condition.Condition;
import com.taobao.message.ripple.udm.condition.ConditionBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nz1.g;
import nz1.i;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountDaoWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "AccountDaoWrapper";
    private String mIdentifier;

    public AccountDaoWrapper(String str) {
        this.mIdentifier = str;
    }

    public boolean add(AccountModel accountModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1013154690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1013154690", new Object[]{this, accountModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (accountModel == null) {
            MessageLog.e(this.TAG, "add error: accountModel is null");
            return false;
        }
        if (TextUtils.isEmpty(accountModel.getAccountId())) {
            stringBuffer.append("accountId is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"add error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            long jInsert = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().insert(accountModel);
            if (jInsert != -1) {
                MessageLog.d(this.TAG, new Object[]{" add result：", Long.valueOf(jInsert), ":", accountModel.toString()});
                return true;
            }
            MessageLog.e(this.TAG, new Object[]{" add fail：", jInsert + "", ":", accountModel.toString()});
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"add exception", e.getMessage(), ":", accountModel.toString()});
            return false;
        }
    }

    public boolean addBatch(List<AccountModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309877284")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1309877284", new Object[]{this, list, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        MessageLog.d(this.TAG, " addBatch begin：");
        if (list == null || list.size() <= 0) {
            return true;
        }
        try {
            MessageLog.d(this.TAG, " addBatch over：");
            DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().insertInTx(list);
            return true;
        } catch (Exception e) {
            MessageLog.e(this.TAG, new Object[]{"addbatch exception", e.getMessage()});
            return false;
        }
    }

    public boolean delete(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079758531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1079758531", new Object[]{this, str, callContext})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            MessageLog.e(this.TAG, "deleted error: accountId is null");
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            g<AccountModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder();
            gVarQueryBuilder.f(AccountModelDao.Properties.AccountId.a(str), new i[0]);
            gVarQueryBuilder.b().a();
            MessageLog.d(this.TAG, new Object[]{" deleted success：", ":accountId=", str});
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"deleted exception", e.getMessage(), ":accountId=", str});
            return false;
        }
    }

    public boolean deleteAll(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689099536")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1689099536", new Object[]{this, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().deleteAll();
        return true;
    }

    public List<AccountModel> query(AccountModel accountModel, int i, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227689784")) {
            return (List) iSurgeon.surgeon$dispatch("-1227689784", new Object[]{this, accountModel, Integer.valueOf(i), list, callContext});
        }
        List<AccountModel> arrayList = new ArrayList<>();
        StringBuffer stringBuffer = new StringBuffer();
        if (accountModel == null) {
            MessageLog.e(this.TAG, "query error: accountModel is null");
            return null;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"query error:", stringBuffer.toString()});
            return null;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<AccountModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder();
        if (!TextUtils.isEmpty(accountModel.getAccountId())) {
            gVarQueryBuilder.f(AccountModelDao.Properties.AccountId.a(accountModel.getAccountId()), new i[0]);
        } else if (list != null && list.size() > 0) {
            e eVar = AccountModelDao.Properties.AccountId;
            eVar.getClass();
            gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
        }
        if (accountModel.getAccountType() >= 0) {
            gVarQueryBuilder.f(AccountModelDao.Properties.AccountType.a(Integer.valueOf(accountModel.getAccountType())), new i[0]);
        }
        if (i == 0) {
            i = 100;
        }
        if (i > 0) {
            gVarQueryBuilder.c(i);
        }
        try {
            arrayList = gVarQueryBuilder.d();
            MessageLog.e(this.TAG, new Object[]{"query success: ", ":", accountModel.toString()});
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage(), ":", accountModel.toString()});
            return arrayList;
        }
    }

    public List<AccountModel> queryAll(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111781418")) {
            return (List) iSurgeon.surgeon$dispatch("-1111781418", new Object[]{this, callContext});
        }
        MessageLog.i(this.TAG, "query all");
        List<AccountModel> listD = null;
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        try {
            listD = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder().d();
            String str = this.TAG;
            StringBuilder sb = new StringBuilder("query all success: ");
            sb.append(listD != null ? listD.size() : 0);
            MessageLog.i(str, sb.toString());
            return listD;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"queryAll error: ", e.getMessage()});
            return listD;
        }
    }

    public List<AccountModel> queryByCondition(@NonNull Condition condition, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099492807")) {
            return (List) iSurgeon.surgeon$dispatch("2099492807", new Object[]{this, condition, Integer.valueOf(i), callContext});
        }
        MessageLog.d(this.TAG, "query by condition:" + condition.toString());
        List<AccountModel> listD = null;
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return null;
        }
        g<AccountModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder();
        ConditionBuilder.build(gVarQueryBuilder, condition);
        if (i <= 0) {
            i = 100;
        }
        gVarQueryBuilder.c(i);
        try {
            listD = gVarQueryBuilder.d();
            String str = this.TAG;
            StringBuilder sb = new StringBuilder("query by condition success: ");
            sb.append(listD != null ? listD.size() : 0);
            MessageLog.d(str, sb.toString());
            return listD;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"query error: ", e.getMessage()});
            return listD;
        }
    }

    public boolean replaceBatch(List<AccountModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089600847")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1089600847", new Object[]{this, list, callContext})).booleanValue();
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        MessageLog.i(this.TAG, " replaceBatch begin：");
        if (list == null || list.size() <= 0) {
            return true;
        }
        try {
            MessageLog.d(this.TAG, " replaceBatch over：");
            DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().insertOrReplaceInTx(list);
            return true;
        } catch (Exception e) {
            MessageLog.e(this.TAG, new Object[]{"replaceBatch exception", e.getMessage()});
            return false;
        }
    }

    public boolean update(AccountModel accountModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058276596")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1058276596", new Object[]{this, accountModel, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (accountModel == null) {
            MessageLog.e(this.TAG, "update error: accountModel is null");
            return false;
        }
        if (TextUtils.isEmpty(accountModel.getAccountId())) {
            stringBuffer.append("accountId is null;");
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"update error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            try {
                g<AccountModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder();
                if (!TextUtils.isEmpty(accountModel.getAccountId())) {
                    gVarQueryBuilder.f(AccountModelDao.Properties.AccountId.a(accountModel.getAccountId()), new i[0]);
                }
                List<AccountModel> listD = gVarQueryBuilder.d();
                if (listD.size() > 0) {
                    Iterator<AccountModel> it = listD.iterator();
                    while (it.hasNext()) {
                        it.next().restoreSenseableData(accountModel.getStoreSenseableMap());
                    }
                    DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().updateInTx(listD);
                    MessageLog.d(this.TAG, new Object[]{" update success：", ":", accountModel.toString()});
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(this.TAG, new Object[]{"update exception", e.getMessage(), ":", accountModel.toString()});
            }
        }
        return false;
    }

    public boolean updateAfterQuery(AccountModel accountModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192874232")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("192874232", new Object[]{this, accountModel, callContext})).booleanValue();
        }
        if (accountModel == null) {
            MessageLog.e(this.TAG, "update error: sessionModel is null");
            return false;
        }
        if (accountModel.getId() == null) {
            MessageLog.e(this.TAG, "update error: sessionModel PrimaryKey is null");
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
            return false;
        }
        try {
            DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().update(accountModel);
            MessageLog.d(this.TAG, new Object[]{" update success：", ":", accountModel.toString()});
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MessageLog.e(this.TAG, new Object[]{"update exception", e.getMessage(), ":", accountModel.toString()});
            return false;
        }
    }

    public boolean delete(List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780956534")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("780956534", new Object[]{this, list, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null && list.size() != 0) {
            if (stringBuffer.length() > 0) {
                MessageLog.e(this.TAG, new Object[]{"delete error:", stringBuffer.toString()});
                return false;
            }
            if (DatabaseManager.getInstance(this.mIdentifier).getSession() == null) {
                return false;
            }
            try {
                g<AccountModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder();
                if (list.size() > 0) {
                    e eVar = AccountModelDao.Properties.AccountId;
                    eVar.getClass();
                    gVarQueryBuilder.f(eVar.c(list.toArray()), new i[0]);
                }
                gVarQueryBuilder.b().a();
                MessageLog.d(this.TAG, new Object[]{" delete success：", ":accountIds=", Integer.valueOf(list.size())});
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(this.TAG, new Object[]{"delete exception", e.getMessage(), ":accountIds=", Integer.valueOf(list.size())});
                return false;
            }
        }
        stringBuffer.append("delete error, accountIds is empty;");
        MessageLog.e(this.TAG, stringBuffer.toString());
        return false;
    }

    public boolean update(List<AccountModel> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828598804")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("828598804", new Object[]{this, list, callContext})).booleanValue();
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (list == null) {
            MessageLog.e(this.TAG, "update error: accountModel is null");
            return false;
        }
        if (stringBuffer.length() > 0) {
            MessageLog.e(this.TAG, new Object[]{"update error:", stringBuffer.toString()});
            return false;
        }
        if (DatabaseManager.getInstance(this.mIdentifier).getSession() != null) {
            ArrayList arrayList = new ArrayList();
            for (AccountModel accountModel : list) {
                if (accountModel != null && !TextUtils.isEmpty(accountModel.getAccountId())) {
                    arrayList.add(accountModel.getAccountId());
                }
            }
            try {
                g<AccountModel> gVarQueryBuilder = DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().queryBuilder();
                if (!arrayList.isEmpty()) {
                    e eVar = AccountModelDao.Properties.AccountId;
                    eVar.getClass();
                    gVarQueryBuilder.f(eVar.c(arrayList.toArray()), new i[0]);
                    List<AccountModel> listD = gVarQueryBuilder.d();
                    if (listD.size() > 0) {
                        for (AccountModel accountModel2 : listD) {
                            for (AccountModel accountModel3 : list) {
                                if (accountModel3 != null && !TextUtils.isEmpty(accountModel2.getAccountId()) && TextUtils.equals(accountModel2.getAccountId(), accountModel3.getAccountId())) {
                                    accountModel2.restoreSenseableData(accountModel3.getStoreSenseableMap());
                                }
                            }
                        }
                        DatabaseManager.getInstance(this.mIdentifier).getSession().getAccountModelDao().updateInTx(listD);
                        MessageLog.d(this.TAG, new Object[]{" update success：", ":", list.toString()});
                        return true;
                    }
                } else {
                    MessageLog.e(this.TAG, "update error: accountIdList is empty!");
                    return false;
                }
            } catch (Exception e) {
                e.printStackTrace();
                MessageLog.e(this.TAG, new Object[]{"update exception", e.getMessage(), ":", list.toString()});
            }
        }
        return false;
    }
}
