package com.aliexpress.module.home.homev3.view.tab.model;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TabPageModel {
    public JSONObject extParams;
    public int id;
    public boolean isSelected;
    public String moduleId;
    public String pageId;
    public String sceneId;
    public String spmUrl;
    public String title;
    public String trace;

    public TabPageModel() {
        this.id = -1;
        this.title = "";
        this.sceneId = "";
        this.pageId = "";
        this.moduleId = "";
        this.spmUrl = "";
        this.isSelected = false;
        this.trace = "";
    }

    public TabPageModel(int i12) {
        this.title = "";
        this.sceneId = "";
        this.pageId = "";
        this.moduleId = "";
        this.spmUrl = "";
        this.isSelected = false;
        this.trace = "";
        this.id = i12;
    }

    public TabPageModel(int i12, String str) {
        this.sceneId = "";
        this.pageId = "";
        this.moduleId = "";
        this.spmUrl = "";
        this.isSelected = false;
        this.trace = "";
        this.id = i12;
        this.title = str;
    }

    public TabPageModel(String str, String str2) {
        this.id = -1;
        this.title = "";
        this.pageId = "";
        this.spmUrl = "";
        this.isSelected = false;
        this.trace = "";
        this.sceneId = str2;
        this.moduleId = str;
    }
}
