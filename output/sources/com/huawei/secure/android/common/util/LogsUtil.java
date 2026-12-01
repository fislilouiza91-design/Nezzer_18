package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import java.util.regex.Pattern;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class LogsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f47752a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    public static class a extends Throwable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f47753d = 7129050843360571879L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f47754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Throwable f47755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Throwable f47756c;

        public a(Throwable th2) {
            this.f47756c = th2;
        }

        public void a(Throwable th2) {
            this.f47755b = th2;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th2 = this.f47755b;
            if (th2 == this) {
                return null;
            }
            return th2;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f47754a;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th2 = this.f47756c;
            if (th2 == null) {
                return "";
            }
            String name = th2.getClass().getName();
            if (this.f47754a == null) {
                return name;
            }
            String strConcat = name.concat(": ");
            if (this.f47754a.startsWith(strConcat)) {
                return this.f47754a;
            }
            StringBuilder sbA = b.a(strConcat);
            sbA.append(this.f47754a);
            return sbA.toString();
        }

        public void a(String str) {
            this.f47754a = str;
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextUtils.isEmpty(str);
    }
}
