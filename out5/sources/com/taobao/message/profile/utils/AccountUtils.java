package com.taobao.message.profile.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.orm_common.model.AccountModel;
import com.taobao.message.profile.cache.CacheItem;
import com.taobao.message.profile.cache.IMCacheManager;
import com.taobao.message.profile.datasource.dataobject.Account;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static List<AccountModel> listParseAccountDoToAccountModel(List<Account> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189081708")) {
            return (List) iSurgeon.surgeon$dispatch("1189081708", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            AccountModel accountDoToAccountModel = parseAccountDoToAccountModel(list.get(size));
            if (accountDoToAccountModel != null) {
                arrayList.add(accountDoToAccountModel);
            }
        }
        return arrayList;
    }

    public static List<Account> listParseAccountModelToAccountDo(List<AccountModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181913054")) {
            return (List) iSurgeon.surgeon$dispatch("181913054", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Account accountModelToAccountDo = parseAccountModelToAccountDo(list.get(size));
            if (accountModelToAccountDo != null) {
                arrayList.add(accountModelToAccountDo);
            }
        }
        return arrayList;
    }

    public static AccountModel parseAccountDoToAccountModel(Account account) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1337341928")) {
            return (AccountModel) iSurgeon.surgeon$dispatch("1337341928", new Object[]{account});
        }
        if (account == null) {
            return null;
        }
        AccountModel accountModel = new AccountModel();
        accountModel.setAccountId(account.getAccountId() == null ? "" : account.getAccountId());
        accountModel.setAccountType(account.getAccountType());
        accountModel.setType(account.getType());
        accountModel.setSubType(account.getSubType());
        accountModel.setData(account.getData() != null ? account.getData() : "");
        accountModel.setExt(account.getExt());
        if (account.getCreateTime() <= 0) {
            accountModel.setCreateTime(TimeStamp.getCurrentTimeStamp());
        } else {
            accountModel.setCreateTime(account.getCreateTime());
        }
        if (account.getModifyTime() <= 0) {
            accountModel.setModifyTime(TimeStamp.getCurrentTimeStamp());
        } else {
            accountModel.setModifyTime(account.getModifyTime());
        }
        accountModel.setServerTime(account.getServerTime());
        IMCacheManager.getInstance().putSync(account.getAccountId(), new CacheItem(account));
        return accountModel;
    }

    public static Account parseAccountModelToAccountDo(AccountModel accountModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024544474")) {
            return (Account) iSurgeon.surgeon$dispatch("-2024544474", new Object[]{accountModel});
        }
        if (accountModel == null) {
            return null;
        }
        Account account = new Account();
        account.setAccountId(accountModel.getAccountId());
        account.setAccountType(accountModel.getAccountType());
        account.setType(accountModel.getType());
        account.setSubType(accountModel.getSubType());
        account.setData(accountModel.getData());
        account.setExt(accountModel.getExt());
        account.setCreateTime(accountModel.getCreateTime());
        account.setModifyTime(accountModel.getModifyTime());
        account.setServerTime(accountModel.getServerTime());
        IMCacheManager.getInstance().putSync(account.getAccountId(), new CacheItem(account));
        return account;
    }

    public static void updateAccountInfo(Account account) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834014669")) {
            iSurgeon.surgeon$dispatch("-1834014669", new Object[]{account});
            return;
        }
        if (account == null) {
            return;
        }
        if (account.getCreateTime() <= 0) {
            account.setCreateTime(TimeStamp.getCurrentTimeStamp());
        }
        if (account.getModifyTime() <= 0) {
            account.setModifyTime(TimeStamp.getCurrentTimeStamp());
        }
    }
}
