package com.aliexpress.turtle.base.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import ie.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ActivityManagerFixStrategy extends Switch {
    public AmFixStrategy fixStrategy;

    public static class AmFixMethod {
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

        public AmFixMethod setName(String str) {
            this.name = str;
            return this;
        }

        public AmFixMethod setReturnType(String str) {
            this.rtype = str;
            return this;
        }

        public AmFixMethod setReturnValue(String str) {
            this.rvalue = str;
            return this;
        }
    }

    public static class AmFixStrategy extends Switch {
        public boolean fixAll;
        public List<AmFixMethod> methodList;

        public AmFixStrategy addMethod(AmFixMethod amFixMethod) {
            if (amFixMethod != null) {
                if (this.methodList == null) {
                    this.methodList = new ArrayList();
                }
                this.methodList.add(amFixMethod);
            }
            return this;
        }

        public AmFixMethod getFixMethod(String str) {
            if (TextUtils.isEmpty(str) || this.methodList == null) {
                return null;
            }
            for (int i12 = 0; i12 < this.methodList.size(); i12++) {
                AmFixMethod amFixMethod = this.methodList.get(i12);
                if (amFixMethod != null && str.equals(amFixMethod.name)) {
                    return amFixMethod;
                }
            }
            return null;
        }

        public boolean isFixAll() {
            return this.fixAll;
        }

        public void setFixAll(boolean z12) {
            this.fixAll = z12;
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
