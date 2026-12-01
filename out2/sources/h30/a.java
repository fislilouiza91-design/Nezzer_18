package h30;

import android.app.Activity;
import b30.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.norm.IReopenAdapter;
import com.aliexpress.android.globalhouyi.trigger.CommonConfigRule;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import o30.b;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;

    public static boolean a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777651107")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-777651107", new Object[]{str, str2})).booleanValue();
        }
        IReopenAdapter iReopenAdapterE = x20.a.f().e();
        if (iReopenAdapterE == null) {
            return true;
        }
        List<String> recordablePageBlackList = iReopenAdapterE.getRecordablePageBlackList();
        f.f("LastPageReopenManager.isPassBlackListCheck.recordablePageBlackList=%s.pageUri=%s.", recordablePageBlackList, str);
        if (recordablePageBlackList == null) {
            return true;
        }
        Iterator<String> it = recordablePageBlackList.iterator();
        while (it.hasNext()) {
            try {
                JSONObject object = JSON.parseObject(it.next());
                String string = object.getString("uris");
                String string2 = object.getString("paramContains");
                if (Arrays.asList(string.split(",")).contains(str) && CommonConfigRule.c(null, str2, string2)) {
                    return false;
                }
            } catch (Throwable th) {
                f.b("LastPageReopenManager.isPassBlackListCheck.error.");
                f.h("LastPageReopenManager.isPassBlackListCheck.error.", th);
            }
        }
        return true;
    }

    public static boolean b(String str) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50698550")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-50698550", new Object[]{str})).booleanValue();
        }
        if (a) {
            return false;
        }
        IReopenAdapter iReopenAdapterE = x20.a.f().e();
        if (iReopenAdapterE != null) {
            List<String> reopenLaunchRoadWhiteList = iReopenAdapterE.getReopenLaunchRoadWhiteList();
            f.f("LastPageReopenManager.isPassLaunchRoadWhiteListCheck.reopenLaunchRoadWhiteList=%s.pageUri=%s.", reopenLaunchRoadWhiteList, str);
            if (reopenLaunchRoadWhiteList != null) {
                Iterator<String> it = reopenLaunchRoadWhiteList.iterator();
                while (it.hasNext()) {
                    try {
                        if (Arrays.asList(JSON.parseObject(it.next()).getString("uris").split(",")).contains(str)) {
                            z = true;
                            break;
                        }
                    } catch (Throwable th) {
                        f.b("LastPageReopenManager.isPassLaunchRoadWhiteListCheck.error.");
                        f.h("LastPageReopenManager.isPassLaunchRoadWhiteListCheck.error.", th);
                    }
                }
            }
        }
        if (!z) {
            a = true;
        }
        return z;
    }

    public static void c(Activity activity, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418588347")) {
            iSurgeon.surgeon$dispatch("1418588347", new Object[]{activity, str, str2});
            return;
        }
        try {
            IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
            if (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isReopenPopEnable()) {
                return;
            }
            boolean zB = b(str);
            if (!zB) {
                b.c().a();
            }
            f.f("LastPageReopenManager.recordLastPage.TryToDoRecord.pageUri=%s.passLaunchRoadWhiteListCheck=%s.", str, Boolean.valueOf(zB));
            if (b.c().b() || !zB) {
                boolean zA = a(str, str2);
                f.f("LastPageReopenManager.recordLastPage.passBlackListCheck=%s", Boolean.valueOf(zA));
                if (zA) {
                    f.f("LastPageReopenManager.recordLastPage.DoRecord.pageUri=%s.", str);
                    e.H(activity.getIntent().toUri(1), str, str2, activity.getIntent().getExtras());
                }
            }
        } catch (Throwable th) {
            f.h("LastPageReopenManager.recordLastPage.error.", th);
        }
    }

    public static void d(Activity activity, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1520680490")) {
            iSurgeon.surgeon$dispatch("1520680490", new Object[]{activity, str, str2});
            return;
        }
        try {
            IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
            if (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isReopenPopEnable()) {
                return;
            }
            boolean zB = b(str);
            if (!zB) {
                b.c().a();
            }
            f.f("LastPageReopenManager.updateRecordTime.TryToDoRecord.pageUri=%s.passLaunchRoadWhiteListCheck=%s.", str, Boolean.valueOf(zB));
            if (b.c().b() || !zB) {
                boolean zA = a(str, str2);
                f.f("LastPageReopenManager.updateRecordTime.passBlackListCheck=%s", Boolean.valueOf(zA));
                if (zA) {
                    f.f("LastPageReopenManager.updateRecordTime.DoRecord.pageUri=%s.", str);
                    e.I(activity);
                }
            }
        } catch (Throwable th) {
            f.h("LastPageReopenManager.updateRecordTime.error.", th);
        }
    }
}
