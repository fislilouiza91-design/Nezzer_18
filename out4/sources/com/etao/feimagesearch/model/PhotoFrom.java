package com.etao.feimagesearch.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface PhotoFrom {

    public static class CustomPhotoFrom implements PhotoFrom {
        private final String mValue;

        public CustomPhotoFrom(String str) {
            this.mValue = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                String str = this.mValue;
                String str2 = ((CustomPhotoFrom) obj).mValue;
                if (str != null) {
                    return str.equals(str2);
                }
                if (str2 == null) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.etao.feimagesearch.model.PhotoFrom
        public String getArg() {
            return this.mValue;
        }

        @Override // com.etao.feimagesearch.model.PhotoFrom
        public String getValue() {
            return this.mValue;
        }

        public int hashCode() {
            String str = this.mValue;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return a0.b(new StringBuilder("CustomPhotoFrom{mValue='"), this.mValue, "'}");
        }
    }

    String getArg();

    String getValue();

    public enum Values implements PhotoFrom {
        ALBUM("album"),
        ALBUM_SYS("sao_album"),
        TAKE("take"),
        TAKE_SYS("sao_take"),
        OPE("ope"),
        SYSTEM_ALBUM("system_album", "album"),
        PREVIEW("preview", "album"),
        SCAN("take"),
        CAPTURE_DETECT("capturedetect"),
        INTELLI_SYS("intellisys"),
        INTELLI_PLT("intelliplt"),
        UNKNOWN("unknown");

        private static final String LOG_TAG = "PhotoFrom";
        private final String mArg;
        private final String mValue;

        Values(String str) {
            this.mValue = str;
            this.mArg = str;
        }

        @NonNull
        public static PhotoFrom parseValue(String str) {
            if (TextUtils.isEmpty(str)) {
                return UNKNOWN;
            }
            Values[] valuesArrValues = values();
            for (int i = 0; i < valuesArrValues.length; i++) {
                if (str.equals(valuesArrValues[i].getValue())) {
                    return valuesArrValues[i];
                }
            }
            return new CustomPhotoFrom(str);
        }

        @Override // com.etao.feimagesearch.model.PhotoFrom
        public String getArg() {
            return this.mArg;
        }

        @Override // com.etao.feimagesearch.model.PhotoFrom
        public String getValue() {
            return this.mValue;
        }

        Values(String str, String str2) {
            this.mValue = str;
            this.mArg = str2;
        }
    }
}
