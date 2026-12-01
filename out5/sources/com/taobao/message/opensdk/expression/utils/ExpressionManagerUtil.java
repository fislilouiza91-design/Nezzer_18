package com.taobao.message.opensdk.expression.utils;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.opensdk.expression.ExpressionManager;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionManagerUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String SP_KEY_LOCAL_CONFIG_AVALIABLE = "sp_key_local_config_avaliable";
    public static final String SP_KEY_REMOTE_EXPRESSION_CONFIG = "sp_key_remote_expression_config";

    public static String getCurDate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1086984464") ? (String) iSurgeon.surgeon$dispatch("1086984464", new Object[0]) : new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
    }

    public static ExpressionInfo getExpressionInfoForEmoji(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080765821")) {
            return (ExpressionInfo) iSurgeon.surgeon$dispatch("-2080765821", new Object[]{str});
        }
        List<ExpressionTab> expressionTabs = ExpressionManager.getInstance().getExpressionTabs();
        if (expressionTabs == null || expressionTabs.isEmpty()) {
            return null;
        }
        for (int i = 0; i < expressionTabs.size(); i++) {
            ExpressionTab expressionTab = expressionTabs.get(i);
            if (TextUtils.equals("emoji", expressionTab.getType())) {
                for (int i2 = 0; i2 < expressionTab.getList().size(); i2++) {
                    ExpressionInfo expressionInfo = expressionTab.getList().get(i2);
                    if (expressionInfo.getKey().equals(str)) {
                        return expressionInfo;
                    }
                }
            }
        }
        return null;
    }

    public static ExpressionInfo getExpressionInfoForSticker(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263846918")) {
            return (ExpressionInfo) iSurgeon.surgeon$dispatch("-1263846918", new Object[]{str});
        }
        ExpressionInfo expressionInfo = new ExpressionInfo();
        List<ExpressionTab> expressionTabs = ExpressionManager.getInstance().getExpressionTabs();
        if (expressionTabs != null && !expressionTabs.isEmpty()) {
            for (int i = 0; i < expressionTabs.size(); i++) {
                ExpressionTab expressionTab = expressionTabs.get(i);
                if (!TextUtils.equals("emoji", expressionTab.getType())) {
                    for (int i2 = 0; i2 < expressionTab.getList().size(); i2++) {
                        expressionInfo = expressionTab.getList().get(i2);
                        if (expressionInfo.getKey().equals(str)) {
                            return expressionInfo;
                        }
                    }
                }
            }
        }
        return expressionInfo;
    }

    public static String getRemoteExpressionConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1986666772")) {
            return (String) iSurgeon.surgeon$dispatch("1986666772", new Object[0]);
        }
        if (ConfigManager.getInstance().getKvStoreProvider() != null) {
            return ConfigManager.getInstance().getKvStoreProvider().getStringKV(SP_KEY_REMOTE_EXPRESSION_CONFIG);
        }
        return null;
    }

    public static boolean isCurLocalConfigAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967108692")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1967108692", new Object[0])).booleanValue();
        }
        String stringKV = ConfigManager.getInstance().getKvStoreProvider() != null ? ConfigManager.getInstance().getKvStoreProvider().getStringKV(SP_KEY_LOCAL_CONFIG_AVALIABLE) : null;
        return !TextUtils.isEmpty(stringKV) && TextUtils.equals(getCurDate(), stringKV);
    }

    public static void saveRemoteExpressionConfig(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919819797")) {
            iSurgeon.surgeon$dispatch("919819797", new Object[]{str});
        } else if (ConfigManager.getInstance().getKvStoreProvider() != null) {
            ConfigManager.getInstance().getKvStoreProvider().addStringKV(SP_KEY_REMOTE_EXPRESSION_CONFIG, str);
        }
    }

    public static void saveRequestTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926712381")) {
            iSurgeon.surgeon$dispatch("-1926712381", new Object[0]);
        } else if (ConfigManager.getInstance().getKvStoreProvider() != null) {
            ConfigManager.getInstance().getKvStoreProvider().addStringKV(SP_KEY_LOCAL_CONFIG_AVALIABLE, getCurDate());
        }
    }
}
