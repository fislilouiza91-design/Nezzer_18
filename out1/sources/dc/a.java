package dc;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.IAppReceiver;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements IAppReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Map<String, String> getAllServices() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424229967")) {
            return (Map) iSurgeon.surgeon$dispatch("1424229967", new Object[]{this});
        }
        com.aliexpress.service.utils.l.a("Network.AccsInitializer", "getAllServices", new Object[0]);
        return com.alibaba.aliexpress.gundam.init.a.f7752a;
    }

    public final String getService(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691581102")) {
            return (String) iSurgeon.surgeon$dispatch("-691581102", new Object[]{this, str});
        }
        com.aliexpress.service.utils.l.a("Network.AccsInitializer", android.taobao.windvane.embed.a.c("serviceId:", str), new Object[0]);
        String str2 = (String) com.alibaba.aliexpress.gundam.init.a.f7752a.get(str);
        return !TextUtils.isEmpty(str2) ? str2 : CodeInputView.EMPTY_TEXT;
    }

    public final void onBindApp(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899392289")) {
            iSurgeon.surgeon$dispatch("899392289", new Object[]{this, Integer.valueOf(i10)});
        } else {
            com.aliexpress.service.utils.l.a("Network.AccsInitializer", androidx.appcompat.view.menu.c.a(i10, "onBindApp:"), new Object[0]);
        }
    }

    public final void onBindUser(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743711197")) {
            iSurgeon.surgeon$dispatch("743711197", new Object[]{this, str, Integer.valueOf(i10)});
            return;
        }
        com.aliexpress.service.utils.l.a("Network.AccsInitializer", "onBindUser" + str + " errorCode:" + i10, new Object[0]);
    }

    public final void onData(String str, String str2, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886844085")) {
            iSurgeon.surgeon$dispatch("886844085", new Object[]{this, str, str2, bArr});
        } else {
            com.aliexpress.service.utils.l.a("Network.AccsInitializer", "onData", new Object[0]);
        }
    }

    public final void onSendData(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24889337")) {
            iSurgeon.surgeon$dispatch("-24889337", new Object[]{this, str, Integer.valueOf(i10)});
        } else {
            com.aliexpress.service.utils.l.a("Network.AccsInitializer", "onSendData", new Object[0]);
        }
    }

    public final void onUnbindApp(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631352536")) {
            iSurgeon.surgeon$dispatch("-631352536", new Object[]{this, Integer.valueOf(i10)});
        } else {
            com.aliexpress.service.utils.l.a("Network.AccsInitializer", "onUnbindApp", new Object[0]);
        }
    }

    public final void onUnbindUser(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519386176")) {
            iSurgeon.surgeon$dispatch("519386176", new Object[]{this, Integer.valueOf(i10)});
        } else {
            com.aliexpress.service.utils.l.a("Network.AccsInitializer", "onUnbindUser", new Object[0]);
        }
    }
}
