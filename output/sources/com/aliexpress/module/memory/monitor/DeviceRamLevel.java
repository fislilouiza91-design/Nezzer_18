package com.aliexpress.module.memory.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.memory.monitor.base.SystemInfo;
import com.taobao.orange.model.NameSpaceDO;
import is0.e;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/module/memory/monitor/DeviceRamLevel;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "LOW", "MEDIUM", NameSpaceDO.LEVEL_HIGH, "HIGH_HIGH", "memory-monitor_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum DeviceRamLevel {
    LOW,
    MEDIUM,
    HIGH,
    HIGH_HIGH;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static final int MEM_HIGH_KB = 8388608;
    private static final int MEM_LOW_KB = 4194304;
    private static final int MEM_MEDIUM_KB = 6291456;

    @Nullable
    private static volatile DeviceRamLevel mRamLevel;

    /* JADX INFO: renamed from: com.aliexpress.module.memory.monitor.DeviceRamLevel$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final DeviceRamLevel a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-529797942")) {
                return (DeviceRamLevel) iSurgeon.surgeon$dispatch("-529797942", new Object[]{this});
            }
            DeviceRamLevel deviceRamLevel = DeviceRamLevel.mRamLevel;
            if (deviceRamLevel == null) {
                SystemInfo systemInfo = SystemInfo.f32326a;
                int iF = systemInfo.d().f();
                if (iF <= 0) {
                    systemInfo.g();
                    iF = systemInfo.d().f();
                }
                if (iF == 0) {
                    deviceRamLevel = DeviceRamLevel.MEDIUM;
                } else if (iF <= 4194304) {
                    deviceRamLevel = DeviceRamLevel.LOW;
                } else if (iF <= DeviceRamLevel.MEM_MEDIUM_KB) {
                    deviceRamLevel = DeviceRamLevel.MEDIUM;
                } else {
                    deviceRamLevel = iF <= DeviceRamLevel.MEM_HIGH_KB ? DeviceRamLevel.HIGH : DeviceRamLevel.HIGH_HIGH;
                }
                DeviceRamLevel.mRamLevel = deviceRamLevel;
                e.f56575a.a("DeviceRamLevel", i.l(deviceRamLevel, "init DeviceRamLevel "), new Object[0]);
            }
            return deviceRamLevel;
        }
    }

    @JvmStatic
    @NotNull
    public static final DeviceRamLevel getLevel() {
        return INSTANCE.a();
    }
}
