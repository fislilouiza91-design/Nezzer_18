package i70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.android.moduleaisku.util.AISkuLocalSyncTrackInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements dt.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ DataSourceCallbackManager a;
    public final /* synthetic */ AISkuLocalSyncTrackInfo b;

    public static final class a implements dt.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AISkuLocalSyncTrackInfo a;

        public a(AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo) {
            this.a = aISkuLocalSyncTrackInfo;
        }

        @Override // dt.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-530852203")) {
                iSurgeon.surgeon$dispatch("-530852203", new Object[]{this});
                return;
            }
            AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo = this.a;
            if (!aISkuLocalSyncTrackInfo.getAvailable() || aISkuLocalSyncTrackInfo.getStartTime() <= 0) {
                return;
            }
            aISkuLocalSyncTrackInfo.recordLocalSyncTime();
            String actionName = aISkuLocalSyncTrackInfo.getActionName();
            long localSyncTime = aISkuLocalSyncTrackInfo.getLocalSyncTime();
            aISkuLocalSyncTrackInfo.setAvailable(false);
            if (actionName == null || localSyncTime <= 0) {
                return;
            }
            k.b("SKU", actionName, localSyncTime, null, InitSecurityBridge.BLANK_STRING, null, 40);
        }
    }

    public h(DataSourceCallbackManager dataSourceCallbackManager, AISkuLocalSyncTrackInfo aISkuLocalSyncTrackInfo) {
        this.a = dataSourceCallbackManager;
        this.b = aISkuLocalSyncTrackInfo;
    }

    @Override // dt.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552409659")) {
            iSurgeon.surgeon$dispatch("-552409659", new Object[]{this});
        } else {
            this.a.f(new a(this.b));
        }
    }
}
