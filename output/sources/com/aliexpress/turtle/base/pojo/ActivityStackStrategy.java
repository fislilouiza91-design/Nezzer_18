package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import ie.a;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ActivityStackStrategy extends Switch {
    public ActivityStack acStrategy;

    public static class ActivityItem {
        public String name;
        public int size;
        public String url;

        public String getName() {
            return this.name;
        }

        public int getSize() {
            return this.size;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public static class ActivityStack extends Switch {
        public List<ActivityItem> acList;
        public int size;

        public ActivityItem getActivityItem(String str) {
            if (TextUtils.isEmpty(str) || this.acList == null) {
                return null;
            }
            for (int i12 = 0; i12 < this.acList.size(); i12++) {
                ActivityItem activityItem = this.acList.get(i12);
                if (activityItem != null && str.equals(activityItem.name) && TextUtils.isEmpty(activityItem.url)) {
                    return activityItem;
                }
            }
            return null;
        }

        public ActivityItem getActivityItemWithUrl(String str) {
            if (TextUtils.isEmpty(str) || this.acList == null) {
                return null;
            }
            for (int i12 = 0; i12 < this.acList.size(); i12++) {
                ActivityItem activityItem = this.acList.get(i12);
                if (activityItem != null && str.equals(activityItem.url)) {
                    return activityItem;
                }
            }
            return null;
        }

        public int getSize() {
            return this.size;
        }
    }

    public String toString() {
        try {
            int i12 = a.f55925a;
            return JSON.toJSONString(this);
        } catch (Throwable unused) {
            return "";
        }
    }
}
