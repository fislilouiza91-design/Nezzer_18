package com.aliexpress.android.order.bridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o0;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/bridge/AEWVAIOrderItemInfo;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "action", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", InitSecurityBridge.BLANK_STRING, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "a", "b", "c", "d", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AEWVAIOrderItemInfo extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a a = new a();

        @NotNull
        public static final HashMap<String, JSONObject> b = new HashMap<>();

        @NotNull
        public final HashMap<String, JSONObject> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1996083482") ? (HashMap) iSurgeon.surgeon$dispatch("-1996083482", new Object[]{this}) : b;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final b a = new b();

        @NotNull
        public static final HashMap<Integer, Set<String>> b = new HashMap<>();

        public final void a(int i, @Nullable String str, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1941392540")) {
                iSurgeon.surgeon$dispatch("1941392540", new Object[]{this, Integer.valueOf(i), str, jSONObject});
                return;
            }
            HashMap<Integer, Set<String>> map = b;
            Integer numValueOf = Integer.valueOf(i);
            Set<String> set = map.get(Integer.valueOf(i));
            map.put(numValueOf, set != null ? o0.d(set, str) : o0.e(str));
            a.a.a().put(str, jSONObject);
        }

        public final void b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1707129345")) {
                iSurgeon.surgeon$dispatch("-1707129345", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            Set<String> setRemove = b.remove(Integer.valueOf(i));
            if (setRemove != null) {
                Iterator<T> it = setRemove.iterator();
                while (it.hasNext()) {
                    a.a.a().remove((String) it.next());
                }
            }
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final c a = new c();

        @NotNull
        public static final HashMap<String, JSONObject> b = new HashMap<>();

        @NotNull
        public final HashMap<String, JSONObject> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1872476361") ? (HashMap) iSurgeon.surgeon$dispatch("-1872476361", new Object[]{this}) : b;
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final d a = new d();

        @NotNull
        public static final HashMap<Integer, Set<String>> b = new HashMap<>();

        public final void a(int i, @Nullable String str, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "601306096")) {
                iSurgeon.surgeon$dispatch("601306096", new Object[]{this, Integer.valueOf(i), str, jSONObject});
                return;
            }
            if (str == null || jSONObject == null) {
                return;
            }
            HashMap<Integer, Set<String>> map = b;
            Integer numValueOf = Integer.valueOf(i);
            Set<String> set = map.get(Integer.valueOf(i));
            map.put(numValueOf, set != null ? o0.d(set, str) : o0.e(str));
            c.a.a().put(str, jSONObject);
        }

        public final void b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1277586878")) {
                iSurgeon.surgeon$dispatch("1277586878", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            Set<String> setRemove = b.remove(Integer.valueOf(i));
            if (setRemove != null) {
                Iterator<T> it = setRemove.iterator();
                while (it.hasNext()) {
                    c.a.a().remove((String) it.next());
                }
            }
        }
    }

    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969323027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1969323027", new Object[]{this, action, params, callback})).booleanValue();
        }
        if ("getItemInfo".equals(action)) {
            if (callback != null) {
                callback.success(JSON.toJSONString(a.a.a()));
                return true;
            }
        } else if ("getRefundInfo".equals(action)) {
            if (callback != null) {
                callback.success(JSON.toJSONString(a.a.a()));
                return true;
            }
        } else {
            if (!"getSnapshotInfo".equals(action)) {
                return false;
            }
            try {
                JSONObject object = JSON.parseObject(params);
                obj = Result.constructor-impl(object != null ? object.getString("orderId") : null);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            JSONObject jSONObject = str != null ? c.a.a().get(str) : null;
            if (jSONObject != null) {
                if (callback != null) {
                    callback.success(jSONObject.toJSONString());
                }
            } else if (callback != null) {
                callback.success(JSON.toJSONString(c.a.a()));
            }
        }
        return true;
    }
}
