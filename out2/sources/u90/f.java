package u90;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitNav;
import com.aliexpress.module.navigation.AEBuildingActivity;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Application a;
    public boolean b;

    public f(Application application) {
        boolean zEquals;
        this.b = false;
        this.a = application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435807881")) {
            zEquals = ((Boolean) iSurgeon.surgeon$dispatch("-435807881", new Object[]{this})).booleanValue();
        } else {
            OrangeConfig.getInstance().registerListener(new String[]{"ru_domain"}, new e(this), true);
            zEquals = "true".equals(OrangeConfig.getInstance().getConfig("ru_domain", "enable_replace_ru_domain", "false"));
        }
        this.b = zEquals;
    }

    public final boolean a(Intent intent, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476706705")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-476706705", new Object[]{this, intent, exc})).booleanValue();
        }
        String dataString = intent.getDataString();
        com.aliexpress.service.utils.l.a(InitNav.TAG, android.taobao.windvane.embed.a.c("onException URL: ", dataString), new Object[0]);
        Application application = this.a;
        if (dataString != null && dataString.contains("aliexpress.ru")) {
            HashMap mapB = androidx.appcompat.widget.k.b(DialogData.ActionBtn.ACTION_URL, dataString);
            mapB.put("error", exc.getMessage());
            ke.i.u("EVENT_NAV_EXCEPTION_RU_URL", mapB);
            if (this.b) {
                try {
                    Uri uri = Uri.parse(dataString);
                    if (uri != null && uri.getHost() != null && uri.getHost().endsWith("aliexpress.ru")) {
                        String strReplace = uri.getHost().replace("aliexpress.ru", "aliexpress.com");
                        if (!TextUtils.isEmpty(strReplace)) {
                            Uri uriBuild = uri.buildUpon().authority(strReplace).build();
                            dataString = uriBuild.toString();
                            Intent intent2 = new Intent("android.intent.action.VIEW", uriBuild);
                            intent2.putExtra(DialogData.ActionBtn.ACTION_URL, dataString);
                            intent2.addFlags(268435456);
                            application.startActivity(intent2);
                            return false;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    mapB.put("tryCatchError", e.getMessage());
                    ke.i.u("EVENT_NAV_EXCEPTION_RU_URL_TRY_CATCH", mapB);
                }
            }
        }
        if (dataString != null && dataString.startsWith("http")) {
            if (TextUtils.isEmpty(dataString) || !dataString.startsWith("https://m.aliexpress.com/app/")) {
                Intent intentA = dh.h.a(com.aidc.immortal.a.a, dataString);
                intentA.setData(Uri.parse(dataString));
                if (intent.getExtras() != null) {
                    intentA.putExtras(intent.getExtras());
                }
                ke.i.r(intentA, (ke.f) null);
                intentA.addFlags(268435456);
                application.startActivity(intentA);
            } else {
                HashMap mapB2 = androidx.appcompat.widget.k.b(DialogData.ActionBtn.ACTION_URL, dataString);
                mapB2.put("error", exc.getMessage());
                ke.i.u("EVENT_NAV_EXCEPTION", mapB2);
                Intent intent3 = new Intent((Context) AEApp.getApp(), (Class<?>) AEBuildingActivity.class);
                intent3.putExtra(DialogData.ActionBtn.ACTION_URL, dataString);
                intent3.addFlags(268435456);
                application.startActivity(intent3);
            }
        }
        return false;
    }
}
