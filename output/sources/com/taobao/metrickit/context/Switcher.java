package com.taobao.metrickit.context;

import android.annotation.SuppressLint;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.taobao.windvane.embed.a;
import androidx.annotation.NonNull;
import com.ahe.jscore.sdk.render.common.Constants;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.metrickit.model.SpDomainStorage;
import com.taobao.tao.log.TLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Switcher {
    public static final String CONFIG_BATTERY_REPEAT_INTERVAL = "config_battery_repeat_interval";
    public static final String CONFIG_BG_BATTERY_COLLECT_INTERVAL = "config_bg_battery_collect_interval";
    public static final String CONFIG_BG_CPU_COLLECT_INTERVAL = "config_bg_cpu_collect_interval";
    public static final String CONFIG_CPU_ABNORMAL_STACK_COUNT = "config_cpu_abnormal_stack_count";
    public static final String CONFIG_CPU_ABNORMAL_STACK_INTERVAL = "config_cpu_abnormal_stack_interval";
    public static final String CONFIG_CPU_ABNORMAL_THREAD_COUNT = "config_cpu_abnormal_thread_count";
    public static final String CONFIG_CPU_ABNORMAL_WATCH_INTERVAL = "config_cpu_abnormal_watch_interval";
    public static final String CONFIG_DEFAULT_EVENT = "switch_default_event";
    public static final String CONFIG_FG_BATTERY_COLLECT_INTERVAL = "config_fg_battery_collect_interval";
    public static final String CONFIG_FG_CPU_ABNORMAL_INTERVAL = "config_fg_cpu_abnormal_interval";
    public static final String CONFIG_FG_CPU_COLLECT_INTERVAL = "config_fg_cpu_collect_interval";
    public static final String CONFIG_HONOR_TEMPERATURE_MIN_COLLECT_LEVEL = "config_honor_temperature_min_level_ordinal";
    public static final String CONFIG_MEMORY_REPEAT_INTERVAL = "config_memory_repeat_interval";
    public static final String CONFIG_NATIVE_MEMORY_THRESHOLD = "config_native_memory_threshold";
    public static final String CONFIG_OPERATION_SCROLL_JUDGE_RATE = "config_operation_scroll_judge_rate";
    public static final String CONFIG_SP_AREA = "sp_record_data_area_name";
    private static final Set<String> DEBUG_OPEN_SWITCH_SET;
    private static final Set<String> DEFAULT_OPEN_SWITCH_SET;
    private static final Set<String> GREP_OPEN_SWITCH_SET;
    public static final String SWITCH_ALARM_MANAGER_PROXY_EVENT = "switch_alarm_manager_proxy_event";
    public static final String SWITCH_APP_EXIT_METRIC = "switch_app_exit_metric";
    public static final String SWITCH_APP_TIME_METRIC = "switch_app_time_metric";
    public static final String SWITCH_BATTERY_HARDWARE_STAT_METRIC = "switch_battery_hardware_stat_metric";
    public static final String SWITCH_BG_FG_EVENT = "switch_bg_fg_event";
    public static final String SWITCH_BLOCK_STACK_DETECT_KEYWORDS = "switch_block_stack_detect_keywords";
    public static final String SWITCH_BLOCK_STACK_METRIC = "switch_block_stack_metric";
    public static final String SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT = "switch_bluetooth_adapter_proxy_event";
    public static final String SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT = "switch_bluetooth_le_scanner_proxy_event";
    public static final String SWITCH_CPU_CUMULATIVE_METRIC = "switch_cpu_cumulative_metric";
    public static final String SWITCH_CPU_LOAD_ABNORMAL_METRIC = "switch_cpu_load_abnormal_metric";
    public static final String SWITCH_CPU_LOAD_METRIC = "switch_cpu_load_metric";
    public static final String SWITCH_HONOR_ANR_METRIC = "switch_honor_anr_metric";
    public static final String SWITCH_HONOR_KILLED_EVENT = "switch_honor_killed_event";
    public static final String SWITCH_HONOR_KILLED_METRIC = "switch_honor_killed_metric";
    public static final String SWITCH_HONOR_POWER_THERMAL_EVENT = "switch_honor_power_thermal_event";
    public static final String SWITCH_HONOR_POWER_THERMAL_METRIC = "switch_honor_power_thermal_metric";
    public static final String SWITCH_HONOR_PRESSURE_COUNTER_METRIC = "switch_honor_pressure_counter_metric";
    public static final String SWITCH_HONOR_PRESSURE_EVENT = "switch_honor_pressure_event";
    public static final String SWITCH_HONOR_STABILITY_EVENT = "switch_honor_stability_event";
    public static final String SWITCH_HONOR_TEMPERATURE_RISE_METRIC = "switch_honor_temperature_rise_metric";
    public static final String SWITCH_HONOR_TOMBSTONE_METRIC = "switch_honor_tombstone_metric";
    public static final String SWITCH_LAUNCHER_IDLE_EVENT = "switch_launcher_idle_event";
    public static final String SWITCH_LAUNCHER_STAGE_EVENT = "switch_launcher_stage_event";
    public static final String SWITCH_LAUNCH_INTERACTIVE_EVENT = "switch_launch_interactive_event";
    public static final String SWITCH_LIFECYCLE_EVENT = "switch_lifecycle_event";
    public static final String SWITCH_LOCATION_MANAGER_PROXY_EVENT = "switch_location_manager_proxy_event";
    public static final String SWITCH_MEMORY_METRIC = "switch_memory_metric";
    public static final String SWITCH_OPEN_HONOR = "switch_open_honor";
    public static final String SWITCH_POWER_CONNECT_EVENT = "switch_power_connect_event";
    public static final String SWITCH_POWER_CONSUME_METRIC = "switch_power_consume_metric";
    public static final String SWITCH_POWER_MANAGER_PROXY_EVENT = "switch_power_manager_proxy_event";
    public static final String SWITCH_POWER_SAVE_MODE_EVENT = "switch_power_save_mode_event";
    public static final String SWITCH_POWER_SAVE_MODE_METRIC = "switch_power_save_mode_metric";
    public static final String SWITCH_PROCESSOR_EVENT = "switch_processor_event";
    public static final String SWITCH_REACHABILITY_OBJECT_METRIC = "switch_reachability_object_metric";
    public static final String SWITCH_SCROLL_EVENT = "switch_scroll_event";
    public static final String SWITCH_SENSOR_MANAGER_PROXY_EVENT = "switch_sensor_manager_proxy_event";
    public static final String SWITCH_SYSTEM_LOW_MEMORY_EVENT = "switch_system_low_memory_event";
    public static final String SWITCH_UPLOAD = "switch_upload";
    private static final String TAG = "MetricKit.Switcher";
    private static Application application;
    private static boolean isDebugPkg;
    private static boolean isGrepPkg;
    private static volatile SharedPreferences sharedPreferences;
    private static final String SWITCH_FILE_DIR = "/data/local/tmp/.metrickit/";
    private static final String SWITCH_TOP_LEVEL_NAME = ".metrickit_top_level_switcher";
    static boolean SWITCH_TOP_LEVEL_OPEN = new File(SWITCH_FILE_DIR, SWITCH_TOP_LEVEL_NAME).exists();
    private static final String SWITCH_TOP_LEVEL_ALL_OPEN_NAME = ".metrickit_top_level_open_all_switcher";
    static boolean SWITCH_TOP_LEVEL_ALL_OPEN = new File(SWITCH_FILE_DIR, SWITCH_TOP_LEVEL_ALL_OPEN_NAME).exists();

    static {
        HashSet hashSet = new HashSet();
        GREP_OPEN_SWITCH_SET = hashSet;
        HashSet hashSet2 = new HashSet();
        DEBUG_OPEN_SWITCH_SET = hashSet2;
        HashSet hashSet3 = new HashSet();
        DEFAULT_OPEN_SWITCH_SET = hashSet3;
        hashSet.add(SWITCH_BLOCK_STACK_METRIC);
        hashSet.add(SWITCH_POWER_MANAGER_PROXY_EVENT);
        hashSet.add(SWITCH_SENSOR_MANAGER_PROXY_EVENT);
        hashSet.add(SWITCH_ALARM_MANAGER_PROXY_EVENT);
        hashSet.add(SWITCH_BATTERY_HARDWARE_STAT_METRIC);
        hashSet.add(SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT);
        hashSet.add(SWITCH_LOCATION_MANAGER_PROXY_EVENT);
        hashSet.add(SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT);
        hashSet.add(SWITCH_CPU_LOAD_ABNORMAL_METRIC);
        hashSet2.add(SWITCH_BLOCK_STACK_METRIC);
        hashSet2.add(SWITCH_POWER_MANAGER_PROXY_EVENT);
        hashSet2.add(SWITCH_SENSOR_MANAGER_PROXY_EVENT);
        hashSet2.add(SWITCH_ALARM_MANAGER_PROXY_EVENT);
        hashSet2.add(SWITCH_BATTERY_HARDWARE_STAT_METRIC);
        hashSet2.add(SWITCH_BLUETOOTH_ADAPTER_PROXY_EVENT);
        hashSet2.add(SWITCH_LOCATION_MANAGER_PROXY_EVENT);
        hashSet2.add(SWITCH_BLUETOOTH_LE_SCANNER_PROXY_EVENT);
        hashSet2.add(SWITCH_CPU_LOAD_ABNORMAL_METRIC);
        hashSet3.add(SWITCH_BLOCK_STACK_DETECT_KEYWORDS);
        hashSet3.add(CONFIG_DEFAULT_EVENT);
        hashSet3.add(SWITCH_LAUNCHER_IDLE_EVENT);
        hashSet3.add(SWITCH_SCROLL_EVENT);
        hashSet3.add(SWITCH_SYSTEM_LOW_MEMORY_EVENT);
        hashSet3.add(SWITCH_LAUNCH_INTERACTIVE_EVENT);
        hashSet3.add(SWITCH_PROCESSOR_EVENT);
        hashSet3.add(SWITCH_HONOR_POWER_THERMAL_EVENT);
        hashSet3.add(SWITCH_HONOR_PRESSURE_EVENT);
        hashSet3.add(SWITCH_HONOR_STABILITY_EVENT);
        hashSet3.add(SWITCH_HONOR_KILLED_EVENT);
        hashSet3.add(SWITCH_POWER_CONNECT_EVENT);
        hashSet3.add(SWITCH_POWER_SAVE_MODE_EVENT);
        hashSet3.add(SWITCH_APP_TIME_METRIC);
        hashSet3.add(SWITCH_APP_EXIT_METRIC);
        hashSet3.add(SWITCH_CPU_LOAD_METRIC);
        hashSet3.add(SWITCH_REACHABILITY_OBJECT_METRIC);
        hashSet3.add(SWITCH_POWER_CONSUME_METRIC);
        hashSet3.add(SWITCH_POWER_SAVE_MODE_METRIC);
        hashSet3.add(SWITCH_HONOR_POWER_THERMAL_METRIC);
        hashSet3.add(SWITCH_HONOR_PRESSURE_COUNTER_METRIC);
        hashSet3.add(SWITCH_HONOR_KILLED_METRIC);
        hashSet3.add(SWITCH_HONOR_ANR_METRIC);
        hashSet3.add(SWITCH_HONOR_TEMPERATURE_RISE_METRIC);
    }

    private static void checkApplication() {
        if (application == null) {
            init(ActivityThread.currentActivityThread().getApplication());
        }
    }

    public static void clearWrongDefaultValues(@NonNull Map<String, String> map) {
        try {
            checkApplication();
            SharedPreferences sharedPreferences2 = getSharedPreferences(application);
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            boolean z12 = false;
            for (String str : GREP_OPEN_SWITCH_SET) {
                if (!map.containsKey(str) && sharedPreferences2.contains(str)) {
                    editorEdit.remove(str);
                    z12 = true;
                }
            }
            for (String str2 : DEBUG_OPEN_SWITCH_SET) {
                if (!map.containsKey(str2) && sharedPreferences2.contains(str2)) {
                    editorEdit.remove(str2);
                    z12 = true;
                }
            }
            for (String str3 : DEFAULT_OPEN_SWITCH_SET) {
                if (!map.containsKey(str3) && sharedPreferences2.contains(str3)) {
                    editorEdit.remove(str3);
                    z12 = true;
                }
            }
            if (z12) {
                editorEdit.apply();
            }
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            e12.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    public static String getLocalString(String str, String str2) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        Throwable e12;
        RandomAccessFile randomAccessFile2 = SWITCH_FILE_DIR;
        File file = new File(SWITCH_FILE_DIR, str);
        if (file.exists()) {
            try {
                try {
                    randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        String line = randomAccessFile.readLine();
                        try {
                            randomAccessFile.close();
                            return line;
                        } catch (IOException e13) {
                            e13.printStackTrace();
                            return line;
                        }
                    } catch (IOException e14) {
                        e12 = e14;
                        e12.printStackTrace();
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        return str2;
                    } catch (NumberFormatException e16) {
                        e12 = e16;
                        e12.printStackTrace();
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str2;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (randomAccessFile2 != 0) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    throw th2;
                }
            } catch (IOException e18) {
                e = e18;
                randomAccessFile = null;
                e12 = e;
                e12.printStackTrace();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return str2;
            } catch (NumberFormatException e19) {
                e = e19;
                randomAccessFile = null;
                e12 = e;
                e12.printStackTrace();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return str2;
            } catch (Throwable th4) {
                randomAccessFile2 = 0;
                th2 = th4;
                if (randomAccessFile2 != 0) {
                    randomAccessFile2.close();
                }
                throw th2;
            }
        }
        return str2;
    }

    public static long getLong(String str, long j12) {
        if (SWITCH_TOP_LEVEL_OPEN) {
            try {
                return Long.parseLong(getLocalString(a.c(TrackImpl.PARAM_INTERNAL_SPM_SPLIT, str), String.valueOf(j12)));
            } catch (Exception e12) {
                e12.printStackTrace();
                return j12;
            }
        }
        try {
            checkApplication();
            return getSharedPreferences(application).getLong(str, j12);
        } catch (Exception e13) {
            TLog.loge("MetricKit", TAG, e13);
            return j12;
        }
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        if (sharedPreferences == null) {
            synchronized (SpDomainStorage.class) {
                try {
                    if (sharedPreferences == null) {
                        sharedPreferences = context.getSharedPreferences("MetricKitConfig", 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sharedPreferences;
    }

    public static String getStringOrigin(String str, String str2) {
        try {
            checkApplication();
            return getSharedPreferences(application).getString(str, str2);
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            return str2;
        }
    }

    private static boolean getSwitchDefault(String str) {
        if (isGrepPkg && GREP_OPEN_SWITCH_SET.contains(str)) {
            return true;
        }
        return (isDebugPkg && DEBUG_OPEN_SWITCH_SET.contains(str)) || DEFAULT_OPEN_SWITCH_SET.contains(str);
    }

    public static void init(Application application2) {
        String string;
        application = application2;
        isDebugPkg = (application2.getApplicationInfo().flags & 2) != 0;
        int identifier = application2.getResources().getIdentifier("publish_type", Constants.DefType.DEF_TYPE_STRING, application2.getPackageName());
        if (identifier <= 0) {
            TLog.loge("MetricKit", TAG, "can not find valid publish_type");
            string = "";
        } else {
            string = application2.getString(identifier);
        }
        isGrepPkg = "0".equals(string);
    }

    public static boolean isSwitchOn(@NonNull String str) {
        if (SWITCH_TOP_LEVEL_ALL_OPEN) {
            return true;
        }
        if (SWITCH_TOP_LEVEL_OPEN) {
            return new File(SWITCH_FILE_DIR, a.c(TrackImpl.PARAM_INTERNAL_SPM_SPLIT, str)).exists();
        }
        try {
            checkApplication();
            return getSharedPreferences(application).getBoolean(str, getSwitchDefault(str));
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            return false;
        }
    }

    public static void update(@NonNull Map<String, Boolean> map, @NonNull Map<String, Long> map2) {
        try {
            checkApplication();
            SharedPreferences.Editor editorEdit = getSharedPreferences(application).edit();
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    editorEdit.putBoolean(entry.getKey(), entry.getValue().booleanValue());
                }
            }
            for (Map.Entry<String, Long> entry2 : map2.entrySet()) {
                if (entry2.getValue() != null) {
                    editorEdit.putLong(entry2.getKey(), entry2.getValue().longValue());
                }
            }
            editorEdit.apply();
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            e12.printStackTrace();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static void updateConfig(String str, long j12) {
        try {
            checkApplication();
            getSharedPreferences(application).edit().putLong(str, j12).commit();
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            e12.printStackTrace();
        }
    }

    public static void updateSwitch(String str, boolean z12) {
        try {
            checkApplication();
            getSharedPreferences(application).edit().putBoolean(str, z12).apply();
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            e12.printStackTrace();
        }
    }

    public static void updateSwitches(@NonNull Map<String, Boolean> map) {
        try {
            checkApplication();
            SharedPreferences.Editor editorEdit = getSharedPreferences(application).edit();
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    editorEdit.putBoolean(entry.getKey(), entry.getValue().booleanValue());
                }
            }
            editorEdit.apply();
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            e12.printStackTrace();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static void updateConfig(String str, String str2) {
        try {
            checkApplication();
            getSharedPreferences(application).edit().putString(str, str2).commit();
        } catch (Exception e12) {
            TLog.loge("MetricKit", TAG, e12);
            e12.printStackTrace();
        }
    }
}
