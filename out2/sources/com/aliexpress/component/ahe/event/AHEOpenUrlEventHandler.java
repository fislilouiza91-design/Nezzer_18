package com.aliexpress.component.ahe.event;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEOpenUrlEventHandler.AHE_OPEN_URL)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0013\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/component/ahe/event/AHEOpenUrlEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "loginIfNeed", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEOpenUrlEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_OPEN_URL = 5176777946386787820L;

    public static final class b implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Activity a;
        public final /* synthetic */ String b;

        public b(Activity activity, String str) {
            this.a = activity;
            this.b = str;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1807566718")) {
                iSurgeon.surgeon$dispatch("-1807566718", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1474026411")) {
                iSurgeon.surgeon$dispatch("1474026411", new Object[]{this});
            } else {
                Nav.d(this.a).z(this.b);
            }
        }
    }

    private final boolean loginIfNeed(Context context, String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003056561")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2003056561", new Object[]{this, context, url})).booleanValue();
        }
        try {
            if ((context instanceof Activity) && "YES".equals(Uri.parse(url).getQueryParameter("_login"))) {
                if (j61.a.b().k()) {
                    Nav.d(context).z(url);
                    qb0.b.a.a(url);
                } else {
                    bg0.a.b((Activity) context, new b((Activity) context, url));
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193283499")) {
            iSurgeon.surgeon$dispatch("-193283499", new Object[]{this, event, args, runtimeContext});
            return;
        }
        Context contextA = pb0.a.a(runtimeContext);
        if (args == null || args.length == 0) {
            return;
        }
        Object obj = args[0];
        if (!(obj instanceof String) || contextA == null) {
            return;
        }
        String str = (String) obj;
        if (loginIfNeed(contextA, str)) {
            return;
        }
        Nav.d(contextA).z(str);
    }
}
