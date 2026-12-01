package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InstrumentationStrategy extends Switch {
    public List<ActivityItem> activityList;
    public boolean fixAll;
    public Boolean ignoreSysExcep;

    public static class ActivityItem {
        public List<String> methodList;
        public String name;

        public boolean containMethod(String str) {
            List<String> list = this.methodList;
            if (list != null) {
                return list.contains("*") || this.methodList.contains(str);
            }
            return false;
        }
    }

    public ActivityItem getActivityItem(String str) {
        List<ActivityItem> list;
        if (TextUtils.isEmpty(str) || (list = this.activityList) == null) {
            return null;
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            ActivityItem activityItem = list.get(i12);
            if (str.equals(activityItem.name)) {
                return activityItem;
            }
        }
        return null;
    }

    public boolean isFixAll() {
        return this.fixAll;
    }
}
