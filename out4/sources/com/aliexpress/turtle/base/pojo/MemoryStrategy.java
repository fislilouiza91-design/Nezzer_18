package com.aliexpress.turtle.base.pojo;

import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class MemoryStrategy implements Serializable {
    private static final String TAG = "MemoryStrategy";
    public AcStrategy acStrategy;
    public BgStrategy bgStrategy;
    public DeviceRate deviceRate;
    public boolean enabled;
    public FgStrategy fgStrategy;
    public MemoryTrimStrategy memoryTrimStrategy;

    public static abstract class AbstractStrategy extends Strategy {
        public DeviceStrategy getDeviceStrategy(List<DeviceStrategy> list, String str) {
            if (list == null || TextUtils.isEmpty(str)) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                DeviceStrategy deviceStrategy = list.get(i);
                if (deviceStrategy != null && str.equals(deviceStrategy.getDevice())) {
                    return deviceStrategy;
                }
            }
            return null;
        }

        public DeviceStrategy getDeviceStrategyImpl(String str, List<DeviceStrategy> list) {
            return getDeviceStrategy(list, str);
        }
    }

    public static final class AcStrategy implements Serializable {
        public Boolean enabled;

        public Boolean getEnabled() {
            return this.enabled;
        }

        public void setEnabled(Boolean bool) {
            this.enabled = bool;
        }
    }

    public static final class BgStrategy extends AbstractStrategy {
        public List<DeviceStrategy> strategy;

        public DeviceStrategy getDeviceStrategy(String str) {
            return getDeviceStrategyImpl(str, this.strategy);
        }
    }

    public static class DeviceRate implements Serializable {
        public HashMap<String, Integer> strategy;

        public String getDeviceRate(int i) {
            String str = "";
            try {
                HashMap<String, Integer> map = this.strategy;
                if (map != null) {
                    ArrayList arrayList = new ArrayList(map.entrySet());
                    Collections.sort(arrayList, new Comparator<Map.Entry<String, Integer>>() { // from class: com.aliexpress.turtle.base.pojo.MemoryStrategy.DeviceRate.1
                        @Override // java.util.Comparator
                        public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                            return entry.getValue().intValue() - entry2.getValue().intValue();
                        }
                    });
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < arrayList.size()) {
                        Map.Entry entry = (Map.Entry) arrayList.get(i2);
                        String str2 = (String) entry.getKey();
                        int iIntValue = ((Integer) entry.getValue()).intValue();
                        if (i >= i3 && i <= iIntValue) {
                            str = str2;
                            break;
                        }
                        i2++;
                        i3 = iIntValue;
                    }
                }
                TextUtils.isEmpty(str);
            } catch (Throwable unused) {
            }
            l.e(MemoryStrategy.TAG, a.c("getDeviceRate deviceRate:", str), new Object[0]);
            return str;
        }
    }

    public static class DeviceStrategy extends Strategy {
        public String device;
        public boolean homeRecycle;
        public boolean imageRecycle;
        public int size;

        public static DeviceStrategy from(boolean z, String str, boolean z2, boolean z3, int i) {
            DeviceStrategy deviceStrategy = new DeviceStrategy();
            deviceStrategy.setEnabled(z);
            deviceStrategy.setDevice(str);
            deviceStrategy.setHomeRecycle(z2);
            deviceStrategy.setImageRecycle(z3);
            deviceStrategy.setSize(i);
            return deviceStrategy;
        }

        public String getDevice() {
            return this.device;
        }

        public int getSize() {
            return this.size;
        }

        public boolean isHomeRecycle() {
            return this.homeRecycle;
        }

        public boolean isImageRecycle() {
            return this.imageRecycle;
        }

        public void setDevice(String str) {
            this.device = str;
        }

        public void setHomeRecycle(boolean z) {
            this.homeRecycle = z;
        }

        public void setImageRecycle(boolean z) {
            this.imageRecycle = z;
        }

        public void setSize(int i) {
            this.size = i;
        }

        public String toString() {
            try {
                int i = ie.a.a;
                return JSON.toJSONString(this);
            } catch (Exception e) {
                l.d(MemoryStrategy.TAG, e, new Object[0]);
                return "";
            }
        }
    }

    public static final class FgStrategy extends AbstractStrategy {
        public List<DeviceStrategy> strategy;

        public DeviceStrategy getDeviceStrategy(String str) {
            return getDeviceStrategyImpl(str, this.strategy);
        }
    }

    public static class MemoryLevelStrategy extends Strategy {
        public static final String TRIM_MEMORY_BACKGROUND = "TRIM_MEMORY_BACKGROUND";
        public static final String TRIM_MEMORY_COMPLETE = "TRIM_MEMORY_COMPLETE";
        public static final String TRIM_MEMORY_MODERATE = "TRIM_MEMORY_MODERATE";
        public static final String TRIM_MEMORY_RUNNING_CRITICAL = "TRIM_MEMORY_RUNNING_CRITICAL";
        public static final String TRIM_MEMORY_RUNNING_LOW = "TRIM_MEMORY_RUNNING_LOW";
        public static final String TRIM_MEMORY_RUNNING_MODERATE = "TRIM_MEMORY_RUNNING_MODERATE";
        public static final String TRIM_MEMORY_UI_HIDDEN = "TRIM_MEMORY_UI_HIDDEN";
        public String level;
        public List<DeviceStrategy> strategy;

        public String getLevel() {
            return this.level;
        }

        public List<DeviceStrategy> getStrategy() {
            return this.strategy;
        }

        public void setLevel(String str) {
            this.level = str;
        }

        public void setStrategy(List<DeviceStrategy> list) {
            this.strategy = list;
        }
    }

    public static final class MemoryTrimStrategy extends AbstractStrategy {
        public List<MemoryLevelStrategy> strategy;

        public DeviceStrategy getDeviceStrategy(MemoryLevelStrategy memoryLevelStrategy, String str) {
            if (memoryLevelStrategy != null) {
                return getDeviceStrategyImpl(str, memoryLevelStrategy.getStrategy());
            }
            return null;
        }

        public MemoryLevelStrategy getMemoryLevelStrategy(String str) {
            List<MemoryLevelStrategy> list;
            if (TextUtils.isEmpty(str) || (list = this.strategy) == null) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                MemoryLevelStrategy memoryLevelStrategy = list.get(i);
                if (memoryLevelStrategy != null && str.equals(memoryLevelStrategy.getLevel())) {
                    return memoryLevelStrategy;
                }
            }
            return null;
        }
    }

    public static class Strategy implements Serializable {
        public boolean enabled;

        public boolean isEnabled() {
            return this.enabled;
        }

        public void setEnabled(boolean z) {
            this.enabled = z;
        }
    }

    public BgStrategy getBgStrategy() {
        return this.bgStrategy;
    }

    public String getDeviceRate(int i) {
        DeviceRate deviceRate = this.deviceRate;
        return deviceRate != null ? deviceRate.getDeviceRate(i) : "";
    }

    public FgStrategy getFgStrategy() {
        return this.fgStrategy;
    }

    public MemoryTrimStrategy getMemoryTrimStrategy() {
        return this.memoryTrimStrategy;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public String toString() {
        try {
            int i = ie.a.a;
            return JSON.toJSONString(this);
        } catch (Exception e) {
            l.d(TAG, e, new Object[0]);
            return "";
        }
    }
}
