package com.aliexpress.android.home.base.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ShipToSwitch implements Serializable {
    public Model model;

    public static class Model implements Serializable {
        public String buttonCancel;
        public String buttonOk;
        public String content;
        public String currentCountry;
        public String legalVersion;
        public String originalCountry;
        public boolean popup;
        public String title;
    }
}
