package com.ut.mini.multiprocess.tbadapter;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.process.interaction.annotation.ThreadType;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHybridHelper;
import com.ut.mini.UTPageStatus;
import com.ut.mini.multiprocess.VirtualActivityMgr;
import com.ut.mini.multiprocess.model.VirtualActivity;
import java.util.Map;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTSubProcessMethodExtension implements IUTSubProcessProxy.UTSubProcessMethod {
    private static final String TAG = "UTSubProcessMethodExtension";

    private boolean isMainProcess() {
        return ProcessUtils.isMainProcess();
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void pageAppear(int i, int i2, String str, boolean z, Intent intent) {
        try {
            if (!isMainProcess()) {
                e.m(TAG, new Object[]{"pageAppear shouldn't be invoke in sub process"});
                return;
            }
            e.f(TAG, new Object[]{"pageAppear pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "isDoNotSkipFlag", Boolean.valueOf(z)});
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i, i2);
            virtualActivity.setIntent(intent);
            UTAnalytics.getInstance().getDefaultTracker().pageAppear(virtualActivity, str, z);
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void pageDisAppear(int i, int i2) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"pageDisAppear shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"pageDisAppear pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2)});
                UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(VirtualActivityMgr.getVirtualActivity(i, i2));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.NORMAL)
    public void sendNormal(Map<String, String> map) {
        try {
            if (ProcessUtils.isMainProcess()) {
                UTAnalytics.getInstance().getDefaultTracker().send(map);
            } else {
                e.m(TAG, new Object[]{"send shouldn't be invoke in sub process"});
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void sendUi(Map<String, String> map) {
        try {
            if (ProcessUtils.isMainProcess()) {
                UTAnalytics.getInstance().getDefaultTracker().send(map);
            } else {
                e.m(TAG, new Object[]{"send shouldn't be invoke in sub process"});
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void setH5Url(String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"skipPageBack shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"setH5Url url", str});
                UTHybridHelper.getInstance().setH5Url(str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void setPageStatusCode(int i, int i2, int i3) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"setPageStatusCode shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"setPageStatusCode pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "pageStatusCode", Integer.valueOf(i3)});
                UTAnalytics.getInstance().getDefaultTracker().setPageStatusCode(VirtualActivityMgr.getVirtualActivity(i, i2), i3);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void skipPage(int i, int i2) {
        try {
            if (!isMainProcess()) {
                e.m(TAG, new Object[]{"skipPage shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"skipPage pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2)});
                UTAnalytics.getInstance().getDefaultTracker().skipPage(VirtualActivityMgr.getVirtualActivity(i, i2));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void skipPageBack(int i, int i2) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"skipPageBack shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"skipPageBack pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2)});
                UTAnalytics.getInstance().getDefaultTracker().skipPageBack(VirtualActivityMgr.getVirtualActivity(i, i2));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    public void toUT2Normal(Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"toUT2Normal shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"toUT2Normal dataMap", map});
                UTHybridHelper.getInstance().h5UT2(map, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void toUT2Ui(int i, int i2, Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"toUT2Ui shouldn't be invoke in sub process"});
                return;
            }
            e.f(TAG, new Object[]{"toUT2Ui pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "dataMap", map});
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i, i2);
            if (virtualActivity != null) {
                UTHybridHelper.getInstance().h5UT2(map, virtualActivity);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.NORMAL)
    public void toUTNormal(Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"toUTNoraml shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"toUTNoraml dataMap", map});
                UTHybridHelper.getInstance().h5UT(map, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void toUTUi(int i, int i2, Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"toUTUi shouldn't be invoke in sub process"});
                return;
            }
            e.f(TAG, new Object[]{"toUTUi pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "dataMap", map});
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i, i2);
            if (virtualActivity != null) {
                UTHybridHelper.getInstance().h5UT(map, virtualActivity);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updateNextPageProperties(Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updateNextPageProperties shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"updateNextPageProperties"});
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(map);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updateNextPageUtparam(String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updateNextPageUtparam shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"updateNextPageUtparam pageUtparam", str});
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updateNextPageUtparamCnt(String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updateNextPageUtparamCnt shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"updateNextPageUtparamCnt pageUtparamCnt", str});
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparamCnt(str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageName(int i, int i2, String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updatePageName shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"updatePageName pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "pageName", str});
                UTAnalytics.getInstance().getDefaultTracker().updatePageName(VirtualActivityMgr.getVirtualActivity(i, i2), str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageProperties(int i, int i2, Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updatePageProperties shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"updatePageProperties pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2)});
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(VirtualActivityMgr.getVirtualActivity(i, i2), map);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageStatus(int i, int i2, int i3) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updatePageStatus shouldn't be invoke in sub process"});
                return;
            }
            e.f(TAG, new Object[]{"updatePageStatus pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "pageStatus", Integer.valueOf(i3)});
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i, i2);
            e.f(TAG, new Object[]{"updatePageStatus activity", virtualActivity, "pageStatus", Integer.valueOf(i3)});
            if (i3 == 1) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageStatus(virtualActivity, UTPageStatus.UT_H5_IN_WebView);
            } else {
                UTAnalytics.getInstance().getDefaultTracker().updatePageStatus(virtualActivity, null);
            }
        } catch (Exception e) {
            e.i(TAG, new Object[]{e.toString()});
            e.printStackTrace();
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageUrl(int i, int i2, String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updatePageUrl shouldn't be invoke in sub process"});
                return;
            }
            e.f(TAG, new Object[]{"updatePageUrl pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), ANetBridge.KEY_URL, str});
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i, i2);
            if (TextUtils.isEmpty(str)) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageUrl(virtualActivity, null);
            } else {
                UTAnalytics.getInstance().getDefaultTracker().updatePageUrl(virtualActivity, Uri.parse(str));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageUtparam(int i, int i2, String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                e.m(TAG, new Object[]{"updatePageUtparam shouldn't be invoke in sub process"});
            } else {
                e.f(TAG, new Object[]{"updatePageUtparam pid", Integer.valueOf(i), "pageObjectHashCode", Integer.valueOf(i2), "pageUtparam", str});
                UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(VirtualActivityMgr.getVirtualActivity(i, i2), str);
            }
        } catch (Exception unused) {
        }
    }
}
