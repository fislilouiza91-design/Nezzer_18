package yb0;

import androidx.appcompat.widget.k;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.types.tracking.model.CarrierInfoItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.NetWorkUtil;
import d5.f;
import java.util.HashMap;
import ke.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable AHETemplateItem aHETemplateItem, @Nullable String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571867050")) {
            iSurgeon.surgeon$dispatch("-1571867050", new Object[]{this, str, aHETemplateItem});
            return;
        }
        HashMap mapB = k.b("bizName", str);
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (aHETemplateItem == null || (str2 = aHETemplateItem.name) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        mapB.put("templateName", str2);
        mapB.put("templateVersion", String.valueOf(aHETemplateItem == null ? null : Long.valueOf(aHETemplateItem.version)));
        if (aHETemplateItem != null && (str3 = aHETemplateItem.templateUrl) != null) {
            str4 = str3;
        }
        mapB.put("templateUrl", str4);
        mapB.put("isAsyncRender", "true");
        i.u("DX_Render_Success", mapB);
    }

    public final void b(@Nullable AHETemplateItem aHETemplateItem, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707157537")) {
            iSurgeon.surgeon$dispatch("707157537", new Object[]{this, str, aHETemplateItem});
            return;
        }
        if (aHETemplateItem == null) {
            return;
        }
        if (NetWorkUtil.h(com.aidc.immortal.a.a)) {
            AppMonitor.Alarm.commitFail("AE_DX_Monitor", "AE_DX_Template_Download", aHETemplateItem.name, "2", "DownloadError_Normal");
        } else {
            AppMonitor.Alarm.commitFail("AE_DX_Monitor", "AE_DX_Template_Download", aHETemplateItem.name, "1", "DownloadError_noNetwork");
        }
        HashMap mapB = k.b("bizName", str);
        mapB.put("networkStatus", NetWorkUtil.d());
        String str2 = aHETemplateItem.name;
        String str3 = InitSecurityBridge.BLANK_STRING;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        mapB.put("templateName", str2);
        mapB.put("templateVersion", String.valueOf(aHETemplateItem.version));
        String str4 = aHETemplateItem.templateUrl;
        if (str4 != null) {
            str3 = str4;
        }
        mapB.put("templateUrl", str3);
        i.u("DX_Template_Download_Error", mapB);
    }

    public final void c(@Nullable AHETemplateItem aHETemplateItem, @Nullable String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168217172")) {
            iSurgeon.surgeon$dispatch("-168217172", new Object[]{this, str, aHETemplateItem});
            return;
        }
        AppMonitor.Alarm.commitSuccess("AE_DX_Monitor", "AE_DX_Template_Download", aHETemplateItem == null ? null : aHETemplateItem.name);
        HashMap map = new HashMap();
        map.put("bizName", str);
        map.put("networkStatus", NetWorkUtil.d());
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (aHETemplateItem == null || (str2 = aHETemplateItem.name) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put("templateName", str2);
        map.put("templateVersion", String.valueOf(aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null));
        if (aHETemplateItem != null && (str3 = aHETemplateItem.templateUrl) != null) {
            str4 = str3;
        }
        map.put("templateUrl", str4);
        i.u("DX_Template_Download_Succ", map);
    }

    public final void d(@Nullable AHETemplateItem aHETemplateItem, @Nullable String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1826565589")) {
            iSurgeon.surgeon$dispatch("1826565589", new Object[]{this, str, aHETemplateItem});
            return;
        }
        AppMonitor.Alarm.commitFail("AE_DX_Monitor", "AE_DX_Template_Render", aHETemplateItem == null ? null : aHETemplateItem.name, "3", "RenderError_TemplateMissing");
        HashMap map = new HashMap();
        map.put("bizName", str);
        map.put("errorInfo", "Template_FetchException");
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (aHETemplateItem == null || (str2 = aHETemplateItem.name) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put("templateName", str2);
        map.put("templateVersion", String.valueOf(aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null));
        if (aHETemplateItem != null && (str3 = aHETemplateItem.templateUrl) != null) {
            str4 = str3;
        }
        map.put("templateUrl", str4);
        i.u("DX_Render_Error", map);
    }

    public final void e(@Nullable AHETemplateItem aHETemplateItem, @Nullable String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-572448914")) {
            iSurgeon.surgeon$dispatch("-572448914", new Object[]{this, str, aHETemplateItem});
            return;
        }
        AppMonitor.Alarm.commitFail("AE_DX_Monitor", "AE_DX_Template_Render", aHETemplateItem == null ? null : aHETemplateItem.name, CarrierInfoItem.ACTION_NAV, "RenderError_RenderException");
        HashMap map = new HashMap();
        map.put("bizName", str);
        map.put("errorInfo", "RenderError_RenderException");
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (aHETemplateItem == null || (str2 = aHETemplateItem.name) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put("templateName", str2);
        map.put("templateVersion", String.valueOf(aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null));
        if (aHETemplateItem != null && (str3 = aHETemplateItem.templateUrl) != null) {
            str4 = str3;
        }
        map.put("templateUrl", str4);
        i.u("DX_Render_Error", map);
    }

    public final void f(@Nullable AHETemplateItem aHETemplateItem, @Nullable String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538320314")) {
            iSurgeon.surgeon$dispatch("538320314", new Object[]{this, str, aHETemplateItem});
            return;
        }
        AppMonitor.Alarm.commitSuccess("AE_DX_Monitor", "AE_DX_Template_Render", aHETemplateItem == null ? null : aHETemplateItem.name);
        HashMap map = new HashMap();
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        map.put("bizName", str);
        if (aHETemplateItem == null || (str2 = aHETemplateItem.name) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        map.put("templateName", str2);
        map.put("templateVersion", String.valueOf(aHETemplateItem != null ? Long.valueOf(aHETemplateItem.version) : null));
        if (aHETemplateItem != null && (str3 = aHETemplateItem.templateUrl) != null) {
            str4 = str3;
        }
        map.put("templateUrl", str4);
        map.put("isAsyncRender", "false");
        i.u("DX_Render_Success", map);
    }

    public final void g(@Nullable String str, @Nullable f fVar) {
        String string;
        AHETemplateItem aHETemplateItem;
        String str2;
        AHETemplateItem aHETemplateItem2;
        String str3;
        AHETemplateItem aHETemplateItem3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367345826")) {
            iSurgeon.surgeon$dispatch("1367345826", new Object[]{this, str, fVar});
            return;
        }
        HashMap mapB = k.b("bizName", str);
        String str4 = InitSecurityBridge.BLANK_STRING;
        if (fVar == null || (string = Integer.valueOf(fVar.c).toString()) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        mapB.put("reason", string);
        if (fVar == null || (aHETemplateItem = fVar.a) == null || (str2 = aHETemplateItem.name) == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        mapB.put("templateName", str2);
        Long lValueOf = null;
        if (fVar != null && (aHETemplateItem3 = fVar.a) != null) {
            lValueOf = Long.valueOf(aHETemplateItem3.version);
        }
        mapB.put("templateVersion", String.valueOf(lValueOf));
        if (fVar != null && (aHETemplateItem2 = fVar.a) != null && (str3 = aHETemplateItem2.templateUrl) != null) {
            str4 = str3;
        }
        mapB.put("templateUrl", str4);
        i.u("DX_Template_Update_Listener", mapB);
    }
}
