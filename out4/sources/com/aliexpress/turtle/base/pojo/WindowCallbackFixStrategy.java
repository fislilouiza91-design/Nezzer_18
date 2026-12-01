package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import ie.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WindowCallbackFixStrategy extends Switch {
    public FixStrategy fixStrategy;

    public static class FixMethod {
        public String name;
        public String rtype;
        public String rvalue;

        public String getName() {
            return this.name;
        }

        public String getReturnType() {
            return this.rtype;
        }

        public String getReturnValue() {
            return this.rvalue;
        }

        public FixMethod setName(String str) {
            this.name = str;
            return this;
        }

        public FixMethod setReturnType(String str) {
            this.rtype = str;
            return this;
        }

        public FixMethod setReturnValue(String str) {
            this.rvalue = str;
            return this;
        }
    }

    public static class FixStrategy extends Switch {
        public boolean fixAll;
        public List<FixMethod> methodList;

        public FixStrategy addMethod(FixMethod fixMethod) {
            if (fixMethod != null) {
                if (this.methodList == null) {
                    this.methodList = new ArrayList();
                }
                this.methodList.add(fixMethod);
            }
            return this;
        }

        public FixMethod getFixMethod(String str) {
            if (TextUtils.isEmpty(str) || this.methodList == null) {
                return null;
            }
            for (int i = 0; i < this.methodList.size(); i++) {
                FixMethod fixMethod = this.methodList.get(i);
                if (fixMethod != null && str.equals(fixMethod.name)) {
                    return fixMethod;
                }
            }
            return null;
        }

        public boolean isFixAll() {
            return this.fixAll;
        }

        public void setFixAll(boolean z) {
            this.fixAll = z;
        }
    }

    public String toString() {
        try {
            int i = a.a;
            return JSON.toJSONString(this);
        } catch (Throwable unused) {
            return "";
        }
    }
}
