package com.aliexpress.adc.dev.devtools.pannel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$SettingConfigModel;", "it", "Lkotlin/l;", "invoke", "(Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$SettingConfigModel;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDevMockManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevMockManager.kt\ncom/aliexpress/adc/dev/devtools/pannel/DevMockManager$updateByDebug$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1855#2,2:230\n*S KotlinDebug\n*F\n+ 1 DevMockManager.kt\ncom/aliexpress/adc/dev/devtools/pannel/DevMockManager$updateByDebug$1\n*L\n74#1:230,2\n*E\n"})
public final class DevMockManager$updateByDebug$1 extends Lambda implements l<ADCDevFragment.SettingConfigModel, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final DevMockManager$updateByDebug$1 INSTANCE = new DevMockManager$updateByDebug$1();

    public DevMockManager$updateByDebug$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ADCDevFragment.SettingConfigModel) obj);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable ADCDevFragment.SettingConfigModel settingConfigModel) {
        List<ADCDevFragment.DevItem> settings;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-708200867")) {
            iSurgeon.surgeon$dispatch("-708200867", new Object[]{this, settingConfigModel});
            return;
        }
        DevMockManager devMockManager = DevMockManager.a;
        devMockManager.b(null, "enable_reboot", DevMockManager.b);
        if (!DevMockManager.b || settingConfigModel == null || (settings = settingConfigModel.getSettings()) == null) {
            return;
        }
        for (ADCDevFragment.DevItem devItem : settings) {
            devMockManager.b(devItem.getConfig(), devItem.getKey(), devItem.getValue());
        }
    }
}
