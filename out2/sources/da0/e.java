package da0;

import android.app.TabActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.hybridengine.l;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.view.AHENativeLinearLayout;
import com.ahe.android.hybridengine.view.AHENativeTextView;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.a0;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.component.ahe.event.AHEAeMtopRequestEventHandler;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.module.imsdk.connection.MtopConnectionImpl;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import gf1.j;
import mtopsdk.common.util.TBSdkLog;
import nt.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "335273368")) {
            iSurgeon.surgeon$dispatch("335273368", new Object[]{this, aEApp});
            return;
        }
        Class.forName(LanguageUtil.class.getName());
        Class.forName(he.c.class.getName());
        Class.forName(bb0.b.class.getName());
        Class.forName(a01.d.class.getName());
        Class.forName(SkyConfigManager.class.getName());
        Class.forName(AHEAeMtopRequestEventHandler.class.getName());
        Class.forName(AHELongSparseArray.class.getName());
        Class.forName(l.class.getName());
        Class.forName(ANCContainerView.class.getName());
        Class.forName(AncSnapshotManager.class.getName());
        Class.forName(g.class.getName());
        Class.forName(ph.e.class.getName());
        Class.forName(OkHttpClient3Factory.class.getName());
        Class.forName(NetworkSpeed.class.getName());
        Class.forName(j.class.getName());
        Class.forName(MultiModelLoaderFactory.class.getName());
        Class.forName(j.class.getName());
        Class.forName(nf1.c.class.getName());
        Class.forName(we.b.class.getName());
        Class.forName(t51.b.class.getName());
        Class.forName(on0.c.class.getName());
        Class.forName(MeasureSet.class.getName());
        Class.forName(AnalyticsMgr.class.getName());
        Class.forName(RemoteImageView.class.getName());
        Class.forName(AppCompatImageView.class.getName());
        Class.forName(ViewPager.class.getName());
        Class.forName(com.alibaba.aliexpress.gundam.init.b.class.getName());
        Class.forName(GdmDnsDispatcher.class.getName());
        Class.forName(TBSdkLog.class.getName());
        Class.forName(mtopsdk.xstate.b.class.getName());
        Class.forName(ConnectionAdapterManager.class.getName());
        Class.forName(MtopConnectionImpl.class.getName());
        Class.forName(com.aliexpress.module.imsdk.connection.a.class.getName());
        Class.forName(AHENativeFrameLayout.class.getName());
        Class.forName(AHENativeLinearLayout.class.getName());
        Class.forName(AHENativeTextView.class.getName());
        Class.forName(TabActivity.class.getName());
        Class.forName(MainActivity.class.getName());
        Class.forName(a0.class.getName());
        Class.forName(com.aliexpress.module.navigation.c.class.getName());
    }
}
