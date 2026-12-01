package o5;

import android.content.Context;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.statist.StatisticData;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final String a(String str, NetworkResponse networkResponse, boolean z10) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887892963")) {
            return (String) iSurgeon.surgeon$dispatch("1887892963", new Object[]{this, str, networkResponse, Boolean.valueOf(z10)});
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("url: ");
            sb2.append(str);
        }
        if (networkResponse != null) {
            try {
                sb2.append(" stack: ");
                sb2.append(n4.a.a(networkResponse.getError()));
                sb2.append(" statusCode: ");
                sb2.append(networkResponse.getStatusCode());
                sb2.append(" errorCode: ");
                sb2.append(networkResponse.getNetErrorCode());
                sb2.append(" errorMsg: ");
                String desc = networkResponse.getDesc();
                Object obj2 = CodeInputView.EMPTY_TEXT;
                if (desc == null) {
                    desc = CodeInputView.EMPTY_TEXT;
                }
                sb2.append(desc);
                if (z10) {
                    sb2.append(" loader: ");
                    sb2.append("networkSdk");
                }
                sb2.append(" statisticData: ");
                StatisticData statisticData = networkResponse.getStatisticData();
                if (statisticData != null) {
                    obj2 = statisticData;
                }
                sb2.append(obj2);
                obj = Result.constructor-impl(sb2);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Result.box-impl(obj);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "builder.toString()");
        return string;
    }

    @Nullable
    public final byte[] b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-344362114") ? (byte[]) iSurgeon.surgeon$dispatch("-344362114", new Object[]{this, str}) : c(str, null, null, null);
    }

    @Nullable
    public final byte[] c(@Nullable String str, @Nullable String str2, @Nullable AHETemplateItem aHETemplateItem, @Nullable HashMap<String, String> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350064645")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-350064645", new Object[]{this, str, str2, aHETemplateItem, map});
        }
        try {
            obj = Result.constructor-impl(d(str, str2, aHETemplateItem, map));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = null;
        }
        return (byte[]) obj;
    }

    public final byte[] d(String str, String str2, AHETemplateItem aHETemplateItem, HashMap<String, String> map) {
        Object obj;
        String str3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131692290")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-1131692290", new Object[]{this, str, str2, aHETemplateItem, map});
        }
        if (str == null || str.length() == 0) {
            b5.b.e(kotlin.jvm.internal.i.l("下载链接为空", str));
            e(60025, aHETemplateItem, str2, kotlin.jvm.internal.i.l(str, "下载链接为空"));
            return null;
        }
        Context contextP = AHEngine.p();
        if (contextP == null) {
            return new i("degradeFromNetworkSdk").d(str, str2, aHETemplateItem, map);
        }
        String strB = i.b(str);
        anetwork.channel.entity.j jVar = new anetwork.channel.entity.j(strB);
        jVar.addHeader("f-refer", AHEJSConstants.MODULE_AHE);
        if (m4.a.i() > 0) {
            jVar.f4355j = m4.a.i();
        }
        NetworkResponse networkResponseF = new y3.a(contextP, 1).f(jVar);
        if (networkResponseF == null || networkResponseF.getStatusCode() != 200) {
            if (m4.a.d()) {
                kotlin.jvm.internal.i.e(strB, "u");
                return new i(a(strB, networkResponseF, false)).d(str, str2, aHETemplateItem, map);
            }
            kotlin.jvm.internal.i.e(strB, "u");
            e(60026, aHETemplateItem, str2, a(strB, networkResponseF, true));
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "830730412")) {
            iSurgeon2.surgeon$dispatch("830730412", new Object[]{this, networkResponseF, map});
        } else if (map != null) {
            try {
                StatisticData statisticData = networkResponseF.getStatisticData();
                String str5 = CodeInputView.EMPTY_TEXT;
                if (statisticData == null || (str3 = statisticData.connectionType) == null) {
                    str3 = CodeInputView.EMPTY_TEXT;
                }
                map.put("connType", str3);
                StatisticData statisticData2 = networkResponseF.getStatisticData();
                if (statisticData2 != null && (str4 = statisticData2.host) != null) {
                    str5 = str4;
                }
                map.put("host", str5);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Result.box-impl(obj);
        }
        return networkResponseF.getBytedata();
    }

    public final void e(int i10, AHETemplateItem aHETemplateItem, String str, String str2) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341688366")) {
            iSurgeon.surgeon$dispatch("-341688366", new Object[]{this, Integer.valueOf(i10), str, aHETemplateItem, str2});
            return;
        }
        try {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(str);
            hVar.f5155b = aHETemplateItem;
            ArrayList arrayList = hVar.f5156c;
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", i10);
            aVar.f5163e = str2;
            l lVar = l.a;
            arrayList.add(aVar);
            AHEAppMonitor.h(hVar);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            n4.a.b(th3);
        }
    }
}
