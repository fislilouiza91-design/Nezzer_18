package r90;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.webview.h;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.nav.UgcAabNavProcessor;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import com.aliexpress.service.app.BaseApplication;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ArrayList b;

    static {
        ArrayList arrayList = new ArrayList();
        b = arrayList;
        q.e("com.aliexpress.module.ugc.adapter.router.AEWakeActivity", "com.alibaba.ugc.modules.profile.view.UGCProfileActivity", "com.alibaba.ugc.postdetail.view.activity.UGCPostDetailActivity", "com.alibaba.ugc.newpost.view.activity.UGCNewPostActivity", arrayList);
        q.e("com.alibaba.ugc.postdetail.view.activity.UGCWishListActivity", "com.alibaba.ugc.postdetail.view.activity.CollageDetailActivity", "com.aliexpress.ugc.feeds.view.activity.MyFollowingActivity", "com.aliexpress.ugc.feeds.view.activity.NewUserGuideActivity", arrayList);
        q.e("com.aliexpress.ugc.feeds.view.activity.InsBigCardActivity", "com.aliexpress.ugc.feeds.view.activity.FeedActivity", "com.aliexpress.ugc.publish.ui.FlowControlActivity", "com.alibaba.aliexpress.live.view.LiveScrollListActivity", arrayList);
        q.e("com.alibaba.aliexpress.live.landing.ui.LiveLandingActivity", "com.alibaba.aliexpress.live.landing.ui.LiveStoreLivesActivity", "com.alibaba.aliexpress.live.landing.ui.MySubscribeActivity", "com.alibaba.aliexpress.live.landing.ui.BloggerLivesActivity", arrayList);
        arrayList.add("com.aliexpress.ugc.features.follow.FollowListActivity");
        arrayList.add("com.aliexpress.ugc.features.product.view.UGCShoppingGuideProductListActivity");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(UgcAabNavProcessor ugcAabNavProcessor, AEApp aEApp, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288895325")) {
            iSurgeon.surgeon$dispatch("-288895325", new Object[]{ugcAabNavProcessor, aEApp, uri});
        } else {
            i.c(aEApp);
            ugcAabNavProcessor.a(aEApp, (h) null, String.valueOf(uri), uri);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.aliexpress.app.AEApp, java.lang.Object] */
    public final boolean b(@NotNull Intent intent) {
        ComponentName component;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71128942")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("71128942", new Object[]{this, intent})).booleanValue();
        }
        i.f(intent, "intent");
        if (dh0.a.a() && StartupAB.G().i0() && (component = intent.getComponent()) != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-609946176")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("-609946176", new Object[]{this, component, intent})).booleanValue();
            }
            if (b.contains(component.getClassName()) && !UgcAdapterServiceFinder.INSTANCE.isUgcModuleInstalled()) {
                if (BaseApplication.hasOpenActivity()) {
                    System.out.println((Object) "AabActivityInterceptor, hasOpenActivity true, need redirect to H5 page, but do nothing for now");
                    intent.setComponent(null);
                    intent.setData(null);
                    return true;
                }
                ?? r0 = com.aidc.immortal.a.a;
                System.out.println((Object) "AabActivityInterceptor, hasOpenActivity false, open main page");
                intent.setComponent(new ComponentName((Context) r0, "com.alibaba.aliexpresshd.home.ui.MainActivity"));
                Uri data = intent.getData();
                UgcAabNavProcessor ugcAabNavProcessor = new UgcAabNavProcessor();
                i.c((Object) r0);
                if (!ugcAabNavProcessor.g(r0, String.valueOf(data))) {
                    System.out.println((Object) "AabActivityInterceptor, hasOpenActivity false, cannot downgrade to H5 page, just suppress crash");
                    return true;
                }
                System.out.println((Object) "AabActivityInterceptor, hasOpenActivity false, redirect to H5 page");
                new Handler(Looper.getMainLooper()).postDelayed(new ha0.i(ugcAabNavProcessor, r0, data, 1), 1000L);
                return true;
            }
        }
        return false;
    }
}
