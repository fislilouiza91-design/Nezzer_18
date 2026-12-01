package com.taobao.message.profile.datasource.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.listener.OnDataGetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.constant.AccountModelKey;
import com.taobao.message.orm_common.model.AccountModel;
import com.taobao.message.orm_common.model.AccountModelDao;
import com.taobao.message.profile.DataSourceManager;
import com.taobao.message.profile.cache.CacheItem;
import com.taobao.message.profile.cache.IMCacheManager;
import com.taobao.message.profile.datasource.AccountDatasource;
import com.taobao.message.profile.datasource.QueryStrategy;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.profile.datasource.dataobject.AccountQueryDTO;
import com.taobao.message.profile.datasource.dataobject.ChangedRecoder;
import com.taobao.message.profile.local.dao.AccountDaoWrapper;
import com.taobao.message.profile.remote.ProfileRemoteInterface;
import com.taobao.message.profile.utils.AccountUtils;
import com.taobao.message.ripple.udm.condition.AndCondition;
import com.taobao.message.ripple.udm.condition.Condition;
import com.taobao.message.ripple.udm.condition.OperatorCondition;
import com.taobao.message.ripple.udm.condition.OperatorEnum;
import com.taobao.message.ripple.udm.condition.OrCondition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountDatasourceImpl implements AccountDatasource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG = "AccountDatasourceImpl";
    private AccountDaoWrapper accountDaoWrapper;
    private String mIdentifier;

    public AccountDatasourceImpl(String str) {
        this.mIdentifier = str;
        this.accountDaoWrapper = new AccountDaoWrapper(str);
    }

    private List<Account> getAccountFromMemory(List<AccountQueryDTO> list) {
        CacheItem sync;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988177918")) {
            return (List) iSurgeon.surgeon$dispatch("-988177918", new Object[]{this, list});
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(list.size());
        linkedHashSet.addAll(list);
        list.clear();
        list.addAll(linkedHashSet);
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            AccountQueryDTO accountQueryDTO = list.get(size);
            if (!TextUtils.isEmpty(accountQueryDTO.getUserId()) && (sync = IMCacheManager.getInstance().getSync(accountQueryDTO.getUserId())) != null && sync.getValue() != null && (sync.getValue() instanceof Account)) {
                arrayList.add((Account) sync.getValue());
                list.remove(size);
            }
        }
        return arrayList;
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public void addAccountEventListener(EventListener eventListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998180896")) {
            iSurgeon.surgeon$dispatch("-998180896", new Object[]{this, eventListener, callContext});
        }
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public void addAccounts(final List<Account> list, final boolean z, final GetResultListener<List<Account>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49435401")) {
            iSurgeon.surgeon$dispatch("49435401", new Object[]{this, list, Boolean.valueOf(z), getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.profile.datasource.impl.AccountDatasourceImpl.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "402286764")) {
                        iSurgeon2.surgeon$dispatch("402286764", new Object[]{this});
                        return;
                    }
                    if (AccountDatasourceImpl.this.addAccounts(list, z, callContext)) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onSuccess(list, callContext);
                            return;
                        }
                        return;
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onError("-1", "批量新增账户失败", callContext);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public void deleteAll(final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644946286")) {
            iSurgeon.surgeon$dispatch("644946286", new Object[]{this, callContext});
            return;
        }
        MessageLog.d(this.TAG, "delete all start, identifier:" + this.mIdentifier);
        Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.profile.datasource.impl.AccountDatasourceImpl.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void execute() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "108883757")) {
                    iSurgeon2.surgeon$dispatch("108883757", new Object[]{this});
                    return;
                }
                AccountDatasourceImpl.this.accountDaoWrapper.deleteAll(callContext);
                IMCacheManager.getInstance().clear();
                MessageLog.d(AccountDatasourceImpl.this.TAG, "delete all end, identifier:" + AccountDatasourceImpl.this.mIdentifier);
            }
        });
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public void getAccountsWithQueryDTO(final List<AccountQueryDTO> list, final boolean z, @NonNull QueryStrategy queryStrategy, @NonNull final OnDataGetResultListener<List<Account>, Object> onDataGetResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336253009")) {
            iSurgeon.surgeon$dispatch("-1336253009", new Object[]{this, list, Boolean.valueOf(z), queryStrategy, onDataGetResultListener, callContext});
            return;
        }
        if (list == null || list.isEmpty()) {
            onDataGetResultListener.onError("-1", "queryDTOs is empty", callContext);
            return;
        }
        if (callContext != null && !TextUtils.isEmpty(callContext.getIdentifier())) {
            MessageLog.i(this.TAG, "query account by db and net");
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.profile.datasource.impl.AccountDatasourceImpl.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-477922257")) {
                        iSurgeon2.surgeon$dispatch("-477922257", new Object[]{this});
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    List<Account> accountsWithQueryDTOLocal = AccountDatasourceImpl.this.getAccountsWithQueryDTOLocal(list, callContext);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    if (accountsWithQueryDTOLocal != null && !accountsWithQueryDTOLocal.isEmpty()) {
                        for (Account account : accountsWithQueryDTOLocal) {
                            if (account.isValid()) {
                                arrayList2.add(account);
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    AccountQueryDTO accountQueryDTO = (AccountQueryDTO) arrayList.get(size);
                                    if (accountQueryDTO.getUserType() == account.getAccountType() && TextUtils.equals(accountQueryDTO.getUserId(), account.getAccountId())) {
                                        arrayList.remove(size);
                                        break;
                                    }
                                }
                            } else {
                                arrayList3.add(account);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        onDataGetResultListener.onData(arrayList2, new DataInfo(0), callContext);
                    }
                    if (arrayList.isEmpty()) {
                        onDataGetResultListener.onComplete(callContext);
                        return;
                    }
                    ProfileRemoteInterface profileRemoteInterface = (ProfileRemoteInterface) DataSourceManager.getInstance().get(ProfileRemoteInterface.class, callContext.getIdentifier());
                    if (profileRemoteInterface == null) {
                        if (Env.isDebug()) {
                            throw new IllegalStateException("ProfileRemoteInterface not registered");
                        }
                        onDataGetResultListener.onError("-1", "ProfileRemoteInterface not registered", callContext);
                        return;
                    }
                    int size2 = arrayList.size();
                    final AtomicInteger atomicInteger = new AtomicInteger(a.a(size2, 1, 50, 1));
                    MessageLog.d(AccountDatasourceImpl.this.TAG, "query account by net: " + size2);
                    int i = 0;
                    while (size2 > 0) {
                        ArrayList arrayList4 = new ArrayList();
                        if (size2 > 50) {
                            int i2 = i + 50;
                            arrayList4.addAll(arrayList.subList(i, i2));
                            size2 -= 50;
                            i = i2;
                        } else {
                            int i3 = size2 + i;
                            arrayList4.addAll(arrayList.subList(i, i3));
                            i = i3;
                            size2 = 0;
                        }
                        MessageLog.d(AccountDatasourceImpl.this.TAG, "query account by net, range:" + i);
                        profileRemoteInterface.queryAccounts(arrayList4, z, new GetResultListener<List<Account>, Object>() { // from class: com.taobao.message.profile.datasource.impl.AccountDatasourceImpl.4.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            private synchronized void onCompleted(List<Account> list2) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1663697002")) {
                                    iSurgeon3.surgeon$dispatch("-1663697002", new Object[]{this, list2});
                                    return;
                                }
                                if (atomicInteger.decrementAndGet() == 0) {
                                    onDataGetResultListener.onData(list2, new DataInfo(1), callContext);
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    onDataGetResultListener.onComplete(callContext);
                                } else if (atomicInteger.get() > 0 && list2 != null && list2.size() > 0) {
                                    onDataGetResultListener.onData(list2, new DataInfo(1), callContext);
                                }
                            }

                            public void onError(String str, String str2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-586927304")) {
                                    iSurgeon3.surgeon$dispatch("-586927304", new Object[]{this, str, str2, obj});
                                } else {
                                    MessageLog.e(AccountDatasourceImpl.this.TAG, "query account by net error");
                                    onCompleted(null);
                                }
                            }

                            public void onSuccess(List<Account> list2, Object obj) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1036175866")) {
                                    iSurgeon3.surgeon$dispatch("1036175866", new Object[]{this, list2, obj});
                                    return;
                                }
                                String str = AccountDatasourceImpl.this.TAG;
                                StringBuilder sb = new StringBuilder("query account by net success, result:");
                                sb.append(list2 != null ? list2.size() : 0);
                                MessageLog.i(str, sb.toString());
                                if (list2 != null && !list2.isEmpty()) {
                                    AccountDatasourceImpl.this.accountDaoWrapper.replaceBatch(AccountUtils.listParseAccountDoToAccountModel(list2), callContext);
                                }
                                onCompleted(list2);
                            }
                        }, callContext);
                    }
                }
            });
        } else {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("callContext is null or callContext.getIdentifier is null");
            }
            onDataGetResultListener.onError("-1", "callContext is null or callContext.getIdentifier is null", callContext);
        }
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public List<Account> getAccountsWithQueryDTOLocal(List<AccountQueryDTO> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292386768")) {
            return (List) iSurgeon.surgeon$dispatch("292386768", new Object[]{this, list, callContext});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 100) {
            return AccountUtils.listParseAccountModelToAccountDo(this.accountDaoWrapper.queryAll(callContext));
        }
        List<Account> accountFromMemory = getAccountFromMemory(list);
        if (!list.isEmpty()) {
            Condition[] conditionArr = new Condition[list.size()];
            for (int i = 0; i < list.size(); i++) {
                AccountQueryDTO accountQueryDTO = list.get(i);
                AndCondition andCondition = new AndCondition();
                e eVar = AccountModelDao.Properties.AccountType;
                OperatorEnum operatorEnum = OperatorEnum.EQUAL;
                andCondition.addCondition(new OperatorCondition(AccountModelDao.Properties.AccountId, operatorEnum, accountQueryDTO.getUserId()), new OperatorCondition(eVar, operatorEnum, Integer.valueOf(accountQueryDTO.getUserType())));
                conditionArr[i] = andCondition;
            }
            OrCondition orCondition = new OrCondition();
            orCondition.addCondition(conditionArr);
            List<Account> listListParseAccountModelToAccountDo = AccountUtils.listParseAccountModelToAccountDo(this.accountDaoWrapper.queryByCondition(orCondition, -1, callContext));
            if (listListParseAccountModelToAccountDo != null) {
                if (accountFromMemory != null) {
                    listListParseAccountModelToAccountDo.addAll(accountFromMemory);
                }
                return listListParseAccountModelToAccountDo;
            }
        }
        return accountFromMemory;
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public void removeAccountEventListener(EventListener eventListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678264129")) {
            iSurgeon.surgeon$dispatch("-1678264129", new Object[]{this, eventListener, callContext});
        }
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public void updateAccounts(final List<ChangedRecoder> list, final GetResultListener<Boolean, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833202727")) {
            iSurgeon.surgeon$dispatch("1833202727", new Object[]{this, list, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.profile.datasource.impl.AccountDatasourceImpl.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-184519250")) {
                        iSurgeon2.surgeon$dispatch("-184519250", new Object[]{this});
                        return;
                    }
                    if (AccountDatasourceImpl.this.updateAccounts(list, callContext)) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onSuccess(Boolean.TRUE, callContext);
                            return;
                        }
                        return;
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onError("-1", "批量更新账户失败", callContext);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public boolean addAccounts(List<Account> list, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51964986")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("51964986", new Object[]{this, list, Boolean.valueOf(z), callContext})).booleanValue();
        }
        return !z ? this.accountDaoWrapper.addBatch(AccountUtils.listParseAccountDoToAccountModel(list), callContext) : this.accountDaoWrapper.replaceBatch(AccountUtils.listParseAccountDoToAccountModel(list), callContext);
    }

    @Override // com.taobao.message.profile.datasource.AccountDatasource
    public boolean updateAccounts(List<ChangedRecoder> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780418136")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("780418136", new Object[]{this, list, callContext})).booleanValue();
        }
        ArrayList arrayList = new ArrayList();
        for (ChangedRecoder changedRecoder : list) {
            if (changedRecoder != null && !TextUtils.isEmpty(changedRecoder.getEntryId())) {
                HashMap map = new HashMap();
                map.put(AccountModelKey.ACCOUNT_ID, changedRecoder.getEntryId());
                map.put("serverTime", Long.valueOf(changedRecoder.getChangedTime()));
                map.put("modifyTime", Long.valueOf(TimeStamp.getCurrentTimeStamp()));
                map.putAll(changedRecoder.getChangedMap());
                AccountModel accountModel = new AccountModel();
                accountModel.setAccountId(changedRecoder.getEntryId());
                accountModel.setStoreSenseableMap(map);
                arrayList.add(accountModel);
            }
        }
        return this.accountDaoWrapper.update(arrayList, callContext);
    }
}
