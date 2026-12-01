package s90;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.turtle.Tshell;
import com.aliexpress.turtle.base.pojo.EmasStatStrategy;
import com.aliexpress.turtle.base.pojo.VersionStrategy;
import com.aliexpress.turtle.base.pojo.VersionStrategyInfo;
import com.taobao.monitor.impl.processor.launcher.PageList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        VersionStrategyInfo versionStrategyInfo;
        VersionStrategy versionStrategy;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877003390")) {
            iSurgeon.surgeon$dispatch("-1877003390", new Object[0]);
            return;
        }
        EmasStatStrategy emasStatStrategy = Tshell.getInstance().getEmasStatStrategy();
        if (emasStatStrategy == null) {
            PageList.addWhitePage("com.alibaba.aliexpresshd.home.ui.MainActivity");
            PageList.addWhitePage("com.alibaba.aliexpresshd.home.ui.ESMainActivity");
            PageList.addWhitePage("com.aliexpress.app.FirstActivity");
            PageList.addBlackPage("com.alibaba.aliexpresshd.NotificationDispatcherActivity");
            PageList.addBlackPage("com.alibaba.aliexpresshd.ThirdNotificationClickActivity");
            PageList.addBlackPage("com.aliexpress.module.navigation.HttpDispatcherActivity");
            PageList.addBlackPage("com.aliexpress.module.navigation.DispatcherActivity");
            return;
        }
        if (emasStatStrategy.isEnabled() && (versionStrategyInfo = emasStatStrategy.versionStrategy) != null && versionStrategyInfo.isEnabled() && (versionStrategy = versionStrategyInfo.getVersionStrategy(wa0.b.c())) != null && versionStrategy.isEnabled()) {
            List<String> whitePageList = versionStrategy.getWhitePageList();
            if (whitePageList != null && whitePageList.size() > 0) {
                for (String str : whitePageList) {
                    if (!TextUtils.isEmpty(str)) {
                        PageList.addWhitePage(str);
                    }
                }
            }
            List blackPageList = versionStrategy.getBlackPageList();
            if (blackPageList != null && blackPageList.size() > 0) {
                for (int i = 0; i < blackPageList.size(); i++) {
                    String str2 = (String) blackPageList.get(i);
                    if (!TextUtils.isEmpty(str2)) {
                        PageList.addBlackPage(str2);
                    }
                }
            }
            List calculateBlackPageList = versionStrategy.getCalculateBlackPageList();
            if (calculateBlackPageList == null || calculateBlackPageList.size() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < calculateBlackPageList.size(); i2++) {
                String str3 = (String) calculateBlackPageList.get(i2);
                if (!TextUtils.isEmpty(str3)) {
                    PageList.addCalculateBlackList(str3);
                }
            }
        }
    }
}
