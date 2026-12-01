package com.alibaba.aliexpresshd.data.model;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh.t;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AgooPushMessageBodyContent extends JSONObject implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AgooPushMessageBodyContent() {
        t.a("AgooPushMessageBodyContent");
    }

    public String getBody() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983481094")) {
            return (String) iSurgeon.surgeon$dispatch("-983481094", new Object[]{this});
        }
        t.a("AgooPushMessageBodyContent.getBody");
        return getString("body");
    }

    public JSONArray getImages() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133418798")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1133418798", new Object[]{this});
        }
        t.a("AgooPushMessageBodyContent.getImages");
        return getJSONArray("images");
    }

    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122795830")) {
            return (String) iSurgeon.surgeon$dispatch("2122795830", new Object[]{this});
        }
        t.a("AgooPushMessageBodyContent.getTitle");
        return getString("title");
    }
}
