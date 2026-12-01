package com.taobao.message.platform.init;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdMigrationTracker;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.datasource.SyncSessionDataSource;
import com.taobao.message.ripple.db.LegacyPlainDataCleanup;
import com.taobao.message.sync.ReInitHandler;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.util.KeyGenerator;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class LegacyPlainRecovery {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final LegacyPlainDataCleanup cleanup;
    private final String identifier;
    private final SessionIdMigrationTracker tracker;

    public LegacyPlainRecovery(String str) {
        this(str, null);
    }

    private boolean reject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370843942")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1370843942", new Object[]{this, str})).booleanValue();
        }
        SessionIdMigrationTracker sessionIdMigrationTracker = this.tracker;
        if (sessionIdMigrationTracker != null) {
            sessionIdMigrationTracker.error("LEGACY_PREPARE", str, (Exception) null);
        }
        SessionIdDiagnostics.detail("legacy_plain_prepare", "STOPPED", "本地准备未完成，本次不进入 rebase", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, str});
        return false;
    }

    public int phase() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "726330039") ? ((Integer) iSurgeon.surgeon$dispatch("726330039", new Object[]{this})).intValue() : this.cleanup.phase();
    }

    public boolean prepare() {
        String userId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293134140")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1293134140", new Object[]{this})).booleanValue();
        }
        try {
            int iPhase = this.cleanup.phase();
            try {
                SessionIdDiagnostics.detail("legacy_plain_prepare", "CHECK", "检查本地准备检查点", new Object[]{"phase", Integer.valueOf(iPhase)});
                if (iPhase < 0) {
                    return reject("INVALID_PHASE");
                }
                if (iPhase >= 2) {
                    SessionIdDiagnostics.record("legacy_plain_prepare", "ALREADY_PREPARED");
                    return true;
                }
                if (!this.identifier.equals(ConfigManager.getInstance().getLoginAdapter().getIdentifier())) {
                    return reject("STALE_ACCOUNT");
                }
                SessionIdDiagnostics.record("legacy_plain_components", "CHECK");
                if (Module.getInstance().get(TreeEngine.class, this.identifier) != null) {
                    SessionIdDiagnostics.record("legacy_plain_prepare", "REQUIRES_COLD_START");
                    return false;
                }
                SessionIdDiagnostics.record("legacy_plain_kv", "CHECK");
                if (!(ConfigManager.getInstance().getKvStoreProvider() instanceof SharedPreferencesUtil)) {
                    return reject("UNSUPPORTED_KV_PROVIDER");
                }
                ConfigManager configManager = ConfigManager.getInstance();
                int namespace = configManager.getEnvParamsProvider().getNamespace(this.identifier);
                int accountType = configManager.getLoginAdapter().getAccountType(this.identifier);
                userId = configManager.getLoginAdapter().getUserId(this.identifier);
                try {
                    SessionIdDiagnostics.detail("legacy_plain_account", "CHECK", "检查当前账号信息，仅记录是否存在", new Object[]{"hasAccount", Boolean.valueOf(userId != null && userId.length() > 0)});
                    try {
                        if (userId == null || userId.length() == 0) {
                            return reject("EMPTY_ACCOUNT");
                        }
                        SessionIdDiagnostics.detail("legacy_plain_clean", "START", "准备备份不可重拉内容并清空业务表；已完成阶段由检查点跳过", new Object[]{"tables", "session,message,official_message,official_tab", "phase", Integer.valueOf(iPhase)});
                        if (!this.cleanup.clean(this.tracker)) {
                            return reject("CLEAN_FAILED");
                        }
                        SessionIdDiagnostics.record("legacy_plain_sync_reset", "START");
                        SyncDataSource.getInstance().clearSyncDataSourceModelLocal(namespace, accountType, userId);
                        SyncSessionDataSource.getInstance().saveLocalSessionVersion(namespace, accountType, userId, 0L);
                        SessionIdDiagnostics.detail("legacy_plain_sync_reset", "RETURN", "原同步记录与会话版本重置方法已返回，不额外读库验证", new Object[0]);
                        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
                        editorEdit.putString(KeyGenerator.generate(Integer.valueOf(namespace), Integer.valueOf(accountType), userId), "");
                        editorEdit.putLong(KeyGenerator.generate("session", Integer.valueOf(namespace), Integer.valueOf(accountType), userId), 0L);
                        editorEdit.remove(KeyGenerator.generate("official_init_time", Integer.valueOf(namespace), String.valueOf(accountType), this.identifier));
                        editorEdit.putInt("message_data_init_" + this.identifier, 2);
                        String str = this.identifier;
                        Code code = NodeConstant.IM_NODE_CODE;
                        editorEdit.remove("init_node_page_cursor_" + str + "_" + code.toString());
                        editorEdit.remove("init_node_page_nextFromSessionList_" + this.identifier + "_" + code.toString());
                        SessionIdDiagnostics.record("legacy_plain_preferences", "START");
                        if (!editorEdit.commit()) {
                            return reject("PREFERENCES_COMMIT_FAILED");
                        }
                        SessionIdDiagnostics.record("legacy_plain_preferences", "SUCCESS");
                        SessionIdDiagnostics.detail("legacy_plain_checkpoint", "START", "提交本地准备检查点", new Object[]{"targetPhase", 2});
                        boolean zMark = this.cleanup.mark(2);
                        SessionIdDiagnostics.record("legacy_plain_prepare", zMark ? "SUCCESS" : "ERROR");
                        return zMark;
                    } catch (Exception e) {
                        e = e;
                        SessionIdDiagnostics.exception(userId, e, true);
                        SessionIdMigrationTracker sessionIdMigrationTracker = this.tracker;
                        if (sessionIdMigrationTracker == null) {
                            return false;
                        }
                        sessionIdMigrationTracker.error("LEGACY_PREPARE", "EXCEPTION", e);
                        return false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    userId = "legacy_plain_prepare";
                }
            } catch (Exception e3) {
                e = e3;
                userId = "legacy_plain_prepare";
            }
        } catch (Exception e4) {
            e = e4;
            userId = "legacy_plain_prepare";
        }
    }

    public boolean start(final MessageDataInit.StartupCallback startupCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113255985")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2113255985", new Object[]{this, startupCallback})).booleanValue();
        }
        try {
            SessionIdDiagnostics.detail("legacy_plain_rebase_admission", "CHECK", "首次组件就绪或重试均由此进入原 rebase", new Object[0]);
            if (!startupCallback.isCurrent()) {
                SessionIdDiagnostics.record("legacy_plain_rebase_admission", "STALE_ACCOUNT");
                return false;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean();
            ConfigManager configManager = ConfigManager.getInstance();
            SessionIdDiagnostics.record("legacy_plain_rebase", "START");
            new MessageDataReInitHandler().reInit(configManager.getEnvParamsProvider().getNamespace(this.identifier), configManager.getLoginAdapter().getAccountType(this.identifier), configManager.getLoginAdapter().getUserId(this.identifier), null, new ReInitHandler.Callback() { // from class: com.taobao.message.platform.init.LegacyPlainRecovery.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.sync.ReInitHandler.Callback
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-241643456")) {
                        iSurgeon2.surgeon$dispatch("-241643456", new Object[]{this});
                        return;
                    }
                    SessionIdDiagnostics.detail("legacy_plain_callback", "CHECK", "收到原 rebase 成功回调，检查账号和重复回调", new Object[]{"callback", "SUCCESS", "finished", Boolean.valueOf(atomicBoolean.get())});
                    if (!startupCallback.isCurrent()) {
                        SessionIdDiagnostics.record("legacy_plain_callback", "STALE_ACCOUNT");
                        return;
                    }
                    if (!atomicBoolean.compareAndSet(false, true)) {
                        SessionIdDiagnostics.record("legacy_plain_callback", "DUPLICATE");
                        return;
                    }
                    SessionIdDiagnostics.detail("legacy_plain_checkpoint", "START", "提交兼容完成检查点", new Object[]{"targetPhase", 3});
                    if (!LegacyPlainRecovery.this.cleanup.mark(3)) {
                        SessionIdDiagnostics.record("legacy_plain_checkpoint", "ERROR");
                        startupCallback.onError("LEGACY_CHECKPOINT", "兼容状态保存失败", "");
                    } else {
                        SessionIdDiagnostics.record("legacy_plain_complete", "SUCCESS");
                        SessionIdDiagnostics.detail("legacy_plain_summary", "SUCCESS", "活动表清理、同步重置、原 rebase 成功回调及 DONE 标记已完成；不代表所有后续异步消息均已落库", new Object[]{"targetMode", "PLAIN", "phase", 3});
                        startupCallback.onCompleted();
                    }
                }

                @Override // com.taobao.message.sync.ReInitHandler.Callback
                public void onError(String str, String str2, String str3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-372038655")) {
                        iSurgeon2.surgeon$dispatch("-372038655", new Object[]{this, str, str2, str3});
                        return;
                    }
                    SessionIdDiagnostics.detail("legacy_plain_callback", "CHECK", "收到原 rebase 失败回调，检查账号和重复回调", new Object[]{"callback", "ERROR", "code", str, "finished", Boolean.valueOf(atomicBoolean.get())});
                    if (!startupCallback.isCurrent() || !atomicBoolean.compareAndSet(false, true)) {
                        SessionIdDiagnostics.record("legacy_plain_callback", "STALE_OR_DUPLICATE");
                        return;
                    }
                    SessionIdDiagnostics.record("legacy_plain_rebase", "ERROR");
                    SessionIdDiagnostics.detail("legacy_plain_summary", "ERROR", "原 rebase 返回失败，尚未记录 DONE，后续允许重试", new Object[]{TLogEventConst.PARAM_UPLOAD_STAGE, "REBASE_CALLBACK", "code", str});
                    startupCallback.onError(str, str2, str3);
                }
            });
            SessionIdDiagnostics.detail("legacy_plain_rebase", "RETURN", "原 rebase 调用已返回，最终结果看回调；回调也可能同步发生", new Object[0]);
            return true;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("legacy_plain_rebase", e, true);
            SessionIdMigrationTracker sessionIdMigrationTracker = this.tracker;
            if (sessionIdMigrationTracker != null) {
                sessionIdMigrationTracker.error("LEGACY_REBASE", "EXCEPTION", e);
            }
            return false;
        }
    }

    public LegacyPlainRecovery(String str, SessionIdMigrationTracker sessionIdMigrationTracker) {
        this.identifier = str;
        this.tracker = sessionIdMigrationTracker;
        this.cleanup = new LegacyPlainDataCleanup(str);
    }
}
