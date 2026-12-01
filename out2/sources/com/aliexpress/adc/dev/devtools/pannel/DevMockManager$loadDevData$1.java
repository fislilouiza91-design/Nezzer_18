package com.aliexpress.adc.dev.devtools.pannel;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$SettingConfigModel;", "it", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDevMockManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevMockManager.kt\ncom/aliexpress/adc/dev/devtools/pannel/DevMockManager$loadDevData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1#2:230\n1855#3,2:231\n*S KotlinDebug\n*F\n+ 1 DevMockManager.kt\ncom/aliexpress/adc/dev/devtools/pannel/DevMockManager$loadDevData$1\n*L\n51#1:231,2\n*E\n"})
public final class DevMockManager$loadDevData$1 extends Lambda implements l<String, ADCDevFragment.SettingConfigModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final DevMockManager$loadDevData$1 INSTANCE = new DevMockManager$loadDevData$1();

    public DevMockManager$loadDevData$1() {
        super(1);
    }

    @Nullable
    public final ADCDevFragment.SettingConfigModel invoke(@NotNull String str) {
        ADCDevFragment.SettingConfigModel settingConfigModel;
        List<ADCDevFragment.DevItem> settings;
        List<ADCDevFragment.DevItem> settings2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518469101")) {
            return (ADCDevFragment.SettingConfigModel) iSurgeon.surgeon$dispatch("-518469101", new Object[]{this, str});
        }
        i.f(str, "it");
        DevMockManager devMockManager = DevMockManager.a;
        if (devMockManager.d() != null) {
            return devMockManager.d();
        }
        String strA = com.aliexpress.adc.utils.e.a(com.aidc.immortal.a.a, str);
        Object obj = null;
        if (TextUtils.isEmpty(strA)) {
            settingConfigModel = null;
        } else {
            int i = ie.a.a;
            settingConfigModel = (ADCDevFragment.SettingConfigModel) JSON.parseObject(strA, ADCDevFragment.SettingConfigModel.class);
        }
        kq.a aVar = kq.a.a;
        if (settingConfigModel != null && (settings2 = settingConfigModel.getSettings()) != null) {
            for (Object obj2 : settings2) {
                if (i.a(((ADCDevFragment.DevItem) obj2).getKey(), "enable_reboot")) {
                    obj = obj2;
                    break;
                }
            }
            ADCDevFragment.DevItem devItem = (ADCDevFragment.DevItem) obj;
            if (devItem != null) {
                DevMockManager.b = aVar.e(devItem.getKey(), devItem.getValue());
            }
        }
        if (DevMockManager.b && settingConfigModel != null && (settings = settingConfigModel.getSettings()) != null) {
            for (ADCDevFragment.DevItem devItem2 : settings) {
                if (i.a(devItem2.getType(), "switch")) {
                    devItem2.setValue(aVar.e(devItem2.getKey(), devItem2.getValue()));
                }
            }
        }
        if (settingConfigModel != null) {
            settingConfigModel.setEnable(DevMockManager.b);
        }
        devMockManager.f(settingConfigModel);
        return settingConfigModel == null ? new ADCDevFragment.SettingConfigModel() : settingConfigModel;
    }
}
