package com.taobao.message.msgboxtree.task;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.facebook.m;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.KVStore;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.kit.util.ValueUtil;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class InitNodePageHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String KEY_INIT_NODE_CURSOR = "init_node_page_cursor_%s_%s";
    private static final String KEY_INIT_NODE_NEXTFROMSESSIONLIST = "init_node_page_nextFromSessionList_%s_%s";
    private static boolean isIniting = false;
    private static Object sync = new Object();

    public static long getInitNodeCursor(String str, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-556760239") ? ((Long) iSurgeon.surgeon$dispatch("-556760239", new Object[]{str, code})).longValue() : ValueUtil.getLong(KVStore.getStringKV(getNodeCursorKey(str, code)));
    }

    public static String getInitNodeNextFromSessionList(String str, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1281866104") ? (String) iSurgeon.surgeon$dispatch("1281866104", new Object[]{str, code}) : KVStore.getStringKV(getNodeNextFromSessionListKey(str, code));
    }

    private static String getNodeCursorKey(String str, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160441078") ? (String) iSurgeon.surgeon$dispatch("160441078", new Object[]{str, code}) : m.c("init_node_page_cursor_", str, "_", code.toString());
    }

    private static String getNodeNextFromSessionListKey(String str, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "83609505") ? (String) iSurgeon.surgeon$dispatch("83609505", new Object[]{str, code}) : m.c("init_node_page_nextFromSessionList_", str, "_", code.toString());
    }

    public static void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116129798")) {
            iSurgeon.surgeon$dispatch("1116129798", new Object[0]);
            return;
        }
        synchronized (sync) {
            isIniting = false;
            sync.notifyAll();
        }
    }

    public static void putInitNodeCursor(String str, Code code, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997298834")) {
            iSurgeon.surgeon$dispatch("-1997298834", new Object[]{str, code, Long.valueOf(j)});
        } else {
            KVStore.addStringKV(getNodeCursorKey(str, code), String.valueOf(j));
        }
    }

    public static void putInitNodeNextFromSessionList(String str, Code code, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157493735")) {
            iSurgeon.surgeon$dispatch("-157493735", new Object[]{str, code, str2});
        } else {
            KVStore.addStringKV(getNodeNextFromSessionListKey(str, code), str2);
        }
    }

    public static boolean resetForSessionIdSwitch(String str, List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1488766406")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1488766406", new Object[]{str, list})).booleanValue();
        }
        if (str != null && str.length() != 0 && list != null && !list.contains(null)) {
            try {
                if ((ConfigManager.getInstance().getKvStoreProvider() instanceof SharedPreferencesUtil) && Env.getApplication() != null) {
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(Env.getApplication()).edit();
                    for (Code code : list) {
                        editorEdit.remove(getNodeCursorKey(str, code));
                        editorEdit.remove(getNodeNextFromSessionListKey(str, code));
                    }
                    return editorEdit.commit();
                }
                return false;
            } catch (Exception e) {
                SessionIdDiagnostics.exception("pagination_reset", e, true);
            }
        }
        return false;
    }

    public static final synchronized boolean tryInit(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "482153719")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("482153719", new Object[]{str, Long.valueOf(j)})).booleanValue();
        }
        synchronized (sync) {
            if (isIniting) {
                try {
                    sync.wait(60000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (isIniting) {
                return false;
            }
            isIniting = true;
            return true;
        }
    }
}
