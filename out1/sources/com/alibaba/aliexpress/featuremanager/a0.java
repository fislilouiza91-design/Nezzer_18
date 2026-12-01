package com.alibaba.aliexpress.featuremanager;

import androidx.browser.customtabs.CustomTabsService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 {
    @NotNull
    public static final String a(int i10) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (i10 != -100) {
            switch (i10) {
                case -14:
                    str = "PLAY_STORE_NOT_FOUND";
                    break;
                case -13:
                    str = "SPLITCOMPAT_COPY_ERROR";
                    break;
                case -12:
                    str = "SPLITCOMPAT_EMULATION_ERROR";
                    break;
                case -11:
                    str = "SPLITCOMPAT_VERIFICATION_ERROR";
                    break;
                case -10:
                    str = "INSUFFICIENT_STORAGE";
                    break;
                case -9:
                    str = "SERVICE_DIED";
                    break;
                case -8:
                    str = "INCOMPATIBLE_WITH_EXISTING_SESSION";
                    break;
                case -7:
                    str = "ACCESS_DENIED";
                    break;
                case -6:
                    str = "NETWORK_ERROR";
                    break;
                case -5:
                    str = "API_NOT_AVAILABLE";
                    break;
                case -4:
                    str = "SESSION_NOT_FOUND";
                    break;
                case CustomTabsService.RESULT_FAILURE_MESSAGING_ERROR /* -3 */:
                    str = "INVALID_REQUEST";
                    break;
                case -2:
                    str = "MODULE_UNAVAILABLE";
                    break;
                case -1:
                    str = "ACTIVE_SESSIONS_LIMIT_EXCEEDED";
                    break;
                case 0:
                    str = "NO_ERROR";
                    break;
                default:
                    str = "UNKNOWN_ERROR";
                    break;
            }
        } else {
            str = "INTERNAL_ERROR";
        }
        sb2.append(str);
        sb2.append('(');
        sb2.append(i10);
        sb2.append(')');
        return sb2.toString();
    }

    @NotNull
    public static final String b(@NotNull com.google.android.play.core.splitinstall.d dVar) {
        kotlin.jvm.internal.i.f(dVar, "<this>");
        String str = "SplitInstallSessionState{sessionId=" + dVar.g() + ", status=" + c(dVar.h()) + ", errorCode=" + a(dVar.c()) + ", bytesDownloaded=" + dVar.a() + ", totalBytesToDownload=" + dVar.i() + ", moduleNamesNullable=" + dVar.e() + ", languagesNullable=" + dVar.d() + ", resolutionIntent=" + dVar.f() + "}";
        kotlin.jvm.internal.i.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }

    @NotNull
    public static final String c(int i10) {
        StringBuilder sb2 = new StringBuilder();
        String str = "UNKNOWN_STATUS";
        switch (i10) {
            case 1:
                str = "PENDING";
                break;
            case 2:
                str = "DOWNLOADING";
                break;
            case 3:
                str = "DOWNLOADED";
                break;
            case 4:
                str = "INSTALLING";
                break;
            case 5:
                str = "INSTALLED";
                break;
            case 6:
                str = "FAILED";
                break;
            case 7:
                str = "CANCELED";
                break;
            case 8:
                str = "REQUIRES_USER_CONFIRMATION";
                break;
            case 9:
                str = "CANCELING";
                break;
        }
        sb2.append(str);
        sb2.append('(');
        sb2.append(i10);
        sb2.append(')');
        return sb2.toString();
    }

    @NotNull
    public static final String d(@NotNull xi1.g<?> gVar) {
        kotlin.jvm.internal.i.f(gVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (gVar.n() && gVar.o()) {
            sb2.append("Task{sessionId=");
            sb2.append(gVar.k());
            sb2.append(", isComplete=");
        } else {
            sb2.append("Task{isComplete=");
        }
        sb2.append(gVar.n());
        sb2.append(", isSuccessful=");
        sb2.append(gVar.o());
        sb2.append(", exception=");
        sb2.append(gVar.j());
        sb2.append("}");
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return string;
    }
}
