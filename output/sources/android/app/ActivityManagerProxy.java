package android.app;

import android.os.Build;
import android.os.SystemClock;
import android.os.TransactionTooLargeException;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.alibaba.fastjson.JSON;
import com.aliexpress.turtle.base.pojo.ActivityManagerFixStrategy;
import com.google.android.play.core.splitinstall.internal.i0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import q71.f;
import q71.i;
import z51.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ActivityManagerProxy implements InvocationHandler {
    private static final String TAG = "ActivityManagerProxy";
    private static final String method_activityStopped = "activityStopped";
    private static final String method_isTopOfTask = "isTopOfTask";
    private static final String method_reportSizeConfigurations = "reportSizeConfigurations";
    private final Object real;
    private boolean debug = false;
    private boolean DEBUG_PROXY = false;

    public ActivityManagerProxy(Object obj) {
        this.real = obj;
    }

    private Object getActivityThreadMethod() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    private ArrayMap getArrayMap() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            cls.getDeclaredMethod("currentActivityThread", new Class[0]).setAccessible(true);
            Object activityThreadMethod = getActivityThreadMethod();
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(activityThreadMethod);
            if (obj instanceof ArrayMap) {
                return (ArrayMap) obj;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void removeToken(Object obj) {
        try {
            ArrayMap arrayMap = getArrayMap();
            if (arrayMap != null) {
                arrayMap.remove(obj);
            }
            if (this.debug) {
                Objects.toString(arrayMap);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void setActivityFinished(Object obj) {
        try {
            ArrayMap arrayMap = getArrayMap();
            Object obj2 = arrayMap != null ? arrayMap.get(obj) : null;
            if (obj2 != null) {
                Field declaredField = Class.forName("android.app.ActivityThread$ActivityClientRecord").getDeclaredField("activity");
                declaredField.setAccessible(true);
                Object obj3 = declaredField.get(obj2);
                if (obj3 instanceof Activity) {
                    Field declaredField2 = Activity.class.getDeclaredField("mFinished");
                    declaredField2.setAccessible(true);
                    declaredField2.setBoolean((Activity) obj3, true);
                }
            }
            if (this.debug) {
                Objects.toString(arrayMap);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0164 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0178 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0181 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0187 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0191 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0197  */
    /* JADX WARN: Code duplicated, block: B:113:0x0199 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x019f A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01bb A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01c1 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01cb A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01dd A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01ed A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0200 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0212 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0236 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0243 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0249 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0253 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0259  */
    /* JADX WARN: Code duplicated, block: B:170:0x025b A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0261 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x026b A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x027d A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0283 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x028d A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x029f A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x02a5 A[Catch: all -> 0x023a, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x02af A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x02c2 A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #16 {all -> 0x023a, blocks: (B:149:0x0208, B:151:0x0212, B:153:0x0216, B:155:0x021c, B:157:0x0222, B:159:0x0236, B:161:0x023d, B:163:0x0243, B:165:0x0249, B:167:0x0253, B:170:0x025b, B:172:0x0261, B:174:0x026b, B:176:0x0271, B:179:0x0277, B:181:0x027d, B:183:0x0283, B:185:0x028d, B:187:0x0293, B:190:0x0299, B:192:0x029f, B:194:0x02a5, B:196:0x02af, B:198:0x02b5, B:201:0x02bc, B:203:0x02c2), top: B:247:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:211:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:217:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0121 A[Catch: Exception -> 0x013e, all -> 0x0208, TRY_LEAVE, TryCatch #10 {Exception -> 0x013e, blocks: (B:80:0x011d, B:82:0x0121), top: B:236:0x011d, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0146 A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x015c  */
    /* JADX WARN: Code duplicated, block: B:99:0x015e A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:77:0x0114, B:80:0x011d, B:82:0x0121, B:88:0x0142, B:90:0x0146, B:92:0x014c, B:94:0x0150, B:96:0x0156, B:99:0x015e, B:101:0x0164, B:103:0x0178, B:104:0x017b, B:106:0x0181, B:108:0x0187, B:110:0x0191, B:113:0x0199, B:115:0x019f, B:117:0x01a9, B:119:0x01af, B:122:0x01b5, B:124:0x01bb, B:126:0x01c1, B:128:0x01cb, B:130:0x01d1, B:133:0x01d7, B:135:0x01dd, B:137:0x01e3, B:139:0x01ed, B:141:0x01f3, B:144:0x01fa, B:146:0x0200, B:87:0x013f), top: B:223:0x0114, inners: #10 }] */
    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Method method2;
        Class cls;
        Class cls2;
        Class cls3;
        ActivityManagerFixStrategy activityManagerFixStrategyA;
        ActivityManagerFixStrategy.AmFixStrategy amFixStrategy;
        ActivityManagerFixStrategy.AmFixMethod fixMethod;
        String returnType;
        String returnValue;
        Class<?> returnType2;
        String name;
        long j12;
        int i12;
        boolean z12;
        f fVarF;
        ActivityManagerFixStrategy activityManagerFixStrategy;
        String strB;
        ActivityManagerFixStrategy.AmFixStrategy amFixStrategy2;
        ActivityManagerFixStrategy.AmFixMethod fixMethod2;
        String returnType3;
        String returnValue2;
        Class<?> returnType4;
        String name2;
        long j13;
        int i13;
        boolean z13;
        String name3 = method.getName();
        try {
            if (this.DEBUG_PROXY && a.a() != 4) {
                method.toString();
                SystemClock.uptimeMillis();
            }
            method2 = method;
            try {
                Object objInvoke = method2.invoke(this.real, objArr);
                if (!this.DEBUG_PROXY || a.a() == 4) {
                    return objInvoke;
                }
                SystemClock.uptimeMillis();
                method2.toString();
                Objects.toString(objInvoke);
                return objInvoke;
            } catch (Throwable th2) {
                th = th2;
                InvocationTargetException invocationTargetException = th;
                try {
                    try {
                        if (Build.VERSION.SDK_INT <= 28) {
                            try {
                                cls = Long.class;
                                if (invocationTargetException instanceof InvocationTargetException) {
                                    try {
                                        cls2 = Integer.class;
                                        try {
                                            Throwable targetException = invocationTargetException.getTargetException();
                                            cls3 = Boolean.class;
                                            if (targetException instanceof IllegalArgumentException) {
                                                String message = targetException.getMessage();
                                                if (name3.equals(method_reportSizeConfigurations) && !TextUtils.isEmpty(message) && message.contains("reportSizeConfigurations: ActivityRecord not found for")) {
                                                    removeToken(objArr[0]);
                                                    return null;
                                                }
                                                if (name3.equals(method_isTopOfTask)) {
                                                    setActivityFinished(objArr[0]);
                                                    return Boolean.FALSE;
                                                }
                                            } else if ((targetException instanceof TransactionTooLargeException) && name3.equals(method_activityStopped)) {
                                                return null;
                                            }
                                        } catch (Throwable unused) {
                                            cls3 = Boolean.class;
                                            fVarF = f.f();
                                            activityManagerFixStrategy = fVarF.f66302f;
                                            if (activityManagerFixStrategy == null) {
                                                try {
                                                    if (!i0.f46278f) {
                                                        strB = i.a().b("activitymanager_fix_strategy");
                                                        if (!TextUtils.isEmpty(strB)) {
                                                            try {
                                                                int i14 = ie.a.f55925a;
                                                                fVarF.f66302f = (ActivityManagerFixStrategy) JSON.parseObject(strB, ActivityManagerFixStrategy.class);
                                                            } catch (Throwable unused2) {
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e12) {
                                                    e12.printStackTrace();
                                                }
                                                activityManagerFixStrategy = fVarF.f66302f;
                                            }
                                            if (activityManagerFixStrategy != null) {
                                                if (amFixStrategy2.isFixAll()) {
                                                    return null;
                                                }
                                                fixMethod2 = amFixStrategy2.getFixMethod(name3);
                                                if (fixMethod2 != null) {
                                                    returnType3 = fixMethod2.getReturnType();
                                                    returnValue2 = fixMethod2.getReturnValue();
                                                    returnType4 = method2.getReturnType();
                                                    name2 = returnType4.getName();
                                                    if (this.debug) {
                                                        returnType4.toString();
                                                    }
                                                    if (!TextUtils.isEmpty(returnType3)) {
                                                        if (returnType3.equalsIgnoreCase("void")) {
                                                            if (name2.equalsIgnoreCase(Void.class.getName())) {
                                                                return null;
                                                            }
                                                            if (name2.equalsIgnoreCase("void")) {
                                                                return null;
                                                            }
                                                        } else {
                                                            if (returnType3.equalsIgnoreCase("boolean")) {
                                                                if (!name2.equalsIgnoreCase(cls3.getName())) {
                                                                }
                                                                try {
                                                                    z13 = Boolean.parseBoolean(returnValue2);
                                                                } catch (Exception unused3) {
                                                                    z13 = false;
                                                                }
                                                                return new Boolean(z13);
                                                            }
                                                            if (returnType3.equalsIgnoreCase("int")) {
                                                                if (!name2.equalsIgnoreCase(cls2.getName())) {
                                                                }
                                                                try {
                                                                    i13 = Integer.parseInt(returnValue2);
                                                                } catch (Exception unused4) {
                                                                    i13 = 0;
                                                                }
                                                                return new Integer(i13);
                                                            }
                                                            if (returnType3.equalsIgnoreCase("long")) {
                                                                if (!name2.equalsIgnoreCase(cls.getName())) {
                                                                }
                                                                try {
                                                                    j13 = Long.parseLong(returnValue2);
                                                                } catch (Exception unused5) {
                                                                    j13 = 0;
                                                                }
                                                                return new Long(j13);
                                                            }
                                                            if (returnType3.equalsIgnoreCase("any")) {
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            activityManagerFixStrategyA = r71.a.a();
                                            if (activityManagerFixStrategyA.isEnabled()) {
                                                returnType = fixMethod.getReturnType();
                                                returnValue = fixMethod.getReturnValue();
                                                returnType2 = method2.getReturnType();
                                                name = returnType2.getName();
                                                if (this.debug) {
                                                    returnType2.toString();
                                                }
                                                if (!TextUtils.isEmpty(returnType)) {
                                                    if (returnType.equalsIgnoreCase("void")) {
                                                        if (name.equalsIgnoreCase(Void.class.getName())) {
                                                            return null;
                                                        }
                                                        if (name.equalsIgnoreCase("void")) {
                                                            return null;
                                                        }
                                                    } else {
                                                        if (returnType.equalsIgnoreCase("boolean")) {
                                                            if (!name.equalsIgnoreCase(cls3.getName())) {
                                                            }
                                                            try {
                                                                z12 = Boolean.parseBoolean(returnValue);
                                                            } catch (Exception unused6) {
                                                                z12 = false;
                                                            }
                                                            return new Boolean(z12);
                                                        }
                                                        if (returnType.equalsIgnoreCase("int")) {
                                                            if (!name.equalsIgnoreCase(cls2.getName())) {
                                                            }
                                                            try {
                                                                i12 = Integer.parseInt(returnValue);
                                                            } catch (Exception unused7) {
                                                                i12 = 0;
                                                            }
                                                            return new Integer(i12);
                                                        }
                                                        if (returnType.equalsIgnoreCase("long")) {
                                                            if (!name.equalsIgnoreCase(cls.getName())) {
                                                            }
                                                            try {
                                                                j12 = Long.parseLong(returnValue);
                                                            } catch (Exception unused8) {
                                                                j12 = 0;
                                                            }
                                                            return new Long(j12);
                                                        }
                                                        if (returnType.equalsIgnoreCase("any")) {
                                                            return null;
                                                        }
                                                    }
                                                }
                                            }
                                            if (invocationTargetException instanceof InvocationTargetException) {
                                                throw invocationTargetException.getTargetException();
                                            }
                                            throw invocationTargetException;
                                        }
                                    } catch (Throwable unused9) {
                                        cls2 = Integer.class;
                                        cls3 = Boolean.class;
                                        fVarF = f.f();
                                        activityManagerFixStrategy = fVarF.f66302f;
                                        if (activityManagerFixStrategy == null) {
                                            if (!i0.f46278f) {
                                                strB = i.a().b("activitymanager_fix_strategy");
                                                if (!TextUtils.isEmpty(strB)) {
                                                    int i15 = ie.a.f55925a;
                                                    fVarF.f66302f = (ActivityManagerFixStrategy) JSON.parseObject(strB, ActivityManagerFixStrategy.class);
                                                }
                                            }
                                            activityManagerFixStrategy = fVarF.f66302f;
                                        }
                                        if (activityManagerFixStrategy != null) {
                                            if (amFixStrategy2.isFixAll()) {
                                                return null;
                                            }
                                            fixMethod2 = amFixStrategy2.getFixMethod(name3);
                                            if (fixMethod2 != null) {
                                                returnType3 = fixMethod2.getReturnType();
                                                returnValue2 = fixMethod2.getReturnValue();
                                                returnType4 = method2.getReturnType();
                                                name2 = returnType4.getName();
                                                if (this.debug) {
                                                    returnType4.toString();
                                                }
                                                if (!TextUtils.isEmpty(returnType3)) {
                                                    if (returnType3.equalsIgnoreCase("void")) {
                                                        if (name2.equalsIgnoreCase(Void.class.getName())) {
                                                            return null;
                                                        }
                                                        if (name2.equalsIgnoreCase("void")) {
                                                            return null;
                                                        }
                                                    } else {
                                                        if (returnType3.equalsIgnoreCase("boolean")) {
                                                            if (!name2.equalsIgnoreCase(cls3.getName())) {
                                                            }
                                                            z13 = Boolean.parseBoolean(returnValue2);
                                                            return new Boolean(z13);
                                                        }
                                                        if (returnType3.equalsIgnoreCase("int")) {
                                                            if (!name2.equalsIgnoreCase(cls2.getName())) {
                                                            }
                                                            i13 = Integer.parseInt(returnValue2);
                                                            return new Integer(i13);
                                                        }
                                                        if (returnType3.equalsIgnoreCase("long")) {
                                                            if (!name2.equalsIgnoreCase(cls.getName())) {
                                                            }
                                                            j13 = Long.parseLong(returnValue2);
                                                            return new Long(j13);
                                                        }
                                                        if (returnType3.equalsIgnoreCase("any")) {
                                                            return null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        activityManagerFixStrategyA = r71.a.a();
                                        if (activityManagerFixStrategyA.isEnabled()) {
                                            returnType = fixMethod.getReturnType();
                                            returnValue = fixMethod.getReturnValue();
                                            returnType2 = method2.getReturnType();
                                            name = returnType2.getName();
                                            if (this.debug) {
                                                returnType2.toString();
                                            }
                                            if (!TextUtils.isEmpty(returnType)) {
                                                if (returnType.equalsIgnoreCase("void")) {
                                                    if (name.equalsIgnoreCase(Void.class.getName())) {
                                                        return null;
                                                    }
                                                    if (name.equalsIgnoreCase("void")) {
                                                        return null;
                                                    }
                                                } else {
                                                    if (returnType.equalsIgnoreCase("boolean")) {
                                                        if (!name.equalsIgnoreCase(cls3.getName())) {
                                                        }
                                                        z12 = Boolean.parseBoolean(returnValue);
                                                        return new Boolean(z12);
                                                    }
                                                    if (returnType.equalsIgnoreCase("int")) {
                                                        if (!name.equalsIgnoreCase(cls2.getName())) {
                                                        }
                                                        i12 = Integer.parseInt(returnValue);
                                                        return new Integer(i12);
                                                    }
                                                    if (returnType.equalsIgnoreCase("long")) {
                                                        if (!name.equalsIgnoreCase(cls.getName())) {
                                                        }
                                                        j12 = Long.parseLong(returnValue);
                                                        return new Long(j12);
                                                    }
                                                    if (returnType.equalsIgnoreCase("any")) {
                                                        return null;
                                                    }
                                                }
                                            }
                                        }
                                        if (invocationTargetException instanceof InvocationTargetException) {
                                            throw invocationTargetException.getTargetException();
                                        }
                                        throw invocationTargetException;
                                    }
                                } else {
                                    cls2 = Integer.class;
                                    cls3 = Boolean.class;
                                    if (invocationTargetException instanceof IllegalArgumentException) {
                                        String message2 = invocationTargetException.getMessage();
                                        if (name3.equals(method_reportSizeConfigurations) && !TextUtils.isEmpty(message2) && message2.contains("reportSizeConfigurations: ActivityRecord not found for")) {
                                            removeToken(objArr[0]);
                                            return null;
                                        }
                                        if (name3.equals(method_isTopOfTask)) {
                                            setActivityFinished(objArr[0]);
                                            return Boolean.FALSE;
                                        }
                                    } else if ((invocationTargetException instanceof TransactionTooLargeException) && name3.equals(method_activityStopped)) {
                                        return null;
                                    }
                                }
                            } catch (Throwable unused10) {
                                cls = Long.class;
                            }
                        } else {
                            cls = Long.class;
                            cls2 = Integer.class;
                            cls3 = Boolean.class;
                            if ((invocationTargetException instanceof TransactionTooLargeException) && name3.equals(method_activityStopped)) {
                                return null;
                            }
                        }
                    } catch (Throwable unused11) {
                    }
                } catch (Throwable unused12) {
                    cls = Long.class;
                    cls2 = Integer.class;
                    cls3 = Boolean.class;
                }
                try {
                    fVarF = f.f();
                    activityManagerFixStrategy = fVarF.f66302f;
                    if (activityManagerFixStrategy == null) {
                        if (!i0.f46278f) {
                            strB = i.a().b("activitymanager_fix_strategy");
                            if (!TextUtils.isEmpty(strB)) {
                                int i16 = ie.a.f55925a;
                                fVarF.f66302f = (ActivityManagerFixStrategy) JSON.parseObject(strB, ActivityManagerFixStrategy.class);
                            }
                        }
                        activityManagerFixStrategy = fVarF.f66302f;
                    }
                    if (activityManagerFixStrategy != null && activityManagerFixStrategy.isEnabled() && (amFixStrategy2 = activityManagerFixStrategy.fixStrategy) != null && amFixStrategy2.isEnabled()) {
                        if (amFixStrategy2.isFixAll()) {
                            return null;
                        }
                        fixMethod2 = amFixStrategy2.getFixMethod(name3);
                        if (fixMethod2 != null) {
                            returnType3 = fixMethod2.getReturnType();
                            returnValue2 = fixMethod2.getReturnValue();
                            returnType4 = method2.getReturnType();
                            name2 = returnType4.getName();
                            if (this.debug) {
                                returnType4.toString();
                            }
                            if (!TextUtils.isEmpty(returnType3)) {
                                if (returnType3.equalsIgnoreCase("void")) {
                                    if (name2.equalsIgnoreCase(Void.class.getName())) {
                                        return null;
                                    }
                                    if (name2.equalsIgnoreCase("void")) {
                                        return null;
                                    }
                                } else if (returnType3.equalsIgnoreCase("boolean")) {
                                    if (!name2.equalsIgnoreCase(cls3.getName()) || name2.equalsIgnoreCase("boolean")) {
                                        z13 = Boolean.parseBoolean(returnValue2);
                                        return new Boolean(z13);
                                    }
                                } else if (returnType3.equalsIgnoreCase("int")) {
                                    if (!name2.equalsIgnoreCase(cls2.getName()) || name2.equalsIgnoreCase("int")) {
                                        i13 = Integer.parseInt(returnValue2);
                                        return new Integer(i13);
                                    }
                                } else if (returnType3.equalsIgnoreCase("long")) {
                                    if (!name2.equalsIgnoreCase(cls.getName()) || name2.equalsIgnoreCase("long")) {
                                        j13 = Long.parseLong(returnValue2);
                                        return new Long(j13);
                                    }
                                } else if (returnType3.equalsIgnoreCase("any")) {
                                    return null;
                                }
                            }
                        }
                    }
                } catch (Throwable unused13) {
                }
                try {
                    activityManagerFixStrategyA = r71.a.a();
                    if (activityManagerFixStrategyA.isEnabled() && (amFixStrategy = activityManagerFixStrategyA.fixStrategy) != null && amFixStrategy.isEnabled() && (fixMethod = amFixStrategy.getFixMethod(name3)) != null) {
                        returnType = fixMethod.getReturnType();
                        returnValue = fixMethod.getReturnValue();
                        returnType2 = method2.getReturnType();
                        name = returnType2.getName();
                        if (this.debug) {
                            returnType2.toString();
                        }
                        if (!TextUtils.isEmpty(returnType)) {
                            if (returnType.equalsIgnoreCase("void")) {
                                if (name.equalsIgnoreCase(Void.class.getName())) {
                                    return null;
                                }
                                if (name.equalsIgnoreCase("void")) {
                                    return null;
                                }
                            } else if (returnType.equalsIgnoreCase("boolean")) {
                                if (!name.equalsIgnoreCase(cls3.getName()) || name.equalsIgnoreCase("boolean")) {
                                    z12 = Boolean.parseBoolean(returnValue);
                                    return new Boolean(z12);
                                }
                            } else if (returnType.equalsIgnoreCase("int")) {
                                if (!name.equalsIgnoreCase(cls2.getName()) || name.equalsIgnoreCase("int")) {
                                    i12 = Integer.parseInt(returnValue);
                                    return new Integer(i12);
                                }
                            } else if (returnType.equalsIgnoreCase("long")) {
                                if (!name.equalsIgnoreCase(cls.getName()) || name.equalsIgnoreCase("long")) {
                                    j12 = Long.parseLong(returnValue);
                                    return new Long(j12);
                                }
                            } else if (returnType.equalsIgnoreCase("any")) {
                                return null;
                            }
                        }
                    }
                } catch (Throwable unused14) {
                }
                if (invocationTargetException instanceof InvocationTargetException) {
                    throw invocationTargetException.getTargetException();
                }
                throw invocationTargetException;
            }
        } catch (Throwable th3) {
            th = th3;
            method2 = method;
        }
    }
}
