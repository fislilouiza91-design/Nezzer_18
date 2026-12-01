package com.lazada.msg.ui.component.messageflow.message.ahe;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.f0;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344414838")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-344414838", new Object[0])).booleanValue();
        }
        if (!"true".equals(f0.a().b("im_ahe_enable_pre_download", "true", "im_ahe_download_config", "enable_pre_download")) || !a.d()) {
            return false;
        }
        String strB = f0.a().b("im_ahe_pre_download_duration", "86400000", "im_ahe_download_config", "pre_download_duration");
        kotlin.jvm.internal.i.e(strB, "getInstance().getValue(\n…WNLOAD_DURATION\n        )");
        Long lI = s.i(strB);
        long jLongValue = lI != null ? lI.longValue() : 86400000L;
        if (jLongValue <= 0) {
            SharedPreferencesUtil.addLongSharedPreference("im_ahe_pre_download_last_time", System.currentTimeMillis());
            return true;
        }
        long longSharedPreference = SharedPreferencesUtil.getLongSharedPreference("im_ahe_pre_download_last_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - longSharedPreference <= jLongValue) {
            return false;
        }
        SharedPreferencesUtil.addLongSharedPreference("im_ahe_pre_download_last_time", jCurrentTimeMillis);
        return true;
    }

    @JvmStatic
    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010633585")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2010633585", new Object[0])).booleanValue();
        }
        return kotlin.jvm.internal.i.a(f0.a().b("im_ahe_pre_download_when_orange_change_enable", "true", "im_ahe_download_config", "enable_pre_download_when_orange_change"), "true") && a.d();
    }

    @JvmStatic
    public static final void c(@NotNull Handler handler, @NotNull mn1.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419743713")) {
            iSurgeon.surgeon$dispatch("-419743713", new Object[]{handler, eVar});
            return;
        }
        kotlin.jvm.internal.i.f(handler, "handler");
        if (kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
            Coordinator.doBackGroundSerialTask(new a(handler, eVar));
        } else if (b()) {
            handler.post(eVar);
        }
    }

    @JvmStatic
    @NotNull
    public static final AHETemplateItem e(@NotNull MsgCardTemplateData msgCardTemplateData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045210630")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-1045210630", new Object[]{msgCardTemplateData});
        }
        kotlin.jvm.internal.i.f(msgCardTemplateData, "templateData");
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = msgCardTemplateData.getName();
        aHETemplateItem.version = msgCardTemplateData.getVersion();
        aHETemplateItem.templateUrl = msgCardTemplateData.getUrl();
        return aHETemplateItem;
    }

    @JvmStatic
    @NotNull
    public static final List<AHETemplateItem> f(@NotNull Collection<? extends MsgCardTemplateData> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1405109892")) {
            return (List) iSurgeon.surgeon$dispatch("1405109892", new Object[]{collection});
        }
        kotlin.jvm.internal.i.f(collection, "templateDataList");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends MsgCardTemplateData> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(e(it.next()));
        }
        return arrayList;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600598757")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("600598757", new Object[]{this})).booleanValue();
        }
        Application application = Env.getApplication();
        if (application == null || !com.aliexpress.service.utils.a.n(application)) {
            return false;
        }
        String strB = f0.a().b("im_ahe_pre_download_network_type", "WIFI", "im_ahe_download_config", "pre_download_network_type");
        kotlin.jvm.internal.i.e(strB, "getInstance().getValue(\n…AD_NETWORK_TYPE\n        )");
        String upperCase = strB.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.i.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return !upperCase.equals("WIFI") || com.aliexpress.service.utils.a.s(application);
    }
}
