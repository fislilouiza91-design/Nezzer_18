package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import com.aliexpress.w.library.widget.CodeInputView;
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
                return list.contains(CodeInputView.MASK_TEXT) || this.methodList.contains(str);
            }
            return false;
        }
    }

    public ActivityItem getActivityItem(String str) {
        List<ActivityItem> list;
        if (TextUtils.isEmpty(str) || (list = this.activityList) == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            ActivityItem activityItem = list.get(i);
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
