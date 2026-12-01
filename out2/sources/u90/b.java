package u90;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.global.arch.navigation.service.INavigationService;
import com.aliexpress.module.account.service.IAccountService;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.nav.Nav;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends Nav.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    public String a(Context context, android.taobao.windvane.webview.h hVar, String str, Nav.b bVar) {
        String strConcat;
        INavigationService serviceInstance;
        Date date;
        long time;
        boolean zG = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114073002")) {
            return (String) iSurgeon.surgeon$dispatch("-1114073002", new Object[]{this, context, hVar, str, bVar});
        }
        if (av0.b.a()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-52027459")) {
                str = (String) iSurgeon2.surgeon$dispatch("-52027459", new Object[]{this, str});
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1354262499")) {
                    time = ((Long) iSurgeon3.surgeon$dispatch("1354262499", new Object[]{this})).longValue();
                } else {
                    String strN = ib0.a.c().n("Floor_Mock_Time", InitSecurityBridge.BLANK_STRING);
                    if (TextUtils.isEmpty(strN)) {
                        time = 0;
                    } else {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("America/Los_Angeles"));
                        try {
                            date = simpleDateFormat.parse(strN);
                        } catch (ParseException e) {
                            e.printStackTrace();
                            date = null;
                        }
                        if (date != null) {
                            time = date.getTime();
                        } else {
                            time = 0;
                        }
                    }
                }
                if (time != 0) {
                    str = android.taobao.windvane.jsbridge.api.d.b(str.indexOf("?") == -1 ? str.concat("?previewTime=") : str.concat("&previewTime="), String.valueOf(time));
                }
            }
            if (str.contains("debug_preview")) {
                String strDecode = Uri.decode(str);
                if (str.contains("gop/myae")) {
                    com.alibaba.droid.ripper.c.getServiceInstance(IAccountService.class).gotoGopDebug(context, strDecode);
                } else {
                    com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).gotoGopDebug(strDecode);
                }
            }
        }
        k.a.a(hVar, str);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "625378043")) {
            strConcat = (String) iSurgeon4.surgeon$dispatch("625378043", new Object[]{this, str});
        } else {
            strConcat = (str == null || !str.startsWith("//")) ? str : "https:".concat(str);
        }
        if (!g.a.a(context, hVar, strConcat, bVar) && ((serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INavigationService.class)) == null || !serviceInstance.dispatch(context, hVar, strConcat, bVar))) {
            if (context instanceof Activity) {
                try {
                    zG = com.aliexpress.module.navigation.c.g((Activity) context, (Fragment) null, hVar, str);
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (((za0.g) za0.k.d(za0.g.class)).v()) {
                        ToastUtil.b(context, 0, "DispatcherCenter.dispatch 发生异常 in DispatchProcessor");
                    }
                }
                if (zG) {
                }
            } else if (av0.b.a()) {
                Toast.makeText(context, "Nav.from()中参数不是Activity，aliexpress, aecmd, ugccmd协议将不可用噢！", 0).show();
            }
            return str;
        }
        return null;
    }

    public final void b(Intent intent, android.taobao.windvane.webview.h hVar) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979553095")) {
            iSurgeon.surgeon$dispatch("1979553095", new Object[]{this, intent, hVar});
            return;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            intent.getDataString();
            List listB = com.aliexpress.service.nav.a.a.b(component.getClassName());
            if (listB == null || listB.get(0) == null || !((com.aliexpress.service.nav.b) listB.get(0)).b()) {
                FeatureLoadingActivity.interceptIntent(com.aidc.immortal.a.a, component, intent);
            } else {
                String className = component.getClassName();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1679703605")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1679703605", new Object[]{this, className})).booleanValue();
                } else if (!TextUtils.isEmpty(className)) {
                    Iterator it = BaseApplication.getActivities().iterator();
                    while (it.hasNext()) {
                        if (className.equals(((Activity) it.next()).getClass().getName())) {
                            zBooleanValue = true;
                            break;
                        }
                    }
                }
                if (zBooleanValue) {
                    intent.addFlags(67108864);
                } else {
                    intent.addFlags(268468224);
                }
            }
        }
        if (intent.hasExtra("is_internal_nav")) {
            return;
        }
        intent.putExtra("is_internal_nav", true);
    }
}
