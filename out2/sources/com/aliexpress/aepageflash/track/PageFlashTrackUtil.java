package com.aliexpress.aepageflash.track;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.orange.OrangeConfig;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PageFlashTrackUtil {
    public static Boolean a;

    @NotNull
    public static final a b = new a();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/aepageflash/track/PageFlashTrackUtil$DeleteCacheReason;", InitSecurityBridge.BLANK_STRING, "reason", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getReason", "()Ljava/lang/String;", "DELETE_LOW_MEM", "DELETE_TOTAL_EXC", "DELETE_BIZ_EXC", "DELETE_EXPIRED", "DELETE_CONFIG_CHANGED", "DELETE_BIZ_NOTIFICATION", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
    public enum DeleteCacheReason {
        DELETE_LOW_MEM("system_low_mem"),
        DELETE_TOTAL_EXC("flash_total_exceed"),
        DELETE_BIZ_EXC("biz_mem_exceed"),
        DELETE_EXPIRED("mem_expired"),
        DELETE_CONFIG_CHANGED("global_config_change"),
        DELETE_BIZ_NOTIFICATION("notification_to_remove");


        @NotNull
        private final String reason;

        DeleteCacheReason(String str) {
            this.reason = str;
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/aepageflash/track/PageFlashTrackUtil$ReadCacheFailReason;", InitSecurityBridge.BLANK_STRING, "reason", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getReason", "()Ljava/lang/String;", "READ_FAIL_EXPIRED", "READ_FAIL_EMPTY", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
    public enum ReadCacheFailReason {
        READ_FAIL_EXPIRED("expired"),
        READ_FAIL_EMPTY("empty");


        @NotNull
        private final String reason;

        ReadCacheFailReason(String str) {
            this.reason = str;
        }

        @NotNull
        public final String getReason() {
            return this.reason;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void e(a aVar, String str, boolean z, ReadCacheFailReason readCacheFailReason, String str2, int i) {
            if ((i & 4) != 0) {
                readCacheFailReason = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1901491246")) {
                iSurgeon.surgeon$dispatch("-1901491246", new Object[]{aVar, str, Boolean.valueOf(z), readCacheFailReason, str2});
                return;
            }
            i.f(str, PhotoPickerActivity.BIZ_CODE);
            if (aVar.c()) {
                LinkedHashMap linkedHashMapC = d1.c("biz_code", str);
                linkedHashMapC.put("result", z ? "success" : "failure");
                if (str2 != null) {
                    linkedHashMapC.put("cacheType", str2);
                }
                if (readCacheFailReason != null) {
                    linkedHashMapC.put("failure_reason", readCacheFailReason.getReason());
                }
                ke.i.u("page_flash_read_cache", linkedHashMapC);
            }
        }

        @Nullable
        public final String a(@NotNull BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-122738776")) {
                return (String) iSurgeon.surgeon$dispatch("-122738776", new Object[]{this, businessResult});
            }
            if (businessResult.get("StatisticData") == null) {
                return null;
            }
            try {
                Object json = JSON.toJSON(businessResult.get("StatisticData"));
                if (json instanceof JSONObject) {
                    return ((JSONObject) json).getString("eagleEyeTraceId");
                }
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }

        @Nullable
        public final String b(@Nullable ec.l lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1307849246")) {
                return (String) iSurgeon.surgeon$dispatch("1307849246", new Object[]{this, lVar});
            }
            if (lVar != null) {
                try {
                    return lVar.n;
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            return null;
        }

        public final boolean c() {
            Integer numH;
            boolean z = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-177459517")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-177459517", new Object[]{this})).booleanValue();
            }
            try {
                if (PageFlashTrackUtil.a == null) {
                    String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "track_sampling_rate", "200");
                    int iIntValue = (config == null || (numH = s.h(config)) == null) ? 200 : numH.intValue();
                    if (iIntValue != 0) {
                        if (Math.abs(ne.a.c(com.aidc.immortal.a.a).hashCode()) % SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL > iIntValue) {
                            z = false;
                        }
                        PageFlashTrackUtil.a = Boolean.valueOf(z);
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            Boolean bool = PageFlashTrackUtil.a;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final void d(@NotNull String str, @NotNull DeleteCacheReason deleteCacheReason, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "585221174")) {
                iSurgeon.surgeon$dispatch("585221174", new Object[]{this, str, deleteCacheReason, str2, str3, str4, str5});
                return;
            }
            i.f(str, PhotoPickerActivity.BIZ_CODE);
            i.f(deleteCacheReason, "deleteReason");
            i.f(str2, "totalMax");
            i.f(str3, "bizMax");
            i.f(str4, "totalCur");
            i.f(str5, "bizCur");
            if (c()) {
                LinkedHashMap linkedHashMapC = d1.c("biz_code", str);
                linkedHashMapC.put("delete_reason", deleteCacheReason.getReason());
                linkedHashMapC.put("total_mem_limit_size", str2);
                linkedHashMapC.put("biz_mem_limit_size", str3);
                linkedHashMapC.put("total_mem_cur_size", str4);
                linkedHashMapC.put("biz_mem_cur_size", str5);
                ke.i.u("page_flash_delete_cache", linkedHashMapC);
            }
        }

        public final void f(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744066493")) {
                iSurgeon.surgeon$dispatch("744066493", new Object[]{this, str, str2});
                return;
            }
            i.f(str, PhotoPickerActivity.BIZ_CODE);
            i.f(str2, "apiName");
            if (c()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("biz_code", str);
                linkedHashMap.put("mtop_api", str2);
                ke.i.u("page_flash_pre_request", linkedHashMap);
            }
        }

        public final void g(@NotNull String str, @NotNull String str2, @Nullable String str3, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1160327574")) {
                iSurgeon.surgeon$dispatch("-1160327574", new Object[]{this, str, str2, str3, Boolean.valueOf(z)});
                return;
            }
            i.f(str, PhotoPickerActivity.BIZ_CODE);
            i.f(str2, "apiName");
            if (c()) {
                LinkedHashMap linkedHashMapD = ag0.i.d("biz_code", str, "mtop_api", str2);
                linkedHashMapD.put("result", z ? "success" : "failure");
                linkedHashMapD.put("trace_id", str3);
                ke.i.u("page_flash_request_result", linkedHashMapD);
            }
        }

        public final void h(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-500546774")) {
                iSurgeon.surgeon$dispatch("-500546774", new Object[]{this, str});
                return;
            }
            i.f(str, PhotoPickerActivity.BIZ_CODE);
            if (c()) {
                ke.i.u("page_flash_pre_call", i0.k(new Pair[]{new Pair("biz_code", str)}));
            }
        }

        public final void i(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "655882297")) {
                iSurgeon.surgeon$dispatch("655882297", new Object[]{this, str});
                return;
            }
            i.f(str, PhotoPickerActivity.BIZ_CODE);
            if (c()) {
                ke.i.u("page_flash_write_cache", i0.k(new Pair[]{new Pair("biz_code", str)}));
            }
        }
    }
}
