package xa;

import com.alibaba.aliexpress.android.search.image.similar.ImageSearchHeaderView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.service.ISettingService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f16884a = new c();

    public final void a(@Nullable JSONObject jSONObject, @NotNull ImageSearchHeaderView.AnonymousClass2 anonymousClass2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048702825")) {
            iSurgeon.surgeon$dispatch("-1048702825", new Object[]{this, jSONObject, anonymousClass2});
            return;
        }
        try {
            b bVar = new b(anonymousClass2);
            ISettingService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class);
            if (serviceInstance != null) {
                serviceInstance.showUniversalSafetyFilter(jSONObject, bVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
