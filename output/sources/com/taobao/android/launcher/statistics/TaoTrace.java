package com.taobao.android.launcher.statistics;

import android.text.TextUtils;
import com.taobao.android.job.core.base.Log;
import com.taobao.android.launcher.common.api.switches.LaunchSwitchProvider;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaoTrace {
    private static final String SWITCH_CUSTOM_POINT = ".report_custom_dag_point";
    private static final String TAG = "TaoTrace";
    static Map<String, Set<Point>> sCustomPoints;

    public static final class Point {
        final String category;
        long endTime;
        final String name;
        long startTime;

        public Point(String str, String str2) {
            this.category = str;
            this.name = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Point.class != obj.getClass()) {
                return false;
            }
            Point point = (Point) obj;
            if (this.category.equals(point.category)) {
                return this.name.equals(point.name);
            }
            return false;
        }

        public int hashCode() {
            return this.name.hashCode() + (this.category.hashCode() * 31);
        }

        public boolean isValid() {
            long j12 = this.startTime;
            if (j12 <= 0) {
                return false;
            }
            long j13 = this.endTime;
            return j13 > 0 && j13 >= j12;
        }
    }

    public static void duration(final String str, final String str2, final long j12, final long j13) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if ((j13 <= 0 || j12 <= j13) && isSwitchOn()) {
            LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.TaoTrace.2
                @Override // java.lang.Runnable
                public void run() {
                    if (TaoTrace.sCustomPoints == null) {
                        TaoTrace.sCustomPoints = new LinkedHashMap();
                    }
                    Set<Point> set = TaoTrace.sCustomPoints.get(str);
                    Point point = new Point(str, str2);
                    point.startTime = j12;
                    point.endTime = j13;
                    if (set != null) {
                        Log.e(TaoTrace.TAG, "add point {%s,%s}'s duration:[%d, %d] result:%b", str, str2, Long.valueOf(j12), Long.valueOf(j13), Boolean.valueOf(set.add(point)));
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(point);
                        Log.e(TaoTrace.TAG, "add point {%s,%s}'s duration:[%d, %d] result:%b", str, str2, Long.valueOf(j12), Long.valueOf(j13), Boolean.TRUE);
                        TaoTrace.sCustomPoints.put(str, hashSet);
                    }
                }
            });
        }
    }

    public static void end(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (isSwitchOn()) {
            LazyExecutor.Startup.EXECUTOR.submit(new Runnable() { // from class: com.taobao.android.launcher.statistics.TaoTrace.1
                @Override // java.lang.Runnable
                public void run() {
                    Set<Point> set;
                    Map<String, Set<Point>> map = TaoTrace.sCustomPoints;
                    if (map == null || (set = map.get(str)) == null) {
                        return;
                    }
                    Point point = new Point(str, str2);
                    for (Point point2 : set) {
                        if (point.equals(point2)) {
                            point2.endTime = jCurrentTimeMillis;
                            Log.e(TaoTrace.TAG, "update point {%s,%s}'s duration:[%d, %d] result:%b", str, str2, Long.valueOf(point2.startTime), Long.valueOf(jCurrentTimeMillis), Boolean.TRUE);
                            return;
                        }
                    }
                }
            });
        }
    }

    public static boolean isSwitchOn() {
        return LaunchSwitchProvider.getInstance().getLaunchSwitch().isSwitchOn(SWITCH_CUSTOM_POINT);
    }

    public static void start(String str, String str2) {
        duration(str, str2, System.currentTimeMillis(), 0L);
    }
}
