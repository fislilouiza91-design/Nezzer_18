package com.aliexpress.android.aeflash.reach;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003R\u001a\u0010\u0013\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/aeflash/reach/TRRuleRepo;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Lkotlin/l;", "fetchTRRules", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeflash/reach/TRRule;", "getAllRules", "()Ljava/util/List;", InitSecurityBridge.BLANK_STRING, "scene", "getTRRulesForScene", "(Ljava/lang/String;)Ljava/util/List;", "rules", "addRules", "(Ljava/util/List;)V", "replaceAllRules", "deleteAllRules", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Lcom/aliexpress/android/aeflash/reach/TRRuleRemoteService;", "remoteService", "Lcom/aliexpress/android/aeflash/reach/TRRuleRemoteService;", "getRemoteService", "()Lcom/aliexpress/android/aeflash/reach/TRRuleRemoteService;", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TRRuleRepo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final TRRuleRepo INSTANCE = new TRRuleRepo();

    @NotNull
    private static final String TAG = "TRRuleRepo";

    @NotNull
    private static final TRRuleRemoteService remoteService = new TRRuleRemoteService();

    private TRRuleRepo() {
    }

    public final void addRules(@Nullable List<? extends TRRule> rules) {
        TRDatabase tRDatabase;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355324184")) {
            iSurgeon.surgeon$dispatch("-1355324184", new Object[]{this, rules});
        } else {
            if (rules == null || rules.size() <= 0 || (tRDatabase = TRDatabase.getInstance()) == null) {
                return;
            }
            tRDatabase.trRuleDAO().addItemList(rules);
        }
    }

    public final void deleteAllRules() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103864908")) {
            iSurgeon.surgeon$dispatch("2103864908", new Object[]{this});
            return;
        }
        TRDatabase tRDatabase = TRDatabase.getInstance();
        if (tRDatabase == null) {
            return;
        }
        try {
            tRDatabase.trRuleDAO().deleteAll();
        } catch (Exception e) {
            e.a.a(INSTANCE.getTAG(), "on delete rules", e);
        }
    }

    public final void fetchTRRules() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1313790706")) {
            iSurgeon.surgeon$dispatch("-1313790706", new Object[]{this});
        } else {
            remoteService.fetchRulesFromOrangeAsync();
        }
    }

    @Nullable
    public final List<TRRule> getAllRules() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237845098")) {
            return (List) iSurgeon.surgeon$dispatch("-237845098", new Object[]{this});
        }
        TRDatabase tRDatabase = TRDatabase.getInstance();
        if (tRDatabase == null) {
            return null;
        }
        return tRDatabase.trRuleDAO().getAll();
    }

    @NotNull
    public final TRRuleRemoteService getRemoteService() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2058542954") ? (TRRuleRemoteService) iSurgeon.surgeon$dispatch("2058542954", new Object[]{this}) : remoteService;
    }

    @NotNull
    public final String getTAG() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1195707881") ? (String) iSurgeon.surgeon$dispatch("-1195707881", new Object[]{this}) : TAG;
    }

    @Nullable
    public final List<TRRule> getTRRulesForScene(@Nullable String scene) {
        TRDatabase tRDatabase;
        TRRuleDAO trRuleDAO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132684106")) {
            return (List) iSurgeon.surgeon$dispatch("-1132684106", new Object[]{this, scene});
        }
        if (scene == null || (tRDatabase = TRDatabase.getInstance()) == null || (trRuleDAO = tRDatabase.trRuleDAO()) == null) {
            return null;
        }
        return trRuleDAO.query(System.currentTimeMillis(), scene);
    }

    public final void replaceAllRules(@Nullable List<? extends TRRule> rules) {
        TRDatabase tRDatabase;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81297764")) {
            iSurgeon.surgeon$dispatch("81297764", new Object[]{this, rules});
            return;
        }
        if (rules == null || rules.size() <= 0 || (tRDatabase = TRDatabase.getInstance()) == null) {
            return;
        }
        try {
            tRDatabase.trRuleDAO().deleteAll();
            tRDatabase.trRuleDAO().addItemList(rules);
        } catch (Exception e) {
            e.a.a(INSTANCE.getTAG(), "on replace rules", e);
        }
    }
}
